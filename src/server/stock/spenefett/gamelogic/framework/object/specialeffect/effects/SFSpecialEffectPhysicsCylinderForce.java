// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectPhysicsForceFieldAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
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
        float f2 = this.DirectionalAcceleration;
        if (this.RemoveGravityAcceleration) {
            f2 -= -10.0f;
        }
        this.ForceAtom.setRadialAcceleration(this.RadialAcceleration);
        this.ForceAtom.setDirectionalAcceleration(f2);
        this.ForceAtom.setForceFieldType(64);
        fqp fqp2 = new fqp();
        fqp2.gnh = this.CylinderCapped;
        fqp2.Center = this.getTargetPosition();
        fqp2.Direction = this.ForceDirection;
        fqp2.bqB = this.CylinderHeight;
        fqp2.Radius = this.CylinderRadius;
        this.ForceAtom.setShapeCylinder(fqp2);
        this.MessageDelegator.a(this.ForceAtom);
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

    public void setCylinderCapped(boolean bl2) {
        this.CylinderCapped = bl2;
    }

    public float getCylinderHeight() {
        return this.CylinderHeight;
    }

    public void setCylinderHeight(float f2) {
        this.CylinderHeight = f2;
    }

    public float getCylinderRadius() {
        return this.CylinderRadius;
    }

    public void setCylinderRadius(float f2) {
        this.CylinderRadius = f2;
    }

    public float getDirectionalAcceleration() {
        return this.DirectionalAcceleration;
    }

    public void setDirectionalAcceleration(float f2) {
        this.DirectionalAcceleration = f2;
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

    public void setRadialAcceleration(float f2) {
        this.RadialAcceleration = f2;
    }

    public boolean isRemoveGravityAcceleration() {
        return this.RemoveGravityAcceleration;
    }

    public void setRemoveGravityAcceleration(boolean bl2) {
        this.RemoveGravityAcceleration = bl2;
    }
}

