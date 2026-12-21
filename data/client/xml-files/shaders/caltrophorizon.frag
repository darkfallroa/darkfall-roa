// The event horizon on an Oncylus caltrop: light hugging the stone's silhouette and fading outward,
// the way light rings the shadow of a black hole. Body of caltrophorizon.teq (fades in from the
// moment the overlay is spawned) and caltrophorizon_out.teq (#define HORIZON_FADE_OUT: fades out
// from the moment it is spawned). The client swaps one for the other to put a horizon out, so
// neither needs anything from Java but its own creation time - see SFClientPropManagerClient.
//
// WHAT IT IS DRAWN ON. oncylus_caltrop_0N_horizon.sfm (scripts/sfmcaltrophorizon.py): the caltrop's
// own triangles with SMOOTH normals, grown here along them. Its texcoords are not texture
// coordinates: u is the caltrop's bounding radius in metres, v the vertex's distance from its own
// spike's axis. Growing by a fraction of v scales every spike's cross-section about its axis, so the
// stone's edge falls at the same facing (STONE_FACING) everywhere along the spike.
//
// WHERE THE LIGHT IS. Only the FAR side of the shell lights - the side facing away from you. The
// stone stands in front of it, so it is hidden everywhere except just outside the silhouette, and
// where it shows it is brightest right against the stone and dies away to nothing at the shell's own
// edge. That is the old atmosphere trick (an inverted hull), but the far side is chosen by the sign
// of dot(N, V) in the pixel shader, NOT by CullMode: sfx_ward_glow.teq records that a back-face-only
// shell drew nothing at all in this engine, so the cull is NONE and the mask is ours. The near side
// is drawn and adds nothing, so the stone's own faces are never washed over.
//
// WHY IT GLOWS AND NOT JUST TINTS. The scene target's ALPHA is the bloom mask (pp_down2.teq's
// DownFilterAlpha weights colour by it) and this writes alpha: with SrcAlpha/One the target gains
// A*A, so the white-hot line on the silhouette blooms and the faint outer fringe barely does.
// sfx_ward_glow wrote RGB only and never bloomed.
//
// What cannot be done from a mesh shader: bending the background around the silhouette (real
// lensing). No scene copy is bound for transparent meshes; that would take a native change. The mesh
// renderer also asserts on a second pass, so everything here is one additive pass.
//
// Everything worth turning is a #define below. Edit, then restart the client (or reload effects):
// only the two horizon effects include this file, so nothing else leaves the shader cache.

#ifndef __CALTROP_HORIZON_FRAG__
#define __CALTROP_HORIZON_FRAG__

/* The shell. Every spike's cross-section is scaled by 1 + SHELL_SCALE about its own axis - the
   glow reaches SHELL_SCALE times the spike's half-thickness beyond its edge - plus SHELL_ABSOLUTE of
   the caltrop's radius everywhere, so the needle-thin tips glow too (they get a small bright bead).
   As it fades in the shell grows out from SHELL_GROW_FROM of that, so the light lifts off the stone
   as it ignites and settles back onto it as it goes out. */
#define SHELL_SCALE        0.9
#define SHELL_ABSOLUTE     0.015
#define SHELL_GROW_FROM    0.3

/* The spikes' meeting point, as a fraction of the caltrop's bounding radius: the same 1.021277 for
   every size, since they are one shape scaled (sfmcaltrop.py). The bright side turns round it. */
#define HUB_PER_RADIUS     1.021277

/* Seconds. FADE_OUT_SECONDS must not be longer than se_caltrop_horizon_dissipate's duration, or
   the fading light is removed before it reaches black. */
#define FADE_IN_SECONDS    2.5
#define FADE_OUT_SECONDS   2.0

/* The light's profile across the band, from the stone's edge (1) out to the shell's edge (0).
   HALO_POWER  how fast the glow dies away outward; higher is tighter against the stone.
   CORE_POWER  the thin white-hot line right on the silhouette; higher is thinner. */
#define HALO_POWER         2.0
#define CORE_POWER         14.0
#define HALO_GAIN          0.80
#define CORE_GAIN          1.00

/* Colours, stone edge outward: white-gold on the silhouette, orange through the glow, deep red at
   its fringe - the lensed disc around the usual black hole picture. Multiplied by the object's
   diffuse material, which is white unless something sets it (SFModifyShaderMaterialRequest). */
#define CORE_COLOR         float3(1.00, 0.93, 0.78)
#define HALO_COLOR         float3(1.00, 0.50, 0.14)
#define FRINGE_COLOR       float3(0.75, 0.10, 0.05)

/* The bright side. Light from the side of a spinning disc that comes towards you is boosted, so a
   real horizon is never evenly lit; here the bright side turns slowly round the silhouette.
   SPIN_SPEED radians per second; DOPPLER_MIN is how dark the far side gets (1 = even). */
#define SPIN_SPEED         0.45
#define DOPPLER_MIN        0.40

/* A slow boil in the light: dt_vague_noise_01, drifting. 0 turns it off. */
#define SHIMMER            0.30
#define SHIMMER_SCALE      0.35

#include "shaderconfig.frag"
#include "stdio.frag"
#include "time.frag"
#include "mathconstants.frag"
#include "light_constants.frag"
#include "fog.frag"
#include "sampler.frag"
#include "matrix.frag"
#include "objectmatrix.frag"
#include "object.frag"
#include "planets.frag"
#include "cloudground.frag"
#include "spenebump.frag"
#include "windswing.frag"
#include "atmosphere.frag"
#include "mathfunctions.frag"
#include "texture.frag"

float4 DiffMaterial : REPGlobalMaterialDiffuse = { 1.0f, 1.0f, 1.0f, 1.0f };

// Transparent pass: drawn after the stone has written its depth, so the stone hides the far side.
bool Transparent : REInfoTransparent = true;

struct VS_OUTPUT
{
    float4 Pos   : POSITION;
    float4 Diff  : COLOR0;
    float4 Norm  : TEXCOORD0;   // xyz: view-space normal, w: the facing at which the stone's edge falls
    float3 View  : TEXCOORD1;   // view space, surface to eye
    float4 Spin  : TEXCOORD2;   // xy: screen offset from the hub, zw: direction of the bright side
    float4 Misc  : TEXCOORD3;   // xy: noise uv, z: fade, w: fog factor
    float  Fog   : FOG;
};

/* STD_VS_INPUT, never a hand-rolled struct: sfx_ward_glow.teq lost its normals to one. */
VS_OUTPUT VS(STD_VS_INPUT Input)
{
    VS_OUTPUT Out = (VS_OUTPUT)0;

    float Radius    = Input.Tex.x;
    float Thickness = Input.Tex.y;

    // Object space, so it needs nothing from Java: the engine stamps every object with the time it
    // was created, on the same clock as TOTAL_TIME (SFShaderClock.h).
    float Age = TOTAL_TIME - OBJECT_CREATION_TIME;
#ifdef HORIZON_FADE_OUT
    float Fade = 1.0f - saturate(Age / FADE_OUT_SECONDS);
#else
    float Fade = saturate(Age / FADE_IN_SECONDS);
#endif
    Fade = Fade * Fade * (3.0f - 2.0f * Fade);

    float Grow  = lerp(SHELL_GROW_FROM, 1.0f, Fade);
    float Scale = SHELL_SCALE * Grow;

    float3 Nrm = normalize(Input.Norm);
    float4 Pos = Input.Pos;
    Pos.xyz += Nrm * (Scale * Thickness + SHELL_ABSOLUTE * Radius * Grow);

    Out.Pos = mul(Pos, OBJECT_WVP);

    // View space, where the eye is the origin: WORLD_EYE_POS is not resolved on this path (see
    // sfx_ward_glow.teq), and this is the construction shipping glow shaders use.
    float4x4 WorldView = mul(WORLD_MATRIX, VIEW_MATRIX);
    Out.Norm.xyz = mul(Nrm, (float3x3)WorldView);
    Out.View = -mul(Pos, WorldView).xyz;

    // A cross-section scaled by (1 + Scale) meets the stone where the facing is
    // sqrt(1 - 1/(1 + Scale)^2); the pixel shader measures the band from there.
    float Ratio = 1.0f / (1.0f + Scale);
    Out.Norm.w = sqrt(1.0f - Ratio * Ratio);

    // Where this vertex sits on screen relative to the hub, for the bright side. A hub behind the
    // camera (standing inside a caltrop) gives nonsense, so it is simply held to one side.
    float4 Hub = mul(float4(0.0f, HUB_PER_RADIUS * Radius, 0.0f, 1.0f), OBJECT_WVP);
    float2 Offset = float2(1.0f, 0.0f);
    if (Hub.w > 0.1f && Out.Pos.w > 0.1f)
        Offset = Out.Pos.xy / Out.Pos.w - Hub.xy / Hub.w;
    float Phase = TOTAL_TIME * SPIN_SPEED + GUIDRand * SF_TWOPI;
    Out.Spin = float4(Offset, cos(Phase), sin(Phase));

    float2 Drift = float2(TOTAL_TIME * 0.013f, TOTAL_TIME * -0.021f);
    Out.Misc.xy = (Input.Pos.xz + Input.Pos.yy * 0.5f) * (SHIMMER_SCALE / Radius) + GUIDRand + Drift;
    Out.Misc.z  = Fade;

    float FogFactor = CalculateFog(Out.Pos.z);
    Out.Misc.w = saturate(FogFactor);
    Out.Fog = FogFactor;

    Out.Diff = DiffMaterial;
    return Out;
}

float4 PS(VS_OUTPUT Input) : COLOR
{
    float3 N = normalize(Input.Norm.xyz);
    float3 V = normalize(Input.View);

    // The far side only: its normal points away from the eye. The near side adds nothing.
    float Far = saturate(-dot(N, V));

    // 0 at the shell's own edge, 1 where the stone cuts it off (and past it, near the tips).
    float T = saturate(Far / Input.Norm.w);
    float Halo = pow(T, HALO_POWER);
    float Core = pow(T, CORE_POWER);

    float2 Dir = normalize(Input.Spin.xy + float2(0.0001f, 0.0f));
    float Side = 0.5f + 0.5f * dot(Dir, Input.Spin.zw);
    float Doppler = lerp(DOPPLER_MIN, 1.0f, Side * Side);

    float Boil = tex2D(DEFAULT_SAMPLER_2, Input.Misc.xy).r;
    float Shimmer = 1.0f + SHIMMER * (2.0f * Boil - 1.0f);

    float Strength = (HALO_GAIN * Halo + CORE_GAIN * Core) * Doppler * Shimmer
                   * Input.Misc.z * Input.Misc.w * Input.Diff.a;

    float3 Color = lerp(FRINGE_COLOR, HALO_COLOR, saturate(T * 1.6f));
    Color = lerp(Color, CORE_COLOR, saturate(Core * 1.25f)) * Input.Diff.rgb;
    return float4(Color, saturate(Strength));
}

technique T0
{
    pass P0
    {
        // ALPHA too: the scene's alpha is the bloom mask, and the horizon should bloom.
        ColorWriteEnable = ALPHA|RED|BLUE|GREEN;

        // ADDITIVE: it adds light; the stone underneath keeps reading.
        AlphaBlendEnable = true;
        AlphaTestEnable  = false;
        SrcBlend  = SrcAlpha;
        DestBlend = One;

        ZEnable      = true;
        ZWriteEnable = false;

        FogEnable = true;

        // NONE: both sides are drawn and the pixel shader picks the far one (see the header).
        CullMode  = NONE;

        VertexShader = compile vs_2_0 VS();
        PixelShader  = compile ps_2_0 PS();
    }
}

#endif
