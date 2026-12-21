// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.specialeffect.effects;

import java.util.ArrayList;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectAtom;
import spenefett.gamelogic.framework.object.specialeffect.atoms.SFSpecialEffectMeshAtom;
import spenefett.gamelogic.framework.object.specialeffect.effects.SFSpecialEffect;
import spenefett.util.SFVector3;

public class SFSpecialEffectDecapitate
extends SFSpecialEffect {
    private god ObjectBouncer = null;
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
        if (!this.ObjectBouncer.bhe()) {
            return;
        }
        this.ObjectBouncer.kD(false);
        SpecialEffectSplatterManager.j(this.ObjectBouncer.bhn(), 1.0f);
        if (this.ObjectBouncer.isDone()) {
            this.removeMesh();
            this.startBloodSplat();
        }
    }

    private void startBloodSplat() {
        int n2 = lut.Q("se_blood_fountain3");
        if (n2 < 0) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        SFVector3 sFVector3 = new SFVector3(this.ObjectBouncer.bhn());
        gmp2.setTargetPosition(sFVector3);
        gmp2.kt(true);
        this.MessageDelegator.w(gmp2);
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
        int n2 = lut.Q("se_blood_fountain_head");
        if (n2 < 0) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.getGUID(), bvd.cZb);
        gmp2.setSpecialEffectType(n2);
        gmp2.setStartTime(0.0);
        gmp2.setTargetPosition(this.getTargetPosition());
        gmp2.setTargetObjectGUID(this.getTargetObjectGUID());
        gmp2.kt(true);
        this.MessageDelegator.w(gmp2);
    }

    protected void createBouncer() {
        this.ObjectBouncer = new god();
        this.ObjectBouncer.setGUID(this.MessageDelegator.DT());
        this.ObjectBouncer.a(this.MeshAtom);
        SFVector3 sFVector3 = new SFVector3(this.getTargetPosition());
        sFVector3.add(new SFVector3(0.0f, 2.0f, 0.0f));
        this.ObjectBouncer.setStartPosition(sFVector3);
        SFVector3 sFVector32 = new SFVector3((float)Math.random() - 0.5f, 1.0f, (float)Math.random() - 0.5f);
        sFVector32.normalize();
        if (!sFVector32.isNormalized()) {
            sFVector32 = new SFVector3(0.0f, 1.0f, 0.0f);
        }
        this.ObjectBouncer.setStartDirection(sFVector32);
        this.ObjectBouncer.r((float)this.CurrentTime.TotalTime);
        ArrayList arrayList = kvs.cgy();
        arrayList.add(this.getTargetObjectGUID());
        arrayList.add(this.MeshAtom.getGUID());
        this.ObjectBouncer.aJ(arrayList);
        this.MessageDelegator.a(this.ObjectBouncer);
    }

    private void removeHead() {
        kwa kwa2 = (kwa)this.MessageDelegator.ef(1028);
        kwa2.ey(false);
        kwa2.mP(false);
        kwa2.Fs(4);
        kwa2.i(this.getGUID());
        kwa2.c(this.getTargetObjectGUID());
        kwa2.Iq(0);
        kwa2.setVisible(false);
        this.MessageDelegator.a(kwa2);
        bdf bdf2 = (bdf)this.MessageDelegator.aKm().bkz().br(this.getTargetObjectGUID());
        assert (bdf2 != null);
        gcu gcu2 = bdf2.Jv();
        dll dll2 = (dll)gcu2;
        if (dll2.aqH() != null) {
            dll2.aqH().aeb();
        }
    }

    private void removeBouncer() {
        if (this.ObjectBouncer != null) {
            this.MessageDelegator.bv(this.ObjectBouncer.getGUID());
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
        this.MeshAtom.setRotation(new jei());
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

