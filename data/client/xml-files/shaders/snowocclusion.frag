// Snow occlusion: project a surface's world position into the top-down occluder depth map (R32F, rendered
// straight down each snowing frame by SFSnowOcclusionRenderManager) and return 1.0 where geometry is above
// (under a roof) so the snow shaders can suppress snow indoors. Returns 0.0 when the surface is the highest
// thing in that column (open sky) or outside the map.
//
// REEnvSnowOcclusionMatrix is the eye-rebased zenith view-projection: pass it the CAMERA-RELATIVE world pos
// (the terrain/object Input.WorldPos convention). Vegetation uses REEnvSnowOcclusionMatrixAbs with absolute
// world pos instead and declares its own sampler/matrix (ps_2_0).

#ifndef __SNOW_OCCLUSION_FRAG__
#define __SNOW_OCCLUSION_FRAG__

// #296 cave fix: SHARED sky-visibility distance fade -- full darkening to FADE_START, none by FADE_END
// (well inside the 768m zenith window's 384m radius so the unstable window edge never shows). Defined
// HERE, in the include every skyVis consumer already pulls in, because roa_graphics.frag and
// roa_ao_apply.teq previously each carried their own copy and they desynced (lighting moved to 300/360
// while the SSAO apply sat at 90/120 -> double-darkened "bleed" on distant cave buildings).
// MUST sit ABOVE the SNOW_OCCLUSION_DISABLE split: sampler-budget-constrained shaders take the stub
// branch below but their includers (roa_graphics.frag computeSkyVis) still reference these constants.
#ifndef SKYVIS_FADE_START
#define SKYVIS_FADE_START 300.0f
#define SKYVIS_FADE_END   360.0f
#endif

// SNOW_OCCLUSION_DISABLE: define before #include to get a no-op stub that declares NO sampler.
// Needed by the 8-material terrain (terrain_new_8mat) which is already at the ps_3_0 16-sampler cap
// (8 Near + 7 Far + shadow = 16); adding the occlusion sampler overflows (error X4510). Terrain under
// a roof is virtually always hidden by the building's floor object (which IS occluded), so dropping
// per-pixel occlusion on the densest terrain blend is visually negligible.
#ifndef SNOW_OCCLUSION_DISABLE

texture SnowOcclusionTexture : REPSnowOcclusionTexture;

sampler snow_occlusion_map = sampler_state
{
    texture     = <SnowOcclusionTexture>;
    MinFilter   = Linear;   // BILINEAR (was Point): interpolate the depth between texels so the occlusion edge
    MagFilter   = Linear;   // where objects remove snow is a SMOOTH line, not a blocky per-texel staircase
    MipFilter   = None;
    AddressU    = Border;
    AddressV    = Border;
    BorderColor = 0xFFFFFFFF;   // outside the map = far depth (1.0) = "open sky" = no occlusion
};

const shared matrix REEnvSnowOcclusionMatrix : REEnvSnowOcclusionMatrix;   // eye-rebased (terrain/objects)

// CLEARANCE THRESHOLDS -- how far BELOW the nearest cover a receiver must sit before it counts as
// sheltered. In projected-depth units; 1 unit = SKYOCC_DEPTH_TO_METERS (599.9 m), so 0.0027 == 1.62 m.
//
// These used to be a single pair at 0.0027/0.0027, which meant nothing within 1.62 m of a roof was
// suppressed AT ALL and nothing within 3.24 m was fully suppressed. Market stalls, tents, porches and
// awnings have ~2.5 m of headroom, so their whole interior sat inside that band and read as open sky:
// flakes fell through the roof and interior surfaces frosted (field report 2026-09-17, "objects that
// have a roof still get snow on the inside"). Tall buildings and caves cleared it and worked fine,
// which is why it only ever showed on SOME roofed objects.
//
// SURFACE receivers are themselves IN the map, so they need enough margin not to self-occlude: across
// the 3x3 kernel (+-1.5 texels = +-0.56 m) a pitched roof shifts its own depth by about that much.
// 0.78 m clears a 45-degree pitch with room to spare, and steeper faces than that are already snow-free
// from the saturate(wN.y * 1.2) up-facing gate in the consumers, so they cannot show self-occlusion.
#define SNOW_OCC_BIAS_SURFACE 0.0013    // ~0.78 m of clearance before suppression starts
#define SNOW_OCC_SOFT_SURFACE 0.0007    // ~0.42 m ramp -> fully sheltered ~1.2 m under cover
//
// AIRBORNE receivers (falling rain/snow particles) are NOT in the map and cannot self-occlude, so they
// need only enough margin to clear depth quantisation. Let them stop essentially AT the roof plane --
// that is the difference between snow that stops at the eaves and snow that keeps falling for another
// three metres inside the shop.
#define SNOW_OCC_BIAS_AIR     0.0002    // ~0.12 m
#define SNOW_OCC_SOFT_AIR     0.0005    // ~0.30 m ramp -> dissolve at the roof edge, no hard pop

// worldPosRel = CAMERA-RELATIVE world position (terrain/object Input.WorldPos).
// bias/soft are always passed as literals from the wrappers below, so D3DX folds them at compile time:
// no new constant registers (the terrain PS sits at the ps_3_0 X4507 cap) and the same bytecode shape.
float snowOcclusionEx(float3 worldPosRel, float bias, float soft)
{
    float4 p = mul(float4(worldPosRel, 1), REEnvSnowOcclusionMatrix);
    p.xyz /= p.w;
    float2 tc = 0.5 * p.xy + 0.5;
    tc.y = 1 - tc.y;
    // 3x3 PCF over the now-BILINEAR depth map, with a SOFT RAMP per tap instead of a binary (d<z?1:0) step.
    // The two old causes of the blocky "pixelation where objects remove snow": (1) point sampling -> depth jumps
    // at texel boundaries (fixed by the Linear sampler above); (2) the binary test -> hard on/off quantized to
    // 1/25 (fixed by the saturate() ramp here). Together => a smooth snow fade at occluder edges.
    // Out-of-[0,1] tc hits the sampler Border (white=1.0=far) -> never occluded, so no manual bounds test needed.
    const float TEXEL = 1.0 / 2048.0;   // occlusion map size (SFSnowOcclusionRenderManager SnowMapSize)
    const float SP    = 1.5;            // tap spacing -> ~1.8m 3x3 kernel; Linear filtering does the fine smoothing
    // [loop] (NOT [unroll]): keep the compiled bytecode tiny -> ~80 effects that #include this compile far
    // faster at load. tex2Dlod has no gradients so it is legal in a loop inside the snow [branch].
    float occ = 0.0;
    [loop] for (int y = -1; y <= 1; ++y)
        [loop] for (int x = -1; x <= 1; ++x) {
            float d = tex2Dlod(snow_occlusion_map, float4(tc + float2(x, y) * TEXEL * SP, 0, 0)).r;
            occ += saturate((p.z - d - bias) / soft);   // soft ramp: 0 just under the occluder -> 1 fully below it
        }
    return occ * (1.0 / 9.0);
}

// Surface receivers: terrain, objects, characters, wetness. Unchanged call site everywhere.
float snowOcclusion(float3 worldPosRel)
{
    return snowOcclusionEx(worldPosRel, SNOW_OCC_BIAS_SURFACE, SNOW_OCC_SOFT_SURFACE);
}

// Airborne receivers: falling precipitation particles (boxlines.teq). Stops drops at the roof plane.
float snowOcclusionAir(float3 worldPosRel)
{
    return snowOcclusionEx(worldPosRel, SNOW_OCC_BIAS_AIR, SNOW_OCC_SOFT_AIR);
}

// #296 exterior-wall-bleed fix: LIGHTING-specific occlusion with a DEEP depth ramp.
// snowOcclusion's tight ramp (fully sheltered ~1.2m under cover) is right for snow (anything under a roof stays dry) but wrong
// for the Phase-C cave darkening: an exterior building WALL sits only a metre or two below its own
// roofline, so the top-down depth compare marks it "covered" and the darkening dims sunlit exteriors.
// For lighting, being just under cover must NOT darken -- only being WELL below cover should. So this
// variant works on the raw depth DELTA (metres below the nearest cover) and ramps occlusion 0 -> 1 as
// that delta goes CAVE_RAMP_START -> CAVE_RAMP_END:
//   exterior walls / eaves  (0 .. 2.5m below cover)  -> occlusion 0     -> full sun + ambient (bleed gone)
//   single-story interiors  (~3 .. 5m below roof)    -> partial darkening
//   caves / deep interiors  (> 8m below cover)       -> full darkening
// Snow / wetness consumers keep calling snowOcclusion() above -- UNCHANGED.
#define CAVE_RAMP_START 2.5    // metres below cover where darkening BEGINS   (raise -> more exteriors stay lit)
#define CAVE_RAMP_END   8.0    // metres below cover for FULL darkening       (lower -> interiors go dark sooner)

// The zenith ortho spans 0.1..600 (SFSnowOcclusionRenderManager::updateZenithMatrix; #296 cave fix v2
// raised the far plane 400 -> 600 for taller cavern-ceiling capture), so one unit of projected depth
// = 599.9m: metresBelowCover = (p.z - d) * 599.9.
#define SKYOCC_DEPTH_TO_METERS 599.9

// ENCLOSURE TEST (2026-08-22 field report: "certain objects are casting terrain based shadows" --
// a landmark tree and a city gatehouse).
// The metres-below-cover ramp answers "is something directly above me?", which is NOT the same
// question as "am I inside an enclosed space". A tree's branches or an open gate arch sit well past
// CAVE_RAMP_END above the ground, so the direct test returns FULL occlusion and the terrain beneath
// them is lit as though it were deep in a cave: a hard-edged dark patch, shaped like the object's
// top-down silhouette, that does not move with the sun. Every static mesh within the 384m window is
// rasterized into this map (SFSceneManager renderMeshObjectsShadow, unconditional and with no
// REInfoSnowOccluder opt-out -- that filter exists only on the snow-gated INSTANCED pass), so trees,
// arches and eaves all print themselves onto the ground.
// Genuine enclosure means the sky is blocked in the SURROUNDINGS as well, not just in the single
// column overhead. Sample a ring at CAVE_OPEN_RADIUS and scale the darkening by how covered that ring
// is: under a canopy or inside an archway most of the ring still sees open sky, so the patch collapses
// to a light shade; inside a cave or a building the ring is covered too and full darkening survives.
// Costs four taps, no new sampler and no new constant registers (the terrain PS lives at the ps_3_0
// X4507 constant cap -- see the notes in roa_1d_terrain.teq).
// CAVE_OPEN_MIN 1.0 disables the test outright: lerp(1,1,x) == 1 returns the direct ramp unchanged.
#define SKYOCC_WINDOW_METERS 768.0   // zenith ortho width (2048 texels @ 0.375 m; sortMeshesForZenithOcclusion HalfWindow 384)
#define CAVE_OPEN_RADIUS     9.0     // metres out to the openness ring -- must clear canopies/archways but stay well inside a cave roof
#define CAVE_OPEN_MIN        0.15    // darkening retained when the surroundings are fully open sky (0 = none, 1 = old behaviour)

// One cover sample: metres this receiver sits below whatever covers the column at `tc`, put through
// the CAVE_RAMP. Shared by the direct 9-tap PCF and the enclosure ring below so both read the map
// exactly the same way (D3DX inlines it; the bytecode is what the loop body compiled to before).
float skyOccCoverAt(float2 tc, float receiverDepth)
{
    float d = tex2Dlod(snow_occlusion_map, float4(tc, 0, 0)).r;
    float metersBelow = (receiverDepth - d) * SKYOCC_DEPTH_TO_METERS;
    return saturate((metersBelow - CAVE_RAMP_START) / (CAVE_RAMP_END - CAVE_RAMP_START));
}

// worldPosRel = CAMERA-RELATIVE world position (same convention as snowOcclusion)
float skyOcclusionForLighting(float3 worldPosRel)
{
    float4 p = mul(float4(worldPosRel, 1), REEnvSnowOcclusionMatrix);
    p.xyz /= p.w;
    float2 tc = 0.5 * p.xy + 0.5;
    tc.y = 1 - tc.y;
    // Same 9-tap PCF pattern / spacing as snowOcclusion (shared instruction shape, shared sampler); only
    // the per-tap ramp differs. Open-sky fail-safe: with no cover the map holds far depth (cleared white
    // = 1.0, border = 1.0), so p.z - d <= 0 and saturate((neg - START)/(END-START)) == 0 EXACTLY -> open
    // sky yields occlusion 0, no darkening.
    const float TEXEL = 1.0 / 2048.0;   // occlusion map size (SFSnowOcclusionRenderManager SnowMapSize)
    const float SP    = 1.5;            // tap spacing -> ~1.8m 3x3 kernel, matches snowOcclusion
    float occ = 0.0;
    [loop] for (int y = -1; y <= 1; ++y)
        [loop] for (int x = -1; x <= 1; ++x)
            occ += skyOccCoverAt(tc + float2(x, y) * TEXEL * SP, p.z);
    occ *= (1.0 / 9.0);

    // Enclosure ring (see the CAVE_OPEN_* block above): four taps N/E/S/W at CAVE_OPEN_RADIUS. Only
    // whether the cover CONTINUES outward matters, and four directions already separate "a canopy or
    // an archway overhead" from "a roof that extends every way". Taps that leave the map read the
    // sampler Border (white = far = open), which lightens toward the window edge -- harmless, because
    // computeSkyVis has already faded skyVis to 1.0 by SKYVIS_FADE_END (360m), well inside the 384m
    // radius. Uniform-free: RUV folds to a literal at compile time.
    const float RUV = CAVE_OPEN_RADIUS / SKYOCC_WINDOW_METERS;
    float ringCover = skyOccCoverAt(tc + float2( RUV, 0.0), p.z)
                    + skyOccCoverAt(tc + float2(-RUV, 0.0), p.z)
                    + skyOccCoverAt(tc + float2( 0.0,  RUV), p.z)
                    + skyOccCoverAt(tc + float2( 0.0, -RUV), p.z);
    ringCover *= 0.25;

    return occ * lerp(CAVE_OPEN_MIN, 1.0, ringCover);
}

#else
// no occlusion sampler (sampler-budget-constrained shaders); snow not suppressed under roofs here
float snowOcclusion(float3 worldPosRel) { return 0.0; }
// airborne stub -- kept in lockstep with the real one above so a consumer that takes this branch still links
float snowOcclusionAir(float3 worldPosRel) { return 0.0; }
// matching lighting stub: no map -> treat as open sky (no cave darkening)
float skyOcclusionForLighting(float3 worldPosRel) { return 0.0; }
#endif

#endif
