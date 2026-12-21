// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFVector3;

public class SFSpecialEffectMeshSimple
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private boolean NonLinearColorFade = false;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearScale = false;
    private boolean UseSourceRotationIfAvailable = true;
    private SFVector3 DeltaRotation = null;
    private SFVector3 DeltaPosition = null;
    private boolean UseMeshAttachPoint = false;
    private String MeshAttachPointName = "";
    private dpp EffectRelation = null;
    private SFVector3 AttachPointDeltaPos = null;
    private nir AttachPointDeltaRot = null;

    SFSpecialEffectMeshSimple() {
        this.EffectClassType = 54;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkMeshColor();
        this.checkMeshScale();
        if (this.isRelationEffect() && this.EffectRelation == null && this.MeshAtom != null && this.MeshAtom.isResourceAssembledOK()) {
            Object object;
            if (this.UseSourceRotationIfAvailable && this.getSourceRotation() != null) {
                object = new nir(this.DeltaRotation);
                ((nir)object).aco(this.getSourceRotation());
                if (this.UseMeshAttachPoint) {
                    ((nir)object).aco(this.AttachPointDeltaRot);
                }
                this.setDeltaRot((nir)object);
            } else {
                object = new nir(this.DeltaRotation);
                if (this.UseMeshAttachPoint) {
                    ((nir)object).aco(this.AttachPointDeltaRot);
                }
                this.setDeltaRot((nir)object);
            }
            object = new SFVector3(this.DeltaPosition);
            if (this.UseMeshAttachPoint) {
                ((SFVector3)object).add(this.AttachPointDeltaPos);
            }
            this.setDeltaPos((SFVector3)object);
            this.EffectRelation = this.setupPositionalRelation(this.getTargetObjectGUID(), this.MeshAtom.getGUID(), this.getMainEffectObjectType());
        }
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.checkAttachPoint();
        this.createMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectMeshSimple sFSpecialEffectMeshSimple = (SFSpecialEffectMeshSimple)sFSpecialEffect;
        sFSpecialEffectMeshSimple.MeshXML = this.MeshXML;
        sFSpecialEffectMeshSimple.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectMeshSimple.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectMeshSimple.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectMeshSimple.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectMeshSimple.NonLinearScale = this.NonLinearScale;
        sFSpecialEffectMeshSimple.NonLinearColorFade = this.NonLinearColorFade;
        sFSpecialEffectMeshSimple.UseSourceRotationIfAvailable = this.UseSourceRotationIfAvailable;
        sFSpecialEffectMeshSimple.DeltaRotation = this.DeltaRotation;
        sFSpecialEffectMeshSimple.DeltaPosition = this.DeltaPosition;
        sFSpecialEffectMeshSimple.UseMeshAttachPoint = this.UseMeshAttachPoint;
        sFSpecialEffectMeshSimple.MeshAttachPointName = this.MeshAttachPointName;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MeshXML = "";
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.NonLinearScale = true;
        this.NonLinearColorFade = false;
        this.UseSourceRotationIfAvailable = true;
        this.DeltaRotation = new SFVector3();
        this.DeltaPosition = new SFVector3();
        this.UseMeshAttachPoint = false;
        this.MeshAttachPointName = "";
    }

    private void checkAttachPoint() {
        if (!this.UseMeshAttachPoint) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3();
        this.AttachPointDeltaRot = new nir();
        if (this.getTargetObjectGUID() == null) {
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.getTargetObjectGUID());
        if (sFObject == null) {
            return;
        }
        if (!(sFObject instanceof cjc)) {
            return;
        }
        cjc cjc2 = (cjc)sFObject;
        Map map2 = afl.acb(cjc2.getFileName());
        afk afk2 = (afk)map2.get(this.MeshAttachPointName);
        if (afk2 == null) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(afk2.amy());
        this.AttachPointDeltaRot = new nir(afk2.getRotation());
    }

    protected void createMesh() {
        Object object;
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setCollider(true);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.DeltaPosition);
        if (this.UseMeshAttachPoint) {
            sFVector3.add(this.AttachPointDeltaPos);
        }
        this.MeshAtom.setPosition(sFVector3);
        if (this.UseSourceRotationIfAvailable && this.getSourceRotation() != null) {
            object = new nir(this.DeltaRotation);
            ((nir)object).aco(this.getSourceRotation());
            if (this.UseMeshAttachPoint) {
                ((nir)object).aco(this.AttachPointDeltaRot);
            }
            this.MeshAtom.setRotation((nir)object);
        } else {
            object = new nir(this.DeltaRotation);
            if (this.UseMeshAttachPoint) {
                ((nir)object).aco(this.AttachPointDeltaRot);
            }
            this.MeshAtom.setRotation((nir)object);
        }
        object = this.getWaypointBeamColorOverride();
        if (object != null) {
            this.MeshAtom.setDiffuseColor((SFColorRGBA)object);
            this.MeshAtom.setAmbientColor((SFColorRGBA)object);
        } else {
            this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        }
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.aaa(this.MeshAtom);
    }

    protected void removeMesh() {
        if (this.MeshAtom != null) {
            SFSpecialEffectAtom.getSpecialEffectAtomGarbageCollector().setAtomScheduledForRemoval(this.MeshAtom);
            this.MeshAtom = null;
        }
    }

    private void checkMeshColor() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.NonLinearColorFade) {
            f *= f;
        }
        f = nhd.aax(f, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
    }

    private SFColorRGBA getWaypointBeamColorOverride() {
        int n = ron.bwt(this.getGUID());
        if (!smv.ehp(n)) {
            return null;
        }
        return smv.ase(n, 255);
    }

    private void checkMeshScale() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshStartScale == this.MeshEndScale) {
            return;
        }
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.NonLinearScale) {
            f *= f;
        }
        if (f > 1.0f) {
            f = 1.0f;
        }
        float f2 = this.MeshStartScale * (1.0f - f) + this.MeshEndScale * f;
        this.MeshAtom.setScale(f2);
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f) {
        this.MeshEndScale = f;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f) {
        this.MeshStartScale = f;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public boolean isNonLinearColorFade() {
        return this.NonLinearColorFade;
    }

    public void setNonLinearColorFade(boolean bl) {
        this.NonLinearColorFade = bl;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl) {
        this.NonLinearScale = bl;
    }

    public boolean isUseSourceRotationIfAvailable() {
        return this.UseSourceRotationIfAvailable;
    }

    public void setUseSourceRotationIfAvailable(boolean bl) {
        this.UseSourceRotationIfAvailable = bl;
    }

    public SFVector3 getDeltaRotation() {
        return this.DeltaRotation;
    }

    public void setDeltaRotation(SFVector3 sFVector3) {
        this.DeltaRotation = sFVector3;
    }

    public SFVector3 getDeltaPosition() {
        return this.DeltaPosition;
    }

    public void setDeltaPosition(SFVector3 sFVector3) {
        this.DeltaPosition = sFVector3;
    }

    public boolean isUseMeshAttachPoint() {
        return this.UseMeshAttachPoint;
    }

    public void setUseMeshAttachPoint(boolean bl) {
        this.UseMeshAttachPoint = bl;
    }

    public String getMeshAttachPointName() {
        return this.MeshAttachPointName;
    }

    public void setMeshAttachPointName(String string) {
        this.MeshAttachPointName = string;
    }

    @Override
    public SFSpecialEffectAtom getAtom(int n) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

