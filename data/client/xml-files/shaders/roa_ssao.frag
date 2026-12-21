
#ifndef __ROA_SSAO__
#define __ROA_SSAO__

#include "shaderconfig.frag"
#include "camera.frag"
//#include "ssao.frag"

// Linear-fog params (start, end, density, end-start) -- pushed explicitly by renderSSAO in
// SFEffectRenderTargetManager (post passes skip applyEnvironmentParameters). Used to fade AO
// out where fog dominates, so SSAO can't print silhouette halos through a storm white-out.
const shared float4 FogParams : REEnvStandardFogParams;

texture NormalTexture : REPEffectTexture;
sampler2D NormalSampler =
sampler_state
{
    Texture = <NormalTexture>;
    AddressU = Clamp;
    AddressV = Clamp;
//#ifdef SET_SAMPLERSTATE
   // MinFilter = Point;
   // MagFilter = Point;
//#endif	
	MinFilter = Linear;
	//MinFilter = Linear;

	BorderColor = 0;
};

texture ZBufferTexture : REPZBufferTexture;
sampler2D ZBufferSampler =
sampler_state
{
    Texture = <ZBufferTexture>;
    AddressU = Clamp;
    AddressV = Clamp;
//#ifdef SET_SAMPLERSTATE
    MinFilter = Point;
    MagFilter = Point;
//#endif	
	//MinFilter = Linear;
	//MinFilter = Linear;

	BorderColor = 0;
};

texture SphereTexture : REPSphereTexture;
sampler2D Sphere4x4_16_Sampler =
sampler_state
{
    Texture = <SphereTexture>;
    AddressU = Wrap;
    AddressV = Wrap;
#ifdef SET_SAMPLERSTATE
    MinFilter = Point;
    MagFilter = Point;
#endif	
	BorderColor = 0;
};

float readDepth2( float2 coord ) {
	return tex2D( ZBufferSampler, coord  ).r;
	//float lDepth = depth;
	//return lDepth;
}


float3 normal_from_depth(float depth, float2 texcoords) {
  
  const float2 offset1 = float2(0.0,0.001);
  const float2 offset2 = float2(0.001,0.0);
  
  float depth1 = tex2D(ZBufferSampler, texcoords + offset1).r;
  float depth2 = tex2D(ZBufferSampler, texcoords + offset2).r;
  
  float3 p1 = float3(offset1, depth1 - depth);
  float3 p2 = float3(offset2, depth2 - depth);
  
  float3 normal = cross(p1, p2);
  normal.z = -normal.z;
  
  return normalize(normal);
}

float3 nrand3(float2 seed) {
	return frac(sin(dot(seed.xy, float2(12.9898, 78.233))) * float3(43758.5453, 28001.8384, 50849.4141));
} 

float3 rand3(float3 seed) {
	float3 q = float3(
		dot(seed, float3(127.1, 311.7, 74.7)),
		dot(seed, float3(269.5, 183.3, 246.1)),
		dot(seed, float3(113.5, 271.9, 124.6))
		);
	return frac(sin(q) * 43758.5453123);
}

float3 UnpackGbufferNormal(float2 normPacked) {
	float3 norm = float3( (normPacked.x * 2.0 - 1.0), (normPacked.g * 2.0 - 1.0), 0);
	norm.z = sqrt( 1 - saturate(dot(norm.xy, norm.xy) ));
	return norm;
}

float4 calculateSSAOValue2(float2 texCoord) { 
  float Output;
  
  const float total_strength = 1.6; //1.0;
  const float base = 0.05; //0.2
  
  const float area = 1.0; //0.0075;
  const float falloff = 0.01; //0.000001
  
  const float radius = 0.3;//(1/BACKBUFFER_WIDTH)*2;//(1/BACKBUFFER_WIDTH)*10;//0.5;//*100;///CAM_NEAR_FARPLANE;//0.003;
  
  const int samples = 16;
  float3 sample_sphere[samples] = {
      float3( 0.5381, 0.1856,-0.4319), float3( 0.1379, 0.2486, 0.4430),
      float3( 0.3371, 0.5679,-0.0057), float3(-0.6999,-0.0451,-0.0019),
      float3( 0.0689,-0.1598,-0.8547), float3( 0.0560, 0.0069,-0.1843),
      float3(-0.0146, 0.1402, 0.0762), float3( 0.0100,-0.1924,-0.0344),
      float3(-0.3577,-0.5301,-0.4358), float3(-0.3169, 0.1063, 0.0158),
      float3( 0.0103,-0.5869, 0.0046), float3(-0.0897,-0.4940, 0.3287),
      float3( 0.7119,-0.0154,-0.0918), float3(-0.0533, 0.0596,-0.5411),
      float3( 0.0352,-0.0631, 0.5460), float3(-0.4776, 0.2847,-0.0271)
  };
  
  //float3 random = normalize( tex2D(Sphere4x4_16_Sampler, texCoord*4 ).rgb ); //*4
  float2 SpherePointTexLookup; // = ScreenCoords.zw;
	SpherePointTexLookup.x = (texCoord.x * BACKBUFFER_WIDTH/4.0f); // /4.0f;
	SpherePointTexLookup.y = (texCoord.y * BACKBUFFER_HEIGHT/4.0f); // /4.0f;
	
	float3 random = tex2D( Sphere4x4_16_Sampler, SpherePointTexLookup ).rgb; 
	//random = 2.0f * (random -0.5f);
	//float3 random = nrand3(SpherePointTexLookup);
	
  //float depth = tex2D(ZBufferSampler, texCoord).r;
  float depth = readDepth2(texCoord);
  
  //float3 random = rand3(float3(SpherePointTexLookup.x, SpherePointTexLookup.y, depth));
  random = normalize( random );
 
  float3 position = float3(texCoord, depth);
  //float3 normal = normal_from_depth(depth, texCoord);
  // TODO: use packed normal
  float3 normal = UnpackGbufferNormal(tex2D(NormalSampler, texCoord.xy).xy);
  //normal.xz = (rawNormal.xy-0.5)*2;
  //normal.y = 1 - (normal.x + normal.z);
  //normal.y = sqrt( 1 - normal.x * normal.x - normal.y * normal.y );
  // flip y, so that down points to bottom of image
  normal.yz = -normal.yz;
  //normal = normalize(normal);
  
  // Screen-space sample radius. radius/depth alone is unbounded as geometry approaches the camera:
  // two metres from a wall the 16 taps scatter over ~15% of the screen, every fetch a texture-cache
  // miss, and the pass cost scales with how much near geometry is on screen -- measured 2026-09-16
  // with the per-pass GPU timers on the dev box: SSAO ~1.5 ms in the open, ~10 ms standing in a
  // Sanguine street, same shader, same settings. Clamp the UV radius at what the formula gives at
  // 7.5 m: everything farther is bit-identical; nearer surfaces get the 7.5 m footprint instead of a
  // screen-sized one (which also read as a smeared halo on close walls). The cost per pixel is now
  // bounded whatever the scene.
  #define SSAO_MAX_RADIUS_UV 0.04
  float radius_depth = min(radius / depth, SSAO_MAX_RADIUS_UV);
  float occlusion = 0.0;
  
  for(int i=0; i < samples; i++) {
  //int i=0;
  
    float3 ray = reflect(sample_sphere[i], random);
	//float3 ray = sample_sphere[i];
	// flip ray to front of geometry
	ray *= sign(dot(ray,normal));
		
	// Add a bit of normal to reduce self shadowing
	ray.xy += normal.xy * 0.2;
	
	float sD = depth + min(depth* normal.z * 0.002, normal.z * 0.2) ; //( normal.z * 0.2);
	
	// reduce ray length by distance
	//ray =ray;
	
	//ray.y = - ray.y;
	
    float3 hemi_ray = position + ray * radius_depth;

	float occ_depth = readDepth2(saturate(hemi_ray.xy));
	//ray.z = abs(-occ_depth + sD);
    float difference = -occ_depth + sD;// + ray.z;// ;+ ray.z
	//float difference = length(ray);
	float occ;
	occ = step(falloff, difference) * (1.0-smoothstep(falloff, area, difference));
			
	occlusion += occ;// * (1-normal.x);
  }
  
  float ao = 1.0 - total_strength * occlusion * (1.0 / samples);
  ao = saturate(ao + base);

  // #296 SSAO angle fix: screen-space AO cannot measure occlusion on surfaces near edge-on to the
  // view -- their in-plane depth gradient falls inside the falloff..area occlusion window and the
  // surface occludes ITSELF, so large flat facades grow an AO crust that appears/disappears with
  // camera angle (the normal.z-scaled self-shadow bias in sD protects camera-FACING surfaces but
  // vanishes exactly where this artifact peaks). Fade AO out as facing-ness drops: |view-space
  // normal z| is facing-ness (normal.yz was sign-flipped above, so take abs). Camera-facing
  // surfaces (|z| >= 0.30) keep full AO; near-edge-on (|z| <= 0.08) get none.
  ao = lerp(1.0, ao, smoothstep(0.08, 0.30, abs(normal.z)));

  // SSAO is CONTACT shading -- fade it out with view depth so it cannot smudge distant terrain.
  // The self-shadow bias (min(depth*normal.z*0.002, normal.z*0.2)) grows with depth while
  // falloff/area stay absolute, so far camera-facing slopes saturate to near-black AO: the
  // camera-locked dark patches on the dunes. Full AO inside 60m, none beyond 150m (ao=1 = no occlusion).
  ao = lerp(ao, 1.0, saturate((depth - 60.0) / 90.0));

  // Fog kill: a fogged pixel is atmosphere, not surface -- without this, SSAO's depth-discontinuity
  // halo prints building OUTLINES through the storm white-out (AO multiplies after the fog blend).
  // Same formula as CalculateFog_3_0; density 0 (no fog) makes this a no-op.
  // CUBIC falloff, not linear: the AO multiply lands on the already-fogged color, so the fog veil
  // itself gets darkened by (1-kill)*fogFactor -- with a linear kill that error PEAKS at mid-fog
  // (user-visible AO grain hanging in the fog). Cubing the survival term kills AO early into the
  // fog band: survival (1-f)^3 = 0.125 at half fog vs 0.5 linear.
  float fogFactor = saturate(((depth - FogParams.x) / FogParams.w) * FogParams.z);
  float fogSurvival = 1.0 - fogFactor;
  ao = lerp(ao, 1.0, 1.0 - fogSurvival * fogSurvival * fogSurvival);

  return ao;
  //return depth/CamParams.y;
  //return 0.5+hemi_ray*0.5;
  
  //return float4(rawNormal.x,rawNormal.y,0,1);
  //return float4(normal.x,-normal.y,0,0);
  //return float4(-normal.z,0,0,0);
  //return float4(random.x, 0,0,0);
  //return float4(rays.x,rays.y,rays.z,1);
  //return float4(random.x*0.5+0.5,random.y,random.z,1);
}


#endif