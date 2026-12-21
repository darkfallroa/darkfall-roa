// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class rvh {
    static final SFColorRGBA csag = new SFColorRGBA(sjj.cwbs.r, sjj.cwbs.g, sjj.cwbs.b, 0.95f);
    static final SFColorRGBA csah = sjj.cwbu;
    static final SFColorRGBA csai = sjj.cwbu;
    static final SFColorRGBA csaj = sjj.cwcw;
    static final SFColorRGBA csak = sjj.cwby;
    static final SFColorRGBA csal = sjj.cwca;
    static final SFColorRGBA csam = sjj.cwcc;
    static final SFColorRGBA csan = sjj.cwcg;
    static final SFColorRGBA csao = new SFColorRGBA(0.83f, 0.4f, 0.4f, 1.0f);
    static final SFColorRGBA csap = new SFColorRGBA(0.57f, 0.53f, 0.46f, 1.0f);
    static final SFColorRGBA csaq = new SFColorRGBA(1.0f, 1.0f, 1.0f, 0.45f);
    static final int csar = 2;
    static final int csas = 14;
    static final int csat = 24;
    static final int csau = 20;
    final SFGuiDarkfall csav;
    private final kay csaw;
    private final List csax = new ArrayList();
    private static final nkh csay = new nkh(64, 32, "gui/button/matrix/middle_normal.dds", true, true);
    private static final HashMap csaz = new HashMap();

    rvh(SFGuiDarkfall sFGuiDarkfall, kay kay2) {
        this.csav = sFGuiDarkfall;
        this.csaw = kay2;
    }

    SFComponent abp(SFComponent sFComponent) {
        this.csaw.aal(sFComponent);
        this.csax.add(sFComponent);
        return sFComponent;
    }

    void clear() {
        for (SFComponent sFComponent : this.csax) {
            if (sFComponent.ovj() == null) continue;
            sFComponent.ous();
        }
        this.csax.clear();
    }

    kvo aab(int n, int n2, int n3, int n4, SFColorRGBA sFColorRGBA) {
        kvo kvo2 = (kvo)this.abp(new kvo((kbr)this.csav, null, new SFPoint(n, n2), new SFSize(n3, n4), this.csav.annr.awhl));
        kvo2.abw(sFColorRGBA);
        return kvo2;
    }

    kvo[] aaa(int n, int n2, int n3, int n4, int n5, SFColorRGBA sFColorRGBA) {
        return new kvo[]{this.aab(n, n2, n3, n5, sFColorRGBA), this.aab(n, n2 + n4 - n5, n3, n5, sFColorRGBA), this.aab(n, n2, n5, n4, sFColorRGBA), this.aab(n + n3 - n5, n2, n5, n4, sFColorRGBA)};
    }

    void aql(int n, int n2) {
        this.xxx().aqm(n, n2);
    }

    rvi xxx() {
        return new rvi(this);
    }

    void aaa(int n, int n2, int n3, int n4, String string, kbp kbp2, boolean bl) {
        kvo kvo2 = (kvo)this.abp(new kvo((kbr)this.csav, null, new SFPoint(n, n2), new SFSize(n3, n4), csay));
        kvo2.abi((float)n3 / 64.0f, (float)n4 / 32.0f);
        this.aaa(string, n, n2, n3, n4, kbp2, bl ? this.csav.awyx.bbug.baqa : csap, SFComponentText$ALIGNMENT_X.CENTER);
    }

    SFComponentText aaa(String string, int n, int n2, int n3, int n4, kbp kbp2, SFColorRGBA sFColorRGBA, SFComponentText$ALIGNMENT_X sFComponentText$ALIGNMENT_X) {
        kxa kxa2 = new kxa(kbp2, sFColorRGBA, sFComponentText$ALIGNMENT_X, SFComponentText$ALIGNMENT_Y.MIDDLE);
        return (SFComponentText)this.abp(new SFComponentText(this.csav, null, new SFPoint(n, n2), new SFSize(n3, n4), kxa2, string));
    }

    int aaa(String string, int n, int n2, int n3, kbp kbp2) {
        this.aaa(string, n, n2, n3, 18, kbp2, csak, SFComponentText$ALIGNMENT_X.LEFT);
        this.aab(n, n2 + 20, n3, 1, csai);
        return n2 + 26;
    }

    void aab(String string, int n, int n2, int n3, kbp kbp2) {
        this.aaa(string, n, n2, n3, 24, kbp2, csak, SFComponentText$ALIGNMENT_X.CENTER);
        int n4 = Math.min(n3, this.csav.aaa((kbp)kbp2, (String)string).W + 40);
        this.aab(n + (n3 - n4) / 2, n2 + 24, n4, 1, csai);
    }

    SFComponentText aaa(String string, int n, int n2, int n3, int n4, kbp kbp2, SFColorRGBA sFColorRGBA) {
        kwz kwz2 = new kwz(kbp2, sFColorRGBA, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.TOP, true);
        return (SFComponentText)this.abp(new SFComponentText(this.csav, null, new SFPoint(n, n2), new SFSize(n3, n4), kwz2, string));
    }

    int aaa(String string, int n, int n2, int n3, kbp kbp2, SFColorRGBA sFColorRGBA) {
        hkc hkc2 = new hkc(this.csav.anur.anyk, "", kbp2, sFColorRGBA, false, 0L);
        hkc2.aah(string, n3, n3 / 2);
        icc icc2 = (icc)this.abp(new icc(this.csav, null, new SFPoint(n, n2), SFSize.btwg, hkc2, true));
        int n4 = hkc2.lzt();
        icc2.aaj(n, n2, n3, n4);
        return n2 + n4 + 2;
    }

    kvo aae(String string, int n, int n2, int n3) {
        int[] nArray = rvh.cot(string);
        return (kvo)this.abp(new kvo((kbr)this.csav, null, new SFPoint(n, n2), new SFSize(n3, n3), new nkh(nArray[0], nArray[1], string, true, true)));
    }

    static int[] cot(String string) {
        int[] nArray = (int[])csaz.get(string);
        if (nArray != null) {
            return nArray;
        }
        int[] nArray2 = new int[]{64, 64};
        try {
            byte[] byArray;
            byte[] byArray2 = byArray = string == null ? null : lqq.bev("texture/dds/" + string);
            if (byArray != null && byArray.length >= 20 && byArray[0] == 68 && byArray[1] == 68 && byArray[2] == 83) {
                int n = byArray[12] & 0xFF | (byArray[13] & 0xFF) << 8 | (byArray[14] & 0xFF) << 16 | (byArray[15] & 0xFF) << 24;
                int n2 = byArray[16] & 0xFF | (byArray[17] & 0xFF) << 8 | (byArray[18] & 0xFF) << 16 | (byArray[19] & 0xFF) << 24;
                if (n2 > 0 && n2 <= 4096 && n > 0 && n <= 4096) {
                    nArray2 = new int[]{n2, n};
                }
            }
        }
        catch (RuntimeException runtimeException) {
            // empty catch block
        }
        if (string != null) {
            csaz.put(string, nArray2);
        }
        return nArray2;
    }
}

