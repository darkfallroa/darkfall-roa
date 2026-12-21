// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class cwx
extends cwu {
    private cgi rwd = null;
    private cww sfp = null;
    private grq sfq = null;
    private grr sfr = null;
    private static final int sfs = -2;
    private double sft = 0.0;
    private boolean sfu = true;
    private int sfv = -10000;
    private double sfw = 0.0;
    private static final double sfx = 300.0;
    private static final int sfy = 1;
    private static final int sfz = 2;

    public cwx() {
        super(true);
    }

    public void aab(cgi cgi2) {
        this.rwd = cgi2;
    }

    public void aac(cgi cgi2) {
        this.rwd = null;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        super.doTick(sFGameTime);
        if (!this.sfu && this.sft + 3.0 + 0.1 < this.MessageDelegator.fcs().TotalTime) {
            this.sfu = true;
            this.hnh();
            assert (this.sfr != null);
            this.MessageDelegator.abd(this.sfr);
            this.sfr = null;
        }
        if (this.sfw + 300.0 < this.MessageDelegator.fcs().TotalTime) {
            grv grv2 = (grv)this.MessageDelegator.aap(26122, this.getGUID(), net.bpgs);
            grv2.ajtc = this.sfp.blf(this.getResourceType());
            grv2.xvl = this.getResourceType();
            this.MessageDelegator.abd(grv2);
            this.sfw = this.MessageDelegator.fcs().TotalTime;
        }
    }

    private boolean hng() {
        if (this.sfq != null) {
            return false;
        }
        return this.sfr == null;
    }

    @Override
    public void initialize() {
        super.initialize();
        this.sfp = new cww();
        this.hnh();
    }

    public void gxe() {
        this.gwm();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (this.rwd != null && this.rwd.aaa(sFMessageBase, this)) {
            return;
        }
        switch (sFMessageBase.kor()) {
            case 26116: {
                this.aaa((grq)sFMessageBase);
                break;
            }
            case 7982: {
                this.aaa((fxa)sFMessageBase);
                break;
            }
            case 26119: {
                this.aaa((gry)sFMessageBase);
                break;
            }
            case 26123: {
                this.aaa((grw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(grq grq2) {
        if (!this.hng() || this.sfp == null) {
            grr grr2 = (grr)this.MessageDelegator.aap(26117, this.getGUID(), grq2.aej());
            this.MessageDelegator.aab(grq2, grr2);
            grr2.agn = 2;
            this.MessageDelegator.abd(grr2);
            return;
        }
        this.sfq = grq2;
        fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), grq2.mvx);
        fwz2.acom = true;
        fwz2.aiks = true;
        fwz2.nhn = 1;
        fwz2.ResourceType = this.sfp.hna();
        fwz2.gjm = this.sfp.blf(this.getResourceType());
        this.MessageDelegator.abd(fwz2);
    }

    private void aaa(fxa fxa2) {
        assert (fxa2.hqo() == 1 || fxa2.hqo() == 2);
        if (!fxa2.aikt && fxa2.hqo() == 1) {
            fwz fwz2 = (fwz)this.MessageDelegator.aap(7981, this.getGUID(), this.sfq.mvx);
            fwz2.acom = true;
            fwz2.aiks = false;
            fwz2.nhn = 2;
            fwz2.ResourceType = this.sfp.hna();
            fwz2.gjm = this.sfp.blf(this.getResourceType());
            this.MessageDelegator.abd(fwz2);
            return;
        }
        if (!fxa2.aikt) {
            assert (this.sfq != null);
            grr grr2 = (grr)this.MessageDelegator.aap(26117, this.getGUID(), this.sfq.aej());
            this.MessageDelegator.aab(this.sfq, grr2);
            grr2.agn = 3;
            grr2.hhc = this.sfp.hna();
            grr2.ajst = this.sfp.blf(this.getResourceType());
            this.MessageDelegator.abd(grr2);
            this.sfq = null;
            return;
        }
        grx grx2 = (grx)this.MessageDelegator.aap(26118, this.getGUID(), net.bpgs);
        grx2.ajtc = this.sfp.blf(this.getResourceType());
        grx2.ajte = this.sfp.hna();
        grx2.xvl = this.getResourceType();
        this.MessageDelegator.abd(grx2);
    }

    private void aaa(gry gry2) {
        assert (this.sfq != null);
        grr grr2 = (grr)this.MessageDelegator.aap(26117, this.getGUID(), this.sfq.aej());
        this.MessageDelegator.aab(gry2, grr2);
        grr2.agn = 1;
        grr2.ajsw = this.sfp.hnb();
        if (gry2.ajtf) {
            grr2.ajsu = true;
            grr2.ajsv = gry2.ajtd;
            this.sfp.hnc();
            this.blg(0);
        } else {
            grr2.ajsv = this.sfp.ble(this.getResourceType());
            grr2.ajsu = false;
            this.blg(gry2.ajtd);
        }
        this.aai(this.sfp.hnd(), this.sfp.hne(), this.sfp.hnf());
        this.sfr = grr2;
        this.sfq = null;
    }

    private void aaa(grw grw2) {
        this.blg(grw2.ajtd);
    }

    private void blg(int n) {
        int n2 = this.sfv - n;
        if ((n2 = Math.abs(n2)) > 10) {
            this.aoh("Ante: " + this.sfp.blf(this.getResourceType()) + " JackPot: " + n);
            this.sfv = n;
        }
        this.sfw = this.MessageDelegator.fcs().TotalTime;
    }

    private void aai(int n, int n2, int n3) {
        grs grs2 = (grs)this.MessageDelegator.aap(26120, this.getGUID(), this.getGUID());
        grs2.ajsx = n;
        grs2.ajsy = n2;
        grs2.ajsz = n3;
        grs2.StartTime = this.MessageDelegator.fcs().TotalTime;
        grs2.Duration = 3.0;
        gxo gxo2 = (gxo)this.MessageDelegator.aap(11055, this.getGUID(), net.boyz);
        gxo2.akbu = (float)this.MessageDelegator.fcs().TotalTime + 3.0f;
        gxo2.aiwv = grs2;
        this.MessageDelegator.abd(gxo2);
        this.sft = this.MessageDelegator.fcs().TotalTime;
        this.sfu = false;
    }

    @Override
    public void gwm() {
        super.gwm();
        if (SFDarkfallConfig.sah()) {
            // empty if block
        }
    }

    private void hnh() {
        afx afx2 = this.gvz().adi(10544);
        afx afx3 = this.gvz().adi(10560);
        afx afx4 = this.gvz().adi(10576);
        assert (afx2 != null);
        assert (afx3 != null);
        assert (afx4 != null);
        afx2.aet(this.sfp.hnd());
        afx3.aet(this.sfp.hne());
        afx4.aet(this.sfp.hnf());
    }
}

