// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGameTime;

public class gfp
extends kyn {
    private cuf gPE = null;
    private beu hiM = null;
    private ph hiN = null;
    private hxl hiO = null;
    private static final int hiP = -2;
    private double hiQ = 0.0;
    private boolean hiR = true;
    private int hiS = -10000;
    private double hiT = 0.0;
    private static final double hiU = 300.0;
    private static final int hiV = 1;
    private static final int hiW = 2;

    public gfp() {
        super(true);
    }

    public void a(cuf cuf2) {
        this.gPE = cuf2;
    }

    public void b(cuf cuf2) {
        this.gPE = null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.hiR && this.hiQ + 3.0 + 0.1 < this.MessageDelegator.yx().TotalTime) {
            this.hiR = true;
            this.bdC();
            assert (this.hiO != null);
            this.MessageDelegator.w(this.hiO);
            this.hiO = null;
        }
        if (this.hiT + 300.0 < this.MessageDelegator.yx().TotalTime) {
            lyd lyd2 = (lyd)this.MessageDelegator.a(26122, this.getGUID(), bvd.cZt);
            lyd2.esG = this.hiM.hp(this.br());
            lyd2.eug = this.br();
            this.MessageDelegator.w(lyd2);
            this.hiT = this.MessageDelegator.yx().TotalTime;
        }
    }

    private boolean bdB() {
        if (this.hiN != null) {
            return false;
        }
        return this.hiO == null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.hiM = new beu();
        this.bdC();
    }

    public void jo() {
        this.q();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.gPE != null && this.gPE.a(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.caC()) {
            case 26116: {
                this.a((ph)sFMessageBase);
                break;
            }
            case 7982: {
                this.b((dmz)sFMessageBase);
                break;
            }
            case 26119: {
                this.a((ftl)sFMessageBase);
                break;
            }
            case 26123: {
                this.a((jll)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ph ph2) {
        if (!this.bdB() || this.hiM == null) {
            hxl hxl2 = (hxl)this.MessageDelegator.a(26117, this.getGUID(), ph2.cC());
            this.MessageDelegator.a(ph2, hxl2);
            hxl2.cW = 2;
            this.MessageDelegator.w(hxl2);
            return;
        }
        this.hiN = ph2;
        kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), ph2.mD);
        kja2.jse = true;
        kja2.kxc = true;
        kja2.bu = 1;
        kja2.ResourceType = this.hiM.KT();
        kja2.jW = this.hiM.hp(this.br());
        this.MessageDelegator.w(kja2);
    }

    private void b(dmz dmz2) {
        assert (dmz2.ac() == 1 || dmz2.ac() == 2);
        if (!dmz2.ewz && dmz2.ac() == 1) {
            kja kja2 = (kja)this.MessageDelegator.a(7981, this.getGUID(), this.hiN.mD);
            kja2.jse = true;
            kja2.kxc = false;
            kja2.bu = 2;
            kja2.ResourceType = this.hiM.KT();
            kja2.jW = this.hiM.hp(this.br());
            this.MessageDelegator.w(kja2);
            return;
        }
        if (!dmz2.ewz) {
            assert (this.hiN != null);
            hxl hxl2 = (hxl)this.MessageDelegator.a(26117, this.getGUID(), this.hiN.cC());
            this.MessageDelegator.a(this.hiN, hxl2);
            hxl2.cW = 3;
            hxl2.sc = this.hiM.KT();
            hxl2.iER = this.hiM.hp(this.br());
            this.MessageDelegator.w(hxl2);
            this.hiN = null;
            return;
        }
        dla dla2 = (dla)this.MessageDelegator.a(26118, this.getGUID(), bvd.cZt);
        dla2.esG = this.hiM.hp(this.br());
        dla2.euh = this.hiM.KT();
        dla2.eug = this.br();
        this.MessageDelegator.w(dla2);
    }

    private void a(ftl ftl2) {
        assert (this.hiN != null);
        hxl hxl2 = (hxl)this.MessageDelegator.a(26117, this.getGUID(), this.hiN.cC());
        this.MessageDelegator.a(ftl2, hxl2);
        hxl2.cW = 1;
        hxl2.iEU = this.hiM.KU();
        if (ftl2.gUf) {
            hxl2.iES = true;
            hxl2.iET = ftl2.gUg;
            this.hiM.KV();
            this.vY(0);
        } else {
            hxl2.iET = this.hiM.ho(this.br());
            hxl2.iES = false;
            this.vY(ftl2.gUg);
        }
        this.q(this.hiM.KW(), this.hiM.KX(), this.hiM.KY());
        this.hiO = hxl2;
        this.hiN = null;
    }

    private void a(jll jll2) {
        this.vY(jll2.gUg);
    }

    private void vY(int n2) {
        int n3 = this.hiS - n2;
        if ((n3 = Math.abs(n3)) > 10) {
            this.kg("Ante: " + this.hiM.hp(this.br()) + " JackPot: " + n2);
            this.hiS = n2;
        }
        this.hiT = this.MessageDelegator.yx().TotalTime;
    }

    private void q(int n2, int n3, int n4) {
        cbe cbe2 = (cbe)this.MessageDelegator.a(26120, this.getGUID(), this.getGUID());
        cbe2.dwb = n2;
        cbe2.dwc = n3;
        cbe2.dwd = n4;
        cbe2.StartTime = this.MessageDelegator.yx().TotalTime;
        cbe2.Duration = 3.0;
        cyc cyc2 = (cyc)this.MessageDelegator.a(11055, this.getGUID(), bvd.cVZ);
        cyc2.egE = (float)this.MessageDelegator.yx().TotalTime + 3.0f;
        cyc2.dzr = cbe2;
        this.MessageDelegator.w(cyc2);
        this.hiQ = this.MessageDelegator.yx().TotalTime;
        this.hiR = false;
    }

    @Override
    protected void q() {
        super.q();
        if (hip.bqA()) {
            // empty if block
        }
    }

    private void bdC() {
        biu biu2 = this.baZ().ju(10544);
        biu biu3 = this.baZ().ju(10560);
        biu biu4 = this.baZ().ju(10576);
        assert (biu2 != null);
        assert (biu3 != null);
        assert (biu4 != null);
        biu2.hT(this.hiM.KW());
        biu3.hT(this.hiM.KX());
        biu4.hT(this.hiM.KY());
    }
}

