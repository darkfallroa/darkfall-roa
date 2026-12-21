//  Shader Config
//
//
//

#ifndef __SHADER__CONFIG__
#define __SHADER__CONFIG__


/////////////////////////////////////////////////////
// Shadowmap configs

#define SHADER_SHADOW_USE_ALPHA
//#define SHADER_SHADOW_USE_VSM
//#define SHADER_SHADOW_USE_DOT_SHADOW
#define SHADER_SHADOW_ADD 0.4f
//#define SHADER_SHADOW_DISABLE

//#define SHADER_SHADOW_ENABLE

#define SHADER_SHADOW_ALPHA_THRESHOLD 0.3f
#define SHADER_SHADOW_CASCADED

//#define SSAO_ENABLE


#ifdef SHADER_SHADOW_ENABLE
#define DEPTH_WRITE_ENABLE
#endif
#ifdef SSAO_ENABLE
#define DEPTH_WRITE_ENABLE
#endif

#define SSAO_NO_EFFECT -9999999.0

////////////////////////////////////////////////////
// Texture Sampler Config
//#define SET_SAMPLERSTATE

//#define DEFAULT_TEXTUREFILTER ANISOTROPIC
//#define DEFAULT_MIN_TEXTUREFILTER ANISOTROPIC
//#define DEFAULT_MAG_TEXTUREFILTER ANISOTROPIC
//#define DEFAULT_MIN_TEXTUREFILTER LINEAR
//#define DEFAULT_MAG_TEXTUREFILTER LINEAR
//#define DEFAULT_MIPFILTER LINEAR

//#define DEFAULT_CUBE_MIN_TEXTUREFILTER LINEAR
//#define DEFAULT_CUBE_MAG_TEXTUREFILTER LINEAR
//#define DEFAULT_CUBE_MIPFILTER LINEAR

////////////////////////////////////////////////////
// Motion Blur Config

//#define SHADER_MB_ENABLE

//#define SHADER_MB_USE_VIEW


#endif