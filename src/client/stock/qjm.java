// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class qjm
extends kay {
    private static final int cfht = 8;
    private static final int cfhu = 18;
    private static final int cfhv = 2;
    private static final int cfhw = 20;
    private static final int cfhx = 4;
    private static final int cfhy = 12;
    private static final int cfhz = 22;
    private static final int cfia = 6;
    private static final SFColorRGBA cfib = new SFColorRGBA(sjj.cwbs.r, sjj.cwbs.g, sjj.cwbs.b, 1.0f);
    private static final SFColorRGBA cfic = new SFColorRGBA(0.4f, 0.3f, 0.12f, 1.0f);
    private static final int cfid = 1;
    private final Map cfie = new LinkedHashMap();
    final nfo cfif = new nfo();

    public qjm(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, lfa lfa2, lfq lfq2, String[] stringArray) {
        super(sFGuiDarkfall, string, sFPoint, SFSize.btwg);
        int n = qjm.aaa(sFGuiDarkfall, lfq2, lfa2, stringArray);
        int n2 = 36;
        int n3 = 20 + stringArray.length * 24;
        int n4 = 8 + n + 8;
        int n5 = n2 + n3 + 8;
        this.ahm(n4, n5);
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(n4, n5), jze.awjn);
        kvo2.abw(cfib);
        this.aal(kvo2);
        this.aac(sFGuiDarkfall, n4, n5);
        SFSize sFSize = sFGuiDarkfall.aaa(lfq2.bbug.bapz, "Clear All");
        int n6 = lfq2.aaq((SFSize)sFSize).W;
        lfp lfp2 = new lfp((kbr)sFGuiDarkfall, null, new SFPoint(8, 8), new SFSize(n6, 22), SFControlButton$Mode.Click, lfq2, "Clear All");
        lfp2.pti().aaa(true, new qjn(this));
        this.aal(lfp2);
        SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(8, n2), new SFSize(n, 18), lfq2.bbug, "Category");
        this.aal(sFComponentText);
        qjo qjo2 = new qjo(this);
        int n7 = n2 + 18 + 2;
        for (int i = 0; i < stringArray.length; ++i) {
            this.cfie.put(stringArray[i], this.aaa(sFGuiDarkfall, lfa2, stringArray[i], 20, n7, qjo2));
            n7 += 24;
        }
    }

    private void aac(SFGuiDarkfall sFGuiDarkfall, int n, int n2) {
        this.aaa(sFGuiDarkfall, 0, 0, n, 1);
        this.aaa(sFGuiDarkfall, 0, n2 - 1, n, 1);
        this.aaa(sFGuiDarkfall, 0, 0, 1, n2);
        this.aaa(sFGuiDarkfall, n - 1, 0, 1, n2);
    }

    private void aaa(SFGuiDarkfall sFGuiDarkfall, int n, int n2, int n3, int n4) {
        kvo kvo2 = new kvo((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(n3, n4), sFGuiDarkfall.annr.awhl);
        kvo2.abi((float)n3 / 32.0f, (float)n4 / 32.0f);
        kvo2.abw(cfic);
        this.aal(kvo2);
    }

    private static int aaa(SFGuiDarkfall sFGuiDarkfall, lfq lfq2, lfa lfa2, String[] stringArray) {
        int n = sFGuiDarkfall.aaa((kbp)lfq2.bbug.bapz, (String)"Category").W;
        for (int i = 0; i < stringArray.length; ++i) {
            int n2 = 12 + lez.aaa((kbr)sFGuiDarkfall, (lfa)lfa2, (String)stringArray[i]).W;
            if (n2 <= n) continue;
            n = n2;
        }
        return n;
    }

    private lez aaa(SFGuiDarkfall sFGuiDarkfall, lfa lfa2, String string, int n, int n2, ndk ndk2) {
        SFSize sFSize = lez.aaa(sFGuiDarkfall, lfa2, string);
        lez lez2 = new lez((kbr)sFGuiDarkfall, null, new SFPoint(n, n2), new SFSize(sFSize.W, 20), lfa2, string);
        lez2.pti().aaa(true, new qjp(this, lez2, ndk2));
        this.aal(lez2);
        return lez2;
    }

    public final boolean bed(String string) {
        lez lez2 = (lez)this.cfie.get(string);
        return lez2 != null && lez2.ptk();
    }

    public final boolean uyv() {
        for (lez lez2 : this.cfie.values()) {
            if (!lez2.ptk()) continue;
            return true;
        }
        return false;
    }

    public final boolean aad(qjr qjr2) {
        if (!this.uyv()) {
            return true;
        }
        return this.bed(qjr2.buev);
    }

    void uyc() {
        boolean bl = false;
        for (lez lez2 : this.cfie.values()) {
            if (!lez2.ptk()) continue;
            lez2.bgn(false);
            bl = true;
        }
        if (bl) {
            this.cfif.say();
        }
    }

    public final ndi uyw() {
        return this.cfif;
    }
}

