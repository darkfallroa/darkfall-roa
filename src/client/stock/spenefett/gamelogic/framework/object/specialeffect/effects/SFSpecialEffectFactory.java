// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect2DFlash;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect2DWorldPosition;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect2DZoomer;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect3DAudioP2PRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect3DAudioSphereRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectAnimatedMissileParticle;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectBloodSplatter;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectBoneAttachPointExplosionParticle;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectBoneAttachPointMesh;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectBoneAttachPointParticle;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentFade;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentFlicker;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentOffset;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentParticleSystemScaleY;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectComponentUVScroller;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectDamageNumber;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectDebrisParticleSystem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectDecapitate;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectDelayedSpecialEffect;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectDynamicTracer;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectExpandingLight;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectExplosionOffsetParticleSystem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectExplosionParticleSystem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectExplosiveDebrisParticleSystem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectFlashingLight;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectGroundDecal;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectHeadBash;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectInfiniteCameraShaker;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectInstrumentNote;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightBurn;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightBurnRadius;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightExplode;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightP2PRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightPulseSphereOrbit;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightSphereOrbit;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightSphereRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightSpiral;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightningBeam;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightningBeamGuardTowers;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightningGun;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLightningStorm;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectLoop;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMainObject;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMesh;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshAttachPoint;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshBezierStacker;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshBezierStackerRadius;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshCircleOrbit;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshExplode;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshGrower;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshImpale;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshMissile;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshOrient;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshP2P;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshP2PRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshRadius;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshRadiusGrower;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshSimple;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshSpell;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMeshStacker;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMissileParticle;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMissileParticleTrajectory;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectMultiLightBurn;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectObjectParticleStream;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectObjectToObjectParticleStream;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectObjectToPositionParticleStream;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleAttachPoint;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleDustBalls;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleExplosion;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleFountain;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleMultiEmitter;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleMultiEmitterRadius;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleP2PRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleSphere;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleSphereOrbit;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleSphereRandom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleSpiral;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectParticleTrail;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectPhysicsCylinderForce;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectPhysicsSourceTargetForce;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectPhysicsSphereForce;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectPointToPointParticleStream;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectPropOverlay;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectPulsatingLight;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectRandom3DAudio;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectRandomSingle3DAudio;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectRandomSingleChance3DAudio;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectRandomTargetPositionSFXStarter;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectReassignSourceToTarget;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectRelationParticleEmitter;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectRelationPositionSensorSFXStarter;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSimpleMesh;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingle2DAudio;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingle3DAudio;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingleLightFlash;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingleParticleSystem;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingleParticleSystemRadius;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSingleSphericalLight;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectStartEffectOnCleanup;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectStartRandomSFX;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectStartSFXIfSpecialEffectFlagSet;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectSwitchSourceTargetInformation;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectTargetingLine;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectTimedMeshExplosion;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffectTracer;
import spenefett.gamelogic.framework.object.specialeffect.effects.SfSpecialEffectRenderBox;

public class SFSpecialEffectFactory {
    public SFSpecialEffect createSpecialEffect(int n) {
        switch (n) {
            case 1: {
                return new SFSpecialEffect();
            }
            case 2: {
                return new SFSpecialEffectMainObject();
            }
            case 3: {
                return new SFSpecialEffectObjectParticleStream();
            }
            case 4: {
                return null;
            }
            case 5: {
                return new SFSpecialEffectSingleSphericalLight();
            }
            case 6: {
                return new SFSpecialEffectLightningGun();
            }
            case 8: {
                return new SFSpecialEffectMissileParticle();
            }
            case 7: {
                return new SFSpecialEffectLightningBeam();
            }
            case 9: {
                return new SFSpecialEffectParticleExplosion();
            }
            case 10: {
                return new SFSpecialEffectSingle3DAudio();
            }
            case 11: {
                return new SFSpecialEffectParticleTrail();
            }
            case 12: {
                return new SFSpecialEffectTracer();
            }
            case 13: {
                return new SFSpecialEffectLightExplode();
            }
            case 14: {
                return new SFSpecialEffectParticleSphere();
            }
            case 15: {
                return new SFSpecialEffectBloodSplatter();
            }
            case 16: {
                return new SFSpecialEffectExpandingLight();
            }
            case 17: {
                return new SFSpecialEffectObjectToObjectParticleStream();
            }
            case 18: {
                return new SFSpecialEffectLightningStorm();
            }
            case 19: {
                return new SFSpecialEffectFlashingLight();
            }
            case 20: {
                return new SFSpecialEffectLightSphereRandom();
            }
            case 21: {
                return new SFSpecialEffectLightSphereOrbit();
            }
            case 22: {
                return new SFSpecialEffectLightP2PRandom();
            }
            case 23: {
                return new SFSpecialEffectParticleSphereOrbit();
            }
            case 24: {
                return new SFSpecialEffectParticleSphereRandom();
            }
            case 25: {
                return new SFSpecialEffectParticleP2PRandom();
            }
            case 26: {
                return new SFSpecialEffectParticleMultiEmitter();
            }
            case 27: {
                return new SFSpecialEffect3DAudioP2PRandom();
            }
            case 28: {
                return new SFSpecialEffectLightBurn();
            }
            case 29: {
                return new SFSpecialEffectPointToPointParticleStream();
            }
            case 30: {
                return new SFSpecialEffectMesh();
            }
            case 31: {
                return new SFSpecialEffectParticleDustBalls();
            }
            case 32: {
                return new SFSpecialEffectRandom3DAudio();
            }
            case 34: {
                return new SFSpecialEffectMeshP2PRandom();
            }
            case 35: {
                return new SFSpecialEffectParticleFountain();
            }
            case 36: {
                return new SFSpecialEffectDecapitate();
            }
            case 37: {
                return new SFSpecialEffectMeshCircleOrbit();
            }
            case 38: {
                return new SFSpecialEffectParticleAttachPoint();
            }
            case 39: {
                return new SFSpecialEffectHeadBash();
            }
            case 40: {
                return new SFSpecialEffectMeshSpell();
            }
            case 41: {
                return new SFSpecialEffectMeshAttachPoint();
            }
            case 42: {
                return new SFSpecialEffectRandomSingle3DAudio();
            }
            case 43: {
                return new SFSpecialEffectMeshOrient();
            }
            case 44: {
                return new SFSpecialEffectRelationParticleEmitter();
            }
            case 45: {
                return new SFSpecialEffectExplosionParticleSystem();
            }
            case 46: {
                return new SFSpecialEffectDebrisParticleSystem();
            }
            case 47: {
                return new SFSpecialEffectExplosiveDebrisParticleSystem();
            }
            case 48: {
                return new SFSpecialEffectSimpleMesh();
            }
            case 49: {
                return new SFSpecialEffectMeshImpale();
            }
            case 50: {
                return new SFSpecialEffectSingleLightFlash();
            }
            case 51: {
                return new SFSpecialEffectMeshP2P();
            }
            case 52: {
                return new SFSpecialEffectMeshExplode();
            }
            case 53: {
                return new SFSpecialEffect2DFlash();
            }
            case 54: {
                return new SFSpecialEffectMeshSimple();
            }
            case 101: {
                return new SFSpecialEffectMeshRadius();
            }
            case 102: {
                return new SFSpecialEffectMeshRadiusGrower();
            }
            case 103: {
                return new SFSpecialEffectParticleMultiEmitterRadius();
            }
            case 104: {
                return new SFSpecialEffectGroundDecal();
            }
            case 105: {
                return new SFSpecialEffectMeshBezierStackerRadius();
            }
            case 106: {
                return new SFSpecialEffectSingleParticleSystemRadius();
            }
            case 107: {
                return new SFSpecialEffectLightBurnRadius();
            }
            case 108: {
                return new SFSpecialEffectPropOverlay();
            }
            case 55: {
                return new SFSpecialEffectPhysicsCylinderForce();
            }
            case 56: {
                return new SFSpecialEffectSingleParticleSystem();
            }
            case 57: {
                return new SfSpecialEffectRenderBox();
            }
            case 58: {
                return new SFSpecialEffectInfiniteCameraShaker();
            }
            case 59: {
                return new SFSpecialEffectMeshStacker();
            }
            case 60: {
                return new SFSpecialEffectExplosionOffsetParticleSystem();
            }
            case 61: {
                return new SFSpecialEffectObjectToPositionParticleStream();
            }
            case 62: {
                return new SFSpecialEffectDelayedSpecialEffect();
            }
            case 63: {
                return new SFSpecialEffectReassignSourceToTarget();
            }
            case 64: {
                return new SFSpecialEffectSingle2DAudio();
            }
            case 65: {
                return new SFSpecialEffectRandomSingleChance3DAudio();
            }
            case 66: {
                return new SFSpecialEffectTimedMeshExplosion();
            }
            case 67: {
                return new SFSpecialEffectLightPulseSphereOrbit();
            }
            case 68: {
                return new SFSpecialEffectDynamicTracer();
            }
            case 69: {
                return new SFSpecialEffectPhysicsSourceTargetForce();
            }
            case 70: {
                return new SFSpecialEffectRelationPositionSensorSFXStarter();
            }
            case 71: {
                return new SFSpecialEffect3DAudioSphereRandom();
            }
            case 72: {
                return new SFSpecialEffectMeshGrower();
            }
            case 73: {
                return new SFSpecialEffectParticleSpiral();
            }
            case 74: {
                return new SFSpecialEffectLightSpiral();
            }
            case 75: {
                return new SFSpecialEffectAnimatedMissileParticle();
            }
            case 76: {
                return new SFSpecialEffectMeshMissile();
            }
            case 77: {
                return new SFSpecialEffectPulsatingLight();
            }
            case 78: {
                return new SFSpecialEffectMeshBezierStacker();
            }
            case 79: {
                return new SFSpecialEffectSwitchSourceTargetInformation();
            }
            case 80: {
                return new SFSpecialEffectStartEffectOnCleanup();
            }
            case 81: {
                return new SFSpecialEffectRandomTargetPositionSFXStarter();
            }
            case 82: {
                return new SFSpecialEffectStartRandomSFX();
            }
            case 83: {
                return new SFSpecialEffectBoneAttachPointMesh();
            }
            case 84: {
                return new SFSpecialEffectBoneAttachPointParticle();
            }
            case 85: {
                return new SFSpecialEffectBoneAttachPointExplosionParticle();
            }
            case 86: {
                return new SFSpecialEffectLightningBeamGuardTowers();
            }
            case 87: {
                return new SFSpecialEffect2DZoomer();
            }
            case 88: {
                return new SFSpecialEffect2DWorldPosition();
            }
            case 89: {
                return new SFSpecialEffectStartSFXIfSpecialEffectFlagSet();
            }
            case 90: {
                return new SFSpecialEffectPhysicsSphereForce();
            }
            case 91: {
                return new SFSpecialEffectMultiLightBurn();
            }
            case 92: {
                return new SFSpecialEffectMissileParticleTrajectory();
            }
            case 93: {
                return new SFSpecialEffectLoop();
            }
            case 94: {
                return new SFSpecialEffectComponentFlicker();
            }
            case 95: {
                return new SFSpecialEffectComponentOffset();
            }
            case 96: {
                return new SFSpecialEffectComponentFade();
            }
            case 97: {
                return new SFSpecialEffectComponentParticleSystemScaleY();
            }
            case 98: {
                return new SFSpecialEffectComponentUVScroller();
            }
            case 99: {
                return new SFSpecialEffectTargetingLine();
            }
            case 100: {
                return new SFSpecialEffectDamageNumber();
            }
            case 109: {
                return new SFSpecialEffectInstrumentNote();
            }
        }
        assert (false);
        return null;
    }

    public static int getEffectClassType(String string) {
        Class<?> clazz = Class.forName(string);
        SFSpecialEffect sFSpecialEffect = (SFSpecialEffect)clazz.newInstance();
        return sFSpecialEffect.getEffectClassType();
    }
}

