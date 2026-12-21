// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiItemClass;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class hjq
extends hjp {
    private iia alii;
    public int alhk;
    public int alhl;

    public hjq(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, lcp lcp2, int n, int n2, iia iia2) {
        super(sFGuiDarkfall, string, sFPoint, sFSize, lcp2, n, n2, null);
        this.alii = iia2;
        this.alhk = n;
        this.alhl = n2;
    }

    @Override
    public void aaa(iot iot2, boolean bl) {
    }

    @Override
    public void imx() {
        SFGuiItemClass sFGuiItemClass;
        hrv hrv2 = this.afv(this.alhk, this.alhl);
        SFGuiItemClass sFGuiItemClass2 = sFGuiItemClass = hrv2 != null ? hrv2.aobs : this.afx(this.alhk, this.alhl);
        if (this.alhn != null && (sFGuiItemClass != this.alhn.arip || hrv2 != this.alhn.aric)) {
            this.lzb();
        }
        if (this.alhn == null) {
            this.aaa(sFGuiItemClass, hrv2, false, false);
        }
        this.lyx();
    }

    @Override
    protected hrv afv(int n, int n2) {
        return this.alii.afv(n, n2);
    }

    private SFGuiItemClass afx(int n, int n2) {
        return this.alii.afx(n, n2);
    }

    @Override
    protected void lyx() {
        hrv hrv2 = this.afv(this.alhk, this.alhl);
        this.bga(hrv2 == null || !hrv2.mht() || !hrv2.mic());
        this.lyv();
    }

    @Override
    public void lys() {
    }

    @Override
    public void lyr() {
        if (this.lyt().anuw.otn() == this) {
            return;
        }
        jup jup2 = this.alii.nak();
        if (jup2 == null) {
            return;
        }
        hrv hrv2 = this.afv(this.alhk, this.alhl);
        if (hrv2 == null) {
            return;
        }
        jup2.aab(hrv2, this.alhl);
    }

    @Override
    protected void afu(int n, int n2) {
        this.alii.ago(n, n2);
    }
}

