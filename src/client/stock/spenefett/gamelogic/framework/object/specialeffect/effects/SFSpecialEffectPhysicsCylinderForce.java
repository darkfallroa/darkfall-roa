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

public class SFSpecialEffectPhysicsCylinderForce
extends SFSpecialEffect {
    private SFSpecialEffectPhysicsForceFieldAtom ForceAtom = null;
    private SFVector3 ForceDirection = null;
    private float CylinderHeight = 1.0f;
    private float CylinderRadius = 1.0f;
    private boolean CylinderCapped = false;
    private boolean RemoveGravityAcceleration = true;
    private float DirectionalAcceleration = 1.0f;
    private float RadialAcceleration = 0.0f;
    private SFVector3 ShipFieldCentre = null;
    private double LastShipFieldRecreate = -1.0;

    SFSpecialEffectPhysicsCylinderForce() {
        this.EffectClassType = 55;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeForceField();
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createForceField();
        this.ShipFieldCentre = this.getTargetPosition();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.ForceAtom == null || this.CurrentTime == null) {
            return;
        }
        if (this.LastShipFieldRecreate >= 0.0 && this.CurrentTime.TotalTime - this.LastShipFieldRecreate < 0.1) {
            return;
        }
        SFVector3 sFVector3 = this.getShipCarriedPointIfMoved(this.ShipFieldCentre);
        if (sFVector3 == null) {
            return;
        }
        SFSpecialEffectPhysicsForceFieldAtom sFSpecialEffectPhysicsForceFieldAtom = this.ForceAtom;
        this.createForceField();
        SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(sFSpecialEffectPhysicsForceFieldAtom);
        this.ShipFieldCentre = sFVector3;
        this.LastShipFieldRecreate = this.CurrentTime.TotalTime;
    }

    @Override
    protected int getMainEffectObjectType() {
        return 6;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectPhysicsCylinderForce sFSpecialEffectPhysicsCylinderForce = (SFSpecialEffectPhysicsCylinderForce)sFSpecialEffect;
        sFSpecialEffectPhysicsCylinderForce.ForceDirection = this.ForceDirection;
        sFSpecialEffectPhysicsCylinderForce.CylinderHeight = this.CylinderHeight;
        sFSpecialEffectPhysicsCylinderForce.CylinderRadius = this.CylinderRadius;
        sFSpecialEffectPhysicsCylinderForce.CylinderCapped = this.CylinderCapped;
        sFSpecialEffectPhysicsCylinderForce.RemoveGravityAcceleration = this.RemoveGravityAcceleration;
        sFSpecialEffectPhysicsCylinderForce.DirectionalAcceleration = this.DirectionalAcceleration;
        sFSpecialEffectPhysicsCylinderForce.RadialAcceleration = this.RadialAcceleration;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.ForceDirection = new SFVector3(0.0f, 1.0f, 0.0f);
        this.CylinderHeight = 1.0f;
        this.CylinderRadius = 1.0f;
        this.CylinderCapped = false;
        this.RemoveGravityAcceleration = true;
        this.DirectionalAcceleration = 1.0f;
        this.RadialAcceleration = 0.0f;
    }

    protected void createForceField() {
        assert (this.getTargetPosition() != null);
        this.ForceAtom = (SFSpecialEffectPhysicsForceFieldAtom)AtomFactory.createSpecialEffectAtom(26);
        this.ForceAtom.setGUID(this.getMainAtomGuid());
        this.ForceAtom.setActive(true);
        this.ForceAtom.setDefaultValues();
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
        float f = this.DirectionalAcceleration;
        if (this.RemoveGravityAcceleration) {
            f -= -10.0f;
        }
        this.ForceAtom.setRadialAcceleration(this.RadialAcceleration);
        this.ForceAtom.setDirectionalAcceleration(f);
        this.ForceAtom.setForceFieldType(64);
        nez nez2 = new nez();
        nez2.bphr = this.CylinderCapped;
        nez2.Center = this.getTargetPosition();
        nez2.Direction = this.ForceDirection;
        nez2.zoc = this.CylinderHeight;
        nez2.Radius = this.CylinderRadius;
        this.ForceAtom.setShapeCylinder(nez2);
        this.MessageDelegator.aaa(this.ForceAtom);
    }

    protected void removeForceField() {
        if (this.ForceAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.ForceAtom);
            this.ForceAtom = null;
        }
    }

    public boolean isCylinderCapped() {
        return this.CylinderCapped;
    }

    public void setCylinderCapped(boolean bl) {
        this.CylinderCapped = bl;
    }

    public float getCylinderHeight() {
        return this.CylinderHeight;
    }

    public void setCylinderHeight(float f) {
        this.CylinderHeight = f;
    }

    public float getCylinderRadius() {
        return this.CylinderRadius;
    }

    public void setCylinderRadius(float f) {
        this.CylinderRadius = f;
    }

    public float getDirectionalAcceleration() {
        return this.DirectionalAcceleration;
    }

    public void setDirectionalAcceleration(float f) {
        this.DirectionalAcceleration = f;
    }

    public SFVector3 getForceDirection() {
        return this.ForceDirection;
    }

    public void setForceDirection(SFVector3 sFVector3) {
        this.ForceDirection = sFVector3;
    }

    public float getRadialAcceleration() {
        return this.RadialAcceleration;
    }

    public void setRadialAcceleration(float f) {
        this.RadialAcceleration = f;
    }

    public boolean isRemoveGravityAcceleration() {
        return this.RemoveGravityAcceleration;
    }

    public void setRemoveGravityAcceleration(boolean bl) {
        this.RemoveGravityAcceleration = bl;
    }
}

