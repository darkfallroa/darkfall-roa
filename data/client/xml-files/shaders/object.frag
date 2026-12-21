//
//
//

#ifndef __OBJECT__FRAG__
#define __OBJECT__FRAG__

#ifdef DF_OBJBLOCK_VS_BASE

// objblock: both scalars ride in the .w lanes of the bounds registers. The registers themselves are
// declared in objectmatrix.frag (reached through objectbounding.frag, included below); these macros
// are only expanded at their use sites, which are always after that include. No REPGUIDUnique /
// REPObjectCreationTime semantic here: if the engine could resolve one it would keep writing it
// through D3DX and clobber the block.
//   ObjBoundsMinRand.w = GUIDRand (c244.w)
//   ObjBoundsMaxTime.w = ObjectCreationTime (c245.w)
#define GUIDRand (ObjBoundsMinRand.w)
#define ObjectCreationTime (ObjBoundsMaxTime.w)

#else

const float GUIDRand : REPGUIDUnique;
const float ObjectCreationTime : REPObjectCreationTime;

#endif

#define OBJECT_CREATION_TIME ObjectCreationTime 

#include "objectbounding.frag"

#endif