// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectPhysicsForceFieldAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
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
        ltu ltu2 = this.createOBB3Box(new SFVector3(sFVector3));
        this.ForceAtom = (SFSpecialEffectPhysicsForceFieldAtom)AtomFactory.createSpecialEffectAtom(26);
        this.ForceAtom.setGUID(this.getMainAtomGuid());
        this.ForceAtom.setActive(true);
        this.ForceAtom.setDefaultValues();
        this.ForceAtom.setDirectionalAcceleration(this.ForceAcceleration);
        this.ForceAtom.setForceDirection(sFVector3);
        this.ForceAtom.setForceFieldType(16);
        this.ForceAtom.setShapeOBB(ltu2);
        this.MessageDelegator.a(this.ForceAtom);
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

    private ltu createOBB3Box(SFVector3 sFVector3) {
        assert (this.getSourcePosition() != null);
        ltu ltu2 = new ltu();
        ltu2.Center = new SFVector3(this.getTargetPosition());
        ltu2.luq = new SFVector3(1.0f, 0.0f, 0.0f);
        ltu2.lur = new SFVector3(0.0f, 1.0f, 0.0f);
        ltu2.lus = new SFVector3(0.0f, 0.0f, 1.0f);
        sFVector3.multiply(this.ForceDirectionScale);
        SFVector3 sFVector32 = new SFVector3(1.0f, 1.0f, 1.0f);
        sFVector32.multiply(this.UnitBoxScale);
        sFVector3.add(sFVector32);
        ltu2.eHI = sFVector3;
        return ltu2;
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

    public void setCapForceToXZPlane(boolean bl2) {
        this.CapForceToXZPlane = bl2;
    }

    public float getCapForceToXZPlaneYElevation() {
        return this.CapForceToXZPlaneYElevation;
    }

    public void setCapForceToXZPlaneYElevation(float f2) {
        this.CapForceToXZPlaneYElevation = f2;
    }

    public boolean isAttractForce() {
        return this.AttractForce;
    }

    public void setAttractForce(boolean bl2) {
        this.AttractForce = bl2;
    }

    public float getForceDirectionScale() {
        return this.ForceDirectionScale;
    }

    public void setForceDirectionScale(float f2) {
        this.ForceDirectionScale = f2;
    }

    public float getForceAcceleration() {
        return this.ForceAcceleration;
    }

    public void setForceAcceleration(float f2) {
        this.ForceAcceleration = f2;
    }

    public float getUnitBoxScale() {
        return this.UnitBoxScale;
    }

    public void setUnitBoxScale(float f2) {
        this.UnitBoxScale = f2;
    }
}

