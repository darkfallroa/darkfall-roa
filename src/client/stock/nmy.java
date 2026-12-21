// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class nmy
extends cgf {
    public static final int bufw = 0;
    public static final int bufx = 1;
    public static final int bufy = 1;
    public static final int bufz = 2;
    public static final int buga = 3;
    private SFGUID aob = null;
    private SFGUID qmw = null;
    private SFGUID qmz = null;
    private SFGUID qmx = null;
    private SFGUID qna = null;
    private boolean mhc = false;
    private SFGUID bugb = null;
    private boolean bugc = false;
    private boolean bugd = false;
    private int afnb = 0;

    public SFGUID rbt() {
        return this.aob;
    }

    public SFGUID raa() {
        return this.qmw;
    }

    public void bly(SFGUID sFGUID) {
        this.qmw = sFGUID;
    }

    public SFGUID rab() {
        return this.qmx;
    }

    public void blz(SFGUID sFGUID) {
        this.qmx = sFGUID;
    }

    public SFGUID rac() {
        return this.qmz;
    }

    public void bma(SFGUID sFGUID) {
        this.qmz = sFGUID;
    }

    public SFGUID rad() {
        return this.qna;
    }

    public void bmb(SFGUID sFGUID) {
        this.qna = sFGUID;
    }

    public void doTick(SFGameTime sFGameTime) {
        if (this.mhc) {
            if (this.bugc) {
                this.bugc = false;
                this.dyr(this.afnb);
            }
            if (this.bugd) {
                this.bugd = false;
                this.snp();
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 5120: {
                mrf mrf2 = (mrf)sFResponseBase;
                assert (sFResponseBase.qvs() != null);
                if (!sFResponseBase.qvs().equals(this.bugb)) break;
                assert (sFResponseBase.kph() == 0);
                this.bugb = null;
                this.mhc = true;
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    public void snn() {
        assert (null != this.MessageDelegator);
        assert (!this.mhc);
        this.aob = this.MessageDelegator.kbu();
        mgb mgb2 = (mgb)this.MessageDelegator.aae(3083);
        this.bugb = mgb2.getGUID();
        mgb2.dof(17);
        mgb2.blu(this.getGUID());
        mgb2.bjk(false);
        mgb2.avf(true);
        mgb2.ahm(this.aob);
        mgb2.ahm(this.aob);
        mgb2.bly(this.qmw);
        mgb2.bma(this.qmz);
        mgb2.blv(true);
        mgb2.blz(this.qmx);
        mgb2.bmb(this.qna);
        this.MessageDelegator.aaa(mgb2);
        this.mhc = true;
    }

    public void sno() {
        if (!this.mhc) {
            return;
        }
        assert (null != this.MessageDelegator);
        assert (this.mhc);
        this.mhc = false;
        mgb mgb2 = (mgb)this.MessageDelegator.aae(3083);
        this.bugb = mgb2.getGUID();
        mgb2.dof(2);
        mgb2.blu(this.getGUID());
        mgb2.bjk(false);
        mgb2.avf(false);
        mgb2.ahm(this.aob);
        mgb2.ahm(this.aob);
        this.MessageDelegator.aaa(mgb2);
    }

    private void dyr(int n) {
        assert (null != this.MessageDelegator);
        assert (n >= 0 && n <= 3);
        mgb mgb2 = (mgb)this.MessageDelegator.aae(3083);
        this.bugb = mgb2.getGUID();
        mgb2.dof(512);
        mgb2.blu(this.getGUID());
        mgb2.ahm(this.rbt());
        mgb2.ahm(this.rbt());
        mgb2.bjk(false);
        mgb2.dog(n);
        this.MessageDelegator.aaa(mgb2);
    }

    private void snp() {
        assert (null != this.MessageDelegator);
        mgb mgb2 = (mgb)this.MessageDelegator.aae(3083);
        this.bugb = mgb2.getGUID();
        mgb2.dof(1024);
        mgb2.blu(this.getGUID());
        mgb2.ahm(this.rbt());
        mgb2.ahm(this.rbt());
        mgb2.bjk(false);
        this.MessageDelegator.aaa(mgb2);
    }

    public void snq() {
        this.bugc = true;
        this.afnb = 0;
    }

    public void snr() {
        this.bugc = true;
        this.afnb = 1;
    }

    public void dys(int n) {
        if (n == this.afnb) {
            return;
        }
        this.bugc = true;
        if (!this.mhc) {
            nhv.aav(0, "SFAnimationEyeController", "changeMode() BUT WE ARE NOT READY!");
        }
        this.afnb = n;
    }

    public void sns() {
        this.bugd = true;
    }
}

