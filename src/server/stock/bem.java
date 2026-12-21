// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public abstract class bem
extends esw {
    protected SFGUID bmt;
    protected SFGUID bmu;
    protected SFGUID cmu;
    protected SFGUID cmv;
    protected SFGUID cmw;
    protected final float cmx;
    protected final SFVector3 cmy;
    protected final auo cmz;
    protected final int ResourceType;
    protected boolean cmA = false;
    protected final als cmB;

    public bem(String string, exv exv2, SFVector3 sFVector3) {
        this.ObjectType = 80;
        this.ResourceType = hsj.bvJ().getType(string);
        this.cmz = (auo)hsj.bwl().get(this.ResourceType);
        this.cmB = (als)hsj.bwm().get(this.ResourceType);
        this.MessageDelegator = exv2;
        this.GUID = this.MessageDelegator.DT();
        this.cmy = sFVector3.createCopy();
        this.cmx = (float)hpf.f(-Math.PI, Math.PI);
        this.MessageDelegator.a(this);
    }

    @Override
    public void cleanUp() {
        this.bmt = null;
        this.bmu = null;
        this.cmu = null;
        this.cmv = null;
        this.cmw = null;
    }

    public void Kr() {
        if (this.cmA) {
            return;
        }
        cty cty2 = (cty)this.MessageDelegator.a(11030, this.GUID, this.bmt);
        this.MessageDelegator.w(cty2);
    }

    public int br() {
        return this.ResourceType;
    }

    @Override
    public void initialize() {
        super.initialize();
        cvq cvq2 = (cvq)this.MessageDelegator.a(11015, this.GUID, bvd.cUN);
        cvq2.ecV = false;
        cvq2.dD = this.GUID;
        cvq2.rH = "Monster";
        cvq2.ecW = this.ResourceType;
        cvq2.ecX = this.cmy;
        cvq2.ecY = new jei(0.0f, this.cmx, 0.0f);
        cvq2.ecZ = 1.0f;
        cvq2.aKZ = 0.0f;
        if (this.cmB != null && (double)this.cmB.aHf > 0.0 && (double)this.cmB.aHe > 0.0) {
            cvq2.edc = this.cmB.aHf - (float)Math.random();
            cvq2.edb = this.cmB.aHe * (1.0f + 0.5f * (float)Math.random());
            cvq2.eda = true;
        }
        this.MessageDelegator.w(cvq2);
    }

    public boolean isTerminated() {
        return this.cmA;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 13317: {
                this.a((lkc)sFMessageBase);
                break;
            }
            case 13315: {
                this.ct();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    public void hl(int n2) {
        if (this.bmu == null) {
            return;
        }
        cqi cqi2 = (cqi)this.MessageDelegator.a(13332, this.GUID, this.bmu);
        cqi2.dTp = true;
        cqi2.UL = n2;
        this.MessageDelegator.w(cqi2);
    }

    public void a(int n2, SFGUID sFGUID, SFVector3 sFVector3) {
        if (this.bmu == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.setSpecialEffectType(n2);
        SFVector3 sFVector32 = new SFVector3(sFVector3);
        sFVector32.y -= 1.0f;
        gmp2.setTargetPosition(sFVector32);
        gmp2.setStartTime(0.0);
        gmp2.kt(true);
        gmp2.fL(null);
        gmp2.setTargetObjectGUID(sFGUID);
        gmp2.wC(2);
        gmp2.setSourcePosition(sFVector3);
        this.MessageDelegator.w(gmp2);
    }

    public void a(int n2, SFVector3 sFVector3) {
        if (this.bmu == null) {
            return;
        }
        if (sFVector3 == null) {
            return;
        }
        gmp gmp2 = (gmp)this.MessageDelegator.a(13057, this.GUID, bvd.cZc);
        gmp2.SpecialEffectType = n2;
        gmp2.SourceObjectGUID = null;
        gmp2.TargetObjectGUID = null;
        gmp2.TargetPosition = sFVector3.createCopy();
        this.MessageDelegator.w(gmp2);
    }

    protected void a(dbo dbo2) {
    }

    protected void a(lkc lkc2) {
        this.bmt = lkc2.acH;
        this.cmv = lkc2.bp;
        this.bmu = lkc2.mu;
        this.cmu = lkc2.aNO;
        this.cmw = lkc2.epW;
    }

    protected void ct() {
        this.cmA = true;
        this.selfDestruct();
    }
}

