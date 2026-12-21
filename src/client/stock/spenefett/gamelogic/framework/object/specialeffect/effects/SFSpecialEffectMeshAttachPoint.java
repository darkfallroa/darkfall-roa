// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFSpecialEffectMeshAttachPoint
extends SFSpecialEffect {
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private SFVector3 ObjectStartRotation = null;
    private String MeshXML = null;
    private SFColorRGBA MeshColor = SFColorRGBA.BRIGHT_WHITE;
    private SFColorRGBA MeshAmbient = SFColorRGBA.BRIGHT_WHITE;
    private String TextureName = null;
    private String GlobalShader = null;
    private float FadeOutTimePercent = 0.8f;
    private SFGUID RelationGUID = null;

    public SFSpecialEffectMeshAttachPoint() {
        this.EffectClassType = 41;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkFadeOut();
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeMesh();
        this.removeAttachPointRelation();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        assert (!this.isRelationEffect()) : "A MeshAttachPointEffect MUST not be relationeffect";
        super.initializeSpecialEffect();
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(this.TargetObjectGUID);
        if (sFObject == null) {
            return;
        }
        if (!(sFObject instanceof cjc)) {
            return;
        }
        cjc cjc2 = (cjc)sFObject;
        afk afk2 = SpecialEffectAttachPointManager.aaa(cjc2.gav(), cjc2.gax(), this.getSourcePosition(), this.getTargetObjectGUID());
        if (afk2 == null) {
            return;
        }
        this.createMesh();
        this.createAttachPointRelation(afk2);
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getMainAtomGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        this.MeshAtom.setPosition(this.getTargetPosition());
        this.MeshAtom.setRotation(new nir(this.ObjectStartRotation));
        this.MeshAtom.setDiffuseColor(this.MeshColor);
        this.MeshAtom.setAmbientColor(this.MeshAmbient);
        this.MeshAtom.setAssembleIntoRepository(true);
        if (this.GlobalShader != null && !this.GlobalShader.equals("")) {
            this.MeshAtom.setGlobalShader(this.GlobalShader);
        }
        if (this.TextureName != null && !this.TextureName.equals("")) {
            this.MeshAtom.setTexture(0, this.TextureName);
        }
        this.MessageDelegator.aaa(this.MeshAtom);
    }

    private void createAttachPointRelation(afk afk2) {
        if (afk2.amw() != 0) {
            return;
        }
        assert (afk2.amw() == 0);
        this.RelationGUID = this.MessageDelegator.kbu();
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(true);
        mlc2.avf(true);
        mlc2.aev(false);
        mlc2.blu(this.getGUID());
        mlc2.bim(this.getTargetObjectGUID());
        mlc2.bin(this.MeshAtom.getGUID());
        mlc2.axs(this.RelationGUID);
        mlc2.abr(afk2.getRotation());
        mlc2.abq(afk2.amy());
        mlc2.aby(afk2.amx());
        mlc2.setScale(new SFVector3(1.0f, 1.0f, 1.0f));
        mlc2.csq(1);
        this.MessageDelegator.aaa(mlc2);
    }

    private void removeAttachPointRelation() {
        if (this.RelationGUID == null) {
            return;
        }
        mlc mlc2 = (mlc)this.MessageDelegator.aae(775);
        mlc2.bjk(false);
        mlc2.avf(true);
        mlc2.aev(false);
        mlc2.blu(this.getGUID());
        mlc2.axs(this.RelationGUID);
        mlc2.csq(2);
        this.MessageDelegator.aaa(mlc2);
        this.MessageDelegator.bel(this.RelationGUID);
        this.RelationGUID = null;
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
        SFSpecialEffectMeshAttachPoint sFSpecialEffectMeshAttachPoint = (SFSpecialEffectMeshAttachPoint)sFSpecialEffect;
        sFSpecialEffectMeshAttachPoint.MeshXML = this.MeshXML;
        sFSpecialEffectMeshAttachPoint.ObjectStartRotation = this.ObjectStartRotation;
        sFSpecialEffectMeshAttachPoint.MeshColor = this.MeshColor;
        sFSpecialEffectMeshAttachPoint.MeshAmbient = this.MeshAmbient;
        sFSpecialEffectMeshAttachPoint.TextureName = this.TextureName;
        sFSpecialEffectMeshAttachPoint.GlobalShader = this.GlobalShader;
        sFSpecialEffectMeshAttachPoint.FadeOutTimePercent = this.FadeOutTimePercent;
    }

    @Override
    public void setDefaultValues() {
        this.ObjectStartRotation = new SFVector3();
        this.MeshXML = "DUMMY";
        this.MeshColor = SFColorRGBA.BRIGHT_WHITE;
        this.MeshAmbient = SFColorRGBA.BRIGHT_WHITE;
        this.TextureName = "";
        this.GlobalShader = "";
        this.FadeOutTimePercent = 0.8f;
    }

    private void checkFadeOut() {
        if (this.MeshAtom == null) {
            return;
        }
        if ((double)this.FadeOutTimePercent < 1.0) {
            double d = this.CurrentTime.TotalTime - this.StartTime.TotalTime;
            float f = (float)(d / this.getDuration());
            if (f < this.FadeOutTimePercent) {
                return;
            }
            SFColorRGBA sFColorRGBA = SFColorRGBA.BRIGHT_WHITE;
            float f2 = (f - this.FadeOutTimePercent) / (1.0f - this.FadeOutTimePercent);
            f2 = nhd.aax(f2, 0.0f, 1.0f);
            SFColorRGBA sFColorRGBA2 = SFColorRGBA.BRIGHT_WHITE_TRANSPARENT;
            SFColorRGBA sFColorRGBA3 = SFColorRGBA.newLerp(sFColorRGBA, sFColorRGBA2, f2);
            this.MeshAtom.setDiffuseColor(sFColorRGBA3);
        }
    }

    public float getFadeOutTimePercent() {
        return this.FadeOutTimePercent;
    }

    public void setFadeOutTimePercent(float f) {
        this.FadeOutTimePercent = f;
    }

    public String getGlobalShader() {
        return this.GlobalShader;
    }

    public void setGlobalShader(String string) {
        this.GlobalShader = string;
    }

    public SFColorRGBA getMeshAmbient() {
        return this.MeshAmbient;
    }

    public void setMeshAmbient(SFColorRGBA sFColorRGBA) {
        this.MeshAmbient = sFColorRGBA;
    }

    public SFColorRGBA getMeshColor() {
        return this.MeshColor;
    }

    public void setMeshColor(SFColorRGBA sFColorRGBA) {
        this.MeshColor = sFColorRGBA;
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }

    public SFVector3 getObjectStartRotation() {
        return this.ObjectStartRotation;
    }

    public void setObjectStartRotation(SFVector3 sFVector3) {
        this.ObjectStartRotation = sFVector3;
    }

    public String getTextureName() {
        return this.TextureName;
    }

    public void setTextureName(String string) {
        this.TextureName = string;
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

