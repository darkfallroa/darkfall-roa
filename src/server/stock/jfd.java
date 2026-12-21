// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;

public class jfd
extends aay
implements lct {
    private boolean jxu = false;
    private static final int jxv = 0;
    private static final int jxw = 1;
    private static final int jxx = 2;
    private static final int jxy = 3;
    private static final int jxz = 4;
    private static final int jxA = 5;
    private static final int jxB = 6;
    private int iBF = 1;
    private static final float aNF = 0.0f;
    private static final float aNG = 0.8f;
    private static final SFColorRGBA jxC = new SFColorRGBA(0.0f, 0.0f, 0.5f, 1.0f);
    private static final SFColorRGBA jxD = new SFColorRGBA(0.5f, 0.0f, 0.0f, 1.0f);
    private static final SFColorRGBA jxE = new SFColorRGBA(0.0f, 0.5f, 0.0f, 1.0f);
    private static final SFColorRGBA jxF = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
    private static final SFColorRGBA jxG = new SFColorRGBA(0.1f, 0.5f, 0.1f, 1.0f);
    private static final String jxH = "shaderppfinalunderwater.xml";
    private static final String jxI = "shaderppfinalunderwater.xml";
    private static final String jxJ = "shaderppfinalunderwater.xml";
    private static final String jxK = "shaderppfinalunderwater.xml";

    @Override
    public aay bF() {
        jfd jfd2 = new jfd();
        return jfd2;
    }

    @Override
    public void setActive(boolean bl2) {
        super.setActive(bl2);
        if (bl2 && !this.jxu) {
            this.bPg();
        }
        if (!bl2 && this.jxu) {
            this.EV(1);
            this.bPh();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.bPh();
        if (this.iBF == 1) {
            return;
        }
        this.bPk();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    private void bPg() {
        if (this.acF == null) {
            return;
        }
        gxv gxv2 = this.bPi();
        gxv2.yc(1);
        gxv2.b(false);
        gxv2.ey(false);
        gxv2.a(this.getGUID());
        gxv2.ep(10);
        this.MessageDelegator.a(gxv2);
        this.jxu = true;
    }

    private void bPh() {
        if (!this.jxu) {
            return;
        }
        gxv gxv2 = (gxv)this.MessageDelegator.ef(525);
        gxv2.mP(false);
        gxv2.ey(false);
        gxv2.i(this.getGUID());
        gxv2.gP(10.0f);
        gxv2.gQ(100.0f);
        gxv2.yc(2);
        gxv2.a(this.getGUID());
        this.MessageDelegator.a(gxv2);
        this.jxu = false;
    }

    private gxv bPi() {
        gxv gxv2 = (gxv)this.MessageDelegator.ef(525);
        gxv2.mP(false);
        gxv2.ey(false);
        gxv2.i(this.getGUID());
        gxv2.eq(this.acF.Jr());
        gxv2.a(this.getGUID());
        gxv2.gP(10.0f);
        gxv2.gQ(100.0f);
        return gxv2;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 525: {
                this.a((eiq)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void w(int n2) {
        super.w(n2);
        if (this.iBF == 1) {
            return;
        }
        switch (n2) {
            case 5: {
                this.bPk();
                break;
            }
            case 4: {
                this.bPk();
                break;
            }
        }
    }

    private void EV(int n2) {
        if (this.iBF == n2) {
            return;
        }
        this.iBF = n2;
        switch (this.iBF) {
            case 1: {
                this.bPk();
                break;
            }
            case 3: {
                this.X(jxD);
                this.pr("shaderppfinalunderwater.xml");
                break;
            }
            case 4: {
                this.X(jxE);
                this.pr("shaderppfinalunderwater.xml");
                break;
            }
            case 5: {
                this.X(jxF);
                this.pr("shaderppfinalunderwater.xml");
                break;
            }
            case 2: {
                this.X(jxC);
                this.pr("shaderppfinalunderwater.xml");
                break;
            }
            case 6: {
                this.X(jxG);
                this.pr("shaderppfinalunderwater.xml");
                break;
            }
            default: {
                assert (false) : "Unknown State!";
                break;
            }
        }
    }

    private void X(SFColorRGBA sFColorRGBA) {
        ipi ipi2 = new ipi();
        ipi2.y(this.getGUID());
        ipi2.i(this.getGUID());
        ipi2.jbn = 4;
        ipi2.jbp = sFColorRGBA;
        this.MessageDelegator.a(ipi2);
    }

    private void bPj() {
        if (!this.jxu) {
            return;
        }
        gxv gxv2 = this.bPi();
        gxv2.yc(16);
        this.MessageDelegator.a(gxv2);
    }

    private void a(eiq eiq2) {
        this.bPj();
        if (eiq2.fnB >= 0.0f || eiq2.fnC == 0) {
            this.EV(1);
        } else if (eiq2.fnC == lft.lfk) {
            this.EV(3);
        } else if (eiq2.fnC == lft.lfm) {
            this.EV(4);
        } else if (eiq2.fnC == lft.lfn) {
            this.EV(5);
        } else if (eiq2.fnC == lft.lfo) {
            this.EV(2);
        } else if (eiq2.fnC == lft.lfj) {
            this.EV(6);
        } else {
            this.EV(2);
        }
    }

    private void bPk() {
        ipi ipi2 = new ipi();
        ipi2.y(this.getGUID());
        ipi2.i(this.getGUID());
        ipi2.jbn = 2;
        this.MessageDelegator.a(ipi2);
    }

    private void pr(String string) {
        ipi ipi2 = new ipi();
        ipi2.y(this.getGUID());
        ipi2.i(this.getGUID());
        ipi2.jbn = 1;
        ipi2.jbo = string;
        this.MessageDelegator.a(ipi2);
    }
}

