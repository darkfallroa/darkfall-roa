// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kjf
extends kay {
    private lfp ayrf;
    private lfp ayrg;
    private final SFGuiDarkfall ayrh;
    private final int ayri = 100;
    private final int ayrj = 30;

    public kjf(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.ayrh = sFGuiDarkfall;
        this.aae(sFSize);
        SFSize sFSize2 = new SFSize(this.ovt() / 2, this.ovu());
        this.aaa(0, 0, sFSize2);
        this.aab(sFSize2.W, 0, sFSize2);
    }

    private void aae(SFSize sFSize) {
        kvo kvo2 = new kvo((kbr)this.ayrh, "background sprite", SFPoint.ZERO, sFSize, this.ayrh.annr.awhl);
        this.aal(kvo2);
        kvo2.abw(sjj.cwcx);
    }

    private void aaa(int n, int n2, SFSize sFSize) {
        this.ayrf = new lfp(this.axfv, "Active quests button", new SFPoint(n, n2), sFSize, SFControlButton$Mode.Click, this.ayrh.awyx, nfb.bsvv.fjh());
        this.aal(this.ayrf);
    }

    private void aab(int n, int n2, SFSize sFSize) {
        this.ayrg = new lfp(this.axfv, "Solved quests button", new SFPoint(n, n2), sFSize, SFControlButton$Mode.Click, this.ayrh.awyx, nfb.bsvw.fjh());
        this.aal(this.ayrg);
    }

    @Override
    public void cnd() {
        super.cnd();
    }

    @Override
    public void cne() {
        super.cne();
    }

    public ndi pgw() {
        return this.ayrf.pti();
    }

    public ndi pgx() {
        return this.ayrg.pti();
    }

    public void pgy() {
        this.ayrf.bga(true);
        this.ayrg.bga(false);
    }

    public void pgz() {
        this.ayrf.bga(false);
        this.ayrg.bga(true);
    }
}

