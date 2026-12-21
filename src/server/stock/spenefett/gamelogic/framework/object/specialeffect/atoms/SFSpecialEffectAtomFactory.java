// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffect2DTextAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAnimationAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudio3DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAudioShaderAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectCameraAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectExplosionParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectGlobalEnvironmentAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectLineMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMaterialAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMicrophoneAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectParticleAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectPhysicsForceFieldAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffect2DAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderEffectAfterAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectRenderboxAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectShaderAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSphericalLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectSplatterLightAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectTextureAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectTracerAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectWorldMeshAtom;

public class SFSpecialEffectAtomFactory {
    public SFSpecialEffectAtom createSpecialEffectAtom(int n2) {
        switch (n2) {
            case 1: {
                return new SFSpecialEffect2DAtom();
            }
            case 2: {
                return new SFSpecialEffectAnimationAtom();
            }
            case 3: {
                return new SFSpecialEffectAudio2DAtom();
            }
            case 4: {
                return new SFSpecialEffectAudio3DAtom();
            }
            case 5: {
                return new SFSpecialEffectAudioShaderAtom();
            }
            case 6: {
                return new SFSpecialEffectCameraAtom();
            }
            case 7: {
                return new SFSpecialEffectGlobalEnvironmentAtom();
            }
            case 8: {
                return new SFSpecialEffectLightAtom();
            }
            case 9: {
                return new SFSpecialEffectLineMeshAtom();
            }
            case 10: {
                return new SFSpecialEffectMaterialAtom();
            }
            case 11: {
                return new SFSpecialEffectMeshAtom();
            }
            case 12: {
                return new SFSpecialEffectMicrophoneAtom();
            }
            case 14: {
                return new SFSpecialEffectParticleAtom();
            }
            case 15: {
                return new SFSpecialEffectRenderEffect2DAtom();
            }
            case 16: {
                return new SFSpecialEffectRenderEffectAfterAtom();
            }
            case 17: {
                return new SFSpecialEffectShaderAtom();
            }
            case 18: {
                return new SFSpecialEffectTextureAtom();
            }
            case 19: {
                return new SFSpecialEffectTracerAtom();
            }
            case 20: {
                return new SFSpecialEffectWorldMeshAtom();
            }
            case 21: {
                return new SFSpecialEffectSphericalLightAtom();
            }
            case 22: {
                return new SFSpecialEffectSplatterLightAtom();
            }
            case 23: {
                return new SFSpecialEffectRenderboxAtom();
            }
            case 25: {
                return new SFSpecialEffectExplosionParticleAtom();
            }
            case 26: {
                return new SFSpecialEffectPhysicsForceFieldAtom();
            }
            case 27: {
                return new SFSpecialEffect2DTextAtom();
            }
        }
        assert (false) : "Unknown AtomClass.Update the factory";
        return null;
    }
}

