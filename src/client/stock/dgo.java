// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.inventory.SFContainerViewManager;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants;
import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$InventoryType;
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dgo
extends dgn
implements cgj {
    public static final int vsr = 1;
    private cxe vss = null;
    boolean vst = false;
    private cxe vsu = null;
    boolean vsv = false;
    private boolean vsw = false;
    private double vsx = 0.0;
    private boolean qsi = false;
    private boolean hdc = false;
    private nhe vsy = null;

    public dgo(int n) {
        super(n, false);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.hdc) {
            if (this.vsw && this.vsx <= sFGameTime.TotalTime) {
                this.ikv();
                this.azs(1);
            }
        } else {
            if (this.vss == null || !this.vss.ffv()) {
                return;
            }
            if (this.vsu == null || !this.vsu.ffv()) {
                return;
            }
            this.hdc = true;
            if (SFDarkfallConfig.sah() && !this.vsn) {
                return;
            }
            this.vss.hag().fgb().aaa(new dgp(this));
            this.vsu.hag().fgb().aac(SFInventoryConstants$InventoryType.INVENTORY_TRADING_OTHER);
            this.vsu.hag().fgb().aaa(new dgq(this));
            this.ikx();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 12289: {
                this.aac((geo)sFMessageBase);
                break;
            }
            case 12290: {
                this.aab((geu)sFMessageBase);
                break;
            }
            case 4871: {
                this.aaa((gkh)sFMessageBase);
                break;
            }
            case 4878: {
                this.aab((gko)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            case 18438: {
                this.aaa((hdc)sFMessageBase);
                break;
            }
            case 18440: {
                this.aac((hde)sFMessageBase);
                break;
            }
            case 18441: {
                this.aaa((hct)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void bag(SFGUID sFGUID) {
        if (this.vso.equals(sFGUID)) {
            assert (this.vss == null);
            this.vss = (cxe)this.bap(sFGUID);
        } else if (this.vsp.equals(sFGUID)) {
            assert (this.vsu == null);
            this.vsu = (cxe)this.bap(sFGUID);
        } else {
            return;
        }
        this.Active = true;
    }

    void iku() {
        this.vsw = true;
        this.vsx = this.MessageDelegator.fcs().TotalTime + 1.0;
    }

    private void ikv() {
        this.vsw = false;
        this.vsx = 0.0;
    }

    private float ikw() {
        assert (this.hdc);
        if (this.vss == null) {
            return 0.0f;
        }
        if (this.vsu == null) {
            return 0.0f;
        }
        if (this.vsu.hag() == null) {
            return 0.0f;
        }
        if (this.vsu.hag().fgb() == null) {
            return 0.0f;
        }
        float f = this.iki().gpr().hag().fgb().fmi().fro();
        float f2 = this.vss.hag().fgb().fmi().fro();
        float f3 = this.vsu.hag().fgb().fmi().fro();
        return f - f2 + f3;
    }

    private void aac(geo geo2) {
        if (geo2.pnz <= 0) {
            return;
        }
        if (geo2.aiph <= 0) {
            return;
        }
        switch (geo2.aiph) {
            case 1: {
                if (this.vsy != null) {
                    return;
                }
                this.vsy = new nhe();
                this.vsy.ahsc = geo2.aej();
                this.vsy.pnz = geo2.pnz;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aab(geu geu2) {
        if (geu2.aiph <= 0) {
            return;
        }
        switch (geu2.aiph) {
            case 1: {
                if (this.vsy == null) {
                    return;
                }
                this.vsy = null;
                break;
            }
            default: {
                return;
            }
        }
    }

    private void aaa(gkh gkh2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gkh2.vso == null) {
            return;
        }
        if (gkh2.vsp == null) {
            return;
        }
        if (gkh2.vsq == null) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vsn = gkh2.vsn;
        this.vso = net.acu(gkh2.vso, this.GUID.getNodeID());
        this.vsp = net.acu(gkh2.vsp, this.GUID.getNodeID());
        this.vsq = gkh2.vsq;
        this.baq(this.vso);
        this.baq(this.vsp);
    }

    private void aab(gko gko2) {
        gko gko3;
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        if (SFDarkfallConfig.sah() && !this.vsn) {
            this.vso = null;
            this.vsp = null;
            this.ikp();
            return;
        }
        if (this.vss != null) {
            gko2.aal(this.GUID);
            gko2.bfa(this.vso);
            this.MessageDelegator.abd(gko2);
        }
        if (this.vsu != null) {
            gko3 = (gko)gko2.clone();
            gko3.aal(this.GUID);
            gko3.bfa(this.vsp);
            this.MessageDelegator.abd(gko3);
        }
        if (this.qsi) {
            gko3 = (gko)this.MessageDelegator.aap(4878, this.GUID, net.bpct);
            this.MessageDelegator.abd(gko3);
        }
        this.vso = null;
        this.vsp = null;
        this.ikp();
    }

    private void aaa(gkp gkp2) {
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
        if (!SFDarkfallConfig.sah() && !this.vsn) {
            this.vss = null;
            this.vsu = null;
            return;
        }
        gko gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, net.bpct);
        this.MessageDelegator.abd(gko2);
        gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.vso);
        this.MessageDelegator.abd(gko2);
        gko2 = (gko)this.MessageDelegator.aap(4878, this.GUID, this.vsp);
        this.MessageDelegator.abd(gko2);
        this.vss = null;
        this.vsu = null;
        this.qsi = false;
    }

    private void aaa(hct hct2) {
        switch (hct2.afnn) {
            case 1: {
                this.vst = hct2.sji;
                this.vsv = hct2.sji;
                break;
            }
            case 2: {
                if (this.vsv == hct2.sji) {
                    return;
                }
                this.vsv = hct2.sji;
                break;
            }
            case 3: {
                if (this.vst == hct2.sji) {
                    return;
                }
                this.vst = hct2.sji;
                break;
            }
            default: {
                return;
            }
        }
        if (this.hdc) {
            this.iku();
            this.azs(1);
        }
    }

    private void aaa(hdc hdc2) {
        cdb cdb2;
        cdl cdl2;
        cuu cuu2;
        assert (this.hdc);
        hdd hdd2 = (hdd)this.MessageDelegator.aap(18439, this.GUID, hdc2.aej());
        hdd2.vst = this.vst;
        hdd2.vsv = this.vsv;
        hdd2.vsw = this.vsw;
        hdd2.grw = SFInventoryConstants.omf;
        dge dge2 = this.iki();
        if (dge2 != null && (cuu2 = dge2.gpr()) != null && (cdl2 = cuu2.hag()) != null && (cdb2 = cdl2.fgb()) != null) {
            hdd2.grw = cdb2.fmh();
        }
        hdd2.akhz = this.ikw();
        this.MessageDelegator.abd(hdd2);
    }

    private void aac(hde hde2) {
        assert (this.hdc);
        assert (this.vss != null);
        assert (this.vsu != null);
        if (this.vsw) {
            this.azs(1);
            return;
        }
        if (this.vst == hde2.sji) {
            this.azs(1);
            return;
        }
        if (this.vsu.hag() == null) {
            this.azs(1);
            return;
        }
        if (this.vsu.hag().fgb() == null) {
            this.azs(1);
            return;
        }
        this.vst = hde2.sji;
        this.iku();
        hde2.aal(this.GUID);
        hde2.bfa(this.iko());
        if (this.vst) {
            hde2.sjj = this.vss.hag().fgb().fmi().fqw();
            hde2.sjk = this.vsu.hag().fgb().fmi().fqw();
            if (hde2.sjj.length == 0 && hde2.sjk.length == 0) {
                this.vst = false;
                this.ikv();
                this.azs(1);
                return;
            }
        }
        this.MessageDelegator.abd(hde2);
        this.azs(1);
    }

    void azs(int n) {
        switch (n) {
            case 1: {
                if (this.vsy == null || this.vsy.bthu >= this.MessageDelegator.fcs().TickCount) break;
                this.abh(this.vsy.ahsc, this.vsy.pnz);
                this.vsy.bthu = this.MessageDelegator.fcs().TickCount;
                break;
            }
        }
    }

    private void abh(SFGUID sFGUID, int n) {
        assert (sFGUID != null);
        ges ges2 = (ges)this.MessageDelegator.aap(12291, this.GUID, sFGUID);
        ges2.pnz = n;
        this.MessageDelegator.abd(ges2);
    }

    private void ikx() {
        assert (this.vss != null);
        assert (this.vsu != null);
        assert (this.hdc);
        assert (!this.qsi);
        hdb hdb2 = (hdb)this.MessageDelegator.aap(18437, this.GUID, net.bpct);
        hdb2.vtd = this.GUID;
        hdb2.vsq = this.vsq;
        SFContainerViewManager sFContainerViewManager = this.vss.axx(this.GUID);
        assert (sFContainerViewManager != null);
        hdb2.akhp = sFContainerViewManager.getGUID();
        hdb2.akhq = sFContainerViewManager.fgb().getGUID();
        hdb2.akhr = sFContainerViewManager.cbp();
        hdb2.akhs = sFContainerViewManager.fgb().fmg();
        hdb2.akht = sFContainerViewManager.fle();
        SFContainerViewManager sFContainerViewManager2 = this.vsu.axx(this.GUID);
        assert (sFContainerViewManager2 != null);
        hdb2.akhu = sFContainerViewManager2.getGUID();
        hdb2.akhv = sFContainerViewManager2.fgb().getGUID();
        hdb2.akhw = sFContainerViewManager2.cbp();
        hdb2.akhx = sFContainerViewManager2.fgb().fmg();
        hdb2.akhy = sFContainerViewManager2.fle();
        this.MessageDelegator.abd(hdb2);
        this.qsi = true;
    }
}

