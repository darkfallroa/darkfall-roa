// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class fxx
extends esw
implements lct {
    private boolean vJ = true;
    private boolean gYS = false;
    private boolean gYT = false;
    private awz gYU = new awz();
    private eem gYV = new eem();
    private cor gYW = new cor();
    private kzb gYX = new kzb();
    private ksi gYY = new ksi();
    private bti gYZ = new bti();
    private kjd gZa = new kjd();
    private hxu gZb = new hxu();
    private afv gZc = new afv();
    private ixm gZd = new ixm();
    private fip gZe = new fip();
    private bnx gZf = new bnx();
    private dad gZg = new dad();

    public fxx() {
        this.gZg.a(this);
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    private void aYp() {
        this.gYU.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYU);
        this.gYV.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYV);
        this.gYW.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYW);
        this.gYX.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYX);
        this.gYY.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYY);
        this.gYZ.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gYZ);
        this.gZa.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gZa);
        this.gZb.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gZb);
        this.gZc.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gZc);
        this.gZd.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gZd);
        this.gZe.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gZe);
        this.gZf.setGUID(this.MessageDelegator.DT());
        this.MessageDelegator.a(this.gZf);
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.MessageDelegator.bv(this.gYU.getGUID());
        this.MessageDelegator.bv(this.gYV.getGUID());
        this.MessageDelegator.bv(this.gYW.getGUID());
        this.MessageDelegator.bv(this.gYX.getGUID());
        this.MessageDelegator.bv(this.gYY.getGUID());
        this.MessageDelegator.bv(this.gYZ.getGUID());
        this.MessageDelegator.bv(this.gZa.getGUID());
        this.MessageDelegator.bv(this.gZb.getGUID());
        this.MessageDelegator.bv(this.gZc.getGUID());
        this.MessageDelegator.bv(this.gZd.getGUID());
        this.MessageDelegator.bv(this.gZe.getGUID());
        this.MessageDelegator.bv(this.gZg.getGUID());
        this.MessageDelegator.bv(this.gZf.getGUID());
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.vJ) {
            this.vJ = false;
            this.gZg.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.gZg);
            this.aYp();
        }
        if (this.gYT) {
            if (!this.gYS) {
                return;
            }
            this.aYq();
            this.gYT = false;
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2575: {
                this.a((bou)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aYq() {
        itp itp2 = new itp();
        this.gYU.b(itp2);
        this.gYV.b(itp2);
        this.gYW.b(itp2);
        this.gYX.b(itp2);
        this.gYY.b(itp2);
        this.gYZ.b(itp2);
        this.gZa.b(itp2);
        this.gZb.b(itp2);
        this.gZc.b(itp2);
        this.gZd.b(itp2);
        this.gZe.b(itp2);
        this.gZf.b(itp2);
        bou bou2 = (bou)this.MessageDelegator.a(2575, this.getGUID(), bvd.cXH);
        bou2.cJj = itp2;
        this.MessageDelegator.w(bou2);
    }

    private void a(bou bou2) {
        if (bou2.cJj == null) {
            this.gYS = true;
            return;
        }
        itp itp2 = bou2.cJj;
        if (bou2.cJk) {
            this.gYU.a(itp2);
            this.gYV.a(itp2);
            this.gYW.a(itp2);
            this.gYX.a(itp2);
            this.gYY.a(itp2);
            this.gZa.a(itp2);
            this.gZb.a(itp2);
            this.gZc.a(itp2);
            this.gZd.a(itp2);
            this.gZf.a(itp2);
            return;
        }
        this.gYU.a(itp2);
        this.gYV.a(itp2);
        this.gYW.a(itp2);
        this.gYX.a(itp2);
        this.gYY.a(itp2);
        this.gYZ.a(itp2);
        this.gZa.a(itp2);
        this.gZb.a(itp2);
        this.gZc.a(itp2);
        this.gZd.a(itp2);
        this.gZe.a(itp2);
        this.gZf.a(itp2);
    }

    public awz aYr() {
        return this.gYU;
    }

    public eem aYs() {
        return this.gYV;
    }

    public cor aYt() {
        return this.gYW;
    }

    public kzb aYu() {
        return this.gYX;
    }

    public ksi aYv() {
        return this.gYY;
    }

    public bti aYw() {
        return this.gYZ;
    }

    public kjd aYx() {
        return this.gZa;
    }

    public hxu aYy() {
        return this.gZb;
    }

    public afv aYz() {
        return this.gZc;
    }

    public ixm aYA() {
        return this.gZd;
    }

    public fip aYB() {
        return this.gZe;
    }

    public dad aYC() {
        return this.gZg;
    }

    public bnx aYD() {
        return this.gZf;
    }

    public boolean aYE() {
        return this.gYT;
    }

    public void jo(boolean bl2) {
        this.gYT = bl2;
    }
}

