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
    private nir AttachPointDeltaRot = null;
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
            nir nir2 = new nir(this.DeltaRotation);
            nir2.aco(this.AttachPointDeltaRot);
            this.setDeltaRot(nir2);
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
        this.AttachPointDeltaRot = new nir();
        if (!this.isRelationEffect()) {
            return;
        }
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
        if (afk2.amw() != 0) {
            return;
        }
        if (afk2.amx() == null) {
            return;
        }
        if (afk2.amx().equals("")) {
            return;
        }
        if (afk2.amx().equals("no frame")) {
            return;
        }
        this.AttachPointDeltaPos = new SFVector3(afk2.amy());
        this.AttachPointDeltaRot = new nir(afk2.getRotation());
        this.AttachPointBoneName = afk2.amx();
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
        nir nir2 = new nir(this.DeltaRotation);
        nir2.aco(this.AttachPointDeltaRot);
        this.MeshAtom.setRotation(nir2);
        this.MeshAtom.setDiffuseColor(this.MeshStartColor);
        if (this.MeshStartScale != 1.0f) {
            this.MeshAtom.setScale(this.MeshStartScale);
        }
        this.MessageDelegator.aaa(this.MeshAtom);
    }

    private void createAttachPointRelation() {
        this.AttachPointRelationGUID = this.MessageDelegator.kbu();
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(false);
        mlc2.avf(true);
        mlc2.aev(false);
        mlc2.ayg(false);
        mlc2.blu(this.getGUID());
        mlc2.bim(this.getTargetObjectGUID());
        mlc2.bin(this.MeshAtom.getGUID());
        mlc2.axs(this.AttachPointRelationGUID);
        mlc2.abr(this.getDeltaRot().shq());
        mlc2.abq(this.getDeltaPos());
        mlc2.aby(this.AttachPointBoneName);
        mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        mlc2.csq(1);
        this.MessageDelegator.aaa(mlc2);
    }

    private void removeAttachPointRelation() {
        if (this.AttachPointRelationGUID == null) {
            return;
        }
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(false);
        mlc2.avf(true);
        mlc2.aev(false);
        mlc2.blu(this.getGUID());
        mlc2.axs(this.AttachPointRelationGUID);
        mlc2.csq(2);
        this.MessageDelegator.aaa(mlc2);
        this.MessageDelegator.bel(this.AttachPointRelationGUID);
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
        double d = this.MessageDelegator.fcs().TotalTime - this.StartTime.TotalTime;
        float f = (float)(d / this.getDuration());
        if (this.NonLinearColorFade) {
            f *= f;
        }
        f = nhd.aax(f, 0.0f, 1.0f);
        SFColorRGBA sFColorRGBA = SFColorRGBA.newLerp(this.MeshStartColor, this.MeshEndColor, f);
        this.MeshAtom.setDiffuseColor(sFColorRGBA);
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

    public void setNonLinearColorFade(boolean bl) {
        this.NonLinearColorFade = bl;
    }

    public float getMeshStartScale() {
        return this.MeshStartScale;
    }

    public void setMeshStartScale(float f) {
        this.MeshStartScale = f;
    }

    public float getMeshEndScale() {
        return this.MeshEndScale;
    }

    public void setMeshEndScale(float f) {
        this.MeshEndScale = f;
    }

    public boolean isNonLinearScale() {
        return this.NonLinearScale;
    }

    public void setNonLinearScale(boolean bl) {
        this.NonLinearScale = bl;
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
    public SFSpecialEffectAtom getAtom(int n) {
        return this.MeshAtom;
    }

    @Override
    public int getAtomCount() {
        return 1;
    }
}

