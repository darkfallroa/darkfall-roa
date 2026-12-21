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
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectBoneAttachPointMesh
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private SFColorRGBA MeshStartColor = null;
    private SFColorRGBA MeshEndColor = null;
    private boolean NonLinearColorFade = false;
    private float MeshStartScale = 1.0f;
    private float MeshEndScale = 1.0f;
    private boolean NonLinearScale = false;
    private SFVector3 DeltaRotation = null;
    private SFVector3 DeltaPosition = null;
    private String MeshAttachPointName = "";
    private SFVector3 AttachPointDeltaPos = null;
    private jei AttachPointDeltaRot = null;
    private String AttachPointBoneName = null;
    private SFGUID AttachPointRelationGUID = null;

    SFSpecialEffectBoneAttachPointMesh() {
        this.EffectClassType = 83;
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeAttachPointRelation();
        this.removeMesh();
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        if (this.MeshAtom == null) {
            return;
        }
        this.checkMeshColor();
        this.checkMeshScale();
        if (this.isRelationEffect() && this.AttachPointRelationGUID == null && this.MeshAtom != null && this.MeshAtom.isResourceAssembledOK()) {
            jei jei2 = new jei(this.DeltaRotation);
            jei2.P(this.AttachPointDeltaRot);
            this.setDeltaRot(jei2);
            SFVector3 sFVector3 = new SFVector3(this.DeltaPosition);
            sFVector3.add(this.AttachPointDeltaPos);
            this.setDeltaPos(sFVector3);
            this.createAttachPointRelation();
        }
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        if (!this.isRelationEffect()) {
            return;
        }
        this.checkAttachPoint();
        if (this.AttachPointBoneName == null || this.AttachPointDeltaPos == null || this.AttachPointDeltaRot == null) {
            return;
        }
        this.createMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void copyValues(SFSpecialEffect sFSpecialEffect) {
        super.copyValues(sFSpecialEffect);
        SFSpecialEffectBoneAttachPointMesh sFSpecialEffectBoneAttachPointMesh = (SFSpecialEffectBoneAttachPointMesh)sFSpecialEffect;
        sFSpecialEffectBoneAttachPointMesh.MeshXML = this.MeshXML;
        sFSpecialEffectBoneAttachPointMesh.MeshStartColor = this.MeshStartColor;
        sFSpecialEffectBoneAttachPointMesh.MeshEndColor = this.MeshEndColor;
        sFSpecialEffectBoneAttachPointMesh.MeshStartScale = this.MeshStartScale;
        sFSpecialEffectBoneAttachPointMesh.MeshEndScale = this.MeshEndScale;
        sFSpecialEffectBoneAttachPointMesh.NonLinearScale = this.NonLinearScale;
        sFSpecialEffectBoneAttachPointMesh.NonLinearColorFade = this.NonLinearColorFade;
        sFSpecialEffectBoneAttachPointMesh.DeltaRotation = this.DeltaRotation;
        sFSpecialEffectBoneAttachPointMesh.DeltaPosition = this.DeltaPosition;
        sFSpecialEffectBoneAttachPointMesh.MeshAttachPointName = this.MeshAttachPointName;
    }

    @Override
    public void setDefaultValues() {
        super.setDefaultValues();
        this.MeshXML = "";
        this.MeshStartColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshEndColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshStartScale = 1.0f;
        this.MeshEndScale = 1.0f;
        this.NonLinearScale = true;
        this.NonLinearColorFade = false;
        this.DeltaRotation = new SFVector3();
        this.DeltaPosition = new SFVector3();
        this.MeshAttachPointName = "";
    }

    private void checkAttachPoint() {
        this.AttachPointDeltaRot = new jei();
        if (!this.isRelationEffect()) {
            return;
        }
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
        if (dqc2.ou() != 0) {
            return;
        }
        if (dqc2.oo() == null) {
            return;
        }
        if (dqc2.oo().equals("")) {
            return;
        }
        if (dqc2.oo().equals("no frame")) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(dqc2.kD());
        this.AttachPointDeltaRot = new jei(dqc2.getRotation());
        this.AttachPointBoneName = dqc2.oo();
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setAssembleIntoRepository(true);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(this.DeltaPosition);
        sFVector3.add(this.AttachPointDeltaPos);
        this.MeshAtom.setPosition(sFVector3);
        jei jei2 = new jei(this.DeltaRotation);
        jei2.P(this.AttachPointDeltaRot);
        this.MeshAtom.setRotation(jei2);
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.a(this.MeshAtom);
    }

    private void createAttachPointRelation() {
        this.AttachPointRelationGUID = this.MessageDelegator.DT();
        hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
        hgf2.ey(false);
        hgf2.mP(true);
        hgf2.ac(false);
        hgf2.b(false);
        hgf2.i(this.getGUID());
        hgf2.bh(this.getTargetObjectGUID());
        hgf2.bi(this.MeshAtom.getGUID());
        hgf2.G(this.AttachPointRelationGUID);
        hgf2.bU(this.getDeltaRot().bPb());
        hgf2.bT(this.getDeltaPos());
        hgf2.bd(this.AttachPointBoneName);
        hgf2.setScale(new SFVector3(this.MeshStartScale, this.MeshStartScale, this.MeshStartScale));
        hgf2.ze(1);
        this.MessageDelegator.a(hgf2);
    }

    private void removeAttachPointRelation() {
        if (this.AttachPointRelationGUID == null) {
            return;
        }
        hgf hgf2 = (hgf)this.MessageDelegator.ef(775);
        hgf2.ey(false);
        hgf2.mP(true);
        hgf2.ac(false);
        hgf2.i(this.getGUID());
        hgf2.G(this.AttachPointRelationGUID);
        hgf2.ze(2);
        this.MessageDelegator.a(hgf2);
        this.AttachPointRelationGUID = null;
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

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public SFColorRGBA getMeshStartColor() {
        return this.MeshStartColor;
    }

    public void setMeshStartColor(SFColorRGBA sFColorRGBA) {
        this.MeshStartColor = sFColorRGBA;
    }

    public SFColorRGBA getMeshEndColor() {
        return this.MeshEndColor;
    }

    public void setMeshEndColor(SFColorRGBA sFColorRGBA) {
        this.MeshEndColor = sFColorRGBA;
    }

    public boolean isNonLinearColorFade() {
        return this.NonLinearColorFade;
    }

    public void setNonLinearColorFade(boolean bl2) {
        this.NonLinearColorFade = bl2;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f2) {
        this.MeshStartScale = f2;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f2) {
        this.MeshEndScale = f2;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl2) {
        this.NonLinearScale = bl2;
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

