// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent$ClipToParentEnum;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class sdh
extends kay {
    public static final int cuqh = 10;
    private static final int cuqi = 22;
    private static final int cuqj = 512;
    private static final float cuqk = 248.0f;
    private static final float cuql = 104.0f;
    private static final float cuqm = 92.0f;
    private static final int cuqn = 172;
    private final SFGuiDarkfall cuqo;
    private final hkk[] cuqp;
    private final SFPoint cuqq;
    private final List cuqr = new ArrayList();
    private final List cuqs = new ArrayList();
    private final kvo cuqt;
    private final SFComponentText cuqu;
    private int cijl = -2;

    public sdh(SFGuiDarkfall sFGuiDarkfall, hkk[] hkkArray, SFPoint sFPoint, SFPoint sFPoint2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(1, 1));
        int n;
        int n2;
        this.cuqo = sFGuiDarkfall;
        this.cuqp = hkkArray;
        this.cuqq = sFPoint2;
        int n3 = Math.max(2, Math.min(10, hkkArray.length));
        float f = 0.6935484f;
        int n4 = Math.round(512.0f * f);
        this.aaj(sFPoint.X - n4 / 2, sFPoint.Y - n4 / 2, n4, n4);
        int n5 = n4 / 2;
        double d = Math.PI * 2 / (double)n3;
        nkh nkh2 = new nkh(512, 512, "gui/radial/wedge_" + n3 + ".dds", true, true);
        nkh nkh3 = new nkh(512, 512, "gui/radial/wedge_" + n3 + "_lit.dds", true, true);
        for (int i = 0; i < n3; ++i) {
            n2 = i < hkkArray.length && !hkkArray[i].alnq ? 1 : 0;
            kvo kvo2 = this.aaa(nkh2, n4, (double)i * d);
            if (n2 == 0) {
                kvo2.abw(sjj.cwcf);
            }
            this.aal(kvo2);
            kvo kvo3 = this.aaa(nkh3, n4, (double)i * d);
            kvo3.bew(true);
            this.aal(kvo3);
            this.cuqr.add(kvo3);
        }
        this.aal(this.aaa(new nkh(512, 512, "gui/radial/hub.dds", true, true), n4));
        this.cuqt = this.aaa(new nkh(512, 512, "gui/radial/hub_lit.dds", true, true), n4);
        this.cuqt.bew(true);
        this.aal(this.cuqt);
        float f2 = 176.0f * f;
        n2 = (int)Math.min(132.0, (double)(2.0f * f2) * Math.sin(d / 2.0) * 0.82);
        int n6 = 44;
        for (n = 0; n < hkkArray.length && n < n3; ++n) {
            double d2 = (double)n * d;
            int n7 = n5 + (int)Math.round((double)f2 * Math.sin(d2));
            int n8 = n5 - (int)Math.round((double)f2 * Math.cos(d2));
            SFComponentText sFComponentText = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n7 - n2 / 2, n8 - n6 / 2), new SFSize(n2, n6), new kwz(sFGuiDarkfall.awtk.awit, hkkArray[n].alnq ? sjj.cwcf : sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE, true), hkkArray[n].alnp.fjh());
            this.aal(sFComponentText);
            this.cuqs.add(sFComponentText);
        }
        n = Math.round(92.0f * f);
        this.cuqu = new SFComponentText(sFGuiDarkfall, null, new SFPoint(n5 - n, n5 + 2), new SFSize(2 * n, 26), new kxa(sFGuiDarkfall.awtk.awit, sjj.cwca, SFComponentText$ALIGNMENT_X.CENTER, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.bqlh.fjh());
        this.aal(this.cuqu);
        this.acy(sFPoint2);
    }

    private kvo aaa(nkh nkh2, int n) {
        kvo kvo2 = new kvo((kbr)this.cuqo, null, SFPoint.ZERO, new SFSize(n, n), nkh2);
        kvo2.abi((float)n / 512.0f, (float)n / 512.0f);
        return kvo2;
    }

    private kvo aaa(nkh nkh2, int n, double d) {
        kvo kvo2 = this.aaa(nkh2, n);
        kvo2.ahl(n / 2, n / 2);
        kvo2.ats((float)(d == 0.0 ? Math.PI * 2 : d));
        kvo2.aaa(SFComponent$ClipToParentEnum.OFF);
        return kvo2;
    }

    @Override
    public boolean agi(int n, int n2) {
        return false;
    }

    public void acy(SFPoint sFPoint) {
        int n = sFPoint.X - this.cuqq.X;
        int n2 = sFPoint.Y - this.cuqq.Y;
        int n3 = -1;
        if (n * n + n2 * n2 >= 484 && this.cuqp.length > 0) {
            int n4;
            int n5 = Math.max(2, Math.min(10, this.cuqp.length));
            double d = Math.toDegrees(Math.atan2(n, -n2));
            if (d < 0.0) {
                d += 360.0;
            }
            n3 = (n4 = (int)Math.round(d / (360.0 / (double)n5)) % n5) < this.cuqp.length && !this.cuqp[n4].alnq ? n4 : -3;
        }
        if (n3 == this.cijl) {
            return;
        }
        if (this.cijl >= 0) {
            ((kvo)this.cuqr.get(this.cijl)).bew(true);
            if (this.cijl < this.cuqs.size()) {
                ((SFComponentText)this.cuqs.get(this.cijl)).abw(sjj.cwca);
            }
        }
        this.cijl = n3;
        if (this.cijl >= 0) {
            ((kvo)this.cuqr.get(this.cijl)).bew(false);
            if (this.cijl < this.cuqs.size()) {
                ((SFComponentText)this.cuqs.get(this.cijl)).abw(sjj.cwby);
            }
        }
        this.cuqt.bew(this.cijl != -1);
    }

    public int yik() {
        return this.cijl >= 0 ? this.cuqp[this.cijl].alno : -1;
    }
}

