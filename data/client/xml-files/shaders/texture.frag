//	Samplers

#ifndef __TEXTURE_FRAG__
#define __TEXTURE_FRAG__

#include "sampler.frag"

texture Tex0 : REPTextureDirect;
texture DetailTexture : REPTextureDetail;

sampler LinearSampler_2 = sampler_state
{
    texture = <Tex0>;
    AddressU = WRAP;
    AddressV = WRAP;
    AddressW = WRAP;
    BorderColor = 0;
    //MAXANISOTROPY = 1;
    MaxMipLevel = 0;

    // Anisotropic minification so object textures (buildings/rocks/trees/foliage/characters) hold detail at
    // distance and grazing angles instead of blurring -- the same fix applied to the terrain albedo samplers.
    // Was engine-default LINEAR: the SET_SAMPLERSTATE block below is disabled, so nothing set a filter here.
    MipFilter = LINEAR;
    MinFilter = ANISOTROPIC;
    MagFilter = LINEAR;

#ifdef SET_SAMPLERSTATE
    MipFilter = DEFAULT_MIPFILTER;
    MinFilter = DEFAULT_MIN_TEXTUREFILTER;
    MagFilter = DEFAULT_MAG_TEXTUREFILTER;
#endif
};

sampler ShadowMapSampler = sampler_state
{
    texture = <Tex0>;
    AddressU = WRAP;
    AddressV = WRAP;
    AddressW = WRAP;
    BorderColor = 0;
    //MAXANISOTROPY = 1;
    MaxMipLevel = 0;
    
    
#ifdef SET_SAMPLERSTATE
    MipFilter = POINT;
    MinFilter = POINT;
    MagFilter = POINT;
#endif	
};


/*
sampler AnisotropicSampler_2 = sampler_state
{
    texture = <Tex0>;
    AddressU = WRAP;
    AddressV = WRAP;
    AddressW = WRAP;
    BorderColor = 0;
    //MAXANISOTROPY = 1;
    MaxMipLevel = 0;
    
    
    
#ifdef SET_SAMPLERSTATE
    MipFilter = LINEAR;
    MinFilter = ANISOTROPIC;
    MagFilter = ANISOTROPIC;
#endif	
};
*/

#define DEFAULT_SAMPLER_2 LinearSampler_2
#define SHADOWMAPSAMPLER ShadowMapSampler
//#define DEFAULT_SAMPLER_2 AnisotropicSampler_2

sampler DETAILTEXTURE_SAMPLER = sampler_state
{
    texture = <DetailTexture>;
    AddressU = WRAP;
    AddressV = WRAP;
    AddressW = WRAP;
    BorderColor = 0;
    //MAXANISOTROPY = 1;
    MaxMipLevel = 0;
    
#ifdef SET_SAMPLERSTATE
    MipFilter = DEFAULT_MIPFILTER;
    MinFilter = DEFAULT_MIN_TEXTUREFILTER;
    MagFilter = DEFAULT_MAG_TEXTUREFILTER;
	
    
    //MipFilter = LINEAR;
    //MinFilter = ANISOTROPIC;
    //MagFilter = ANISOTROPIC;
#endif	
};

texture ShadowTexture : REPShadowTexture;

sampler light_shadow_map = sampler_state
{
    texture   = <ShadowTexture>;
#ifdef SET_SAMPLERSTATE
    MinFilter = Point;
    MagFilter = Point;
    MipFilter = NONE;	
#endif	
    AddressU = Border;
    AddressV = Border;
    BorderColor = 0xFFFFFFFF;
};





#endif