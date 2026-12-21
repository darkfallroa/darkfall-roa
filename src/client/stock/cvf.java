// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.response.SFResponseBase;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGameTime;

public class cvf
extends ctq
implements cgj {
    private boolean ruv = false;
    private static final int ruw = 0;
    private static final int rux = 1;
    private static final int ruy = 2;
    private static final int ruz = 3;
    private static final int rva = 4;
    private static final int rvb = 5;
    private static final int rvc = 6;
    private int rho = 1;
    private static final float rvd = 0.0f;
    private static final float rve = 0.8f;
    private static final SFColorRGBA rvf = new SFColorRGBA(0.0f, 0.0f, 0.5f, 1.0f);
    private static final SFColorRGBA rvg = new SFColorRGBA(0.5f, 0.0f, 0.0f, 1.0f);
    private static final SFColorRGBA rvh = new SFColorRGBA(0.0f, 0.5f, 0.0f, 1.0f);
    private static final SFColorRGBA rvi = new SFColorRGBA(0.0f, 0.0f, 0.0f, 1.0f);
    private static final SFColorRGBA rvj = new SFColorRGBA(0.1f, 0.5f, 0.1f, 1.0f);
    private static final String rvk = "shaderppfinalunderwater.xml";
    private static final String rvl = "shaderppfinalunderwater.xml";
    private static final String rvm = "shaderppfinalunderwater.xml";
    private static final String rvn = "shaderppfinalunderwater.xml";

    @Override
    public ctq hci() {
        cvf cvf2 = new cvf();
        return cvf2;
    }

    @Override
    public void setActive(boolean bl) {
        super.setActive(bl);
        if (bl && !this.ruv) {
            this.hhn();
        }
        if (!bl && this.ruv) {
            this.bkc(1);
            this.hho();
        }
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    @Override
    public void cleanUp() {
        super.cleanUp();
        this.hho();
        if (this.rho == 1) {
            return;
        }
        this.hhr();
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
    }

    private void hhn() {
        if (this.rha == null) {
            return;
        }
        mmb mmb2 = this.hhp();
        mmb2.dss(1);
        mmb2.ayg(false);
        mmb2.bjk(false);
        mmb2.bll(this.getGUID());
        mmb2.cby(10);
        this.MessageDelegator.aaa(mmb2);
        this.ruv = true;
    }

    private void hho() {
        if (!this.ruv) {
            return;
        }
        mmb mmb2 = (mmb)this.MessageDelegator.aae(525);
        mmb2.avf(false);
        mmb2.bjk(false);
        mmb2.blu(this.getGUID());
        mmb2.axc(10.0f);
        mmb2.axd(100.0f);
        mmb2.dss(2);
        mmb2.bll(this.getGUID());
        this.MessageDelegator.aaa(mmb2);
        this.ruv = false;
    }

    private mmb hhp() {
        mmb mmb2 = (mmb)this.MessageDelegator.aae(525);
        mmb2.avf(false);
        mmb2.bjk(false);
        mmb2.blu(this.getGUID());
        mmb2.apw(this.rha.jst());
        mmb2.bll(this.getGUID());
        mmb2.axc(10.0f);
        mmb2.axd(100.0f);
        return mmb2;
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 525: {
                this.aaa((mst)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public void bij(int n) {
        super.bij(n);
        if (this.rho == 1) {
            return;
        }
        switch (n) {
            case 5: {
                this.hhr();
                break;
            }
            case 4: {
                this.hhr();
                break;
            }
        }
    }

    private void bkc(int n) {
        if (this.rho == n) {
            return;
        }
        this.rho = n;
        switch (this.rho) {
            case 1: {
                this.hhr();
                break;
            }
            case 3: {
                this.aal(rvg);
                this.aop("shaderppfinalunderwater.xml");
                break;
            }
            case 4: {
                this.aal(rvh);
                this.aop("shaderppfinalunderwater.xml");
                break;
            }
            case 5: {
                this.aal(rvi);
                this.aop("shaderppfinalunderwater.xml");
                break;
            }
            case 2: {
                this.aal(rvf);
                this.aop("shaderppfinalunderwater.xml");
                break;
            }
            case 6: {
                this.aal(rvj);
                this.aop("shaderppfinalunderwater.xml");
                break;
            }
            default: {
                assert (false) : "Unknown State!";
                break;
            }
        }
    }

    private void aal(SFColorRGBA sFColorRGBA) {
        met met2 = new met();
        met2.blt(this.getGUID());
        met2.blu(this.getGUID());
        met2.bjjq = 4;
        met2.bjjs = sFColorRGBA;
        this.MessageDelegator.aab(met2);
    }

    private void hhq() {
        if (!this.ruv) {
            return;
        }
        mmb mmb2 = this.hhp();
        mmb2.dss(16);
        this.MessageDelegator.aaa(mmb2);
    }

    private void aaa(mst mst2) {
        this.hhq();
        if (mst2.bneq >= 0.0f || mst2.bner == 0) {
            this.bkc(1);
        } else if (this.rgz != null && this.rgz.goy().gnn() == 1) {
            this.bkc(1);
        } else if (mst2.bner == SFResourceConstants.vbi) {
            this.bkc(3);
        } else if (mst2.bner == SFResourceConstants.vbk) {
            this.bkc(4);
        } else if (mst2.bner == SFResourceConstants.vbl) {
            this.bkc(5);
        } else if (mst2.bner == SFResourceConstants.vbm) {
            this.bkc(2);
        } else if (mst2.bner == SFResourceConstants.vbh) {
            this.bkc(6);
        } else {
            this.bkc(2);
        }
    }

    private void hhr() {
        met met2 = new met();
        met2.blt(this.getGUID());
        met2.blu(this.getGUID());
        met2.bjjq = 2;
        this.MessageDelegator.aab(met2);
    }

    private void aop(String string) {
        met met2 = new met();
        met2.blt(this.getGUID());
        met2.blu(this.getGUID());
        met2.bjjq = 1;
        met2.bjjr = string;
        this.MessageDelegator.aab(met2);
    }
}

