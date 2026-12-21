// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.Map;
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
    private kli EffectRelation = null;
    private SFVector3 AttachPointDeltaPos = null;
    private jei AttachPointDeltaRot = null;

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
                object = new jei(this.DeltaRotation);
                ((jei)object).P(this.getSourceRotation());
                if (this.UseMeshAttachPoint) {
                    ((jei)object).P(this.AttachPointDeltaRot);
                }
                this.setDeltaRot((jei)object);
            } else {
                object = new jei(this.DeltaRotation);
                if (this.UseMeshAttachPoint) {
                    ((jei)object).P(this.AttachPointDeltaRot);
                }
                this.setDeltaRot((jei)object);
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
        this.AttachPointDeltaRot = new jei();
        if (this.getTargetObjectGUID() == null) {
            return;
        }
        kof kof2 = this.MessageDelegator.aKm().bkz().br(this.getTargetObjectGUID());
        if (kof2 == null) {
            return;
        }
        if (!(kof2 instanceof bdf)) {
            return;
        }
        bdf bdf2 = (bdf)kof2;
        Map map2 = ezk.iG(bdf2.getFileName());
        dqc dqc2 = (dqc)map2.get(this.MeshAttachPointName);
        if (dqc2 == null) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(dqc2.kD());
        this.AttachPointDeltaRot = new jei(dqc2.getRotation());
    }

    protected void createMesh() {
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
            jei jei2 = new jei(this.DeltaRotation);
            jei2.P(this.getSourceRotation());
            if (this.UseMeshAttachPoint) {
                jei2.P(this.AttachPointDeltaRot);
            }
            this.MeshAtom.setRotation(jei2);
        } else {
            jei jei3 = new jei(this.DeltaRotation);
            if (this.UseMeshAttachPoint) {
                jei3.P(this.AttachPointDeltaRot);
            }
            this.MeshAtom.setRotation(jei3);
        }
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.a(this.MeshAtom);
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
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.NonLinearColorFade) {
            f2 *= f2;
        }
        f2 = izc.r(f2, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f2);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
    }

    private void checkMeshScale() {
        if (this.hasInfiniteDuration()) {
            return;
        }
        if (this.MeshStartScale == this.MeshEndScale) {
            return;
        }
        double d2 = this.MessageDelegator.yx().TotalTime - this.StartTime.TotalTime;
        float f2 = (float)(d2 / this.getDuration());
        if (this.NonLinearScale) {
            f2 *= f2;
        }
        if (f2 > 1.0f) {
            f2 = 1.0f;
        }
        float f3 = this.MeshStartScale * (1.0f - f2) + this.MeshEndScale * f2;
        this.MeshAtom.setScale(f3);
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

    public void setMeshEndScale(float f2) {
        this.MeshEndScale = f2;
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

    public void setMeshStartScale(float f2) {
        this.MeshStartScale = f2;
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

    public void setNonLinearColorFade(boolean bl2) {
        this.NonLinearColorFade = bl2;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl2) {
        this.NonLinearScale = bl2;
    }

    public boolean isUseSourceRotationIfAvailable() {
        return this.UseSourceRotationIfAvailable;
    }

    public void setUseSourceRotationIfAvailable(boolean bl2) {
        this.UseSourceRotationIfAvailable = bl2;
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

    public void setUseMeshAttachPoint(boolean bl2) {
        this.UseMeshAttachPoint = bl2;
    }

    public String getMeshAttachPointName() {
        return this.MeshAttachPointName;
    }

    public void setMeshAttachPointName(String string) {
        this.MeshAttachPointName = string;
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

