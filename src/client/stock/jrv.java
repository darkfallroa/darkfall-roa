// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.ActionObservers$EVENT;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jrv
extends hox {
    kwp avsp;
    private long avss = 0L;
    private static final long avst = 2000L;
    private static final SFPoint cvxl = new SFPoint(-90, 56);

    public jrv(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, "JOURNALWINDOW", 278, lll.bdcu);
    }

    @Override
    protected kel mfg() {
        nkh nkh2 = new nkh(SFPoint.ZERO, new SFSize(1140, 740), "gui/journal/taskbook_window.dds");
        SFPoint sFPoint = new SFPoint((SFDarkfallConfig.bpja - nkh2.btxx.W) / 2, (SFDarkfallConfig.bpjb - nkh2.btxx.H) / 2);
        kek kek2 = new kek(nkh2, SFColorRGBA.COLORSHIFT_NEUTRAL, cvxl, this.amkp.awtk.awqu, this.amkp.awtk.awqy);
        kel kel2 = new kel(this.amkp, null, sFPoint, nkh2.btxx.ajy(0, 30), kek2, new kej(new hpc(this)), new ket(true), new kew(true), new kei(true));
        kel2.adn(sjj.cwdc);
        this.avsp = new kwp(this.amkp, null, SFPoint.ZERO, nkh2.btxx);
        kel2.aba(this.avsp);
        return kel2;
    }

    public void ddr(int n) {
        if (!this.mfc()) {
            this.baw(true);
        }
        this.avsp.eit(n);
    }

    public void ynr() {
        if (!this.mfc()) {
            this.baw(true);
        }
        if (this.avsp != null) {
            this.avsp.dai(6);
        }
    }

    @Override
    protected void bax(boolean bl) {
        if (bl && this.avss != 0L && this.avss + 2000L > System.currentTimeMillis()) {
            return;
        }
        if (bl) {
            this.avss = System.currentTimeMillis();
        }
        super.bax(bl);
        ActionObservers$EVENT.TASKS.triggerEvent();
    }
}

