// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.atoms;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.util.SFVector3;

public class SFSpecialEffectPhysicsForceFieldAtom
extends SFSpecialEffectAtom {
    private eoc ForceFieldRequest = null;

    SFSpecialEffectPhysicsForceFieldAtom() {
        this.AtomClassType = 26;
        this.ObjectType = lft.lcz;
        this.ForceFieldRequest = (eoc)SpecialEffectMessageDelegator.ef(3340);
        this.ForceFieldRequest.ey(false);
        this.ForceFieldRequest.mP(false);
        this.ForceFieldRequest.V = false;
        this.ForceFieldRequest.Active = true;
    }

    @Override
    public void initialize() {
        if (!this.Initialized) {
            this.createPhysicsForceField();
            this.Initialized = true;
        }
    }

    @Override
    public void cleanUp() {
        if (!this.CleanedUp) {
            super.cleanUp();
            if (this.Initialized) {
                this.removePhysicsForceField();
            }
            this.CleanedUp = true;
        }
    }

    private void createPhysicsForceField() {
        this.ForceFieldRequest.i(this.getGUID());
        this.ForceFieldRequest.c(this.getGUID());
        this.ForceFieldRequest.fuc |= 1;
        eoc eoc2 = (eoc)SpecialEffectMessageDelegator.ef(3340);
        eoc2.a(this.ForceFieldRequest);
        eoc2.fuc |= 1;
        this.MessageDelegator.a(eoc2);
    }

    private void removePhysicsForceField() {
        this.ForceFieldRequest.fuc = 2;
        this.MessageDelegator.a(this.ForceFieldRequest);
    }

    public void setDirectionalAcceleration(float f2) {
        this.ForceFieldRequest.DirectionalAcceleration = f2;
    }

    public float getDirectionalAcceleration() {
        return this.ForceFieldRequest.DirectionalAcceleration;
    }

    public void setRadialAcceleration(float f2) {
        this.ForceFieldRequest.RadialAcceleration = f2;
    }

    public float getRadialAcceleration() {
        return this.ForceFieldRequest.RadialAcceleration;
    }

    public void setForceDirection(SFVector3 sFVector3) {
        this.ForceFieldRequest.ForceDirection = sFVector3;
    }

    public SFVector3 getForceDirection() {
        return this.ForceFieldRequest.ForceDirection;
    }

    public void setShapeCylinder(fqp fqp2) {
        this.ForceFieldRequest.fud = fqp2;
    }

    public fqp getShapeCylinder() {
        return this.ForceFieldRequest.fud;
    }

    public void setShapeSphere(fhy fhy2) {
        this.ForceFieldRequest.fuf = fhy2;
    }

    public fhy getShapeSphere() {
        return this.ForceFieldRequest.fuf;
    }

    public void setShapeOBB(ltu ltu2) {
        this.ForceFieldRequest.fue = ltu2;
    }

    public ltu getShapeOBB() {
        return this.ForceFieldRequest.fue;
    }

    public void setForceFieldType(int n2) {
        this.ForceFieldRequest.fuc = n2;
    }
}

