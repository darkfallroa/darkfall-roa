// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectMeshCircleOrbit
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private bkb TrajectoryOnSpherePlane = null;
    private String MeshXML = null;
    private float XRadius = 10.0f;
    private float ZRadius = 10.0f;
    private float TimeOfOneRevolution = 100.0f;
    private SFColorRGBA MeshColor = SFColorRGBA.BRIGHT_WHITE;

    public SFSpecialEffectMeshCircleOrbit() {
        this.EffectClassType = 37;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (!this.UpdateOutsideCameraRange && this.isCameraReady()) {
            float f2 = SFVector3.distance(this.getTargetPosition(), this.getCameraReadOnlyPosition());
            if (f2 < this.getMaxCamDistUpdateSpecialEffect()) {
                this.updateObject();
            }
        } else {
            this.updateObject();
        }
    }

    private void updateObject() {
        SFVector3 sFVector3 = this.TrajectoryOnSpherePlane.u(this.CurrentTime.TotalTime);
        jei jei2 = this.TrajectoryOnSpherePlane.Pc();
        sFVector3.add(this.getTargetPosition());
        this.MeshAtom.setPosition(sFVector3);
        this.MeshAtom.setRotation(jei2);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createTrajectory();
        this.createMesh();
        this.updateObject();
    }

    private void createTrajectory() {
        this.TrajectoryOnSpherePlane = new bkb();
        this.TrajectoryOnSpherePlane.cM(this.XRadius);
        this.TrajectoryOnSpherePlane.bS(this.ZRadius);
        this.TrajectoryOnSpherePlane.setTimeOfOneRevolution(this.TimeOfOneRevolution);
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(new jei());
        this.MeshAtom.setDiffuseColor(this.MeshColor);
        this.MessageDelegator.a(this.MeshAtom);
    }

    protected void removeMesh() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshCircleOrbit sFSpecialEffectMeshCircleOrbit = (SFSpecialEffectMeshCircleOrbit)sFSpecialEffect;
        sFSpecialEffectMeshCircleOrbit.MeshXML = this.MeshXML;
        sFSpecialEffectMeshCircleOrbit.XRadius = this.XRadius;
        sFSpecialEffectMeshCircleOrbit.ZRadius = this.ZRadius;
        sFSpecialEffectMeshCircleOrbit.TimeOfOneRevolution = this.TimeOfOneRevolution;
        sFSpecialEffectMeshCircleOrbit.MeshColor = this.MeshColor;
    }

    @Override
    public void setDefaultValues() {
        this.MeshXML = "Dummy";
        this.XRadius = 10.0f;
        this.ZRadius = 10.0f;
        this.TimeOfOneRevolution = 100.0f;
        this.MeshColor = SFColorRGBA.BRIGHT_WHITE;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public float getTimeOfOneRevolution() {
        return this.TimeOfOneRevolution;
    }

    public void setTimeOfOneRevolution(float f2) {
        this.TimeOfOneRevolution = f2;
    }

    public float getXRadius() {
        return this.XRadius;
    }

    public void setXRadius(float f2) {
        this.XRadius = f2;
    }

    public float getZRadius() {
        return this.ZRadius;
    }

    public void setZRadius(float f2) {
        this.ZRadius = f2;
    }

    public SFColorRGBA getMeshColor() {
        return this.MeshColor;
    }

    public void setMeshColor(SFColorRGBA sFColorRGBA) {
        this.MeshColor = sFColorRGBA;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n2) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

