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

public class SFSpecialEffectPhysicsSphereForce
extends SFSpecialEffect {
    private SFSpecialEffectPhysicsForceFieldAtom ForceAtom = null;
    private SFVector3 TargetPositionOffset = null;
    private float SphereRadius = 2.0f;
    private float RadialAcceleration = 1.0f;
    private SFVector3 ShipFieldCentre = null;
    private double LastShipFieldRecreate = -1.0;

    SFSpecialEffectPhysicsSphereForce() {
        this.EffectClassType = 90;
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
        SFSpecialEffectPhysicsSphereForce sFSpecialEffectPhysicsSphereForce = (SFSpecialEffectPhysicsSphereForce)sFSpecialEffect;
        sFSpecialEffectPhysicsSphereForce.TargetPositionOffset = this.TargetPositionOffset;
        sFSpecialEffectPhysicsSphereForce.SphereRadius = this.SphereRadius;
        sFSpecialEffectPhysicsSphereForce.RadialAcceleration = this.RadialAcceleration;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.TargetPositionOffset = new SFVector3();
        this.SphereRadius = 2.0f;
        this.RadialAcceleration = 1.0f;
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
        this.ForceAtom.setRadialAcceleration(this.RadialAcceleration);
        this.ForceAtom.setForceFieldType(32);
        njv njv2 = new njv();
        njv2.Center = new SFVector3(this.TargetPositionOffset);
        if (this.getTargetPosition() != null) {
            njv2.Center.add(this.getTargetPosition());
        } else assert (false);
        njv2.Radius = this.SphereRadius;
        this.ForceAtom.setShapeSphere(njv2);
        this.MessageDelegator.aaa(this.ForceAtom);
    }

    protected void removeForceField() {
        if (this.ForceAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.ForceAtom);
            this.ForceAtom = null;
        }
    }

    public final SFVector3 getTargetPositionOffset() {
        return this.TargetPositionOffset;
    }

    public final void setTargetPositionOffset(SFVector3 sFVector3) {
        this.TargetPositionOffset = sFVector3;
    }

    public final float getSphereRadius() {
        return this.SphereRadius;
    }

    public final void setSphereRadius(float f) {
        this.SphereRadius = f;
    }

    public final float getRadialAcceleration() {
        return this.RadialAcceleration;
    }

    public final void setRadialAcceleration(float f) {
        this.RadialAcceleration = f;
    }
}

