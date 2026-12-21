// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectPhysicsForceFieldAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public class SFSpecialEffectPhysicsSourceTargetForce
extends SFSpecialEffect {
    private SFSpecialEffectPhysicsForceFieldAtom ForceAtom = null;
    private boolean CapForceToXZPlane = true;
    private float CapForceToXZPlaneYElevation = 0.1f;
    private boolean AttractForce = false;
    private float ForceDirectionScale = 1.0f;
    private float UnitBoxScale = 1.0f;
    private float ForceAcceleration = 1.0f;

    SFSpecialEffectPhysicsSourceTargetForce() {
        this.EffectClassType = 69;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeForceField();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createForceField();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectPhysicsSourceTargetForce sFSpecialEffectPhysicsSourceTargetForce = (SFSpecialEffectPhysicsSourceTargetForce)sFSpecialEffect;
        sFSpecialEffectPhysicsSourceTargetForce.CapForceToXZPlane = this.CapForceToXZPlane;
        sFSpecialEffectPhysicsSourceTargetForce.CapForceToXZPlaneYElevation = this.CapForceToXZPlaneYElevation;
        sFSpecialEffectPhysicsSourceTargetForce.AttractForce = this.AttractForce;
        sFSpecialEffectPhysicsSourceTargetForce.ForceDirectionScale = this.ForceDirectionScale;
        sFSpecialEffectPhysicsSourceTargetForce.ForceAcceleration = this.ForceAcceleration;
        sFSpecialEffectPhysicsSourceTargetForce.UnitBoxScale = this.UnitBoxScale;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.CapForceToXZPlane = true;
        this.CapForceToXZPlaneYElevation = 0.1f;
        this.AttractForce = false;
        this.ForceDirectionScale = 1.0f;
        this.ForceAcceleration = 1.0f;
        this.UnitBoxScale = 1.0f;
    }

    private void createForceField() {
        assert (this.getSourcePosition() != null);
        SFVector3 sFVector3 = this.createDirection();
        nhp nhp2 = this.createOBB3Box(new SFVector3(sFVector3));
        this.ForceAtom = (SFSpecialEffectPhysicsForceFieldAtom)AtomFactory.createSpecialEffectAtom(26);
        this.ForceAtom.setGUID(this.getMainAtomGuid());
        this.ForceAtom.setActive(true);
        this.ForceAtom.setDefaultValues();
        this.ForceAtom.setDirectionalAcceleration(this.ForceAcceleration);
        this.ForceAtom.setForceDirection(sFVector3);
        this.ForceAtom.setForceFieldType(16);
        this.ForceAtom.setShapeOBB(nhp2);
        this.ForceAtom.setCanBeParried(this.CanBeParried);
        this.ForceAtom.setCauseObjectLawful(this.CauseObjectLawful);
        this.ForceAtom.setCauseObjectAlignmentSuspicious(this.CauseObjectAlignmentSuspicious);
        this.ForceAtom.setCauseObjectRaceAlliance(this.CauseObjectRaceAlliance);
        this.ForceAtom.setCauseObjectDuelData(this.CauseObjectDuelData);
        this.ForceAtom.setSourceObjectGUID(this.SourceObjectGUID);
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo$TileRating.CAPITAL;
        if (this.TargetPosition != null) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(this.TargetPosition);
        } else if (this.SourcePosition != null) {
            sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(this.SourcePosition);
        }
        this.ForceAtom.setTargetTileRating(sFGamelogicInfo$TileRating.ordinal());
        this.MessageDelegator.aaa(this.ForceAtom);
    }

    private SFVector3 createDirection() {
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.subtract(this.getSourcePosition());
        sFVector3.normalize();
        if (this.AttractForce) {
            sFVector3.multiply(-1.0f);
            sFVector3.normalize();
        }
        if (this.CapForceToXZPlane) {
            sFVector3.y = 0.0f;
            sFVector3.normalize();
            sFVector3.y = this.CapForceToXZPlaneYElevation;
            sFVector3.normalize();
        }
        if ((double)sFVector3.length() < 1.0E-5) {
            sFVector3 = new SFVector3(0.0f, 1.0f, 0.0f);
        }
        return sFVector3;
    }

    private nhp createOBB3Box(SFVector3 sFVector3) {
        assert (this.getSourcePosition() != null);
        nhp nhp2 = new nhp();
        nhp2.Center = new SFVector3(this.getTargetPosition());
        nhp2.btiq = new SFVector3(1.0f, 0.0f, 0.0f);
        nhp2.btir = new SFVector3(0.0f, 1.0f, 0.0f);
        nhp2.btis = new SFVector3(0.0f, 0.0f, 1.0f);
        sFVector3.multiply(this.ForceDirectionScale);
        float f = 1.0f * this.UnitBoxScale;
        if (sFVector3.x > 0.0f) {
            sFVector3.x += f;
        } else if (sFVector3.x < 0.0f) {
            sFVector3.x = f - sFVector3.x;
        }
        if (sFVector3.y > 0.0f) {
            sFVector3.y += f;
        } else if (sFVector3.y < 0.0f) {
            sFVector3.y = f - sFVector3.y;
        }
        if (sFVector3.z > 0.0f) {
            sFVector3.z += f;
        } else if (sFVector3.z < 0.0f) {
            sFVector3.z = f - sFVector3.z;
        }
        nhp2.btit = sFVector3;
        return nhp2;
    }

    private void removeForceField() {
        if (this.ForceAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.ForceAtom);
            this.ForceAtom = null;
        }
    }

    public boolean isCapForceToXZPlane() {
        return this.CapForceToXZPlane;
    }

    public void setCapForceToXZPlane(boolean bl) {
        this.CapForceToXZPlane = bl;
    }

    public float getCapForceToXZPlaneYElevation() {
        return this.CapForceToXZPlaneYElevation;
    }

    public void setCapForceToXZPlaneYElevation(float f) {
        this.CapForceToXZPlaneYElevation = f;
    }

    public boolean isAttractForce() {
        return this.AttractForce;
    }

    public void setAttractForce(boolean bl) {
        this.AttractForce = bl;
    }

    public float getForceDirectionScale() {
        return this.ForceDirectionScale;
    }

    public void setForceDirectionScale(float f) {
        this.ForceDirectionScale = f;
    }

    public float getForceAcceleration() {
        return this.ForceAcceleration;
    }

    public void setForceAcceleration(float f) {
        this.ForceAcceleration = f;
    }

    public float getUnitBoxScale() {
        return this.UnitBoxScale;
    }

    public void setUnitBoxScale(float f) {
        this.UnitBoxScale = f;
    }
}

