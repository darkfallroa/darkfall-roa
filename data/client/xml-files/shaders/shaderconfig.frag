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

// Cutout casters (foliage, ropes, banners, tarps, sails) clip their shadow silhouette at this
// alpha. It was 0.3f while the MAIN pass clips at ALPHA_TEST_VALUE = 127/255 = 0.498
// (alphahdrl.frag:9-11, used by roa_1pshader.teq and roa_1vshader.teq), so every cutout cast a
// FATTER shadow than the geometry it drew -- more visible the smaller the object is on screen.
// Same threshold on both sides now. Written as the literal rather than ALPHA_TEST_VALUE because
// this header is included long before alphahdrl.frag (and by casters that never include it).
#define SHADER_SHADOW_ALPHA_THRESHOLD (127.0f/255.0f)
#define SHADER_SHADOW_CASCADED

// Receiver shadow bias (cascadedshadowmap.frag):
//   1 = the receiver is pushed off its own surface along the geometric normal by (kernel radius +
//       half a texel) world texels of its split, scaled by the sine of the angle to the light,
//       PLUS the receiver-plane depth bias per tap at a tight +-0.002 clamp. Stable in world space
//       where the plane derivative is not, exact where it is. DEFAULT.
//   0 = the legacy ddx/ddy receiver-plane depth bias alone, at its +-0.02 clamp, kept intact for
//       the A/B and the rollback.
// #ifndef so the engine can inject it as a compile-time macro the way it injects
// SHADER_SHADOW_SMOOTHING_QUALITY.
#ifndef SHADOW_BIAS_MODE
#define SHADOW_BIAS_MODE 1
#endif

// Skinned receivers take SHADOW_ANIM_EPSILON_FACTOR x the engine's REBShadowEpsilon as their
// depth-compare epsilon (cascadedshadowmap.frag): skinned casters self-shadow badly, so they have
// always carried more bias than static geometry. 8 x the 0.00001f default = 0.00008 = about 30 mm
// along the light, down from the old 0.0008f literal (304 mm) that made a character's shadow sit
// visibly further out than that of the prop beside it. Characters are the first thing the visual
// protocol looks at: this factor is the skinned-only lever, REBShadowEpsilon the global one.
#ifndef SHADOW_ANIM_EPSILON_FACTOR
#define SHADOW_ANIM_EPSILON_FACTOR 8
#endif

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