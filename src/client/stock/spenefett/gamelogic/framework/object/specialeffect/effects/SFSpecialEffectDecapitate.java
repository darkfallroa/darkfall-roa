// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.ArrayList;
import spenefett.gamelogic.framework.object.physicalobject.SFPhysicalObject;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectDecapitate
extends SFSpecialEffect {
    private dps ObjectBouncer = null;
    private SFSpecialEffectMeshAtom MeshAtom = null;
    private String MeshXML = null;
    private String BoneHeadAttachPointName = null;
    private String HeadAttachPointName = null;

    public SFSpecialEffectDecapitate() {
        this.EffectClassType = 36;
    }

    @Override
    protected void doTickSpecialEffect() {
        super.doTickSpecialEffect();
        this.checkForHits();
    }

    private void checkForHits() {
        if (this.ObjectBouncer == null) {
            return;
        }
        if (!this.ObjectBouncer.jgm()) {
            return;
        }
        this.ObjectBouncer.asg(false);
        SpecialEffectSplatterManager.aao(this.ObjectBouncer.jgw(), 1.0f);
        if (this.ObjectBouncer.jgv()) {
            this.removeMesh();
            this.startBloodSplat();
        }
    }

    private void startBloodSplat() {
        int n = SFSpecialEffectConstants.ago("se_blood_fountain3");
        if (n < 0) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        SFVector3 sFVector3 = new SFVector3(this.ObjectBouncer.jgw());
        gsk2.adm(sFVector3);
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
    }

    @Override
    protected void cleanUpSpecialEffect() {
        super.cleanUpSpecialEffect();
        this.removeBouncer();
        this.removeMesh();
    }

    @Override
    protected int getMainEffectObjectType() {
        return 1;
    }

    @Override
    protected void initializeSpecialEffect() {
        super.initializeSpecialEffect();
        this.createMesh();
        this.createBouncer();
        this.removeHead();
    }

    private void createFountainSFX() {
        int n = SFSpecialEffectConstants.ago("se_blood_fountain_head");
        if (n < 0) {
            return;
        }
        gsk gsk2 = (gsk)this.MessageDelegator.aap(13057, this.getGUID(), net.bpfw);
        gsk2.setSpecialEffectType(n);
        gsk2.setStartTime(0.0);
        gsk2.adm(this.getTargetPosition());
        gsk2.setTargetObjectGUID(this.getTargetObjectGUID());
        gsk2.ays(true);
        this.MessageDelegator.abd(gsk2);
    }

    protected void createBouncer() {
        this.ObjectBouncer = new dps();
        this.ObjectBouncer.setGUID(this.MessageDelegator.kbu());
        this.ObjectBouncer.aab(this.MeshAtom);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(new SFVector3(0.0f, 2.0f, 0.0f));
        this.ObjectBouncer.setStartPosition(sFVector3);
        SFVector3 sFVector32 = new SFVector3((float)Math.random() - 0.5f, 1.0f, (float)Math.random() - 0.5f);
        sFVector32.normalize();
        if (!sFVector32.isNormalized()) {
            sFVector32 = new SFVector3(0.0f, 1.0f, 0.0f);
        }
        this.ObjectBouncer.setStartDirection(sFVector32);
        this.ObjectBouncer.anw((float)this.CurrentTime.TotalTime);
        ArrayList arrayList = ner.rzj();
        arrayList.add(this.getTargetObjectGUID());
        arrayList.add(this.MeshAtom.getGUID());
        this.ObjectBouncer.ada(arrayList);
        this.MessageDelegator.aaa(this.ObjectBouncer);
    }

    private void removeHead() {
        mjb mjb2 = (mjb)this.MessageDelegator.aae(1028);
        mjb2.bjk(false);
        mjb2.avf(false);
        mjb2.cqm(4);
        mjb2.blu(this.getGUID());
        mjb2.ahm(this.getTargetObjectGUID());
        mjb2.dqm(0);
        mjb2.setVisible(false);
        this.MessageDelegator.aaa(mjb2);
        cjc cjc2 = (cjc)this.MessageDelegator.kbw().kbs().aad(this.getTargetObjectGUID());
        assert (cjc2 != null);
        SFPhysicalObject sFPhysicalObject = cjc2.gbc();
        cuv cuv2 = (cuv)sFPhysicalObject;
        if (cuv2.hfu() != null) {
            cuv2.hfu().hlx();
        }
    }

    private void removeBouncer() {
        if (this.ObjectBouncer != null) {
            this.MessageDelegator.aoi(this.ObjectBouncer.getGUID());
        }
    }

    protected void createMesh() {
        this.MeshAtom = (SFSpecialEffectMeshAtom)AtomFactory.createSpecialEffectAtom(11);
        this.MeshAtom.setGUID(this.getNewEffectGuid());
        this.MeshAtom.setActive(true);
        this.MeshAtom.setDefaultValues();
        this.MeshAtom.setMeshXML(this.MeshXML);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(new SFVector3(0.0f, 2.0f, 0.0f));
        this.MeshAtom.setPosition(sFVector3);
        this.MeshAtom.setRotation(new nir());
        this.MessageDelegator.aaa(this.MeshAtom);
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
        SFSpecialEffectDecapitate sFSpecialEffectDecapitate = (SFSpecialEffectDecapitate)sFSpecialEffect;
        sFSpecialEffectDecapitate.MeshXML = this.MeshXML;
    }

    @Override
    public void setDefaultValues() {
        this.MeshXML = "DUMMY";
    }

    public String getMeshXML() {
        return this.MeshXML;
    }

    public void setMeshXML(String string) {
        this.MeshXML = string;
    }
}

