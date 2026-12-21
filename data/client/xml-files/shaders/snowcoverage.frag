// Snow coverage: ONE definition of how snow sits on a surface, shared by every shader that draws it.
//
// There are three snow implementations in this engine -- roa_1d_terrain.teq (ground), roa_1pshader.teq
// (per-pixel objects and characters) and roa_1vshader.teq (vertex-lit objects and the treepine-vp
// foliage configs). They were written separately and drifted, and the drift is visible in game: 283
// assets render foliage through the vertex path and 164 through the pixel path, so two clumps of the
// same grass sitting side by side took different rules and one frosted solid white while the other
// stayed green (field report 2026-09-17).
//
// Put every shared constant and rule HERE and have the shaders call it. A future tweak then lands on
// all three at once, which is the only thing that actually prevents this recurring.

#ifndef __SNOW_COVERAGE_FRAG__
#define __SNOW_COVERAGE_FRAG__

// ---------------------------------------------------------------------------------------------------
// ALBEDO
// Real snow diffuse is ~0.8; higher values stack with the shadow floor, the AO fade and the normal
// flatten until full coverage in sun clips to blinding white.
// Two forms because the shaders blend in different colour spaces: terrain and roa_1pshader blend in
// LINEAR space, roa_1vshader blends BEFORE its gamma->linear squaring, so it needs the square root.
// Keep them in step: SNOW_ALBEDO_GAMMA == sqrt(SNOW_ALBEDO_LINEAR).
#define SNOW_ALBEDO_LINEAR float3(0.80, 0.83, 0.88)
#define SNOW_ALBEDO_GAMMA  float3(0.89, 0.91, 0.94)

// Coverage floor for alpha-cutout FOLIAGE. Grass, flowers and leaves render as near-vertical billboard
// cards, so the up-facing test below scores them ~0 and they would never frost at all. This floor is
// what puts snow on them -- it must be applied by BOTH foliage paths or they disagree.
#define SNOW_FOLIAGE_FLOOR 0.6

// Rec. 601 luma, used for every "keep the surface pattern visible through the snow" term.
#define SNOW_LUMA_WEIGHTS float3(0.299, 0.587, 0.114)

// ---------------------------------------------------------------------------------------------------
// COVERAGE

// Snow settles on up-facing surfaces. x1.2 so a gently sloped surface still reaches full cover.
float snowCoverageUp(float normalY, float amount)
{
    return amount * saturate(normalY * 1.2);
}

// Thin CLOTH (awnings, tents, sails, banners) is a single layer drawn CullMode NONE, so you see both
// sides and its normals point both ways. Coverage keys on how near HORIZONTAL the sheet lies rather
// than on normal handedness, or the sheet frosts in patches that slide as it billows.
float snowCoverageCloth(float normalY, float amount)
{
    return amount * saturate(abs(normalY) * 1.2);
}

// Soften the coverage edge. Smoothstep, applied AFTER any foliage floor.
float snowSoften(float coverage)
{
    return coverage * coverage * (3.0 - 2.0 * coverage);
}

// ---------------------------------------------------------------------------------------------------
// COLOUR

// Snow colour modulated by what is underneath, so the surface pattern survives full coverage as faint
// brightness variation. A constant albedo wipes every trace of the texture: ground goes to a flat
// sheet, and a leaf card becomes a white chip with no plant left in it -- reported as foliage being
// "completely washed out". Typical mid luma ~0.5 gives full albedo; dark surfaces dim their snow ~10%.
// Tonal only, so the base hue can never bleed through the frost.
float3 snowTint(float3 snowAlbedo, float baseLuma)
{
    return snowAlbedo * (0.86 + 0.28 * baseLuma);
}

float3 snowTintFor(float3 snowAlbedo, float3 baseColor)
{
    return snowTint(snowAlbedo, dot(baseColor, SNOW_LUMA_WEIGHTS));
}

#endif
