//  HDRL Utilities
//
//
//

#ifndef __HDRL_UTILS__
#define __HDRL_UTILS__

static const float3 LUMINANCE_VECTOR  = float3(0.2125f, 0.7154f, 0.0721f);
static const float3 LUMINANCE_VECTOR_GREEN  = float3(0.05f, 0.8f, 0.05f);
static const float3 BLUE_SHIFT_VECTOR = float3(1.05f, 0.97f, 1.27f); 
static const float LUMINANCE_EPSILON = 0.0001f;

static const float3 LUMINANCE_VECTOR_DOT  = float3(0.27, 0.67f, 0.06f);


static const float MiddleGray = 0.2f; //Middlegray
static const float WhiteCutoff = 0.8f;
static const float  BRIGHT_PASS_THRESHOLD  = 0.5f;  // Threshold for BrightPass filter
static const float  BRIGHT_PASS_OFFSET     = 0.1f; // Offset for BrightPass filter

// #283 follow-up: the HDR bloom is a full-scene ~1/4-res blur added back over everything (no
// bright-pass), so bright additive sprites/particles came back as a blocky halo and looked
// "pixelated" once post-processing was enabled for object lighting. Halved from 1.0 -> 0.5 to keep
// a visible bloom glow while cutting the particle/sprite washing. Tunable: lower (~0.3) for sharper
// particles, raise back toward 1.0 for a stronger glow.
static const float BLOOM_MULTIPLIER = 0.5f;


float getHDRPixelIllumination(const float3 RGB)
{
   return (RGB.r*0.27f) + (RGB.g*0.67f) + (RGB.b*0.06f);
}




#endif