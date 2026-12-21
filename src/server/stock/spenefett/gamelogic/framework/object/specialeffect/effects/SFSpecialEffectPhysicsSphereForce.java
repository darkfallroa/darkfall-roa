// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectPhysicsForceFieldAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectPhysicsSphereForce
extends SFSpecialEffect {
    private SFSpecialEffectPhysicsForceFieldAtom ForceAtom = null;
    private SFVector3 TargetPositionOffset = null;
    private float SphereRadius = 2.0f;
    private float RadialAcceleration = 1.0f;

    SFSpecialEffectPhysicsSphereForce() {
        this.EffectClassType = 89;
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
        this.ForceAtom.setRadialAcceleration(this.RadialAcceleration);
        this.ForceAtom.setForceFieldType(32);
        fhy fhy2 = new fhy();
        fhy2.Center = new SFVector3(this.TargetPositionOffset);
        if (this.getTargetPosition() != null) {
            fhy2.Center.add(this.getTargetPosition());
        } else assert (false);
        fhy2.Radius = this.SphereRadius;
        this.ForceAtom.setShapeSphere(fhy2);
        this.MessageDelegator.a(this.ForceAtom);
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

    public final void setSphereRadius(float f2) {
        this.SphereRadius = f2;
    }

    public final float getRadialAcceleration() {
        return this.RadialAcceleration;
    }

    public final void setRadialAcceleration(float f2) {
        this.RadialAcceleration = f2;
    }
}

