//  #315 Storm / lightning strike parameters
//  x = strike azimuth (radians, world XZ plane)   y = flash intensity envelope 0..1
//  z = nominal strike distance (m)                w = per-strike shape seed 0..1

#ifndef __STORM_FRAG__
#define __STORM_FRAG__

const shared float4 LightningParams : REEnvLightningParams;

#define LIGHTNING_AZIMUTH   LightningParams.x
#define LIGHTNING_INTENSITY LightningParams.y
#define LIGHTNING_DISTANCE  LightningParams.z
#define LIGHTNING_SEED      LightningParams.w

#endif
