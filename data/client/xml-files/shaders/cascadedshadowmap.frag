//  ShadowMap
//
//
//

#ifndef __CASCADEDSHADOWMAP_FRAG__
#define __CASCADEDSHADOWMAP_FRAG__

#include "shaderconfig.frag"
#include "sampler.frag"
#include "mathconstants.frag"

#include "texture.frag"
#include "planets.frag"   // PlanetLightDir1 for the caster-elevation fade below

static const int MAX_SHADOW_SPLITS = 4;

const shared matrix ShadowViewProjectionMatrixArray[MAX_SHADOW_SPLITS] : REPShadowViewProjectionMatrixArray;
// Split far distances, ascending, in the receivers' ZPos units (post-projection clip Z).
const shared float4 ShadowDistances1 : REPShadowDistanceVector1;
// float4(blendFraction, r1, r2, r3): the cascade blend band as a fraction of each split's far
// distance, and the per-split kernel radius multipliers that hold the penumbra constant in WORLD
// units (split 0 is the reference, so r0 is 1 by definition and needs no slot). The engine
// publishes float4(0, 1, 1, 1) with both features off, which is exactly today's behaviour: blend
// weight 0 everywhere -- and the second cascade evaluation skipped by its branch -- and an
// unscaled kernel radius in every split.
const shared float4 ShadowDistances2 : REPShadowDistanceVector2;
const shared int NumberOfShadowSplits : REPShadowNumberOfSplits;
const shared float SHADOW_EPSILON : REBShadowEpsilon;
// Skinned receivers, whose casters self-shadow badly. Was a 0.0008f literal -- 16x the old
// hardcoded terrain epsilon, but 80x the engine's default REBShadowEpsilon (0.00001f), about 304 mm
// along the light, which is why a character's shadow sat further out than that of the prop it stood
// next to. Now the engine's own tunable times SHADOW_ANIM_EPSILON_FACTOR (shaderconfig.frag), 8 by
// default = 0.00008 = about 30 mm: a 10x cut, not the 40x that reading "x16 -> x2" against the
// terrain literal would have given. CHARACTERS ARE THE FIRST THING THE VISUAL PROTOCOL LOOKS AT --
// if they show acne or peter-panning, this factor and REBShadowEpsilon are the two levers, in that
// order (the factor moves skinned meshes only, REBShadowEpsilon moves every receiver).
#define SHADOW_ANIM_EPSILON (SHADOW_ANIM_EPSILON_FACTOR * SHADOW_EPSILON)
const shared float ShadowTexelSize : REBShadowTexelSize;
//const float SHADOW_ID : REPShadowID;

const shared float4 ShadowFadeParameters : REPShadowFadeParameters;
#ifndef SHADOW_FADE_START
#define SHADOW_FADE_START ShadowFadeParameters.x
#endif

#ifndef SHADOW_FADE_END
#define SHADOW_FADE_END ShadowFadeParameters.y
#endif

#ifndef SHADOW_DIFF
#define SHADOW_DIFF ShadowFadeParameters.z
#endif

// TWO-PHASE ATLAS (2026-09-08, design note at SFShadowMapRenderManager::bindPhaseRenderTarget). The
// engine bakes each cascade alternately into two phases half a texel apart and the receiver averages
// them, halving the whole-texel steps a moving silhouette makes (sun, wind, animation). Both phases
// live in ONE texture twice as tall (phase 1 = bottom half), so no extra sampler, and there are no
// extra constants either -- the terrain receiver is at the ps_3_0 cap on both:
//   ShadowFadeParameters.w                       phase weight: 0 = single-phase (square atlas),
//                                                0.5 = average the two phases (atlas twice as tall)
//   ShadowViewProjectionMatrixArray[i]._14/_24/_34   split i's offset from its phase-0 bake to its
//                                                phase-1 bake (du, dv in atlas UV, dz in depth). The
//                                                matrices are affine, so that column used to be 0.
// Hence the transform itself is the float4x3 (never divide by w again -- it is no longer 1).
#define SHADOW_PHASE_WEIGHT ShadowFadeParameters.w

// Receiver -> atlas light space (u, v, depth) of split ShadowMapNumber's phase-0 bake.
float3 ShadowAtlasPos(float4 WorldPosition, float ShadowMapNumber)
{
	return mul(WorldPosition, (float4x3)ShadowViewProjectionMatrixArray[ShadowMapNumber]);
}

// Offset to the same split's phase-1 bake (only meaningful while SHADOW_PHASE_WEIGHT > 0).
float3 ShadowPhaseOffset(float ShadowMapNumber)
{
	matrix M = ShadowViewProjectionMatrixArray[ShadowMapNumber];
	return float3(M._14, M._24, M._34);
}

// -------------------------------------------------------------------------------------------
// CASCADE SELECT AND BLEND (2026-09-20). One place decides which split a pixel reads, how wide
// that split's blend band is and how its kernel radius scales; every receiver -- materials,
// terrain, water and the SSAO apply pass -- goes through CalculateCascadedShadowLit below, so
// there is no second copy of the compare left to drift. Two facts the old five copies got wrong:
// dot(ZGreater, 1.0f) yields 0..4 and 4 is one past the end of a 4-element array (the gradient
// helper evaluated that index unconditionally on every pixel beyond the last split plane), and a
// hard step between splits seams any surface that straddles one -- different matrix, different
// texel size, different penumbra, different bias, all changing on one pixel boundary.
// -------------------------------------------------------------------------------------------

// 0..3: the split whose far plane is the first one past ZPos, clamped before any array access.
float ShadowSplitIndex(float ZPos)
{
	float4 ZGreater = (ShadowDistances1 < ZPos);
	return min(dot(ZGreater, 1.0f), (float)(MAX_SHADOW_SPLITS - 1));
}

// Split i's far distance. Written as selects rather than ShadowDistances1[i] because ps_3_0 has no
// dynamic constant indexing -- the compiler emits exactly this chain for the subscript anyway.
float ShadowSplitFar(float Split)
{
	return (Split < 0.5f) ? ShadowDistances1.x
	     : (Split < 1.5f) ? ShadowDistances1.y
	     : (Split < 2.5f) ? ShadowDistances1.z
	                      : ShadowDistances1.w;
}

// Kernel radius multiplier for split i (ShadowDistances2.yzw; split 0 is the reference, r0 = 1).
float ShadowSplitRadiusScale(float Split)
{
	return (Split < 0.5f) ? 1.0f
	     : (Split < 1.5f) ? ShadowDistances2.y
	     : (Split < 2.5f) ? ShadowDistances2.z
	                      : ShadowDistances2.w;
}

// Cross-fade weight into split i+1 over the last ShadowDistances2.x of split i's range. 0 outside
// the band, and 0 everywhere when the engine publishes a band fraction of 0 (feature off).
float ShadowBlendWeight(float ZPos, float Split)
{
	float FarI = ShadowSplitFar(Split);
	float Band = ShadowDistances2.x * FarI;
	return (Band > 0.0f) ? saturate((ZPos - (FarI - Band)) / Band) : 0.0f;
}

struct CASCADED_SHADOW_VS_OUTPUT
{
	float4 LightPos;
	int ShadowMapNumber; 
};

float4 calculateCascadedShadowMapsVS(float4 WorldPosition, float ZPos)
{
	//First figure out WHICH one to use (shared, clamped selector -- see ShadowSplitIndex).
	float MapToUse = ShadowSplitIndex(ZPos);
	//return mul(WorldPosition, ShadowViewProjectionMatrixArray[MapToUse - 1.0f]);
	return float4(ShadowAtlasPos(WorldPosition, MapToUse), 1.0f);
}

CASCADED_SHADOW_VS_OUTPUT calculateCascadedShadowMapsVS_2(float4 WorldPosition, float ZPos)
{
	CASCADED_SHADOW_VS_OUTPUT Out;
	float MapToUse = ShadowSplitIndex(ZPos);
	Out.LightPos = float4(ShadowAtlasPos(WorldPosition, MapToUse), 1.0f);
	Out.ShadowMapNumber = MapToUse;
	return Out;
}

float2 TexLookup[4] = 
{
	//TopLeft
	{0.0f,0.0f},
	//BottomLeft
	{0.0f,0.5f},
	//TopRight
	{0.5f,0.0f},
	//BottomRIght
	{0.5f,0.5f},
};

float CLOOKUP[4] =
{
	0.0f,
	0.25f,
	0.50f,
	0.75f,
};

float ShadowTexelDivider[4] = 
{
	1.5f,
	1.5f,
	1.5f,
	1.5f,
};

#define USE_PCF

//#define TEST_SHADOW_EPSILON 0.00005
//#define TEST_SHADOW_EPSILON 0.0005
#define TEST_SHADOW_EPSILON 0.00008
// Minimum light a fully shadow-occluded surface keeps. 0.35 -> 0.20 (2026-08-29): at 0.35 no
// shadow anywhere could exceed 65% darkening, which read as washed-out shadows in open sun
// (field report: "shadows are weak in visibility"). The floor exists so a fully occluded
// interior does not render pure black; the cave/interior case is really carried by the
// sky-visibility ambient floors (terrain 0.25 / objects 0.55, #296 phase C), so this only has
// to stop the multiply reaching zero. 0.12 gives 88% darkening; 0.35 -> 0.20 was already a clear
// improvement in game and 0.12 was the follow-up ask ("could maybe darken them some more"). The shadow term is a straight
// multiplier on the receiver lighting, and every quality path could reach 0.0 --
// which renders pure black anywhere the bake says no sun, most visibly on dungeon
// terrain (the interior is legitimately fully occluded by its own ceiling). The old
// quality-0 depth-ratio path masked this with an accidental ~0.2 floor; this makes the
// floor explicit and applies it to every quality.
#define SHADOW_OCCLUDED_FLOOR 0.12f

// SUB-TEXEL PCF (2026-09-07). light_shadow_map is a POINT sampler (texture.frag), so a tap returns
// the depth of whichever texel contains it, and a kernel of FIXED offsets around the receiver's
// projected position returns the same result for every position inside the same texel: a shadow
// edge could only sit on whole-texel positions and, as the sun moves, hopped from one to the next
// -- on High 15 mm near / 100 mm mid / 300 mm far, once every few seconds. Field report, after the
// sun itself was made continuous (native sun-rotation-smooth): "it feels like it's ticking rather
// than smoothly transitioning". Max hid it only because 8192 texels are sub-pixel on screen.
// Fix: put the taps on TEXEL CENTRES and weight each compare by the receiver's sub-texel distance
// to it, so the filtered edge slides continuously between texels at any map size. Tiers 0/1 use a
// 2x2 block with bilinear weights (4 fetches, as before); tier 2 a 3x3 block under a tent of radius
// 1.5 texels (9 fetches for the old 8, about the old kernel's width). Max's Poisson disc is
// untouched (sub-pixel texels; changing its look is not the goal).
//
// Texel pitch: ShadowTexelSize = 1 / (ShadowMapSize/2) is the QUADRANT pitch, i.e. TWO atlas
// texels; PosLight.xy is whole-atlas UV (the 2x2 quadrant mapping lives in the matrix, see the
// probe comment in SFShadowMapRenderManager), so the atlas texel is half of it.
#define SHADOW_ATLAS_TEXEL_SCALE 0.5f

// Atlas texel pitch per axis. The two-phase atlas is twice as tall, so its V pitch is half.
float2 ShadowAtlasTexel()
{
	return float2(ShadowTexelSize, ShadowTexelSize * ((SHADOW_PHASE_WEIGHT > 0.0f) ? 0.5f : 1.0f)) * SHADOW_ATLAS_TEXEL_SCALE;
}

// The split's own quadrant of the atlas, as (uMin, vMin, uMax, vMax). The sampler's border colour
// is 1.0 (lit), but the atlas packs FOUR splits into one texture, so a tap that leaves this split's
// quadrant never reaches that border -- it reads the NEIGHBOURING split's depths. The kernel's
// centre is clamped into this rect once per pixel (ShadowClampKernelCentre), inset far enough that
// the whole footprint stays inside it.
// Layout is setupViewPort's: splits 2 and 3 are the RIGHT column, splits 1 and 3 the BOTTOM row
// (the same 2x2 mapping TexLookup above describes). On the two-phase atlas the texture is twice as
// tall, so every V term -- quadrant origin and quadrant height alike -- is halved, and the phase-1
// bake is this rect shifted 0.5 down into the bottom half.
//
// The V compression is read off the MATRIX, not off SHADOW_PHASE_WEIGHT. The engine halves the
// matrix's V scale as soon as the atlas is two-phase (TexScale2's PhaseVScale) but only raises the
// phase weight once BOTH phases of EVERY split have been baked -- and the far splits re-bake at
// most every 4th frame, so after an atlas (re)creation there is a real window where the matrices
// are already compressed and the weight is still 0. A rect keyed on the weight would, in that
// window, clamp the whole bottom row of splits onto a single row of texels. The sphere fit is
// square (OrthoOffCenterLH with +-R on both axes), so |dV/dWorld| / |dU/dWorld| IS PhaseVScale.
// VScale is passed in because the caller already has both gradient lengths.
float4 ShadowQuadrantRect(float Split, float VScale)
{
	float2 Origin = float2((Split > 1.5f) ? 0.5f : 0.0f,
	                       ((Split > 0.5f && Split < 1.5f) || (Split > 2.5f)) ? 0.5f * VScale : 0.0f);
	return float4(Origin, Origin + float2(0.5f, 0.5f * VScale));
}

// Quadrant size in texels: ShadowTexelSize is 1 / (ShadowMapSize / 2) for a 4-split atlas
// (SFShadowMapRenderManager::setShadowMapSize), and ShadowMapSize / 2 IS the quadrant resolution.
#define SHADOW_TILE_TEXELS (1.0f / ShadowTexelSize)

// World metres per atlas texel for a split, from the length of its matrix's U gradient.
//
// The receiver evaluates mul(WorldPosition, M), so the atlas U of a world point is its dot with M's
// FIRST COLUMN and the length of that column is dU/dWorld along the light's own x axis. A split's
// quadrant spans 0.5 in U (SFShadowMapRenderManager composes TexScale, NDC -> [0,1], with TexScale2,
// which compresses that to one quadrant of the 2x2 atlas and offsets it) over SHADOW_TILE_TEXELS
// texels, hence
//     texelWorld = (0.5 / SHADOW_TILE_TEXELS) / length(dU/dWorld).
// Sanity check against the engine's own figure: split 0's default 18.2 m sphere fit on a 4096 atlas
// gives 0.5 * (1/2048) / (0.5/18.2) = 8.9 mm, the documented split-0 texel.
// Derived rather than published because the terrain receiver is at the ps_3_0 constant cap; the
// matrices are already in every receiver's register set.
float ShadowTexelWorldSize(float dUdW)
{
	return 0.5f / (max(dUdW, 1.0e-12f) * SHADOW_TILE_TEXELS);
}

// RECEIVER-PLANE DEPTH BIAS -- the companion of sub-texel PCF. With taps on texel centres the
// receiver is compared against texels that are NOT at its own position. On a surface that is
// itself in the map (any plane facing the caster with nothing above it) the neighbouring texels
// hold that plane's depth THERE, which differs from the receiver's depth by the plane's slope
// times the offset, so the texels uphill of the receiver read as occluders. The old fixed-offset
// kernels turned that into a uniform partial shadow nobody noticed; texel-centred weights turn
// it into a per-texel ramp (field report: "water is pixelated" -- the legacy water shaders take
// the shadow term on a flat plane, with the global epsilon). Fix: measure the receiver plane's
// depth slope in light space from the screen derivatives of its projection (d(u,v,z)/dx and
// /dy solved for dz/du, dz/dv) and let each tap expect the plane's OWN depth at the tap
// position. Exact for planar receivers, no constant bias, no peter-panning. Derivatives are
// gradient ops and are illegal inside dynamic flow control, so this runs at the top of the
// entry points BEFORE the fade [branch]. Returned as depth change per ATLAS TEXEL, clamped so
// grazing angles (det -> 0) cannot blow it up (past the clamp the caster-elevation fade is
// already taking the shadow out anyway).
#define SHADOW_PLANE_BIAS_MAX_PER_TEXEL 0.02f

float2 ShadowReceiverPlaneSlope(float4 WorldPosition, float ZPos)
{
	// Shared, CLAMPED selector: this helper runs before the fade gate, so on every pixel past the
	// last split plane the raw dot() would index one past the end of a 4-element array.
	float ShadowMapNumber = ShadowSplitIndex(ZPos);
	float3 PosLight = ShadowAtlasPos(WorldPosition, ShadowMapNumber);
	float3 p = PosLight;                               // (u, v, z) in the atlas
	float3 dpdx = ddx(p);
	float3 dpdy = ddy(p);
	float det = dpdx.x * dpdy.y - dpdx.y * dpdy.x;
	float2 dzduv = float2(dpdy.y * dpdx.z - dpdx.y * dpdy.z, dpdx.x * dpdy.z - dpdy.x * dpdx.z);
	dzduv = (abs(det) > 1.0e-12f) ? dzduv / det : float2(0.0f, 0.0f);
	float2 dzdt = dzduv * ShadowAtlasTexel();
	return clamp(dzdt, -SHADOW_PLANE_BIAS_MAX_PER_TEXEL, SHADOW_PLANE_BIAS_MAX_PER_TEXEL);
}

// THE BIAS UNDER SHADOW_BIAS_MODE 1 (2026-09-20, the default -- see shaderconfig.frag). THREE terms,
// and each one covers what the other two cannot:
//
//  1. NORMAL OFFSET. Move the RECEIVER off its own surface before projecting it, along the geometric
//     normal, by (kernel half-width + half a texel) WORLD texels of this split, scaled by the sine
//     of the angle between the surface and the light. It is the only term that is stable in world
//     space and free of quad derivatives, so it is the one that has to carry silhouettes, creases,
//     cascade seams and anything whose screen footprint is down to a quad. It tracks the KERNEL
//     because the tap that needs the most bias is the outermost one: a tap R texels away on a plane
//     at angle th to the light sees a depth error of R*texel*tan(th), so a fixed 1.5 texels was
//     6-9x short for the High box (radius 2) and short again inside a blend band. sin(th), not
//     (1 - cos th): at 60 degrees those are 0.87 and 0.50.
//
//  2. RECEIVER-PLANE DEPTH BIAS, per tap, clamped TIGHT (below). Exact for a planar receiver at any
//     slope, which is what the normal offset only approximates, so on the flat ground and walls that
//     make up most of a scene the contact stays where the geometry is. Its 2x2-quad derivative is
//     the thing that made the old +-0.02 clamp (7.6 m along the light) swing wildly on silhouettes
//     and cascade edges and print as crawl; at +-0.002 (0.76 m) the same garbage quad can no longer
//     move a shadow visibly, and term 1 is there to cover it. This is the dossier's own S1-2
//     recommendation ("keep a small RPDB but clamp it to ~+-0.002 instead of 0.02").
//
//  3. The constant epsilon the caller passes, unchanged: it covers depth quantisation only.
//
// Under SHADOW_BIAS_MODE 0 only terms 2 (at the legacy +-0.02) and 3 apply, exactly as before.
#define SHADOW_PLANE_BIAS_MAX_WITH_NORMAL_OFFSET 0.002f

// Geometric normal of the receiver from its world position's screen derivatives. A gradient op, so
// like ShadowReceiverPlaneSlope it is evaluated at the entry points BEFORE the fade [branch]. The
// entry points cannot take a normal argument: ~50 call sites across 218 effects would have to
// change, and this is a receiver-side change only.
float3 ShadowGeometricNormal(float4 WorldPosition)
{
	float3 N = cross(ddx(WorldPosition.xyz), ddy(WorldPosition.xyz));
	float L2 = dot(N, N);
	// Degenerate quad (world position constant across it): no offset rather than a NaN.
	N = (L2 > 1.0e-20f) ? N * rsqrt(L2) : float3(0.0f, 0.0f, 0.0f);
	// A screen-space cross product has no fixed sign -- it flips with the winding and with which
	// face of the surface is visible -- and the offset must go toward the light, never into the
	// geometry, so orient it there. It also makes the N.L below the cosine of the angle to the
	// light's own hemisphere, which is what the falloff wants.
	return N * ((dot(N, -normalize(PlanetLightDir1)) < 0.0f) ? -1.0f : 1.0f);
}

// OffsetTexels = the kernel's half-width in atlas texels plus half a texel (see term 1 above); the
// caller knows it because it also sizes the kernel.
float3 ShadowNormalOffset(float3 GeomNormal, float TexelWorld, float OffsetTexels)
{
	float NdotL = saturate(dot(GeomNormal, -normalize(PlanetLightDir1)));
	float SinTheta = sqrt(saturate(1.0f - NdotL * NdotL));   // geometric sine, not (1 - cos)
	return GeomNormal * (OffsetTexels * TexelWorld * SinTheta);
}

// The gradient-derived inputs the receive path needs, computed once per pixel at the entry points
// (ddx/ddy are gradient ops: illegal inside dynamic flow control, so they must run before the fade
// [branch] and before the blend band's second evaluation).
//   Normal -- the geometric world normal, term 1. Zero and unused under SHADOW_BIAS_MODE 0.
//   DzDt   -- the receiver-plane depth slope per atlas texel, term 2, clamped to +-0.002 under
//             mode 1 and to the legacy +-0.02 under mode 0.
struct SHADOW_BIAS_INPUT
{
	float3 Normal;
	float2 DzDt;
};

SHADOW_BIAS_INPUT ShadowBiasInput(float4 WorldPosition, float ZPos)
{
	SHADOW_BIAS_INPUT Out;
	// Clamping an already-clamped slope to the tighter bound is the same as clamping the raw slope
	// to it, so the legacy helper above stays byte-identical and mode 0 keeps its +-0.02 exactly.
	float2 Slope = ShadowReceiverPlaneSlope(WorldPosition, ZPos);
#if SHADOW_BIAS_MODE == 1
	Out.Normal = ShadowGeometricNormal(WorldPosition);
	Out.DzDt = clamp(Slope, -SHADOW_PLANE_BIAS_MAX_WITH_NORMAL_OFFSET, SHADOW_PLANE_BIAS_MAX_WITH_NORMAL_OFFSET);
#else
	Out.Normal = (float3)0.0f;
	Out.DzDt = Slope;
#endif
	return Out;
}

// DENSE BOX PCF (2026-09-08). The texel-centred 2x2 (Low/Medium) and 3x3 tent (High) kernels
// above this date fixed the hopping, but a second field report followed: "any setting that
// isn't Max has issues with shadow edges causing small jitters/movement". The cause is not the
// receiver side at all: the caster's silhouette is RE-RASTERISED into the map every frame while
// the sun turns continuously (sun-rotation-smooth), so its edge crosses map texels one at a
// time, and each crossing flips one texel. How visible a flip is depends only on that texel's
// weight in the kernel: 25-100% of the edge transition for a 2x2 bilinear block, 60% for the
// centre of a 3x3 tent, but ~6% for one of the 16 uniform taps of the Max disc -- which is why
// Max was the only calm tier. Fix: every non-Max tier uses a DENSE box of W texels centred on
// the receiver (every texel under the box is fetched, with the partial texels at the box edges
// weighted by their coverage), so the weights are continuous in the receiver position (no hop)
// and no single texel carries more than 1/W^2 of the result (no visible flip):
//   Low    W=2   9 fetches   a flip moves the edge by <= 25% of a 2-texel transition
//   Medium W=3  16 fetches   <= 11% of a 3-texel transition
//   High   W=4  25 fetches   <= 6% of a 4-texel transition (the Max disc's 1/16, but dense)
// Max keeps the 16-tap disc (radius 1.33 texels) except on the constant-register-budget
// consumers, which get the High box instead of the old tent. The receiver-plane bias (above)
// applies per tap exactly as before. Epsilon is applied on both sides of the compare (as the
// old High tent did), so the default tier's bias is unchanged.
// A translation unit may pin the box width itself, by defining SHADOW_BOX_WIDTH before including
// this file; the video-tier ladder below then does not apply to it. roa_ao_apply.teq does exactly
// that (width 1 = a 2x2 texel footprint, 4 fetches per phase): it is a fullscreen modulation factor
// at SSAA resolution, not a visible shadow edge, so it takes the cheapest kernel the shared path
// offers while still going through the shared cascade select, blend band and masks.
#ifndef SHADOW_BOX_WIDTH
#ifdef SHADER_SHADOW_SMOOTHING_QUALITY
#if SHADER_SHADOW_SMOOTHING_QUALITY == 0
#define SHADOW_BOX_WIDTH 2
#elif SHADER_SHADOW_SMOOTHING_QUALITY == 1
#define SHADOW_BOX_WIDTH 3
#else
#define SHADOW_BOX_WIDTH 4
#endif
#else
#define SHADOW_BOX_WIDTH 2
#endif
#endif

// Which kernel this translation unit compiles, decided once here instead of at every use: the box
// for tiers 0-2 and for Max on the constant-register-budget consumers (terrain), the 16-tap disc
// for Max elsewhere, and the single binary tap when the engine injects no quality macro at all.
#ifdef SHADER_SHADOW_SMOOTHING_QUALITY
#define SHADOW_KERNEL_BOX
#if SHADER_SHADOW_SMOOTHING_QUALITY == 3
#ifndef SHADOW_BUDGET_NO_POISSON
#undef SHADOW_KERNEL_BOX
#define SHADOW_KERNEL_POISSON
#endif
#endif
#endif

// How the box's row loop is compiled -- see the register-budget note above BoxAccumulate. A real
// loop wherever the box is 3 texels or wider (Medium/High on every receiver, Max on terrain) and on
// the constant-register-budget consumers at every width; unrolled for the Low box (width 2) and
// the SSAO apply (width 1), which fit as they are.
#if defined(SHADOW_BUDGET_NO_POISSON) || SHADOW_BOX_WIDTH >= 3
#define SHADOW_BOX_ROWS [loop]
#else
#define SHADOW_BOX_ROWS [unroll]
#endif

// One box over one phase of the atlas. uv = the receiver in that phase's atlas UV; the box is
// texel-centred on THAT phase's grid (the two phases' grids are half a texel apart, so each phase
// gets its own weights -- sharing them would put the other phase's taps on texel boundaries).
// Width is the box's width in ATLAS TEXELS: SHADOW_BOX_WIDTH scaled by the split's radius
// multiplier (never larger than SHADOW_BOX_WIDTH, so the compile-time loop bound still covers it,
// and floored at a one-texel radius, width 2, except where the translation unit pins a narrower
// width). The coverage weights make a fractional width continuous.
//
// REGISTER BUDGET (2026-09-20). The client compiles with D3DXSHADER_IEEE_STRICTNESS
// (SFRenderShaderResourceManager, DF_SHADER_STRICT), under which the compiler may not reassociate
// float sums, so a per-tap chain such as (t0.x + i) - tc.x is never folded into (t0.x - tc.x) + i
// by the optimiser: every tap of the unrolled 5x5 kept its own tx/ty/expect live, and the terrain
// masters -- which already sat at temp r27 to r31 of ps_3_0's 32 before this file changed at all
// (roa_1d_terrain r27, the 7- and 8-material ones r28, the 1-material tier-3 twin r31) -- all
// overflowed with X4505 as soon as the blend band added a second evaluation: in the client every
// terrain effect failed and the ground did not render (the offline gate had compiled without the
// flag and did not see it; the High prop master, r29 at the base, overflowed the same way).
// Two things keep every receiver inside the budget:
//   1. The per-tap math is written in the box's own texel frame, so that tap (i, j) adds only the
//      LITERAL i and j to values computed once per box (a, b, uv0, base below).
//   2. The row loop is a real loop (SHADOW_BOX_ROWS) wherever the box is 3 texels or wider, and on
//      the constant-register-budget consumers (terrain) at every width, so the compiler cannot
//      hoist five rows' worth of weights and addresses into registers at once.
// Measured with the client's flags (fixed / before this branch): 7-material terrain 1931 slots at
// temp r24 / 1959 at r28; 8-material 1767 at r24 / 1795 at r28; 1-material tier-3 twin 1509 at
// r26 / 1537 at r31; roa_1d_terrain 1097 at r24 / 1126 at r27; the High prop master 1108 at r25 /
// 1134 at r29.
float BoxAccumulate(float2 uv, float2 Texel, float Width, float pixDepth, float2 DzDt)
{
	// Receiver in texel-centre units (atlas texel k is centred at k), box of Width texels around
	// it; t0 is the first texel the box touches, the loops cover SHADOW_BOX_WIDTH+1 texels per
	// axis (the last ones have zero weight when the box edge sits on a texel boundary, or when the
	// per-split radius has narrowed the box).
	// uv arrives already clamped so the whole footprint is inside the split's quadrant -- one clamp
	// per pixel in ShadowSplitTerm, not one per tap (see ShadowClampKernelCentre).
	float2 tc = uv / Texel - 0.5f;
	float2 lo = tc - 0.5f * Width;
	float2 t0 = floor(lo + 0.5f);
	// The box in texel t0's frame: a = where it starts relative to that texel's centre (in
	// [-0.5, 0.5)), b = a + Width = where it ends; uv0 = the atlas UV of that centre; base = the
	// depth the receiver's own plane has there (bias term 2 in both modes -- the clamp DzDt arrives
	// with is what differs). Tap (i, j) is a literal offset from each of these.
	float2 a = lo - t0;
	float2 b = a + Width;
	float2 uv0 = (t0 + 0.5f) * Texel;
	float base = pixDepth + dot(DzDt, t0 - tc);

	float Lit = 0.0f;
	SHADOW_BOX_ROWS
	for (int j = 0; j <= SHADOW_BOX_WIDTH; ++j)
	{
		// Coverage of texel row j by the box: the overlap of [j - 0.5, j + 0.5] with [a.y, b.y].
		float wy = saturate(min(j + 0.5f, b.y) - max(j - 0.5f, a.y));
		float rowDepth = base + DzDt.y * j;
		float rowV = uv0.y + Texel.y * j;
		[unroll]
		for (int i = 0; i <= SHADOW_BOX_WIDTH; ++i)
		{
			float wx = saturate(min(i + 0.5f, b.x) - max(i - 0.5f, a.x));
			// Epsilon once, on the receiver (pixDepth) -- not on the tap as well. The bias term
			// already accounts for the tap being offset from the receiver, so the constant only has to
			// cover depth quantisation; applying it on both sides doubled it to 0.0001 of the 380 m
			// ortho range = 3.8 cm along the light, and at a contact point that tolerance is a strip of
			// lit ground between a caster and its shadow (field report 2026-09-08: "the shadow doesn't
			// start at the edge of the object, it has a small gap").
			float d = tex2Dlod( light_shadow_map, float4(uv0.x + Texel.x * i, rowV, 0, 0) ).x;
			float expect = rowDepth + DzDt.x * i;
			Lit += wx * wy * ((expect > d) ? 0.0f : 1.0f);
		}
	}
	return Lit / (Width * Width);
}

//16-tap poisson-disc PCF for SHADER_SHADOW_SMOOTHING_QUALITY == 3 ("Max"). Each tap is PosLight.xy
//offset by a disc sample scaled by ShadowTexelSize/ShadowTexelDivider[ShadowMapNumber] (the quadrant
//pitch over 1.5 = a disc of radius 1.33 atlas texels). Taps are fixed offsets from the receiver, not
//texel-centred: with 16 uniform weights a tap crossing a texel boundary moves the result by 1/16,
//which is calm enough that this tier never showed the edge hopping/jitter the others did.
static const float2 PoissonDisc[16] =
{
	float2(-0.94201624f, -0.39906216f),
	float2( 0.94558609f, -0.76890725f),
	float2(-0.09418410f, -0.92938870f),
	float2( 0.34495938f,  0.29387760f),
	float2(-0.91588581f,  0.45771432f),
	float2(-0.81544232f, -0.87912464f),
	float2(-0.38277543f,  0.27676845f),
	float2( 0.97484398f,  0.75648379f),
	float2( 0.44323325f, -0.97511554f),
	float2( 0.53742981f, -0.47373420f),
	float2(-0.26496911f, -0.41893023f),
	float2( 0.79197514f,  0.19090188f),
	float2(-0.24188840f,  0.99706507f),
	float2(-0.81409955f,  0.91437590f),
	float2( 0.19984126f,  0.78641367f),
	float2( 0.14383161f, -0.14100790f)
};

// Radius is the disc radius in ATLAS TEXELS (the unscaled value is 2/ShadowTexelDivider = 1.333).
// uv arrives already clamped so the whole disc is inside the split's quadrant (ShadowSplitTerm).
float PoissonAccumulate(float2 uv, float2 Texel, float Radius, float pixDepth)
{
	float2 TexelSize = Texel * Radius;
	float LightAmount = 0.0f;

	[unroll]
	for (int i = 0; i < 16; ++i)
	{
		// Epsilon once, on the receiver (pixDepth) -- see BoxAccumulate: on both sides it is a lit strip
		// between a caster and its shadow at every contact point.
		float tapDepth = tex2Dlod( light_shadow_map, float4(uv + PoissonDisc[i] * TexelSize, 0, 0) ).x;
		LightAmount += (pixDepth > tapDepth) ? 0.0f : 1.0f;
	}

	return LightAmount / 16.0f;
}

// ONE quadrant clamp per pixel, of the kernel's CENTRE, instead of one per tap. The rect is inset
// by the kernel's half-extent in UV plus half a texel, so every tap that CARRIES WEIGHT lands inside
// the split's own quadrant and no individual tap has to be clamped. (The box loop always runs
// SHADOW_BOX_WIDTH+1 iterations per axis, so when a far split's radius scale has narrowed the box
// the outermost iterations address beyond the inset -- with a coverage weight of exactly 0, so what
// they read cannot reach the result.) Half-extents:
//   box  -- half-extent 0.5*Width texels; the outermost tap sits on a texel CENTRE up to half a
//           texel past the box edge, which is exactly what the extra half texel covers.
//   disc -- half-extent Radius texels; the longest PoissonDisc entry is 1.23 units, so the tap
//           can reach 1.23*Radius, and Radius + 0.5 covers that for every radius the per-split
//           scale can produce (Radius is floored at 1 and never exceeds 2/1.5 = 1.333).
// Clamping the centre displaces the lookup by at most a kernel half-width, and only in the outer
// texels of a quadrant -- which the fit already pads by 2% (calculateMatrixForCurrentSplit's
// R = SphereRadius * 1.02f) -- whereas clamping each tap separately cost 4 ops on every one of up
// to 100 taps.
float2 ShadowClampKernelCentre(float2 uv, float4 Rect, float2 HalfExtent, float2 Texel)
{
	float2 Inset = HalfExtent + 0.5f * Texel;
	return clamp(uv, Rect.xy + Inset, Rect.zw - Inset);
}

// -------------------------------------------------------------------------------------------
// The shadow term of ONE split: project the receiver into that split's quadrant, with whichever
// bias SHADOW_BIAS_MODE selects, and run this tier's kernel over both phases there. 1 = lit,
// SHADOW_OCCLUDED_FLOOR = fully occluded. No cascade select and no distance fade -- those belong
// to CalculateCascadedShadowLit and the entry points respectively, so this function can be called
// for split i and split i+1 with the same arguments.
//
// PENUMBRA IN WORLD UNITS. The kernel radius used to be a constant number of TEXELS, so the
// penumbra it produced was proportional to the split's world extent: sharp up close and step-
// softer at every boundary out to ~80x in the far split. The split's radius multiplier
// (ShadowDistances2.yzw, 1 = unscaled) shrinks the far splits' texel radius to hold the WORLD
// radius at split 0's value. Both kernels floor at a RADIUS of one texel -- box width 2, disc radius
// 1 -- so a far split never sub-samples its own map, and both are capped at the compile-time size so
// a radius multiplier greater than 1 could never truncate the loop while the normalisation still
// divided by the full area.
// -------------------------------------------------------------------------------------------
float ShadowSplitTerm(float4 WorldPosition, float Split, float SEpsilon, SHADOW_BIAS_INPUT Bias)
{
	// One select chain for the whole function (it used to be run three times per pixel: once in
	// the kernel, once in the phase offset and once in the plane-slope helper).
	matrix M = ShadowViewProjectionMatrixArray[Split];
	// The two gradient lengths this split needs, computed once: |dU/dWorld| gives the world texel
	// size (the bias) and dV/dU gives the atlas's V compression (the quadrant rect).
	float dU = length(float3(M._11, M._21, M._31));
	float dV = length(float3(M._12, M._22, M._32));

	float2 Texel = ShadowAtlasTexel();
	float RadiusScale = ShadowSplitRadiusScale(Split);

	// The kernel's size comes FIRST: the normal offset below tracks its half-width (bias term 1).
#ifdef SHADOW_KERNEL_BOX
	// Floor at width 2 = radius one texel (the disc's floor, and the Low tier's width), cap at the
	// compile-time width, which is the loop bound and the area the result is normalised by.
	float Width = min(max(SHADOW_BOX_WIDTH * RadiusScale, 2.0f), (float)SHADOW_BOX_WIDTH);
	float KernelRadiusTexels = 0.5f * Width;
#endif
#ifdef SHADOW_KERNEL_POISSON
	float Radius = max((2.0f / ShadowTexelDivider[Split]) * RadiusScale, 1.0f);
	float KernelRadiusTexels = Radius;
#endif
#ifndef SHADER_SHADOW_SMOOTHING_QUALITY
	float KernelRadiusTexels = 0.0f;   // one tap, on the receiver itself
#endif

	float4 P = WorldPosition;
#if SHADOW_BIAS_MODE == 1
	P.xyz += ShadowNormalOffset(Bias.Normal, ShadowTexelWorldSize(dU), KernelRadiusTexels + 0.5f);
#endif
	float3 PosLight = mul(P, (float4x3)M);

	float4 Rect = ShadowQuadrantRect(Split, dV / max(dU, 1.0e-12f));
	// Offset to this split's phase-1 bake, which is the same quadrant half a texel across and half
	// an atlas down (see the two-phase note at the top of this file).
	float3 PO = float3(M._14, M._24, M._34);
	float4 RectPhase = Rect + float4(0.0f, 0.5f, 0.0f, 0.5f);
	float2 KernelHalf = KernelRadiusTexels * Texel;

	float Lit = 1.0f;

#ifdef SHADOW_KERNEL_BOX
	Lit = BoxAccumulate(ShadowClampKernelCentre(PosLight.xy, Rect, KernelHalf, Texel),
	                    Texel, Width, saturate(PosLight.z - SEpsilon), Bias.DzDt);
	// Two-phase atlas: the same box over the phase-1 bake, then the average (see the note at the
	// top). Uniform branch -- free when the atlas is single-phase.
	[branch]
	if (SHADOW_PHASE_WEIGHT > 0.0f)
	{
		float LitPhase = BoxAccumulate(ShadowClampKernelCentre(PosLight.xy + PO.xy, RectPhase, KernelHalf, Texel),
		                               Texel, Width, saturate(PosLight.z + PO.z - SEpsilon), Bias.DzDt);
		Lit = lerp(Lit, LitPhase, SHADOW_PHASE_WEIGHT);
	}
#endif

#ifdef SHADOW_KERNEL_POISSON
	Lit = PoissonAccumulate(ShadowClampKernelCentre(PosLight.xy, Rect, KernelHalf, Texel),
	                        Texel, Radius, saturate(PosLight.z - SEpsilon));
	// Two-phase atlas: the same disc over the phase-1 bake, then the average.
	[branch]
	if (SHADOW_PHASE_WEIGHT > 0.0f)
	{
		float LitPhase = PoissonAccumulate(ShadowClampKernelCentre(PosLight.xy + PO.xy, RectPhase, KernelHalf, Texel),
		                                   Texel, Radius, saturate(PosLight.z + PO.z - SEpsilon));
		Lit = lerp(Lit, LitPhase, SHADOW_PHASE_WEIGHT);
	}
#endif

#ifndef SHADER_SHADOW_SMOOTHING_QUALITY
	// No quality macro injected: the single binary tap the old CalcTestShadowVal did, phase 0 only.
	// Fixed-strength compare, matching the quality>=1 paths. The legacy depth-ratio return
	// ((1-storedZ/pixelZ)*0.5) made shadow darkness a function of the split's normalized depth
	// range, which is re-fit on every round-robin cascade re-bake (#296) -- so darkness pulsed
	// frame-to-frame at LOW, worst for marginal (acne-scale) depth differences, which the ratio
	// slammed to full dark.
	float2 TapUV = ShadowClampKernelCentre(PosLight.xy, Rect, (float2)0.0f, Texel);
	float LightZPos = tex2Dlod( light_shadow_map, float4(TapUV, 0, 0) ).x + SEpsilon;
	Lit = (LightZPos < PosLight.z) ? 0.0f : 1.0f;
#endif

	return max(Lit, SHADOW_OCCLUDED_FLOOR);
}

// THE shared receive path: cascade select, blend band, kernel. Every receiver in the tree reaches
// the atlas through this one function. Returns the unfaded shadow term; the distance fade is the
// caller's (the SSAO apply pass deliberately must not fold it in -- see roa_ao_apply.teq).
float CalculateCascadedShadowLit(float4 WorldPosition, float ZPos, float SEpsilon, SHADOW_BIAS_INPUT Bias)
{
	float Split = ShadowSplitIndex(ZPos);
	float Lit = ShadowSplitTerm(WorldPosition, Split, SEpsilon, Bias);

	// BLEND BAND. Over the last ShadowDistances2.x of split i's range, cross-fade into split i+1
	// evaluated with the same kernel. Without it the switch is a hard per-pixel step, and
	// everything changes on that one pixel boundary at once: matrix, texel grid, world penumbra
	// and bias -- a seam across any surface that straddles a split plane, and the single largest
	// departure from standard CSM practice in this file. The last split fades toward unshadowed,
	// which also replaces the abrupt end of the shadow range. The second evaluation sits inside
	// the branch, so it costs only inside the band -- and nothing at all when the engine publishes
	// a band fraction of 0.
	float Blend = ShadowBlendWeight(ZPos, Split);
	[branch]
	if (Blend > 0.0f)
	{
		float SplitNext = min(Split + 1.0f, (float)(MAX_SHADOW_SPLITS - 1));
		float LitNext = 1.0f;
		[branch]
		if (SplitNext > Split)
		{
			LitNext = ShadowSplitTerm(WorldPosition, SplitNext, SEpsilon, Bias);
		}
		Lit = lerp(Lit, LitNext, Blend);
	}

	return Lit;
}

// Caster-elevation fade: the engine picks the shadow caster purely by intensity (brightest
// planet), and the day/night handoffs are designed so sun and moon swap exactly ON the horizon.
// That leaves ~an hour around dawn and around midnight where the active caster sits below ~10
// degrees elevation: the cascade's ortho fit stretches to meter-long texels and shadows dissolve
// into smeared garbage (field report: "certain times of day no shadows on anything"). Nothing
// native guards elevation at all, so a below-horizon caster (time jump, restart transient, the
// one-frame intensity-tie during the handoff message pair) would even bake shadows from
// underground. Fade shadow strength to zero as the caster drops from 10 to 2 degrees, so
// twilight shadows vanish gracefully instead of degrading into artifacts, and the receiver-side
// gates below skip every map tap while fully faded (uniform branch, hoisted under SM3).
// -PlanetLightDir1.y == sin(caster elevation): planet light dirs point from the body toward the
// scene ((0,-1,0) at zenith), and PlanetLightDir1 is the intensity-sorted planet 0 -- the exact
// body SFShadowMapRenderManager bakes with. All-uniform math: D3DX folds it into the preshader.
static const float SHADOW_CASTER_EL_SIN_LO = 0.0349f;   // sin(2 deg): fully faded out
static const float SHADOW_CASTER_EL_SIN_HI = 0.1736f;   // sin(10 deg): full shadow strength

float CalculateCasterElevationFade()
{
	return saturate((-normalize(PlanetLightDir1).y - SHADOW_CASTER_EL_SIN_LO)
	                / (SHADOW_CASTER_EL_SIN_HI - SHADOW_CASTER_EL_SIN_LO));
}

float CalculateShadowFade(float ZPos)
{
	return (1.0f - saturate((ZPos - SHADOW_FADE_START)/SHADOW_DIFF)) * CalculateCasterElevationFade();
}


float CalculateCascadedShadowDirLightAnimated(float4 WorldPosition, float ZPos)
{
	//Distant shadows still fade out before any map taps happen (same gate as the static path below).
	//All qualities (0-3) now lerp toward 1.0 (fully lit) as ZPos approaches SHADOW_FADE_END instead of
	//toward 0.0 (fully shadowed), so the result is continuous with the gate's "return 1.0f" above and
	//distant geometry is never permanently dimmed. The caster-elevation term (see
	//CalculateCasterElevationFade) also gates here: while the sun/moon sits below 2 degrees the lerp
	//weight is 0 for every pixel, so skip the taps outright -- uniform condition, hoisted under SM3.
	// Gradient-derived bias input (the geometric normal, or the legacy plane slope): ddx/ddy are
	// gradient ops, so this must be evaluated before the [branch] below.
	SHADOW_BIAS_INPUT Bias = ShadowBiasInput(WorldPosition, ZPos);
	[branch]
	if (ZPos >= SHADOW_FADE_END || CalculateCasterElevationFade() <= 0.0f)
	{
		return 1.0f;
	}

	return lerp(1.0f, CalculateCascadedShadowLit(WorldPosition, ZPos, SHADOW_ANIM_EPSILON, Bias), CalculateShadowFade(ZPos));
}



// #296: real implementation, parameterized on the receiver epsilon. The 2-arg wrapper below forwards
// the global SHADOW_EPSILON here, so every existing (non-terrain) caller is byte-identical to before.
// Terrain calls this 3-arg form directly with a slope-scaled epsilon to kill grazing-angle acne.
float CalculateCascadedShadowDirLight(float4 WorldPosition, float ZPos, float SEpsilon)
{
	//Receiver-side fade gate: past the fade-out distance there is nothing left to blend, so skip every
	//map tap (now via tex2Dlod, so SM3 can genuinely hoist it out of this [branch] instead of always
	//executing it) for all quality levels, including quality 0. Below, every quality lerps toward
	//1.0f (fully lit) as ZPos -> SHADOW_FADE_END, matching this gate's return value continuously
	//instead of fading toward SHADOW_AMBIENT/fully-shadowed. The caster-elevation term (see
	//CalculateCasterElevationFade) gates identically: caster below 2 degrees -> weight 0 everywhere,
	//skip the taps -- uniform condition, hoisted under SM3.
	// Gradient-derived bias input (the geometric normal, or the legacy plane slope): ddx/ddy are
	// gradient ops, so this must be evaluated before the [branch] below.
	SHADOW_BIAS_INPUT Bias = ShadowBiasInput(WorldPosition, ZPos);
	[branch]
	if (ZPos >= SHADOW_FADE_END || CalculateCasterElevationFade() <= 0.0f)
	{
		return 1.0f;
	}

	return lerp(1.0f, CalculateCascadedShadowLit(WorldPosition, ZPos, SEpsilon, Bias), CalculateShadowFade(ZPos));

	//return CalcPCFShadowVal(WorldPosition,ZPos);
	//return CalcBlurredShadowVal(WorldPosition,ZPos);
	//return CalcTestShadowVal(WorldPosition,ZPos);
/*
	float4 ZGreater = (ShadowDistances1 < ZPos);
	float ShadowMapNumber = dot(ZGreater,1.0f);
	float3 PosLight = ShadowAtlasPos(WorldPosition, ShadowMapNumber);	
	PosLight.xy /= PosLight.w;

	float LightAmount;
	
#ifdef 	USE_PCF
	if (ShadowMapNumber == 0)
	{
		float4 depth; 
		float2 TexelSize = float2(ShadowTexelSize, ShadowTexelSize); 

		depth = float4(tex2D( light_shadow_map, PosLight.xy + float2( -TexelSize.x, 0 ) ).x, 
				tex2D( light_shadow_map, PosLight.xy + float2( +TexelSize.x, 0 ) ).x, 
				tex2D( light_shadow_map, PosLight.xy + float2( 0, -TexelSize.y ) ).x, 
				tex2D( light_shadow_map, PosLight.xy + float2( 0, +TexelSize.y ) ).x ); 

		float pixDepth = saturate((PosLight.z / PosLight.w) - ShadowEpsilon); 

		depth = (pixDepth > depth)? float4(0.0, 0.0, 0.0, 0.0) : float4(1.0f, 1.0f, 1.0f, 1.0f);
		LightAmount = dot(depth, 0.25f); 
	}
	else
	{
		LightAmount = ((tex2D( light_shadow_map, PosLight.xy ).x + ShadowEpsilon) < PosLight.z / PosLight.w)? 0.0f: 1.0f;  
	}
	
	return LightAmount;
	
#else
	float ShadowMapValue = tex2D( light_shadow_map, PosLight.xy ).x + ShadowEpsilon;
	float PosLightValue = PosLight.z / PosLight.w;
	LightAmount = (ShadowMapValue < PosLightValue)? 0.0f : 1.0f;
	//float LightAmount = ((tex2D( light_shadow_map, PosLight.xy ).x + TEST_SHADOW_EPSILON) < (PosLight.z / PosLight.w))? 0.0f: 1.0f;  
	return LightAmount; // + CLOOKUP[ShadowMapNumber];
#endif
	//return CLOOKUP[ShadowMapNumber];
	*/
}

// #296: thin wrapper preserving the original 2-arg signature. Every existing caller (objects, water,
// foliage, etc) keeps using the global SHADOW_EPSILON here, so they are byte-identical to before.
float CalculateCascadedShadowDirLight(float4 WorldPosition, float ZPos)
{
	return CalculateCascadedShadowDirLight(WorldPosition, ZPos, SHADOW_EPSILON);
}

float CalculateCascadedShadowDirLight_2(float4 PosLight, int ShadowMapNumber)
{
	// [-1,1]
	float2 ShadowTexC = 0.5 * PosLight.xy / PosLight.w + float2( 0.5, 0.5 );
	//[0,1]
	ShadowTexC.y = 1.0f - ShadowTexC.y;
	//
	ShadowTexC *= 0.5f;
	ShadowTexC += TexLookup[ShadowMapNumber];
	//
	//ShadowTexC.y = 1.0f - ShadowTexC.y;

	float LightAmount = (tex2Dlod( light_shadow_map, float4(ShadowTexC, 0, 0) ).x < PosLight.z / PosLight.w)? 0.0f: 1.0f;
	return LightAmount; // + CLOOKUP[ShadowMapNumber];
	//return CLOOKUP[ShadowMapNumber];
}

// #296 back-face bleed fix (shared helper). The cascaded shadow factor L is depth-only and GetShadowValue
// multiplies the WHOLE lit colour (ambient included) by it. But a cast shadow may only remove DIRECT sun;
// a surface angled away from the sun (N.L <= 0) receives none to remove, so shadowing it merely darkens its
// ambient -- which made a tree's shadow bleed onto the shaded/interior side of a wall and the backs of props.
// Fade L toward fully-lit as the surface turns away from the sun. Pass a WORLD-space normal and the
// WORLD-space to-light direction (-PLANET_LIGHTDIR_COMMON); for a view-space normal, rotate it to world first
// with mul((float3x3)VIEW_MATRIX, viewNormal). Slope 4.0 => full strength by N.L ~0.25 (~75 deg), soft below
// that so there is no hard terminator seam. Deliberately references NO globals so it is safe to compile in
// any shader that includes shadowmap.frag. Mirrors the inline guard in roa_1pshader.teq / roa_1d_terrain.teq.
float MaskShadowBySunFacing(float L, float3 worldNormal, float3 worldToLight)
{
	// Slope 4.0 -> 8.0 (2026-08-29): full shadow strength now needs N.L >= 0.125 (~83 deg off the
	// sun) instead of 0.25 (~75 deg). The sun in this world passes through the ZENITH at midday
	// (orbit inclination is 0), so a vertical wall has N.L = cos(elevation) ~ 0 and the old slope
	// erased shadows from walls and prop sides for most of the day (field report: "shadows
	// sometimes just not showing on objects"). Keep the ramp soft enough to avoid a terminator seam.
	const float SHADOW_FACING_SLOPE = 8.0f;
	float sunFacing = saturate(dot(normalize(worldNormal), normalize(worldToLight)) * SHADOW_FACING_SLOPE);
	return lerp(1.0f, L, sunFacing);
}
	

#endif