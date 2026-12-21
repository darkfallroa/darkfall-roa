// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class rvi {
    final kvo aoyk;
    final SFComponentBorder csba;

    rvi(rvh rvh2) {
        this.aoyk = (kvo)rvh2.abp(new kvo((kbr)rvh2.csav, null, SFPoint.ZERO, new SFSize(1, 1), rvh2.csav.awtk.awmg));
        this.aoyk.abw(SFColorRGBA.COLORSHIFT_NEUTRAL);
        this.csba = (SFComponentBorder)rvh2.abp(new SFComponentBorder(rvh2.csav, null, SFPoint.ZERO, new SFSize(1, 1), rvh2.csav.axcr));
    }

    void aqm(int n, int n2) {
        qyi.aaa(this.aoyk, n, n2);
        this.csba.ahm(n, n2);
    }
}

