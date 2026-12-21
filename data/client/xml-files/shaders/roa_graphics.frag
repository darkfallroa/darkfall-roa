// single directional light like in old implementation
// but calculated per-pixel, and possibly with normal-map

#ifndef __ROA1D__FRAG__
#define __ROA1D__FRAG__

#include "planets.frag"
#include "light_constants.frag"
#include "camera.frag"

// if actual lighting, pixel shader is in use
#ifndef SHADOW_ONLY

// Cave/indoor lighting (#296 C2): scale the SUN and SKY-AMBIENT terms by sky visibility so covered
// spaces (caves, building interiors) go dark and are lit only by dynamic lights (torches). skyVis comes
// from the top-down occlusion map via skyOcclusionForLighting(worldPosRel): 0 = open sky, 1 = well below
// cover (deep ramp -- see CAVE_RAMP_* in snowocclusion.frag).
// Guarded include (has its own __SNOW_OCCLUSION_FRAG__ guard) so shared consumers that do not already
// include it (e.g. roa_water.teq) still resolve snowOcclusion(); consumers that define SNOW_OCCLUSION_DISABLE
// or include snowocclusion.frag earlier are unaffected (first include wins).
#include "snowocclusion.frag"

// Visual overhaul: hemispheric ambient needs VIEW_MATRIX (view->world normal rotation) and
// FOG_COLOR (sky chroma). Every lighting consumer already pulls both in before this file, but
// include them here (both are guarded) so this file states its own dependencies.
#include "matrix.frag"
#include "fog.frag"

// #296: SKYVIS_FADE_START/END now live in snowocclusion.frag (included above) so every skyVis
// consumer (this file, roa_ao_apply.teq) shares ONE definition -- separate copies desynced once
// (lighting 300/360 vs SSAO apply 90/120 = double-darkening band). Fade shape: full darkening to
// FADE_START, none by FADE_END; distance = length(worldPosRel) (camera-relative).

// #296: sky visibility with far-distance fade-out (see SKYVIS_FADE_* -- kills distant window-edge flicker).
// Uses skyOcclusionForLighting (deep CAVE_RAMP_START..CAVE_RAMP_END metres-below-cover ramp, see
// snowocclusion.frag), NOT snowOcclusion's tight snow ramp: exterior building walls sit only a metre or
// two below their own roofline and must keep their sun; only well-covered spaces (deep interiors, caves)
// darken. Snow/wetness consumers keep calling snowOcclusion directly -- unchanged.
float computeSkyVis(float3 worldPosRel)
{
    float sv = 1.0 - skyOcclusionForLighting(worldPosRel);
    float dist = length(worldPosRel);
    float distFade = saturate((dist - SKYVIS_FADE_START) / (SKYVIS_FADE_END - SKYVIS_FADE_START));
    return lerp(sv, 1.0, distFade);   // beyond FADE_END: skyVis=1 = no darkening
}

// Sky-ambient retained in a FULLY covered space (skyVis==0). At skyVis==1 the
// ambient scale is lerp(CAVE_AMBIENT_FLOOR,1,1)==1 -> outdoor look is byte-identical to before.
// #296 cave fix playtest: +0.15 twice (0.35 -> 0.50 -> 0.65) -- full darkness too harsh in-game.
#define CAVE_AMBIENT_FLOOR 0.65f

// Playtest (#296): fully-dark interiors hurt gameplay -- objects/buildings must stay readable in caves
// (loot, structures, other players) even with no light source, so they get a brighter floor than the
// terrain. Terrain (ground/walls) keeps CAVE_AMBIENT_FLOOR for cave atmosphere. At skyVis==1 the ambient
// scale is lerp(CAVE_AMBIENT_FLOOR_OBJECT,1,1)==1 -> outdoor look is byte-identical to before, same as terrain.
// #296 cave fix playtest: 0.70 -> 0.85 (held at 0.85 while the terrain floor took a second +0.15:
// at 1.0 object ambient darkening switches off entirely and cave objects read too flat).
#define CAVE_AMBIENT_FLOOR_OBJECT 0.85f

// Minimum readable terrain light (albedo-scaled) -- see LightingPBRTerrain. File-scope define:
// the legacy d3dx9_43 effect preprocessor rejects directives inside function bodies.
#ifndef TERRAIN_MIN_LIGHT
#define TERRAIN_MIN_LIGHT 0.10f
#endif

// Twilight HUE GUARD strength -- see the block in LightingPBRTerrain. When the twilight floor
// supplies most of a pixel's luminance, the amplified lighting residue carries almost pure
// sun/sky hue (deep orange through the dawn/dusk sky window) and the ground's own colour
// vanishes -- field report: "as soon as the orange sky comes the ground changes colour, grass
// reads as dirt". This is the fraction of the floor-dominated share steered back to the pixel's
// OWN albedo hue. 1.0 = ground keeps its own colour completely under the floor; 0.0 = old
// behaviour (light hue takes over). Default keeps a 15% warm cast so dawn still feels like dawn.
#ifndef TERRAIN_DUSK_HUE_GUARD
#define TERRAIN_DUSK_HUE_GUARD 0.85f
#endif

// default specular contribution (3%)
#define DEF_SPECULAR 0.03f

static const float PI = 3.141592;
static const float Epsilon = 0.00001;
// Constant normal incidence Fresnel factor for all dielectrics.
static const float3 Fdielectric = 0.04;

float smoothnessToRoughness(float smoothness) {
	return 1-smoothness;
}

float roughnessToSmoothness(float rough) {
	return 1-rough;
}

float smoothnessToSpecFactor(float smoothness) {
	return max(0.03f, pow(smoothness,4.0f));
}

float smoothnessToSpecPower(float smoothness) {
	return max(0.03f, pow(smoothness,4.0f))*4.0f;
}

float factorToSpecPower(float specFactor) {
	return specFactor*4.0f;
}

float roughnessToPower(float roughness) {
	return smoothnessToSpecFactor(1-roughness);
}

float Lambert(float3 normal, float3 toLight) {
    // Calculate diffuse color (using Lambert's Cosine Law - dot product of 
    // light and normal) Saturate to clamp the value within 0 to 1.
    float diffuseAmount = saturate(dot(normal, toLight));
    return diffuseAmount;
}

float SpecularBlinnPhong(float3 normal, float3 toLight, float3 toEye, float specExp) {
    // Calculate the half vector
    float3 halfway = normalize(toLight + toEye);

    // Saturate is used to prevent backface light reflection
    // Calculate specular (smaller specular power = larger specular highlight)
	float specularAmount = pow(saturate(max(0.0, dot(normal, halfway))), max(specExp,0.001f));
	//float3 Reflect = reflect(toEye,normal);
	//float specularAmount = pow(saturate(dot(toLight,Reflect)), max(specExp,0.001f));
	
    return specularAmount;
}

float SpecularBlinnPhongTerr(float3 normal, float3 toLight, float3 toEye, float specExp) {
    // Calculate the half vector
    //float3 halfway = normalize(toLight + toEye);

    // Saturate is used to prevent backface light reflection
    // Calculate specular (smaller specular power = larger specular highlight)
	//float specularAmount = pow(max(0.0, dot(normal, halfway)), max(specExp,0.001f));
	float3 Reflect = reflect(toEye,normal);
	float specularAmount = pow(max(0.0, dot(toLight,Reflect)), max(specExp,0.001f));
	
    return specularAmount;
}

// GGX/Towbridge-Reitz normal distribution function.
// Uses Disney's reparametrization of alpha = roughness^2.
float ndfGGX(float cosLh, float roughness) {
	float alpha   = roughness * roughness;
	float alphaSq = alpha * alpha;

	float denom = (cosLh * cosLh) * (alphaSq - 1.0) + 1.0;
	return alphaSq / (PI * denom * denom);
}

// Single term for separable Schlick-GGX below.
float gaSchlickG1(float cosTheta, float k) {
	return cosTheta / (cosTheta * (1.0 - k) + k);
}

// Schlick-GGX approximation of geometric attenuation function using Smith's method.
float gaSchlickGGX(float cosLi, float cosLo, float roughness) {
	float r = roughness + 1.0;
	float k = (r * r) / 8.0;
	return gaSchlickG1(cosLi, k) * gaSchlickG1(cosLo, k);
}

float SpecularGGX(float cosLi, float cosLo, float roughness) {
		float a = roughness*roughness;
		float a2 = a*a;
		float G_V = cosLo + sqrt( (cosLo - cosLo * a2) * cosLo + a2 );
		float G_L = cosLi + sqrt( (cosLi - cosLi * a2) * cosLi + a2 );
		return 1/( G_V * G_L );
}

float SmithGGXCorrelatedFast(float NoV, float NoL, float roughness) {
	float a = roughness;
    float GGXV = NoL * (NoV * (1.0 - a) + a);
    float GGXL = NoV * (NoL * (1.0 - a) + a);
    return 0.5 / (GGXV + GGXL);
}

// Shlick's approximation of the Fresnel factor.
float3 fresnelSchlick(float3 F0, float cosTheta) {
	//float f = pow(1.0 - cosTheta, 5.0);
    //return f + F0 * (1.0 - f);
	return F0 + (1.0 - F0) * pow(1.0 - cosTheta, 5.0);
}

// Playtest nudge: extra damp on the GRAZING ceiling only (normal-incidence F0 reflection is
// untouched). 1.0 = pure squared-roughness ceiling; lower = tamer silhouette reflections.
#define FRESNEL_GRAZE_SCALE 0.7

// Roughness-aware Schlick Fresnel for the AMBIENT/IBL terms (Lagarde). Plain Schlick rises to
// 1.0 at grazing regardless of roughness -- correct only for mirror-smooth surfaces. Because
// the env sample has no roughness attenuation yet (finding 3: texCUBE with no mip selection),
// using plain Schlick made every rough env-mapped prop (ore nodes via
// roa_1ps_prop_alphametal.teq's ENV_MAP_REFLECT) rim-glow with the full-brightness sky cubemap
// at grazing view angles. Clamping the grazing ceiling to max(1-roughness, F0) keeps the full
// effect on polished metal (roughness->0) and tames rough rock (default roughness 0.8 ->
// ceiling 0.2). Direct lighting keeps plain fresnelSchlick -- its microfacet BRDF already has
// D and G terms doing this job.
float3 fresnelSchlickRoughness(float3 F0, float cosTheta, float roughness) {
	// g SQUARED (probe-confirmed on the dragon helmet crest): thin-fin geometry is at grazing
	// incidence from every viewpoint, so a linear ceiling still outlined it in white sky
	// reflection day and night (0.48 at its 0.52 roughness). Squaring drops mid-roughness
	// grazing to 0.23 (rough rock 0.8 -> 0.04) while polished metal keeps its rim.
	float g = 1.0 - roughness;
	float g2 = g * g * FRESNEL_GRAZE_SCALE;
	float3 Fmax = max(float3(g2, g2, g2), F0);
	return F0 + (Fmax - F0) * pow(1.0 - cosTheta, 5.0);
}

#ifndef DEFAULT_F0
	#define DEFAULT_F0 0.04
#endif

// Visual overhaul finding 1: hemispheric ambient. The old flat ATMOSPHERE_AMBIENT lit every
// surface orientation identically, so anything out of direct sun read formless. Split the
// ambient into a sky half and a darker ground-bounce half, lerped on the WORLD-space up
// component of the normal. Sky chroma is steered toward FOG_COLOR (REEnvStandardFogColor),
// which tracks weather AND time of day (clear day blue, overcast grey, night near-black).
// NOT SkyColor/REEnvSkyColor -- that is the CLOUD tint, near-white under overcast (see the
// #315 r5 note in skyshaderwind3.teq). FOG_COLOR's own brightness is divided out (luma) so
// the ambient LEVEL stays authored by ATMOSPHERE_AMBIENT alone -- no double-darkening at
// night. Gains average ~1 over the sphere ((SKY+GROUND)/2), so overall scene brightness
// holds and only the modelling changes.
#define HEMI_SKY_GAIN    1.25
#define HEMI_GROUND_GAIN 0.62
// 0.35 -> 0.20: how much of the sky chroma rides on the sky half of the hemispheric ambient.
// FLAT GROUND is the worst case by construction -- the lerp below keys on the normal's world up
// component, so terrain (worldNy ~ 1) takes the FULL sky tint while objects, whose normals face
// every direction, sit near the middle. Under a saturated sunset that made the ground read far
// more sky-coloured than the props standing on it (field report: "the sky's lighting is too
// strong on the ground"). Level is unchanged -- HEMI_SKY_GAIN still carries brightness.
#define HEMI_SKY_TINT    0.20

// Env-map day/night tracking: the environment cubemap is STATIC art of a bright day sky -- it
// does not follow time of day or weather, so at night it kept reflecting daylight into grazing
// silhouettes (the dragon helmet's thin crest, whose rim is always near-grazing, read as a
// white outline in the dark; ore nodes likewise at dusk). Scale the ambient env reflection by
// the scene's own light level (sun + sky-ambient luma): ~1 in daylight (saturates), near 0 at
// night, and overcast/storm ambient follows automatically. ENV_TRACK_GAIN: higher = reaches
// full reflection earlier in the dawn ramp (raise if daytime metal looks dulled).
#define ENV_TRACK_GAIN 1.5
float envSceneLight() {
	return saturate(dot(PLANET_LIGHTCOLOR_COMMON.rgb + ATMOSPHERE_AMBIENT.rgb, float3(0.299, 0.587, 0.114)) * ENV_TRACK_GAIN);
}

// Finding 3: roughness-blurred env reflection. Rough surfaces must NOT reflect a crisp sky --
// sample a deeper cubemap mip as roughness rises (texCUBElod, legal in ps_3_0). If the env
// cubemap has no mip chain this degrades gracefully to the old crisp sample. ENV_MIP_COUNT =
// how deep full roughness reaches; raise for blurrier rough reflections.
// 5.0 -> 6.5 (playtest "big reduction, right path"): deeper mips also AVERAGE the sky, so the
// peak whites dim further on mid-rough surfaces (helmet lod 3.4, rough rock lod 5.2).
#define ENV_MIP_COUNT 6.5

// Finding 6 (fog shaping): distance fog was a flat lerp to one FOG_COLOR with no vertical or
// directional variation. Two cheap per-pixel terms, shared by objects/terrain/vegetation so
// there are no fog seams between them (water keeps its own #286-tuned fog):
//  - HEIGHT: fog thins for pixels ABOVE the camera. Camera-relative height on purpose --
//    Input.WorldPos is in the camera-offset render space (absolute world Y is not reliably
//    available here), and "valleys below stay hazed, peaks above rise out" is the right look.
//  - SUN INSCATTER: looking toward the sun bends the fog colour toward the sun colour in a
//    tight lobe, giving dawn/dusk views depth. PLANET_LIGHTCOLOR goes dark at night, so the
//    term self-disables; the #315 sky already brightens around the sun, so the horizon match
//    holds.
#define FOG_HEIGHT_RANGE 140.0   // metres above camera over which fog thins to its minimum
#define FOG_HEIGHT_MIN   0.35    // fog fraction kept at/above that height (1.0 = no height effect)
#define FOG_SUN_POW      8.0     // inscatter lobe tightness (higher = tighter around the sun)
#define FOG_SUN_STRENGTH 0.6     // how far fog colour bends toward the sun colour inside the lobe

float3 ApplyDistanceFog(float3 color, float fogAmount, float3 worldPos) {
	float3 toPixel = worldPos - EYE_POS.xyz;
	float above = saturate(toPixel.y / FOG_HEIGHT_RANGE);
	fogAmount *= lerp(1.0, FOG_HEIGHT_MIN, above);
	float sunAmt = pow(saturate(dot(normalize(toPixel), -PLANET_LIGHTDIR_COMMON)), FOG_SUN_POW);
	float3 fogCol = lerp(FOG_COLOR.rgb, PLANET_LIGHTCOLOR_COMMON.rgb, sunAmt * FOG_SUN_STRENGTH);
	return lerp(color, fogCol, saturate(fogAmount));
}

float3 hemisphericAmbient(float3 flatAmbient, float worldNy) {
	float fogLuma = dot(FOG_COLOR.rgb, float3(0.299, 0.587, 0.114));
	float3 skyChroma = FOG_COLOR.rgb / max(fogLuma, 0.05);
	// Dusk fix: luma-normalizing a saturated sunset fog produces extreme chroma (e.g. R 1.7,
	// B 0.33) and the tint painted every up-facing surface sepia -- worst on white snow, which
	// showed the crushed light almost pure. Moderate by blending toward neutral -- a per-channel
	// CLAMP here turned sunset orange into PINK (it lifted B to G's level while capping R,
	// destroying the R>G>B hue ordering; playtested as purple ground). Lerp keeps the hue ray
	// and only shortens it. Day fog is near-neutral and barely moves.
	// 0.5 -> 0.40 alongside HEMI_SKY_TINT: a sunset fog luma-normalizes to an extreme ray
	// (R ~1.7, B ~0.33) and even a moderated version dominates up-facing ground.
	skyChroma = lerp(float3(1, 1, 1), skyChroma, 0.40);
	float3 skyAmbient = flatAmbient * lerp(float3(1, 1, 1), skyChroma, HEMI_SKY_TINT) * HEMI_SKY_GAIN;
	float3 groundAmbient = flatAmbient * HEMI_GROUND_GAIN;
	return lerp(groundAmbient, skyAmbient, saturate(worldNy * 0.5 + 0.5));
}

// #296 C2/playtest: ambientFloor is threaded explicitly (not defaulted -- legacy fx_2_0/ps_3_0 fxc does not
// reliably support HLSL default parameter values) because this function is shared by OBJECTS (roa_1pshader.teq,
// pass CAVE_AMBIENT_FLOOR_OBJECT) and TERRAIN (LightingPBRTerrain below, passes CAVE_AMBIENT_FLOOR) -- letting
// either caller impose its own floor on the other would either darken objects or wash out cave terrain.
// Overload taking a PRECOMPUTED sky visibility. computeSkyVis() is a 3x3 PCF of the occlusion map --
// 9 tex2Dlod taps -- and it is ungated, so every lit pixel pays it. LightingPBRTerrain used to call it
// once through here and then AGAIN for its dusk floor with the identical argument, i.e. up to 18 taps
// per terrain pixel wherever the compiler does not common them up across the call boundary (the older
// comment at the dusk floor called the second one "cheap"; at 9 dependent taps it is not). Terrain now
// computes it once and threads it through. This overload exists so that costs nothing anywhere else:
// the original 8-argument entry point below is unchanged for every other caller.
float4 LightingPBR(float3 albedo, float roughness, float3 N, float3 Li, float3 Lo, float ao, float3 worldPosRel, float ambientFloor, float skyVis) {
	//float3 Lo = toEye;
	//float3 N = normal;
	// Finding 1: N arrives in VIEW space from every caller (roa_1pshader.teq passes view-space
	// normal/toEye, roa_1d_terrain.teq passes viewNormal), so rotate view->world exactly as
	// accumulateDynamicLights does to get the world-space up component for hemispheric ambient.
	float worldNy = mul((float3x3)VIEW_MATRIX, N).y;
	// Angle between surface normal and outgoing light direction.
	float cosLo = max(0.0, dot(N, Lo));

	// Fresnel reflectance at normal incidence (for metals use albedo color).
	float3 F0 = DEFAULT_F0; //lerp(0.04f, albedo, metalness);

	// TODO: process here multiple lights
	
	//float3 Li = toLight;
	//float3 Lradiance = PLANET_LIGHTCOLOR_COMMON.rgb;
	
	float3 directLighting = 0.0;

		// Half-vector between Li and Lo.
		float3 Lh = normalize(Li + Lo);

		// Calculate angles between surface normal and various light vectors.
#ifdef DOUBLESIDED
		float cosLi = abs(dot(N, Li));
#else
		float cosLi = max(0.0, dot(N, Li));
#endif
		float cosLh = max(0.0, dot(N, Lh));
#ifdef SPEC_GLOW
		float glow = cosLh;
#elif defined(ICE_GLOW)
		float glow = cosLi * ICE_REFLECTION_MULTIPLIER;
#else
		float glow = 0;
#endif

		// Calculate Fresnel term for direct lighting. 
		float3 F  = fresnelSchlick(F0, max(0.0, dot(Lh, Lo)));

		// Calculate normal distribution for specular BRDF.
		float D = ndfGGX(cosLh, roughness);
	
		// Calculate geometric attenuation for specular BRDF.
		float G = gaSchlickGGX(cosLi, cosLo, roughness);

		// Diffuse scattering happens due to light being refracted multiple times by a dielectric medium.
		// Metals on the other hand either reflect or absorb energy, so diffuse contribution is always zero.
		// To be energy conserving we must scale diffuse BRDF contribution based on Fresnel factor & metalness.
		//float3 kd = float3(1, 1, 1) - F; //lerp(float3(1, 1, 1) - F, float3(0, 0, 0), metalness);

		// Lambert diffuse BRDF.
		// We don't scale by 1/PI for lighting & material units to be more convenient.
		// See: https://seblagarde.wordpress.com/2012/01/08/pi-or-not-to-pi-in-game-lighting-equation/
		float3 diffuseBRDF = (1.0-F) * albedo;

		// Cook-Torrance specular microfacet BRDF.
		float3 specularBRDF = (F * D * G) / max(Epsilon, 4.0 * cosLi * cosLo);

		// Total contribution for this light. #296 C2: the SUN term is scaled by skyVis so it vanishes indoors.
		directLighting += (diffuseBRDF + specularBRDF) * PLANET_LIGHTCOLOR_COMMON.rgb * cosLi * skyVis;

		// Ambient lighting (IBL).
		float3 ambientLighting=0;
		
		// otherwise scale with up vector
		//float3 irradiance = ATMOSPHERE_AMBIENT.rgb;
		
		// Calculate Fresnel term for ambient lighting.
		// use cosLo instead of angle with light's half-vector (cosLh above).
		// See: https://seblagarde.wordpress.com/2011/08/17/hello-world/
		float3 Fa = fresnelSchlickRoughness(F0, cosLo, roughness);

		// Get diffuse contribution factor (as with direct lighting).
		float3 kda = 1.0 - Fa; //lerp(1.0 - Fa, 0.0, metalness);

		// Irradiance map contains exitant radiance assuming Lambertian BRDF, no need to scale by 1/PI here either.
		// Finding 1: hemispheric ambient (sky above, darker ground bounce below) instead of flat.
		#if defined(SKIN_REFLECT)
			float3 diffuseIBL = albedo * hemisphericAmbient(sqrt(ATMOSPHERE_AMBIENT.rgb), worldNy);
		#else
			float3 diffuseIBL = albedo * hemisphericAmbient(ATMOSPHERE_AMBIENT.rgb, worldNy);
		#endif

		// Total ambient lighting contribution.
		ambientLighting = diffuseIBL;//* PLANET_LIGHTCOLOR_COMMON.rgb;//* PLANET_LIGHTCOLOR_COMMON.rgb;// + specularIBL;

#if defined(ENV_MAP_REFLECT) || defined(SKIN_REFLECT) || defined(AMBIENT_SPEC_ENV)
		// sample env map here if enabled
		// Specular reflection vector.
		float3 Lr = 2.0 * cosLo * N - Lo;
		//float3 specularIrradiance = specularTexture.SampleLevel(defaultSampler, Lr, roughness * specularTextureLevels).rgb;
		
		#if defined(SKIN_REFLECT)
			float3 specularIrradiance = texCUBE(OilSampler, Lr)*roughness*0.15;
		#else
			// Finding 3: mip-blur the reflection by roughness (crisp only when polished).
			// Finding 5: this branch is also taken WITHOUT an explicit env map (AMBIENT_SPEC_ENV,
			// set by roa_1pshader.teq for every object material) -- dielectrics get their ambient
			// sheen from the same blurred cubemap; F0 0.04 plus the squared grazing clamp keep it
			// subtle on matte surfaces.
			float3 specularIrradiance = texCUBElod(Environment_Sampler, float4(Lr, roughness * ENV_MIP_COUNT));
		#endif
		
		// Split-sum approximation factors for Cook-Torrance specular BRDF.
		//float2 specularBRDF = specularBRDF_LUT.Sample(spBRDF_Sampler, float2(cosLo, roughness)).rg;
		//float2 specularBRDF = float2(cosLo, roughness);

		// Total specular IBL contribution.
		// Finding 4: Fa (grazing-aware Fresnel computed above) replaces constant F0, so ambient
		// reflection strengthens toward the silhouette instead of staying view-independent.
		// envSceneLight: dim the static day-sky cubemap to the scene's actual light level.
		float3 specularIBL = Fa * specularIrradiance * envSceneLight();

		// Total ambient lighting contribution.
		// Finding 2: kda was computed then discarded. Apply it only where the ambient specular
		// term exists to return the grazing-lost diffuse energy. With finding 5 (AMBIENT_SPEC_ENV)
		// every OBJECT material takes this branch; the plain-diffuse fallback above now remains
		// only for TERRAIN (its TU has no environment.frag / Environment_Sampler).
		ambientLighting = diffuseIBL * kda + specularIBL;
#endif

	// #296 C2/playtest: scale SKY-AMBIENT (diffuse sky + any env reflection) toward the caller's cave floor
	// when covered -- ambientFloor is CAVE_AMBIENT_FLOOR_OBJECT for objects, CAVE_AMBIENT_FLOOR for terrain.
	ambientLighting *= lerp(ambientFloor, 1.0, skyVis);

	// Twilight floor for UP-FACING surfaces (dusk fix): ground OBJECTS (pavement/road meshes)
	// sat dim next to the floored terrain at sunset -- the town ground is a patchwork of both.
	// LUMINANCE-ONLY form (see LightingPBRTerrain note: colour-carrying floors fabricated hue
	// artifacts, incl. purple from component-wise max of warm lit vs cool floor). Scales the
	// already-lit pixel up to the sky-implied minimum, so the hue is always the real lighting's
	// own. Scaled by how upward the surface faces (walls/props keep their shading), gated by
	// skyVis (caves), self-off at night (dark sky) and daytime (real lighting exceeds it),
	// ao inside the target so contact shading survives.
	float upFacing = saturate(worldNy);
	float floorFogLuma = dot(FOG_COLOR.rgb, float3(0.299, 0.587, 0.114));
	float3 litPix = directLighting + ambientLighting * ao;
	float litPixLuma = dot(litPix, float3(0.299, 0.587, 0.114));
	float floorAlbedoLuma = dot(albedo, float3(0.299, 0.587, 0.114));
	float floorTargetPix = floorAlbedoLuma * floorFogLuma * 0.55 * skyVis * upFacing * ao;
	litPix *= max(litPixLuma, floorTargetPix) / max(litPixLuma, 0.004);

	// Final fragment color.
	return float4(litPix, glow);
}

// Original 8-argument entry point, unchanged for every caller that does not already have a sky
// visibility value to hand (objects, vegetation). Computes it and forwards to the overload above --
// #296 C2: sky visibility, 1 = open sky, 0 = fully covered. SNOW_OCCLUSION_DISABLE stub / border /
// outside-map all return 0 occlusion -> skyVis 1 -> sun and ambient scales become identity, and
// computeSkyVis also fades toward 1 with distance (kills far-field window-edge flicker).
float4 LightingPBR(float3 albedo, float roughness, float3 N, float3 Li, float3 Lo, float ao, float3 worldPosRel, float ambientFloor) {
	return LightingPBR(albedo, roughness, N, Li, Lo, ao, worldPosRel, ambientFloor, computeSkyVis(worldPosRel));
}

// --- Time-of-day snow level normalization (shared by terrain / objects / leaves so every snow surface
// tracks together). Snow's lit level otherwise EMERGES from the sun + ambient + floor stack, and those
// curves do not track each other through the day cycle -- a level tuned at one hour drifts at the others.
// Anchor snow to the sky's own brightness instead (FOG_COLOR luma, the same scene-brightness reference the
// dusk floor already trusts): gain = target / reference, where reference = what the current sun + ambient
// would give an unshadowed flat full-snow surface. UNIFORM-ONLY math -- shadows, footprints, AO and the
// ground pattern keep their local contrast; only the overall level is corrected per hour.
//   SNOW_DAY_LEVEL:     target snow level as a fraction of sky luminance -- the ONE master brightness knob
//                       (raise/lower snow at every hour at once).
//   SNOW_NORM_STRENGTH: 0 = old emergent behaviour, 1 = snow locked to the sky curve. 0.85 keeps a trace
//                       of natural variation so it never reads flat.
// Gain clamped [0.65, 1.5]: corrects drift without inventing light at midnight or crushing noon.
// MUST live OUTSIDE the #ifdef DYNAMIC_LIGHTS block below: object/leaf shaders compile that block out
// (only terrain defines DYNAMIC_LIGHTS -- objects take #283 lights via the deferred pass), and an
// undefined snowDayGain in roa_1pshader = X3004 at boot = the null-effect startup crash.
#define SNOW_DAY_LEVEL      1.0
#define SNOW_NORM_STRENGTH  0.93   // 0.85 -> 0.93 (playtest: hours still differed visibly; tighter lock to the sky curve)
#define SNOW_POP_GAIN       1.22   // level lift for permanently-snowy terrain (see LightingPBRTerrain)
#define SNOW_CEIL           0.90   // snow highlight soft-knee start: lit snow luminance compresses above this instead of clipping to flat white
float snowDayGain() {
    const float3 SNOW_LUMA_W = float3(0.299, 0.587, 0.114);
    float sunLuma  = dot(PLANET_LIGHTCOLOR_COMMON.rgb, SNOW_LUMA_W);
    float ambLuma  = dot(ATMOSPHERE_AMBIENT.rgb, SNOW_LUMA_W);
    float cosSunUp = saturate(-PLANET_LIGHTDIR_COMMON.y);           // sun elevation (dir points sun -> scene)
    float refLit   = 0.83 * (sunLuma * cosSunUp + ambLuma);         // 0.83 = luma(SNOW_ALBEDO)
    float target   = dot(FOG_COLOR.rgb, SNOW_LUMA_W) * SNOW_DAY_LEVEL;
    // clamp widened 0.65..1.5 -> 0.6..1.7 (playtest): the dim hours needed more lift than 1.5x and were
    // left visibly darker than the reference hour -- the cap was cutting the correction short.
    return clamp(target / max(refLit, 0.02), 0.6, 1.7);
}

#ifdef DYNAMIC_LIGHTS
// Dynamic point lights (issue #283) for terrain AND world objects. Fed from the engine's per-frame light
// list (SFLightRenderManager::setupCurrentLights), the same data on two transports, entry/texel i = light i:
//   DynamicLightPos[i]   = (x, y, z, 1/range)   eye-relative position + reciprocal outer radius
//   DynamicLightColor[i] = (r, g, b, category)  baked colour; a = 1 static world light, 0 spell/effect
// 48 must match SFShaderPacket::MAX_DYNAMIC_LIGHTS and roa_objlight.teq. The loop runs to DynamicLightCount,
// not to this bound. MAX_DYNAMIC_LIGHTS_CONST (16, below) must match SFShaderPacket::MAX_DYNAMIC_LIGHTS_NEAR
// the same way: the engine uploads that many entries under the Near semantics.
//
// TABLE vs CONSTANT ARRAYS. The HLSL compiler never emits aL-relative constant addressing for ps_3_0 (it does
// for vs_3_0), so `DynamicLightPos[dli]` inside the loop compiles to a compare-select CASCADE over all 48
// entries, once per component group -- 196 of the ~290 instructions per light per pixel were index
// emulation, paid whether the light was in range or not (22 ms per 1080p pass at 48 lights; the whole GPU
// budget of a lit city, measured 2026-09-04). Fetching the same two float4s from a MAX_DYNAMIC_LIGHTS x 2
// float texture (row 0 = pos, row 1 = colour) costs two point-sampled tex2Dlod taps per light instead
// (0.9 ms at 48 lights) and frees 96 constant registers.
//   DF_DYNLIGHT_TEX          injected by the engine (SFRenderShaderResourceManager::setupMacros) when it
//                            publishes the table. An older DLL never defines it -> constant arrays, as before.
//   DYNLIGHT_CONSTANT_TABLE  #defined by an effect that cannot spare a sampler before it includes this file
//                            (7/8-material terrain sits at the ps_3_0 16-sampler cap). Those effects read a
//                            16-entry NEAREST subset (REEnvDynamicLightNear*), not the 48-wide arrays -- see
//                            the declarations below.
// 64 lights still do NOT fit the constant path (X4507 on the 3+ material terrain variants); the table path
// has no such limit, but the ceiling stays 48 while any effect keeps the arrays.
#define MAX_DYNAMIC_LIGHTS 48
const shared int DynamicLightCount : REEnvDynamicLightCount;
#if defined(DF_DYNLIGHT_TEX) && !defined(DYNLIGHT_CONSTANT_TABLE)
#define DYNLIGHT_TEXTURE_TABLE 1
texture DynamicLightTableTexture : REPDynamicLightTexture;
// PINNED TO s15. The engine begins effects with D3DXFX_DONOTSAVESTATE, so the sampler states a pass sets
// stay on the device for whatever draws next. Left to the compiler this sampler lands on a low register
// (whatever comes after the material's diffuse/normal maps), and the LEGACY effects -- lavashader3,
// water_moat_3 and the rest of the pre-ROA family -- declare their samplers WITHOUT filter states
// (sampler.frag / their own NormalSampler blocks only set addressing; SET_SAMPLERSTATE is off), so they
// inherit Point/Point/None on that stage and sample their noise/normal maps unfiltered and unmipped:
// field reports 2026-09-07/08 "water is pixelated", "lava is pixelated" (a texel-grid pattern in the
// distortion, not in the base texture, which DEFAULT_SAMPLER_2 filters explicitly). Pinning the table to
// the top register keeps its point filtering off every stage a legacy effect can use; s15 is free in
// every effect that includes this file (the 7/8-material terrain variants at the 16-sampler cap take
// the constant path via DYNLIGHT_CONSTANT_TABLE instead).
sampler DynamicLightTable : register(s15) = sampler_state
{
    texture   = <DynamicLightTableTexture>;
    MinFilter = Point;      // exact texel = exact light; never interpolate between two lights
    MagFilter = Point;
    MipFilter = None;
    AddressU  = Clamp;
    AddressV  = Clamp;
};
#else
#define DYNLIGHT_TEXTURE_TABLE 0
#ifdef DYNLIGHT_CONSTANT_TABLE
// SAMPLER-STARVED effects (7/8-material terrain) read a 16-entry NEAR subset instead of the 48-entry
// arrays. The cascade the compiler emits for DynamicLightPos[dli] is a compare-select over EVERY array
// entry, so its cost per iteration scales with the ARRAY SIZE, and the loop runs to the count: 16 entries
// is ~3x cheaper per light and at most 16 iterations instead of 48 -- ~9x less per pixel in a lit city,
// where the 48-slot selection is always full (measured 2026-09-16: Sanguine ground on these variants
// cost ~19 ms per 1440p frame at 48 lights, the whole "dynamic lighting on" FPS drop on a mid-range GPU).
// The engine orders its selection nearest-first and publishes the first 16 under these semantics
// (SFShaderPacket::MAX_DYNAMIC_LIGHTS_NEAR -- keep MAX_DYNAMIC_LIGHTS_CONST equal to it). Separate names
// on purpose: the D3DX effect pool rejects one shared parameter declared with two array sizes, and
// roa_objlight.teq / the no-table fallback below keep the 48-wide pair. Against an OLDER DLL that never
// registers the Near semantics these stay zero -> this ground gets no dynamic light (graceful), never garbage.
// Also frees 64 of the 96 light constant registers on the variants that were at the ps_3_0 224 cap.
#define MAX_DYNAMIC_LIGHTS_CONST 16
const shared int    DynamicLightNearCount                          : REEnvDynamicLightNearCount;
const shared float4 DynamicLightNearPos[MAX_DYNAMIC_LIGHTS_CONST]   : REEnvDynamicLightNearPos;
const shared float4 DynamicLightNearColor[MAX_DYNAMIC_LIGHTS_CONST] : REEnvDynamicLightNearColor;
#define DL_LOOP_COUNT DynamicLightNearCount
#define DL_LOOP_MAX   MAX_DYNAMIC_LIGHTS_CONST
#define DL_POS(i)     DynamicLightNearPos[i]
#define DL_COLOR(i)   DynamicLightNearColor[i]
#else
// No table published (older DLL / DF_DYNLIGHT_TEX=0): the full 48-wide constant arrays, as before.
const shared float4 DynamicLightPos[MAX_DYNAMIC_LIGHTS]   : REEnvDynamicLightPos;
const shared float4 DynamicLightColor[MAX_DYNAMIC_LIGHTS] : REEnvDynamicLightColor;
#define DL_LOOP_COUNT DynamicLightCount
#define DL_LOOP_MAX   MAX_DYNAMIC_LIGHTS
#define DL_POS(i)     DynamicLightPos[i]
#define DL_COLOR(i)   DynamicLightColor[i]
#endif
#endif
#if DYNLIGHT_TEXTURE_TABLE
#define DL_LOOP_COUNT DynamicLightCount
#define DL_LOOP_MAX   MAX_DYNAMIC_LIGHTS
#endif
// #835: on D3D11 the light loop also stops at the array size. A ps_3_0 loop counter cannot pass 255, so on D3D9 a
// bad count ends there; SM5 has no such ceiling, and a bad count would spin the GPU until Windows resets the driver
// (TDR, "device removed"). The CPU already clamps the count to 0..48 (SFShaderPacket::setDynamicLights); this guards
// the GPU side. The engine defines DF_D3D11 for its SM5 compile only, so the D3D9 code compiles exactly as before.
#ifdef DF_D3D11
#define DL_LOOP_BOUND min(DL_LOOP_COUNT, DL_LOOP_MAX)
#else
#define DL_LOOP_BOUND DL_LOOP_COUNT
#endif

// #283 revisit -- live-tuning knobs, applied ON TOP of the engine-side per-light bake so overall brightness
// and warmth can be iterated with a shader reload instead of a DLL rebuild. Costs one constant mul per light.
//   DL_GAIN:   overall dynamic-light brightness multiplier (1.0 = current bake).
//   DL_WARMTH: -1 = cooler (toward blue) .. 0 = neutral .. +1 = warmer (toward orange).
#define DL_GAIN   1.0
#define DL_WARMTH 0.0
static const float3 DL_TINT = float3(1.0 + DL_WARMTH * 0.30, 1.0, 1.0 - DL_WARMTH * 0.40) * DL_GAIN;

// --- TIME-OF-DAY falloff for STATIC world lights (torches, hearths, braziers, lava) --------------
// A torch was exactly as bright at noon as at midnight, which reads wrong in both directions: washed
// out and pointless in daylight, and no sense of nightfall actually arriving. Scale static lights by
// how much daylight is currently landing on the scene.
//
// The measure is the one snowDayGain() already trusts: sun luminance x sun elevation, i.e. how much
// DIRECT light a flat up-facing surface receives right now. It falls to zero on its own as the sun
// sets -- no separate day/night flag to keep in sync -- and it inherits the engine's smooth sun/moon
// intensity crossfade, so dawn and dusk ease rather than step.
//
// NOTE: at night PLANET_LIGHTCOLOR_COMMON follows the engine's sun/moon handoff, so a bright moon
// dims torches very slightly. That is defensible (moonlit ground genuinely needs less torchlight) and
// DL_DAY_MIN bounds it either way.
//
//   DL_DAY_REF: daylight level treated as "full day". LOWER = lights fade earlier in the morning.
//               1.0 assumes PLANET_LIGHTCOLOR peaks near 1 at midday -- retune against a noon
//               screenshot if torches still read too strong at midday.
//   DL_DAY_MIN: fraction of a static light that SURVIVES at full midday. Deliberately NOT 0 -- a
//               visible flame throwing no light at all reads as broken art, and a torch should still
//               tint what it stands next to.
#define DL_DAY_REF  1.0
#define DL_DAY_MIN  0.30

// Forward loop over the nearest dynamic point lights; returns the DIRECT lighting to add on top of the base
// PBR result. N and Lo must be in VIEW space (terrain and objects both shade in view space), so each light's
// world-space direction is rotated by VIEW_MATRIX; positions are eye-relative (DynamicLightPos = lightWorld -
// worldEye, and (worldPos - EYE_POS) is the surface's eye-relative vector) so the camera-relative rendering
// offset cancels. count == 0 -> returns 0.
float3 accumulateDynamicLights(float3 albedo, float roughness, float3 N, float3 Lo, float3 worldPos, float skyVis) {
    // Time-of-day scale for STATIC world lights (see DL_DAY_REF / DL_DAY_MIN above).
    //
    // skyVis GATES it, and that gate is the whole reason this is safe. PLANET_LIGHTCOLOR_COMMON is a
    // GLOBAL value -- it knows nothing about being underground -- so dimming on daylight alone would
    // weaken a dungeon torch at midday, which is exactly backwards. skyVis is 1 under open sky and 0
    // under cover, so caves, interiors and anything under a roof keep full torchlight at every hour
    // while an outdoor torch fades as the sun comes up.
    //
    // Hoisted out of the loop: it is per-pixel, not per-light.
    float dayLuma   = dot(PLANET_LIGHTCOLOR_COMMON.rgb, float3(0.299, 0.587, 0.114));
    float cosSunUp  = saturate(-PLANET_LIGHTDIR_COMMON.y);   // dir points sun -> scene, so negate for elevation
    float daylight  = saturate((dayLuma * cosSunUp) / DL_DAY_REF) * saturate(skyVis);
    float staticTod = lerp(1.0, DL_DAY_MIN, daylight);
    // #283 perf: N and Lo arrive in VIEW space. Rotate them to eye-relative WORLD space ONCE here
    // (view->world = mul((float3x3)VIEW_MATRIX, v), the inverse of the world->view mul(v,M)) so the per-light
    // loop needs NO per-light matrix rotation -- DynamicLightPos is already eye-relative world. Dot products are
    // rotation-invariant, so the lit result is identical to rotating each light into view space (the old line 278).
    float3 N_w  = mul((float3x3)VIEW_MATRIX, N);
    float3 Lo_w = mul((float3x3)VIEW_MATRIX, Lo);
    float cosLo = max(0.0, dot(N_w, Lo_w));
    float3 F0 = DEFAULT_F0;
    float3 directLighting = 0.0;

    // Eye-relative surface position is the same for every light -- hoist it out of the loop.
    float3 surfRel = worldPos - EYE_POS.xyz;

    // [loop] forces real ps_3_0 dynamic flow control. WITHOUT it, fxc (OPT_LEVEL3) unrolls this
    // MAX_DYNAMIC_LIGHTS(32)-bounded full-PBR body 32x into ~79 object effects + terrain, which made
    // every "Reloading all effects" pass take ~6.5 min (3x at world-entry => ~20 min => client timeout).
    // DL_LOOP_COUNT / DL_POS / DL_COLOR resolve to the 48-wide arrays, the 16-entry NEAR subset (sampler-starved
    // effects) or the table, per the declarations block above.
    [loop] for (int dli = 0; dli < DL_LOOP_BOUND; ++dli) {
#if DYNLIGHT_TEXTURE_TABLE
        // texel centre of light dli on a MAX_DYNAMIC_LIGHTS x 2 texture: row 0 (v = 0.25) = pos, row 1 (v = 0.75) = colour
        float  lu = (dli + 0.5) * (1.0 / MAX_DYNAMIC_LIGHTS);
        float4 lp = tex2Dlod(DynamicLightTable, float4(lu, 0.25, 0.0, 0.0));
#else
        // Whole float4 read ONCE. Reading .xyz and .w through the index separately made the compiler emit one
        // select cascade per component group (four per light); one read per array halves that.
        float4 lp = DL_POS(dli);
#endif
        float3 dWorld = lp.xyz - surfRel;                       // eye-relative world light vector
        // #283 perf: cull on distance with a single rsqrt (no length()) BEFORE any BRDF work, and reuse it for
        // the normalized light direction. lp.w is 1/range (precomputed) so attenuation is one mul.
        float d2 = dot(dWorld, dWorld);
        float invLen = rsqrt(max(d2, 1e-8));
        float distLight = d2 * invLen;                          // == length(dWorld)
        float atten = saturate(1.0 - distLight * lp.w);
        atten = atten * atten;
        if (atten <= 0.0)
            continue;

#if DYNLIGHT_TEXTURE_TABLE
        float4 lc = tex2Dlod(DynamicLightTable, float4(lu, 0.75, 0.0, 0.0));   // only paid for lights in range
#else
        float4 lc = DL_COLOR(dli);
#endif
        float3 LiP = dWorld * invLen;                           // normalized world light dir (no per-light matrix mul)
        float3 LhP = normalize(LiP + Lo_w);
#ifdef DOUBLESIDED
        float cosLiP = abs(dot(N_w, LiP));
#else
        float cosLiP = max(0.0, dot(N_w, LiP));
#endif
        float cosLhP = max(0.0, dot(N_w, LhP));

        float3 FP = fresnelSchlick(F0, max(0.0, dot(LhP, Lo_w)));
        float DP = ndfGGX(cosLhP, roughness);
        float GP = gaSchlickGGX(cosLiP, cosLo, roughness);

        float3 diffuseBRDFP = (1.0 - FP) * albedo;
        float3 specularBRDFP = (FP * DP * GP) / max(Epsilon, 4.0 * cosLiP * cosLo);

        // lc.rgb (DynamicLightColor) is already normalised + warm-biased + intensity + boost (done once per
        // light engine-side); DL_TINT folds in the loose-shader gain/warmth knobs above.
        //
        // lc.a carries the light CATEGORY from the engine: 1 = WORLD light, 0 = spell/effect. Only world
        // lights follow the clock -- a fireball at midday must still read as a fireball.
        //
        // The alpha was WIDENED engine-side (native branch dynlight-tod-categories). It used to mean
        // "static torch", a sentinel set only by the prop-streaming torch factory, so world lights placed
        // by gamelogic never dimmed at all -- field report: "the brightness is not synchronized across
        // lights, it only works on some". This shader is forward-compatible either way: against an OLD
        // client DLL the falloff still works, it simply covers fewer lights.
        float todScale = lerp(1.0, staticTod, lc.a);
        float3 radianceP = lc.rgb * DL_TINT * (atten * todScale);
        directLighting += (diffuseBRDFP + specularBRDFP) * radianceP * cosLiP;
    }

    return directLighting;
}

// Terrain helper: base PBR (sun + ambient) plus the dynamic point lights.
float4 LightingPBRTerrain(float3 albedo, float roughness, float3 N, float3 Li, float3 Lo, float ao, float3 worldPos, float snowBlend) {
    // PERMANENT-SNOW TERRAIN. snowBlend is the WEATHER snow coverage: the caller leaves it 0 unless
    // REEnvSnowAmount > 0, so a zone whose terrain MATERIAL is already snow/ice got none of the snow
    // treatment below -- no hue neutralization, no day-gain, no highlight ceiling. A white albedo with
    // no neutralization simply multiplies the light, so at dusk the ground took the sky's colour and
    // went red while snow-textured OBJECTS beside it stayed white (field report). Recover the same
    // "this surface is snow" signal from the albedo itself: bright AND desaturated. Warm sand and
    // coloured rock carry saturation and are untouched; the weather path is unchanged because the
    // two are combined with max().
    float snowAlbMax = max(albedo.r, max(albedo.g, albedo.b));
    float snowAlbMin = min(albedo.r, min(albedo.g, albedo.b));
    float snowAlbSat = (snowAlbMax - snowAlbMin) / max(snowAlbMax, 0.004);
    // Wide, soft ramps on BOTH terms: the first version used narrow ones (0.25 luma / 0.18 sat),
    // which classified each texel almost binary snow-or-not and made the boundary hard.
    // Saturation gate 0.40 -> 0.50: snow ART is rarely pure white (a blue-white snow texture carries
    // ~0.15 saturation), and at 0.40 such a texture scored only ~0.6 on the mask -- after the assist
    // below that left more than half the sky cast in place, which is why snow still went blue at
    // night and orange at dusk. Pale SAND still scores low (higher saturation AND lower brightness):
    // ~0.17 vs snow ~0.70, so it keeps its sunset colour.
    float snowyAlbedo = saturate((snowAlbMax - 0.50) / 0.35) * saturate(1.0 - snowAlbSat / 0.50);
    // HUE ONLY. Feeding this into snowBlend drove the day-gain and highlight ceiling too -- both
    // change LEVEL, and a per-pixel albedo mask driving a level change made the ground read as a
    // white/red patchwork wherever snow met dirt (field report: "a bit funky"). The weather term
    // keeps its own coverage for the level rules; only the neutralization below uses this.
    // The albedo-derived term is now a light-touch ASSIST (x0.45), not a bleach. Full-strength
    // neutralization pushed lit snow to its own luminance grey, which reads DARKER than the warm
    // snow on objects beside it (Helmholtz-Kohlrausch: a saturated colour looks brighter than the
    // grey of equal luma) -- field report: "objects correctly reflect the light, terrain snow is
    // just too dark". With the sky tint weakened at source above, terrain no longer needs bleaching
    // to stay believable; it only needs the extremes taken off. Weather snow keeps its full strength.
    // 0.60 -> 0.85. The assist was held low while neutralization was the ONLY tool, because
    // desaturating alone dulls the surface. SNOW_POP_GAIN now carries the level, so the hue side can
    // run near full strength without the grey/dark look that forced it down in the first place.
    float snowHueLook = max(snowBlend, snowyAlbedo * 0.85);
    // #296 C2: pass worldPos so LightingPBR can scale sun+ambient by sky visibility; the dynamic point
    // lights below are added ON TOP and are never scaled (torches still light caves).
    // #296 playtest: terrain explicitly passes CAVE_AMBIENT_FLOOR (the darker floor) so it does NOT
    // inherit the brighter CAVE_AMBIENT_FLOOR_OBJECT that objects pass into this same shared function.
    //
    // Sky visibility is computed ONCE here and threaded into both consumers. It is a 3x3 PCF of the
    // occlusion map (9 tex2Dlod taps) and terrain used to pay for it twice with the identical argument:
    // once inside LightingPBR and again for the dusk floor below. Identical value, so this is a pure
    // saving with no visual change.
    float skyVis = computeSkyVis(worldPos);
    float4 baseCol = LightingPBR(albedo, roughness, N, Li, Lo, ao, worldPos, CAVE_AMBIENT_FLOOR, skyVis);
    // skyVis threaded in (not recomputed): it gates the time-of-day falloff on static lights, and
    // terrain already paid for this exact value on the line above.
    baseCol.rgb += accumulateDynamicLights(albedo, roughness, N, Lo, worldPos, skyVis);
    // Minimum readable terrain light. Under cover (skyVis 0) the sun term is correctly killed,
    // which leaves covered terrain with ambient*CAVE_AMBIENT_FLOOR only -- and dungeon/night
    // ambient is ~zero, so terrain under any overhang rendered VOID black while objects stayed
    // readable on their brighter floor + working #283 dynamic lights (the terrain-side dynamic
    // light FEED is the still-unbuilt setDynamicLights hook -- this floor is the stopgap until
    // that lands). Albedo-scaled so it reads as dim ground, not fog; no-op anywhere the real
    // lighting already exceeds it (all normal outdoor cases). TERRAIN_MIN_LIGHT defined at file
    // scope above (legacy d3dx9 preprocessor).
    baseCol.rgb = max(baseCol.rgb, albedo * TERRAIN_MIN_LIGHT);
    // Twilight floor (dusk-black-terrain fix): during the sunset->night env lerp the directional
    // term dies (sun crossing the horizon toward the night config) while ambient lerps down --
    // open flat ground went near-black under a visibly bright sunset sky, then BRIGHTENED when
    // the night moon-light arrived. Under open sky, ground can never be darker than the sky
    // itself implies. Gated by skyVis so caves keep their darkness; self-disabling at night
    // (dark sky) and in daytime (real lighting exceeds it). Reuses the skyVis computed once at the
    // top of this function -- it was previously recomputed here, described as "cheap", which it is
    // not: computeSkyVis is 9 dependent tex2Dlod taps, so terrain was paying up to 18 per pixel.
    //
    // Time-of-day snow normalization (see snowDayGain above) -- applied BEFORE the twilight floor,
    // on purpose. It used to sit after it: at low sun the floor first lifted a full-snow pixel to
    // 0.83*fogLuma, then the gain (computed from the UN-floored sun+ambient reference, clamped at
    // 1.7x) multiplied that floored value again -- two lifts for one shortfall. Numerically
    // simulated over every weather preset: open flat snow held ~0.55-0.70 while the sun was up,
    // then jumped to 0.84-1.0 as it dropped (clearday_02_day 0.84, clearday_01 sunrise/sunset
    // 0.94, central_clear_day 1.0 = clipped) -- the "sun position turns the snow blinding white,
    // no surface detail" report. Gain first, floor second: the floor now sees the normalized level
    // and only tops it up when sun+ambient genuinely fall short, so low-sun snow lands at 0.6-0.7
    // like the rest of the day and agrees with object snow (same gain, no terrain floor). Every
    // step between here and the old position is homogeneous in rgb (luminance-only floor, hue
    // guard, tint neutralization, SNOW_POP_GAIN), so moving this uniform scalar changes nothing
    // else; bare ground (snowBlend 0) is bit-identical.
    baseCol.rgb *= lerp(1.0, snowDayGain(), SNOW_NORM_STRENGTH * snowBlend);
    float duskSkyVis = skyVis;
    float duskFogLuma = dot(FOG_COLOR.rgb, float3(0.299, 0.587, 0.114));
    // LUMINANCE-ONLY floor (playtest round 7, the final form): every colour-carrying floor
    // variant produced hue artifacts -- fog-tinted (grey/orange patchwork), then hue-matched
    // ambient colour, where the COMPONENT-WISE max() of warm real lighting and a cool floor
    // fabricated PURPLE (R from one source, B from the other). The floor now carries NO colour
    // at all: it scales the already-lit pixel UP to the sky-implied minimum luminance, so the
    // hue is always the real lighting's own and channel mixing is impossible by construction.
    // Snow floors brighter (real snow scatters skylight; dusk snow must stay near the top of
    // the scene's brightness); bare ground keeps the subtler tuned level.
    float duskTargetLuma = duskFogLuma * (0.55 + 0.45 * snowBlend) * duskSkyVis;
    float duskAlbedoLuma = dot(albedo, float3(0.299, 0.587, 0.114));
    // Partial-snow pixels floor toward FULL-snow albedo luminance (0.83 = luma(SNOW_ALBEDO)),
    // halfway by coverage: without this the albedo-luma x snow-boost compounding made the
    // full-vs-partial snow brightness split harsh at the dusk trough (sim: ratio 1.64 -> 1.49;
    // the liked daytime reference is 1.35).
    float duskEffAlbLuma = lerp(duskAlbedoLuma, 0.83, 0.5 * snowBlend);
    float duskLitLuma = dot(baseCol.rgb, float3(0.299, 0.587, 0.114));
    float duskTargetPix = duskEffAlbLuma * duskTargetLuma;
    baseCol.rgb *= max(duskLitLuma, duskTargetPix) / max(duskLitLuma, 0.004);
    // HUE GUARD (see TERRAIN_DUSK_HUE_GUARD above). The luminance-only floor deliberately keeps
    // "the real lighting's own hue" -- correct in daylight, but through the dawn/dusk sky window
    // the surviving light is near-monochrome sun orange, and boosting a hue-pure residue up to
    // the floor luminance painted the whole ground the LIGHT's colour (green grass -> brown =
    // reads as dirt). Steer the floor-dominated fraction toward the pixel's OWN albedo hue at
    // the same luminance. This is NOT the abandoned colour-carrying floor of playtest round 7:
    // no foreign hue and no component-wise max is involved -- the hue target is this pixel's own
    // albedo, applied by lerp, so channel mixing cannot fabricate a third colour. floorShare is
    // 0 whenever real lighting meets the floor on its own, so day/night away from the window is
    // bit-identical.
    float floorShare = saturate(1.0 - duskLitLuma / max(duskTargetPix, 0.004));
    float3 duskAlbedoHue = albedo / max(duskAlbedoLuma, 0.004);
    float duskFinalLuma = dot(baseCol.rgb, float3(0.299, 0.587, 0.114));
    baseCol.rgb = lerp(baseCol.rgb, duskAlbedoHue * duskFinalLuma, floorShare * TERRAIN_DUSK_HUE_GUARD);
    // Snow neutralizes the LIGHT's tint (reference look: snow stays near-white at every hour).
    // 0.5 was TOO WEAK (numerically simulated: sunset snow still (0.73,0.53,0.44) = clearly
    // orange, night (0.19,0.21,0.54) = clearly blue). 0.85 with a steep coverage curve lands
    // sunset at (0.62,0.56,0.54) and night at (0.23,0.23,0.33) -- near-white with only a trace
    // of the scene's cast. Brightness still follows the day cycle; bare ground keeps full colour.
    float snowLitLuma = dot(baseCol.rgb, float3(0.299, 0.587, 0.114));
    // 0.85 -> 0.90 (playtest with the day-gain in place): the 15% residual scene hue still read as a
    // warm/brown cast at some hours next to the clean reference look. Keep < 1.0 so snow never goes sterile.
    baseCol.rgb = lerp(baseCol.rgb, float3(snowLitLuma, snowLitLuma, snowLitLuma), 0.90 * saturate(snowHueLook * 1.3));
    // MAKE THE WHITE POP. Permanently-snowy terrain never receives the weather path's day-gain
    // (that stays keyed to snowBlend on purpose -- a strong per-pixel level change bands), so its
    // snow sat at whatever the ambient handed it and read dull next to object snow. Lift it with
    // the SOFT albedo mask and a bounded gain, then let the SNOW_CEIL knee below roll the top off
    // so a lifted highlight compresses instead of clipping to flat white. Gentle + soft-masked is
    // what keeps this from banding the way the first (binary-mask, full day-gain) attempt did.
    baseCol.rgb *= lerp(1.0, SNOW_POP_GAIN, saturate(snowyAlbedo));
    // (the time-of-day snowDayGain normalization now runs above the twilight floor -- see there)
    // Peak-sun SOFT CEILING: at the brightest hours lit snow exceeded 1.0 and CLIPPED to pure flat white
    // ("blinding + detail lost at midday") -- clipping discards the tonal ground pattern outright, and the
    // lit-vs-shadow step it creates makes the CSM shadow blocks read even harsher. Compress luminance above
    // SNOW_CEIL with a soft knee instead: ordering (= detail) survives, the level tops out just under white.
    // Snow-scoped via snowBlend; bare ground keeps the engine's normal response.
    float ceilLuma = dot(baseCol.rgb, float3(0.299, 0.587, 0.114));
    if (ceilLuma > SNOW_CEIL) {
        float ceilComp = SNOW_CEIL + (ceilLuma - SNOW_CEIL) / (1.0 + 4.0 * (ceilLuma - SNOW_CEIL));
        baseCol.rgb *= lerp(1.0, ceilComp / ceilLuma, snowHueLook);
    }
    return baseCol;
}
#endif

// Takes a PRECOMPUTED sky visibility, mirroring the LightingPBR pair above. roa_1pshader now needs
// skyVis for the dynamic-light time-of-day gate as well, so it computes the value ONCE and hands it to
// both; without this form a metal object would pay for two 3x3 PCF occlusion lookups (18 dependent
// tex2Dlod taps) per pixel. The convenience overload below keeps the original 8-arg call working.
float4 LightingPBRMetal(float3 albedo, float roughness, float metalness, float3 N, float3 Li, float3 Lo, float ao, float3 worldPosRel, float skyVis) {
	//float3 Lo = toEye;
	//float3 N = normal;
	// #296 C2: sky visibility (1 = open sky, 0 = fully covered) for cave sun/ambient scaling.
	// #296: computeSkyVis also fades toward 1 with distance (kills far-field window-edge flicker).
	// Finding 1: N is view-space (roa_1pshader.teq objects); world up component for hemispheric ambient.
	float worldNy = mul((float3x3)VIEW_MATRIX, N).y;
	// Angle between surface normal and outgoing light direction.
	float cosLo = max(0.0, dot(N, Lo));

	// Fresnel reflectance at normal incidence (for metals use albedo color).
	float3 F0 = lerp(DEFAULT_F0, albedo, metalness);

	// TODO: process here multiple lights
	
	//float3 Li = toLight;
	//float3 Lradiance = PLANET_LIGHTCOLOR_COMMON.rgb;
	
	float3 directLighting = 0.0;

		// Half-vector between Li and Lo.
		float3 Lh = normalize(Li + Lo);
		// Calculate angles between surface normal and various light vectors.
#ifdef DOUBLESIDED
		float cosLi = abs(dot(N, Li));
#else
		float cosLi = max(0.0, dot(N, Li));
#endif
		float cosLh = max(0.0, dot(N, Lh));
		float glow = 0;
#ifdef SPEC_GLOW
		glow = pow(abs(dot(N, Lh)),36)+0.01;
#endif

		// Calculate Fresnel term for direct lighting. 
		float3 F  = fresnelSchlick(F0, max(0.0, dot(Lh, Lo)));
		// Calculate normal distribution for specular BRDF.
		float D = ndfGGX(cosLh, roughness);
		// Calculate geometric attenuation for specular BRDF.
		float G = gaSchlickGGX(cosLi, cosLo, roughness);

		// Diffuse scattering happens due to light being refracted multiple times by a dielectric medium.
		// Metals on the other hand either reflect or absorb energy, so diffuse contribution is always zero.
		// To be energy conserving we must scale diffuse BRDF contribution based on Fresnel factor & metalness.
		float3 kd = lerp(float3(1, 1, 1) - F, float3(0, 0, 0), metalness);

		// Lambert diffuse BRDF.
		// We don't scale by 1/PI for lighting & material units to be more convenient.
		// See: https://seblagarde.wordpress.com/2012/01/08/pi-or-not-to-pi-in-game-lighting-equation/
		float3 diffuseBRDF = kd * albedo;
		//(1.0-F)*(1.0-metalness)

		// Cook-Torrance specular microfacet BRDF.
		float3 specularBRDF = (F * D * G) / max(Epsilon, 4.0 * cosLi * cosLo);

		// Total contribution for this light. #296 C2: SUN term scaled by skyVis so metal darkens indoors.
		directLighting += (diffuseBRDF + specularBRDF) * PLANET_LIGHTCOLOR_COMMON.rgb * cosLi * skyVis;
		
		// Ambient lighting (IBL).
		
		float3 ambientLighting=0;
		
		// otherwise scale with up vector
		//float3 irradiance = ATMOSPHERE_AMBIENT.rgb;

		// Calculate Fresnel term for ambient lighting.
		// Since we use pre-filtered cubemap(s) and irradiance is coming from many directions
		// use cosLo instead of angle with light's half-vector (cosLh above).
		// See: https://seblagarde.wordpress.com/2011/08/17/hello-world/
		float3 Fa = fresnelSchlickRoughness(F0, cosLo, roughness);

		// Get diffuse contribution factor (as with direct lighting).
		float3 kda = lerp(1.0 - Fa, 0.0, metalness);

		// Irradiance map contains exitant radiance assuming Lambertian BRDF, no need to scale by 1/PI here either.
		// Finding 1: hemispheric ambient (sky above, darker ground bounce below) instead of flat.
		#if defined(SKIN_REFLECT)
			float3 diffuseIBL = albedo * hemisphericAmbient(sqrt(ATMOSPHERE_AMBIENT.rgb), worldNy);
		#else
			float3 diffuseIBL = albedo * hemisphericAmbient(ATMOSPHERE_AMBIENT.rgb, worldNy);
		#endif

		ambientLighting = diffuseIBL ;

#if defined(ENV_MAP_REFLECT) || defined(SKIN_REFLECT) || defined(AMBIENT_SPEC_ENV)
		// sample env map here if enabled
		// Specular reflection vector.
		float3 Lr = 2.0 * cosLo * N - Lo;

#ifdef SPEC_GLOW
		//glow = pow(abs(dot(Li, Lr)),36)+0.1;
#endif

		//float3 specularIrradiance = specularTexture.SampleLevel(defaultSampler, Lr, roughness * specularTextureLevels).rgb;

		#if defined(SKIN_REFLECT)
			float3 specularIrradiance = texCUBE(OilSampler, Lr)*roughness*0.15;
			#ifdef GAMMA
				//specularIrradiance *= specularIrradiance;
			#endif
		#else
			// Finding 3: mip-blur by roughness; finding 5: also taken without an explicit env
			// map (AMBIENT_SPEC_ENV from roa_1pshader.teq) -- see LightingPBR above.
			float3 specularIrradiance = texCUBElod(Environment_Sampler, float4(Lr, roughness * ENV_MIP_COUNT));
		#endif

		// Split-sum approximation factors for Cook-Torrance specular BRDF.
		//float2 specularBRDF = specularBRDF_LUT.Sample(spBRDF_Sampler, float2(cosLo, roughness)).rg;

		// Total specular IBL contribution.
		// Finding 4: Fa replaces constant F0 -> reflection strengthens toward the silhouette.
		// envSceneLight: dim the static day-sky cubemap to the scene's actual light level.
		float3 specularIBL = Fa * specularIrradiance * envSceneLight();

		// Total ambient lighting contribution.
		// Finding 2: apply kda (was computed then discarded) -- at metalness=1 the dielectric
		// ambient diffuse drops out and the env reflection carries the ambient instead. This is
		// the "dark dyes wash toward grey" root cause. With finding 5 (AMBIENT_SPEC_ENV) every
		// object metal takes this branch, so the non-env diffuseIBL fallback above is
		// effectively dead for objects (kept for safety/terrain).
		ambientLighting = diffuseIBL * kda + specularIBL;
#endif

	// #296 C2/playtest: scale SKY-AMBIENT (diffuse sky + env reflection) toward the OBJECT cave floor when
	// covered -- LightingPBRMetal is only called by objects (roa_1pshader.teq), never by terrain.
	ambientLighting *= lerp(CAVE_AMBIENT_FLOOR_OBJECT, 1.0, skyVis);

	// Final fragment color.
	return float4(directLighting + ambientLighting * ao, glow);
}

// Convenience overload: computes sky visibility itself, for callers that do not already have it.
float4 LightingPBRMetal(float3 albedo, float roughness, float metalness, float3 N, float3 Li, float3 Lo, float ao, float3 worldPosRel) {
	return LightingPBRMetal(albedo, roughness, metalness, N, Li, Lo, ao, worldPosRel, computeSkyVis(worldPosRel));
}

// (LightingPBRMetalEnvScaled was deleted here: the dragon-armor dye hack -- an env-reflection
// damp + sun-glint boost -- existed to fight the grey wash caused by the kda ambient bug above.
// With kda applied, dragon armor lights through the standard LightingPBRMetal.)

float3 CalcDirectional(float3 Normal, float3 DirToLight, float3 ToEye, const float3 specColor, float specExp) {

	float3 DirLightColor = PLANET_LIGHTCOLOR_COMMON.rgb;
	// light color to linear space too (should already be so set in the engine, so no need to calculate here)
	//DirLightColor *= DirLightColor;
	
	// diffuse
	float NDotL = dot(DirToLight, Normal);
	float3 lightColor = DirLightColor.rgb * saturate(NDotL);

	// specular
	float3 HalfWay = normalize(ToEye + DirToLight);
	float NDotH = saturate(dot(HalfWay, Normal));
	lightColor +=  DirLightColor.rgb * pow(NDotH, max( specExp,0.00001f)) * specColor.rgb;
	return lightColor;
}

// calculates a single directional light in world space
// used when no normal map
float3 CalcDirectionalWorldSpace(float3 worldPosition, float3 Normal, const float3 specColor, const float specExp ) {
	float3 DirToLight = -PLANET_LIGHTDIR_COMMON;
	float3 ToEye = EYE_POS.xyz - worldPosition;
	ToEye = normalize(ToEye);
	return CalcDirectional(Normal, DirToLight, ToEye, specColor, specExp);
}

float LambertWorldSpace(float3 worldNormal) {
	return Lambert(worldNormal, -PLANET_LIGHTDIR_COMMON);
}

float3 SpecularBlinnPhongWorldSpace(float3 worldNormal, float3 worldPosition, float specExp) {
	return SpecularBlinnPhong(worldNormal, -PLANET_LIGHTDIR_COMMON, normalize(WORLD_EYE_POS.xyz - worldPosition), specExp);
}

// Decode RGBM HDR lightmap
float3 RGBMDecode( float4 rgbm ) {
  return 8.0 * rgbm.rgb * rgbm.a;
}

// Decode DXT5_NM Normal map
float3 DXT5NMDecode(float4 normPacked) {
   float3 norm = float3( (normPacked.a * 2.0 - 1.0), -(normPacked.g * 2.0 - 1.0), 0 );
   norm.z = sqrt( 1 - norm.x * norm.x - norm.y * norm.y );
   return norm;
}

half3 UnpackScaleNormal(half4 normPacked, half bumpScale) {
	half3 norm = float3( (normPacked.a * 2.0 - 1.0), (normPacked.g * 2.0 - 1.0), 0 ) * bumpScale;
	norm.z = sqrt( 1 - saturate(dot(norm.xy, norm.xy) ));
	return norm;
}

// variants of the decode funtion depending on the coordinate system
float3 DXT5NMDecodeDF(float4 normPacked) {
   float3 norm = float3( (normPacked.a * 2.0 - 1.0), -(normPacked.g * 2.0 - 1.0 ), 0);
   norm.z = sqrt( 1 - norm.x * norm.x - norm.y * norm.y );
   return norm;
}

float3x3 CreateTBNMatrix(float3 normal, float4 tangent) {
	float3 T = tangent.xyz;
	//T *= -1 * ( abs(tangent.w ) );
	//tangent.w = 0;
	
    T = normalize(T - normal * dot(normal, T));
    // Create the Bitangent (tangent.w contains handedness)
	// apply sign from the optional w component of the tangent
    float3 bitangent = cross(normal, T) * (sign((tangent.w)+0.0001));
	
    // TBN matrix
    return float3x3(T, bitangent, normal);
}
#endif

// world position calculation
struct AnimVertex {
	float4 Position;
#if !defined(DEPTHONLY)
	float3 Normal;
#ifdef NORMALMAP
// also need to animate the tangent
	float4 Tangent;
#endif
#endif
#ifdef ANIMATE_WORLD
// animate in world position, should be filled by the animating function
	float4 WorldPosition;
#if !defined(DEPTHONLY)
	float3 WorldNormal;
#endif	
#endif
};

AnimVertex rotateY(AnimVertex In, float RotAngle) {
	float Angle = TOTAL_TIME*RotAngle;

     AnimVertex Out = (AnimVertex)0;
	 
     float cosA = cos(Angle);
     float sinA = sin(Angle);
	 float3x3 rotMat = { cosA, 0, sinA,
						0, 1, 0,
						-sinA, 0, cosA
						};
	 Out.Position = float4(mul(In.Position.xyz, rotMat),1);
	 Out.Normal  = mul(In.Normal, rotMat);
     //Out.Position.x = In.Position.x * cosA - In.Position.z * sinA;
     //Out.Position.y = In.Position.y;
     //Out.Position.z = In.Position.x * sinA + In.Position.z * cosA;
	 
     #ifdef NORMALMAP
		Out.Tangent.xyz  = mul(In.Tangent.xyz, rotMat);
	 #endif
     return Out;  
}

#ifdef ANIMATE_CW
AnimVertex animateCW(AnimVertex In) {
	return rotateY(In, PROP_SHADER_ROTATE_CW);
}
#endif

#ifdef ANIMATE_CCW
AnimVertex animateCCW(AnimVertex In) {
	return rotateY(In, PROP_SHADER_ROTATE_CCW); 
}
#endif


#ifdef ANIMATE_SAIL
AnimVertex animateSail(AnimVertex Input, float4 Diff) {
	
	AnimVertex Out = Input;
	Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)WORLD_MATRIX));
    Out.WorldPosition.xyz = mul(Input.Position,WORLD_MATRIX).xyz;
	Out.WorldPosition.w = 1;
	
	float WaveFactor = 1.0f - Diff.r;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float3 WP = getObjectMatrixSummary();
	float OtherOffset = frac(WP.x) + frac(WP.y) + frac(WP.z);

	float Dot = abs(dot(WIND_DIR,Out.WorldNormal));
	
	Out.WorldPosition.xyz += Out.WorldNormal * sin((TOTAL_TIME * VertexOffset * 0.3f) + OtherOffset ) * WaveFactor * 3.0f * Dot * WIND_SPEED;	
	
	/*
	AnimVertex Out;
	Out.Position = Input.Position;
	
	float3 TempPos = Input.Position;
	//Wave it along the normal	
	float WaveFactor = 1.0f - Diff.x;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	
	float SinVal  = sin((TOTAL_TIME * 10.0f * WIND_SPEED)  + VertexOffset );
	
	TempPos += Input.Normal * SinVal * WaveFactor * 0.5f;
	
	float3 FracOffset = normalize(frac(Input.Position));

    Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)WORLD_MATRIX));
    Out.WorldPosition = mul(float4(TempPos,1.0f),WORLD_MATRIX);
	
	Out.WorldNormal += SinVal * (FracOffset * 0.15f);
	Out.WorldNormal = normalize(Out.WorldNormal);
	*/

#ifdef NORMALMAP
// TODO: how to offset the animated tangent, need to rotate it?
// wouldn't it then make sense to construct a rotation matrix, and transform
// both the normal and tangent with it?
	Out.Tangent = Input.Tangent;
#endif
	return Out;
	
}

// #423: *Instanced variants take the per-instance world matrix (stream 1) instead of the object
// block. Per-object values are derived as the instanced casters derive them: phase =
// SFMatrixNonTranslationSummary(InstWorld)*10 (bit-identical to the engine's), matrix summary =
// SFMatrixNonTranslationSummary(InstWorld), translation = InstWorld[3].xyz; bounds stay on the
// block because a draw group shares one mesh. The tree helpers add the wind offset in WORLD space
// with the world WIND_DIR: for a rigid transform R, R*(f*(R^-1*W)) == f*W, so
// animateTreeVerticalInstanced matches the plain path exactly, while animateWindInstanced changes
// the sway of yaw-rotated pines to the true wind direction (the plain path adds a world direction
// to an object-space position) and thereby agrees with the instanced caster. Accepted 2026-09-19.
//
// Each variant is compiled only under ANIMATE_WORLD_INSTANCED, which both prop masters define next
// to ANIMATE_WORLD and ahead of this include: without ANIMATE_WORLD the AnimVertex struct above has
// no WorldPosition / WorldNormal member, so an unguarded body would break the PLAIN path.
// animateHangBannerInstanced stays object-space and is gated on INSTANCED alone, matching the fork
// its caller takes.
#ifdef ANIMATE_WORLD_INSTANCED
AnimVertex animateSailInstanced(AnimVertex Input, float4 Diff, const SFMatrix InstWorld) {
	
	AnimVertex Out = Input;
	Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)InstWorld));
    Out.WorldPosition.xyz = mul(Input.Position,InstWorld).xyz;
	Out.WorldPosition.w = 1;
	
	float WaveFactor = 1.0f - Diff.r;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float3 WP = SFMatrixNonTranslationSummary(InstWorld);
	float OtherOffset = frac(WP.x) + frac(WP.y) + frac(WP.z);

	float Dot = abs(dot(WIND_DIR,Out.WorldNormal));
	
	Out.WorldPosition.xyz += Out.WorldNormal * sin((TOTAL_TIME * VertexOffset * 0.3f) + OtherOffset ) * WaveFactor * 3.0f * Dot * WIND_SPEED;	
	
	/*
	AnimVertex Out;
	Out.Position = Input.Position;
	
	float3 TempPos = Input.Position;
	//Wave it along the normal	
	float WaveFactor = 1.0f - Diff.x;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	
	float SinVal  = sin((TOTAL_TIME * 10.0f * WIND_SPEED)  + VertexOffset );
	
	TempPos += Input.Normal * SinVal * WaveFactor * 0.5f;
	
	float3 FracOffset = normalize(frac(Input.Position));

    Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)InstWorld));
    Out.WorldPosition = mul(float4(TempPos,1.0f),InstWorld);
	
	Out.WorldNormal += SinVal * (FracOffset * 0.15f);
	Out.WorldNormal = normalize(Out.WorldNormal);
	*/

#ifdef NORMALMAP
// TODO: how to offset the animated tangent, need to rotate it?
// wouldn't it then make sense to construct a rotation matrix, and transform
// both the normal and tangent with it?
	Out.Tangent = Input.Tangent;
#endif
	return Out;
	
}
#endif
#endif

#ifdef ANIMATE_SAIL_VERT
AnimVertex animateSailVertical(AnimVertex Input) {

// vertical sail animation, fix the top and bottom parts of it
	
	AnimVertex Out = Input;
	Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)WORLD_MATRIX));
    Out.WorldPosition.xyz = mul(Input.Position,WORLD_MATRIX);
	Out.WorldPosition.w = 1;
	
	// bring the y to 0 1 range
	float MaxY = getBBScale().y;
	float BW1 = (Input.Position.y-BBMin.y)/MaxY;
	
	//float MaxX = BBMax.x - BBMin.x;
	//float BW = (Input.Position.x-BBMin.x)/MaxX;
	
	float MaxZ = getBBScale().z;
	float BW2 = (Input.Position.z-BBMin.z)/MaxZ;
	
	float BW = BW1 * BW2;
	
	//float WaveFactor = 1.0f - Diff.r;
	float WaveFactor = BW; //pow(3,pow(-(BW*7-4),2));
	//WaveFactor *= WaveFactor;
	
	/*
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float3 WP = SFMatrixNonTranslationSummary(WORLD_MATRIX);
	float OtherOffset = frac(WP.x) + frac(WP.y) + frac(WP.z);

	float Dot = abs(dot(WIND_DIR,Out.WorldNormal));
	
	Out.WorldPosition.xyz += Out.WorldNormal * sin((TOTAL_TIME * VertexOffset * 0.3f) + OtherOffset ) * WaveFactor * 3.0f * Dot * WIND_SPEED;	
	*/
	
	float3 TempPos = Input.Position;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float SinVal  = sin((TOTAL_TIME * 10.0f * WIND_SPEED)  + VertexOffset );
	TempPos += Input.Normal * SinVal * WaveFactor * 0.5f;
	float3 FracOffset = normalize(frac(Input.Position));
    Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)WORLD_MATRIX));
    Out.WorldPosition = mul(float4(TempPos,1.0f),WORLD_MATRIX);
	Out.WorldNormal += SinVal * (FracOffset * 0.15f);
	Out.WorldNormal = normalize(Out.WorldNormal);
	

#ifdef NORMALMAP
// TODO: how to offset the animated tangent, need to rotate it?
// wouldn't it then make sense to construct a rotation matrix, and transform
// both the normal and tangent with it?
	Out.Tangent = Input.Tangent;
#endif
	return Out;
	
}

#ifdef ANIMATE_WORLD_INSTANCED
AnimVertex animateSailVerticalInstanced(AnimVertex Input, const SFMatrix InstWorld) {

// vertical sail animation, fix the top and bottom parts of it
	
	AnimVertex Out = Input;
	Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)InstWorld));
    Out.WorldPosition.xyz = mul(Input.Position,InstWorld);
	Out.WorldPosition.w = 1;
	
	// bring the y to 0 1 range
	float MaxY = getBBScale().y;
	float BW1 = (Input.Position.y-BBMin.y)/MaxY;
	
	//float MaxX = BBMax.x - BBMin.x;
	//float BW = (Input.Position.x-BBMin.x)/MaxX;
	
	float MaxZ = getBBScale().z;
	float BW2 = (Input.Position.z-BBMin.z)/MaxZ;
	
	float BW = BW1 * BW2;
	
	//float WaveFactor = 1.0f - Diff.r;
	float WaveFactor = BW; //pow(3,pow(-(BW*7-4),2));
	//WaveFactor *= WaveFactor;
	
	/*
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float3 WP = SFMatrixNonTranslationSummary(InstWorld);
	float OtherOffset = frac(WP.x) + frac(WP.y) + frac(WP.z);

	float Dot = abs(dot(WIND_DIR,Out.WorldNormal));
	
	Out.WorldPosition.xyz += Out.WorldNormal * sin((TOTAL_TIME * VertexOffset * 0.3f) + OtherOffset ) * WaveFactor * 3.0f * Dot * WIND_SPEED;	
	*/
	
	float3 TempPos = Input.Position;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float SinVal  = sin((TOTAL_TIME * 10.0f * WIND_SPEED)  + VertexOffset );
	TempPos += Input.Normal * SinVal * WaveFactor * 0.5f;
	float3 FracOffset = normalize(frac(Input.Position));
    Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)InstWorld));
    Out.WorldPosition = mul(float4(TempPos,1.0f),InstWorld);
	Out.WorldNormal += SinVal * (FracOffset * 0.15f);
	Out.WorldNormal = normalize(Out.WorldNormal);
	

#ifdef NORMALMAP
// TODO: how to offset the animated tangent, need to rotate it?
// wouldn't it then make sense to construct a rotation matrix, and transform
// both the normal and tangent with it?
	Out.Tangent = Input.Tangent;
#endif
	return Out;
	
}
#endif
#endif

#ifdef ANIMATE_TREE
#include "windswing.frag"

// calculate windswing on object space 
AnimVertex animateWind(AnimVertex Input, const float4 Diffuse) {
	AnimVertex Out;
	
	Out.Position = Input.Position;
	// TODO: animate tangent
#ifdef NORMALMAP
	Out.Tangent = Input.Tangent;
#endif
	
	float3 up = float3(0,1,0);

	//WindOutPut wind = CalculateWindPosObjectSpaceVP(Input.Position.xyz, up, Diff, Input.Normal);
	
	float MaxY = getBBScale().y;
	float BW = Input.Position.y-BBMin.y/MaxY;

	float Phase = getObjectPhase();

	float TempMult = SFGetPeriodicSinTimeValue(0.0f,0.051f,WIND_SPEED*WIND_SPEED,Phase) * BW;

	Out.Position = Input.Position;
	float3 Mult = (WIND_DIR*TempMult); 

	Out.Position.xyz += Mult;

	Out.Normal.x = Input.Normal.x + Mult.x*0.2f;
	Out.Normal.z = Input.Normal.z + Mult.z*0.2f;
	Out.Normal.y = Input.Normal.y;
	
	return Out;
}

#ifdef ANIMATE_WORLD_INSTANCED
AnimVertex animateWindInstanced(AnimVertex Input, const float4 Diffuse, const SFMatrix InstWorld) {
	AnimVertex Out;
	
	Out.Position = Input.Position;
	// TODO: animate tangent
#ifdef NORMALMAP
	Out.Tangent = Input.Tangent;
#endif
	
	float3 up = float3(0,1,0);

	//WindOutPut wind = CalculateWindPosObjectSpaceVP(Input.Position.xyz, up, Diff, Input.Normal);
	
	float MaxY = getBBScale().y;
	float BW = Input.Position.y-BBMin.y/MaxY;

	float Phase = (SFMatrixNonTranslationSummary(InstWorld) * 10.0f);

	float TempMult = SFGetPeriodicSinTimeValue(0.0f,0.051f,WIND_SPEED*WIND_SPEED,Phase) * BW;

	Out.Position = Input.Position;
	float3 Mult = (WIND_DIR*TempMult); 

	// #423: the world WIND_DIR offset is applied in WORLD space, after the instance transform.
	float4 wp = mul(Input.Position, InstWorld);
	Out.WorldPosition = float4(wp.xyz + Mult, 1.0f);

	Out.Normal.x = Input.Normal.x + Mult.x*0.2f;
	Out.Normal.z = Input.Normal.z + Mult.z*0.2f;
	Out.Normal.y = Input.Normal.y;
	Out.WorldNormal = normalize(mul(Out.Normal, (float3x3)InstWorld));
	
	return Out;
}
#endif
#endif

#ifdef ANIMATE_TREE_VERTICAL
#include "windswing.frag"

AnimVertex animateTreeVertical(AnimVertex Input) {
AnimVertex Out;
#if !defined(DEPTHONLY)
	// TODO: animate tangent
#ifdef NORMALMAP
	Out.Tangent = Input.Tangent;
#endif
#endif
	float MaxY = getBBScale().y;
	float BW = Input.Position.y-BBMin.y/MaxY;
  	float Phase = getObjectPhase();
	float TempMult = SFGetPeriodicSinTimeValue(0.0f,0.051f,WIND_SPEED*WIND_SPEED,Phase) * BW;
	float3 Mult = (WIND_DIR_OBJECTSPACE*TempMult); 
	
	Out.Position = Input.Position;
   Out.Position.xyz = Input.Position.xyz + (Mult);
#if !defined(DEPTHONLY)
   Out.Normal = normalize(Input.Normal + float3(Mult.x*0.2f,0,Mult.z*0.2f));
#endif
   
   return Out;
}

#ifdef ANIMATE_WORLD_INSTANCED
AnimVertex animateTreeVerticalInstanced(AnimVertex Input, const SFMatrix InstWorld) {
AnimVertex Out;
#if !defined(DEPTHONLY)
	// TODO: animate tangent
#ifdef NORMALMAP
	Out.Tangent = Input.Tangent;
#endif
#endif
	float MaxY = getBBScale().y;
	float BW = Input.Position.y-BBMin.y/MaxY;
  	float Phase = (SFMatrixNonTranslationSummary(InstWorld) * 10.0f);
	float TempMult = SFGetPeriodicSinTimeValue(0.0f,0.051f,WIND_SPEED*WIND_SPEED,Phase) * BW;
	float3 Mult = (WIND_DIR*TempMult); 
	
	Out.Position = Input.Position;
   // #423: the world WIND_DIR offset is applied in WORLD space, after the instance transform.
   float4 wp = mul(Input.Position, InstWorld);
   Out.WorldPosition = float4(wp.xyz + Mult, 1.0f);
#if !defined(DEPTHONLY)
   Out.Normal = normalize(Input.Normal + float3(Mult.x*0.2f,0,Mult.z*0.2f));
   Out.WorldNormal = normalize(mul(Out.Normal, (float3x3)InstWorld));
#endif
   
   return Out;
}
#endif
#endif

#ifdef ANIMATE_TENT
AnimVertex animateTent(AnimVertex Input, const float4 Diff) {
	AnimVertex Out = Input;
	Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)WORLD_MATRIX));
    Out.WorldPosition.xyz = mul(Input.Position,WORLD_MATRIX);
	Out.WorldPosition.w = 1;
	
	float WaveFactor = 1.0f - Diff.r;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float3 WP = getObjectMatrixSummary();
	float OtherOffset = frac(WP.x) + frac(WP.y) + frac(WP.z);

	float Dot = abs(dot(WIND_DIR,Out.WorldNormal));

	// TRAVELLING WAVE: time * speed + position * spatial frequency -- the house idiom (time.frag:20,
	// `TOTAL_TIME * Frequency + Phase`).
	//
	// This used to be `sin(TOTAL_TIME * VertexOffset * 0.3 + OtherOffset)`, which multiplies the clock by
	// the vertex's own OBJECT-SPACE POSITION -- i.e. it used position as the FREQUENCY. Every vertex then
	// oscillated at a different rate, and the phase difference between two neighbours grew without bound
	// as the session ran: for vertices half a metre apart the split passes a full turn after about a
	// minute of TOTAL_TIME, so the canvas stopped moving as a sheet and became per-vertex jitter of up to
	// three metres. That is why snow on an animated awning "cut in and out" instead of sitting on the
	// cloth (2026-09-17) -- the surface itself was incoherent, so no amount of work on the snow side could
	// have made the layer look attached. Same clock-misuse class as the rain/snow fillLines fixes.
	// Now: one coherent ripple travelling across the sheet, identical at any point in the session.
	const float TENT_WAVE_SPEED = 1.2f;   // radians/second -- close to the old mid-range flap rate
	const float TENT_WAVE_FREQ  = 0.9f;   // radians/metre  -- ~7m wavelength, about one billow per awning
	float Phase = TOTAL_TIME * TENT_WAVE_SPEED + VertexOffset * TENT_WAVE_FREQ + OtherOffset;

	// AMPLITUDE: 3.0 -> 0.4. WIND_SPEED defaults to 0.5 (SFGlobalWind.cpp:23), so the old constant gave a
	// billow of up to 1.5 METRES. That was survivable only while the wave was incoherent noise, where it
	// never read as a shape; as a coherent travelling wave, 1.5 m of amplitude over a ~7 m wavelength is a
	// deeply corrugated sheet whose own slope (A * k * sqrt(3) = 2.3) pins the normal at the clamp below
	// and sends a hard bright/dark band travelling along the cloth -- reported as "a dark patch moving and
	// a snow patch following". 0.4 gives ~0.2 m at default wind: a cloth ripple rather than a sail luffing,
	// and a surface slope (~0.31, about 17 degrees) that shades as a gentle undulation.
	// Tuning: this and TENT_WAVE_FREQ set how corrugated the sheet is; TENT_WAVE_SPEED only sets how fast
	// the ripple travels and costs nothing visually.
	float Amplitude = WaveFactor * 0.4f * Dot * WIND_SPEED;
	Out.WorldPosition.xyz += Out.WorldNormal * (sin(Phase) * Amplitude);

	// The normal is DELIBERATELY left at its rest value -- do not "fix" this by bending it to follow the
	// billow (2026-09-17, tried and reverted).
	//
	// Making the normal track the deformation is textbook-correct: the displacement is a height field
	// along the normal and its gradient is analytic, so the shading normal can be derived exactly. But
	// the phase travels across the sheet, so the derived normal oscillates as the wave passes, and that
	// puts a moving light/dark band on the canvas -- which is the whole artefact this was meant to help:
	// "the dark patch moves along the cloth... to simulate extra movement". Reducing the amplitude and
	// clamping the tilt only made the band fainter, never absent, because the band IS the correct
	// shading of a surface that is genuinely corrugating.
	//
	// A flat-shaded sheet that moves is the better trade here: cloth reads as cloth, and nothing sweeps
	// across it. The lighting that matters for thin fabric is the two-sided wrap in roa_1pshader.teq's
	// CLOTH_SURFACE block, which has no positional term and so cannot travel.
	// If this is ever revisited, the fix is geometry -- more tessellation and real folds -- not a
	// per-vertex sine whose gradient has to be faked back into the normal.

	return Out;

}

#ifdef ANIMATE_WORLD_INSTANCED
AnimVertex animateTentInstanced(AnimVertex Input, const float4 Diff, const SFMatrix InstWorld) {
	AnimVertex Out = Input;
	Out.WorldNormal = normalize(mul(Input.Normal,(float3x3)InstWorld));
    Out.WorldPosition.xyz = mul(Input.Position,InstWorld);
	Out.WorldPosition.w = 1;
	
	float WaveFactor = 1.0f - Diff.r;
	float VertexOffset = Input.Position.x + Input.Position.y + Input.Position.z;
	float3 WP = SFMatrixNonTranslationSummary(InstWorld);
	float OtherOffset = frac(WP.x) + frac(WP.y) + frac(WP.z);

	float Dot = abs(dot(WIND_DIR,Out.WorldNormal));

	// TRAVELLING WAVE: time * speed + position * spatial frequency -- the house idiom (time.frag:20,
	// `TOTAL_TIME * Frequency + Phase`).
	//
	// This used to be `sin(TOTAL_TIME * VertexOffset * 0.3 + OtherOffset)`, which multiplies the clock by
	// the vertex's own OBJECT-SPACE POSITION -- i.e. it used position as the FREQUENCY. Every vertex then
	// oscillated at a different rate, and the phase difference between two neighbours grew without bound
	// as the session ran: for vertices half a metre apart the split passes a full turn after about a
	// minute of TOTAL_TIME, so the canvas stopped moving as a sheet and became per-vertex jitter of up to
	// three metres. That is why snow on an animated awning "cut in and out" instead of sitting on the
	// cloth (2026-09-17) -- the surface itself was incoherent, so no amount of work on the snow side could
	// have made the layer look attached. Same clock-misuse class as the rain/snow fillLines fixes.
	// Now: one coherent ripple travelling across the sheet, identical at any point in the session.
	const float TENT_WAVE_SPEED = 1.2f;   // radians/second -- close to the old mid-range flap rate
	const float TENT_WAVE_FREQ  = 0.9f;   // radians/metre  -- ~7m wavelength, about one billow per awning
	float Phase = TOTAL_TIME * TENT_WAVE_SPEED + VertexOffset * TENT_WAVE_FREQ + OtherOffset;

	// AMPLITUDE: 3.0 -> 0.4. WIND_SPEED defaults to 0.5 (SFGlobalWind.cpp:23), so the old constant gave a
	// billow of up to 1.5 METRES. That was survivable only while the wave was incoherent noise, where it
	// never read as a shape; as a coherent travelling wave, 1.5 m of amplitude over a ~7 m wavelength is a
	// deeply corrugated sheet whose own slope (A * k * sqrt(3) = 2.3) pins the normal at the clamp below
	// and sends a hard bright/dark band travelling along the cloth -- reported as "a dark patch moving and
	// a snow patch following". 0.4 gives ~0.2 m at default wind: a cloth ripple rather than a sail luffing,
	// and a surface slope (~0.31, about 17 degrees) that shades as a gentle undulation.
	// Tuning: this and TENT_WAVE_FREQ set how corrugated the sheet is; TENT_WAVE_SPEED only sets how fast
	// the ripple travels and costs nothing visually.
	float Amplitude = WaveFactor * 0.4f * Dot * WIND_SPEED;
	Out.WorldPosition.xyz += Out.WorldNormal * (sin(Phase) * Amplitude);

	// The normal is DELIBERATELY left at its rest value -- do not "fix" this by bending it to follow the
	// billow (2026-09-17, tried and reverted).
	//
	// Making the normal track the deformation is textbook-correct: the displacement is a height field
	// along the normal and its gradient is analytic, so the shading normal can be derived exactly. But
	// the phase travels across the sheet, so the derived normal oscillates as the wave passes, and that
	// puts a moving light/dark band on the canvas -- which is the whole artefact this was meant to help:
	// "the dark patch moves along the cloth... to simulate extra movement". Reducing the amplitude and
	// clamping the tilt only made the band fainter, never absent, because the band IS the correct
	// shading of a surface that is genuinely corrugating.
	//
	// A flat-shaded sheet that moves is the better trade here: cloth reads as cloth, and nothing sweeps
	// across it. The lighting that matters for thin fabric is the two-sided wrap in roa_1pshader.teq's
	// CLOTH_SURFACE block, which has no positional term and so cannot travel.
	// If this is ever revisited, the fix is geometry -- more tessellation and real folds -- not a
	// per-vertex sine whose gradient has to be faked back into the normal.

	return Out;

}
#endif
#endif

#ifdef ANIMATE_HANGBANNER
// Returns the position as a FRACTION of the bounding box on each axis, which is what the caller
// stores in a float3 and reads .y from. Declared "float" it truncated to the X fraction and then
// splatted, so the hanging banner took its droop gradient along the banner's WIDTH instead of its
// DROP - and X3206 flagged it every compile.
float3 getObjectGradient(const float3 In) {
	return (In - BBMin)/getBBScale();
}
AnimVertex animateHangBanner(AnimVertex Input) {
	AnimVertex Out = Input;
	float3 MinValues;  
    MinValues = getObjectGradient(Input.Position.xyz);
	// Same lockstep problem and same fix as animateWaveBanner above: a row of identical hanging
	// banners shares a world-matrix summary, so they all swung together. Seed from world position.
	float RandVal = frac(dot(getObjectWorldTranslation(), float3(0.1031f, 0.1030f, 0.0973f)));
	float OSizeSq = getYMax(Input.Position.y); //saturate(1-MinValues.y);
	OSizeSq *= OSizeSq;
	OSizeSq *= 0.5f;
    float WaveVal1 = SFGetPeriodicSinTimeValue( 0.0f , OSizeSq,   WIND_SPEED * 1.0f , RandVal + (MinValues.y*0.25f));
	WaveVal1 = abs(WaveVal1);
	float ScaledWav = WaveVal1/OSizeSq;
	ScaledWav *= 0.25f;   	
	Out.Position.z += WaveVal1;
	return Out;
}

#ifdef INSTANCED
AnimVertex animateHangBannerInstanced(AnimVertex Input, const SFMatrix InstWorld) {
	AnimVertex Out = Input;
	float3 MinValues;  
    MinValues = getObjectGradient(Input.Position.xyz);
	float3 RandSeed = SFMatrixNonTranslationSummary(InstWorld);
	float RandVal = frac(RandSeed.x + RandSeed.y + RandSeed.z);
	float OSizeSq = getYMax(Input.Position.y); //saturate(1-MinValues.y);
	OSizeSq *= OSizeSq;
	OSizeSq *= 0.5f;
    float WaveVal1 = SFGetPeriodicSinTimeValue( 0.0f , OSizeSq,   WIND_SPEED * 1.0f , RandVal + (MinValues.y*0.25f));
	WaveVal1 = abs(WaveVal1);
	float ScaledWav = WaveVal1/OSizeSq;
	ScaledWav *= 0.25f;   	
	Out.Position.z += WaveVal1;
	return Out;
}
#endif
#endif

/*float linearZ(float depth) {
	float ZMagic = (CamParams.y - CamParams.x) / CamParams.y;                // (zFar - zNear) / zNear
	float lDepth = 1 / (ZMagic * depth + 1.0);
	return lDepth;
}*/
#endif

#ifdef ANIMATE_WAVEBANNER
AnimVertex animateWaveBanner(AnimVertex Input) {
	AnimVertex Out = Input;
	
	float3 ObjectSize = getBBScale();
	float2 MinValues;
    MinValues.x = getXMin(Out.Position.x);
    MinValues.y = getXMin(Out.Position.y);
    float WindStr = saturate(WIND_SPEED + 0.3f);
    float WindSpd = saturate(0.5f*WIND_SPEED + 0.1f);
    float ScaleVal = 0.19f + WIND_SPEED*0.15f;
    float ScaleValY = 0.13f + WIND_SPEED*0.11f;
	
	float3 WorldTranslation = getObjectWorldTranslation();

	// Seeded from the banner's WORLD POSITION. getObjectMatrixSummary() summarises the
	// non-translation part of the world matrix, so a row of identical flags - same rotation,
	// same scale - every one of them got the same seed and the same phase, and they waved in
	// perfect lockstep. It also returns a float, not a float3, so "float3 RandSeed = ..." was a
	// splat and RandSeed.x + .y + .z was three times one number.
	//
	// Dotted with irrational-ish weights rather than summed, so that banners sharing a diagonal
	// (x + z constant) do not fall back into step.
	//
	// Re-applied: this landed once and was lost resolving a merge with upstream's
	// getObjectMatrixSummary() refactor.
	float RandVal = frac(dot(WorldTranslation, float3(0.1031f, 0.1030f, 0.0973f)));

    float WaveVal1 = SFGetPeriodicSinTimeValue( 0.0f , MinValues.x * WindStr * (ObjectSize.x*ScaleVal),   -WindSpd * 8.0f , RandVal + MinValues.x);
    float WaveVal2 = SFGetPeriodicSinTimeValue( 0.0f , MinValues.x * WindStr * (ObjectSize.y*ScaleVal),   -WindSpd * 13.0f , RandVal + MinValues.y);
    float WaveVal3 = SFGetPeriodicSinTimeValue( 0.0f , MinValues.x * WindStr * (ObjectSize.y*ScaleValY),   -WindSpd * 7.0f, RandVal + MinValues.x);

    Out.Position.z += WaveVal1 + WaveVal2;
    Out.Position.y += WaveVal3;
	
    Out.Position.xyz = SFVectorRotateY(Out.Position.xyz,WIND_ROTATION.y);

	Out.Normal = normalize(SFVectorRotateY(Out.Normal,WIND_ROTATION.y));
	Out.WorldNormal = Out.Normal;
	Out.WorldPosition = Out.Position;
	Out.WorldPosition.xyz += WorldTranslation;
	return Out;
}

#ifdef ANIMATE_WORLD_INSTANCED
AnimVertex animateWaveBannerInstanced(AnimVertex Input, const SFMatrix InstWorld) {
	AnimVertex Out = Input;
	
	float3 ObjectSize = getBBScale();
	float2 MinValues;
    MinValues.x = getXMin(Out.Position.x);
    MinValues.y = getXMin(Out.Position.y);
    float WindStr = saturate(WIND_SPEED + 0.3f);
    float WindSpd = saturate(0.5f*WIND_SPEED + 0.1f);
    float ScaleVal = 0.19f + WIND_SPEED*0.15f;
    float ScaleValY = 0.13f + WIND_SPEED*0.11f;
	
	float3 WorldTranslation = InstWorld[3].xyz;
	float3 RandSeed = SFMatrixNonTranslationSummary(InstWorld);
	
	float RandVal = frac(RandSeed.x + RandSeed.y + RandSeed.z);
	
    float WaveVal1 = SFGetPeriodicSinTimeValue( 0.0f , MinValues.x * WindStr * (ObjectSize.x*ScaleVal),   -WindSpd * 8.0f , RandVal + MinValues.x);
    float WaveVal2 = SFGetPeriodicSinTimeValue( 0.0f , MinValues.x * WindStr * (ObjectSize.y*ScaleVal),   -WindSpd * 13.0f , RandVal + MinValues.y);
    float WaveVal3 = SFGetPeriodicSinTimeValue( 0.0f , MinValues.x * WindStr * (ObjectSize.y*ScaleValY),   -WindSpd * 7.0f, RandVal + MinValues.x);

    Out.Position.z += WaveVal1 + WaveVal2;
    Out.Position.y += WaveVal3;
	
    Out.Position.xyz = SFVectorRotateY(Out.Position.xyz,WIND_ROTATION.y);

	Out.Normal = normalize(SFVectorRotateY(Out.Normal,WIND_ROTATION.y));
	Out.WorldNormal = Out.Normal;
	Out.WorldPosition = Out.Position;
	Out.WorldPosition.xyz += WorldTranslation;
	return Out;
}
#endif
#endif