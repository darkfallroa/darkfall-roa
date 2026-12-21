// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.globalmarket.loadout;

import java.text.DecimalFormat;
import java.util.ArrayList;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.globalmarket.loadout.SFComponentLoadoutPurchasePopup$Mode;
import spenefett.gui.framework.IViewport$ScrollbarUsage;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public final class SFComponentLoadoutPurchasePopup
extends kuh {
    private static final DecimalFormat atxl;
    private static final int atxm = 760;
    private static final int atxn = 540;
    private static final int atxo = 36;
    private static final int atxp = 88;
    private static final int atxq = 30;
    private static final int atxr = 28;
    private static final int atxs = 24;
    private static final int atxt = 20;
    private static final int atxu = 28;
    private static final int atxv = 36;
    private static final int atxw = 320;
    private static final int atxx = 60;
    private static final int atxy = 110;
    private static final int atxz = 120;
    private final SFGuiDarkfall atya;
    private final SFComponentLoadoutPurchasePopup$Mode atyb;
    public final ndk atyc;
    private final kdw atyd;
    private final List atye;
    private final long atyf;
    private final long atyg;
    private lev atyh;
    private laz atyi;
    private final List atyj = new ArrayList();
    private SFComponentText atyk;
    private lfr atls;
    private static final SFColorRGBA atyl;
    private static final kwy atym;

    private int nws() {
        return this.atyb == SFComponentLoadoutPurchasePopup$Mode.CONFIRM ? 28 : 0;
    }

    public static kdw aaa(SFGuiDarkfall sFGuiDarkfall, SFComponentLoadoutPurchasePopup$Mode sFComponentLoadoutPurchasePopup$Mode, List list, long l, long l2, ndk ndk2) {
        kee kee2 = sFGuiDarkfall.axcu;
        SFSize sFSize = new SFSize(760, 540);
        SFSize sFSize2 = sFSize.aau(kee2.axud.piq());
        SFPoint sFPoint = sFGuiDarkfall.axln.ovw().getPointToCenter(sFSize2);
        kdw kdw2 = new kdw((kbr)sFGuiDarkfall, null, sFPoint, sFSize2, kee2, new kea[0]);
        SFComponentLoadoutPurchasePopup sFComponentLoadoutPurchasePopup = new SFComponentLoadoutPurchasePopup(sFGuiDarkfall, kdw2, sFComponentLoadoutPurchasePopup$Mode, list, l, l2, ndk2);
        kdw2.aaz(sFComponentLoadoutPurchasePopup);
        sFGuiDarkfall.aaa("Loadout Purchase Popup", (SFComponent)kdw2);
        sFComponentLoadoutPurchasePopup.owt();
        return kdw2;
    }

    private SFComponentLoadoutPurchasePopup(SFGuiDarkfall sFGuiDarkfall, kdw kdw2, SFComponentLoadoutPurchasePopup$Mode sFComponentLoadoutPurchasePopup$Mode, List list, long l, long l2, ndk ndk2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(760, 540), sFGuiDarkfall.axar);
        this.atya = sFGuiDarkfall;
        this.atyd = kdw2;
        this.atyb = sFComponentLoadoutPurchasePopup$Mode;
        this.atye = list != null ? list : new ArrayList();
        this.atyf = l;
        this.atyg = l2;
        this.atyc = ndk2;
        this.nwt();
        this.nwv();
        this.nww();
    }

    private void nwt() {
        SFComponentText sFComponentText = new SFComponentText(this.atya, null, new SFPoint(12, 8), new SFSize(736, 24), this.atya.awvu, this.nwu());
        this.aal(sFComponentText);
    }

    private String nwu() {
        switch (this.atyb.ordinal()) {
            case 0: {
                return nfb.bsle.fjh();
            }
            case 1: {
                return nfb.bslf.fjh();
            }
        }
        return "";
    }

    private void nwv() {
        int n = 6;
        int n2 = 36;
        int n3 = 748;
        int n4 = 416;
        int n5 = n2;
        int n6 = 18;
        int n7 = n + this.nws() + 36;
        this.aaa(n7, n5, 320, nfb.bsph.fjh());
        this.aaa(n7 += 320, n5, 60, nfb.bspi.fjh());
        this.aaa(n7 += 60, n5, 110, nfb.bspj.fjh());
        this.aaa(n7 += 110, n5, 120, nfb.bspk.fjh());
        int n8 = n2 + n6 + 4;
        int n9 = n4 - n6 - 4;
        int n10 = n3;
        this.atyh = new lev(this.atya, null, new SFPoint(n, n8), new SFSize(n10, n9), this.atya.axad, IViewport$ScrollbarUsage.Never, IViewport$ScrollbarUsage.IfNeeded);
        this.aal(this.atyh);
        int n11 = Math.max(0, n10 - 25);
        if (this.atye.isEmpty()) {
            this.agy(n11, n9);
            return;
        }
        int n12 = this.atye.size() * 30;
        int n13 = Math.max(n12, n9 - 25);
        this.atyi = new laz(this.atya, null, SFPoint.ZERO, new SFSize(n11, n13), this.atya.axac);
        this.atyh.pvk().ouf().aaa(this.atyi);
        int n14 = 0;
        for (int i = 0; i < this.atye.size(); ++i) {
            this.aaa((jhu)this.atye.get(i), i, n14, n11);
            n14 += 30;
        }
    }

    private void agy(int n, int n2) {
        int n3 = Math.max(0, n2 - 25);
        this.atyi = new laz(this.atya, null, SFPoint.ZERO, new SFSize(n, n3), this.atya.axac);
        this.atyh.pvk().ouf().aaa(this.atyi);
        SFComponentText sFComponentText = new SFComponentText(this.atya, null, new SFPoint(10, n3 / 2 - 10), new SFSize(Math.max(0, n - 20), 22), this.atya.awvu, nfb.bslg.fjh());
        this.atyi.aal(sFComponentText);
    }

    private void aaa(jhu jhu2, int n, int n2, int n3) {
        int n4;
        int n5;
        int n6;
        int n7 = 0;
        int n8 = n2 + 4;
        lez lez2 = null;
        if (this.atyb == SFComponentLoadoutPurchasePopup$Mode.CONFIRM) {
            n6 = lez.aaa((kbr)this.atya, (lfa)this.atya.awys, (String)"").W;
            n5 = lez.aaa((kbr)this.atya, (lfa)this.atya.awys, (String)"").H;
            if (n6 < 26) {
                n6 = 26;
            }
            if (n5 < 16) {
                n5 = 16;
            }
            n4 = n7 + Math.max(0, (28 - n6) / 2);
            int n9 = n2 + (30 - n5) / 2;
            lez2 = new lez((kbr)this.atya, null, new SFPoint(n4, n9), new SFSize(n6, n5), this.atya.awys, "");
            lez2.bgn(!jhu2.atza);
            lez2.pti().aaa(true, new jhp(this, n));
            this.atyi.aal(lez2);
        }
        this.atyj.add(lez2);
        n6 = jhu2.atyx ? 20 : 24;
        n5 = n2 + (30 - n6) / 2;
        n4 = (n7 += this.nws()) + 4 + (jhu2.atyx ? 28 : 0);
        nkh nkh2 = this.dbo(jhu2.ResourceType);
        if (nkh2 != null) {
            hry hry2 = hry.cxk(jhu2.ResourceType);
            SFGuiDarkfall sFGuiDarkfall = this.atya;
            jhq jhq2 = new jhq(this, this.atya, null, new SFPoint(n4, n5), new SFSize(n6, n6), nkh2, hry2, sFGuiDarkfall, nkh2);
            this.atyi.aal(jhq2);
        }
        int n10 = jhu2.atyx ? 28 : 0;
        this.aaa((n7 += 36) + n10, n8, 320 - n10, jhu2.Name, jhu2.atyy);
        this.aaa(n7 += 320, n8, 60, jhu2.gjm > 0 ? atxl.format(jhu2.gjm) : "-", jhu2.atyy);
        this.aaa(n7 += 60, n8, 110, jhu2.atyv >= 0L ? atxl.format(jhu2.atyv) : "-", jhu2.atyy);
        this.aaa(n7 += 110, n8, 120, jhu2.atyw >= 0L ? atxl.format(jhu2.atyw) : "-", jhu2.atyy);
    }

    private void aaa(int n, int n2, int n3, String string, boolean bl) {
        SFComponentText sFComponentText = new SFComponentText(this.atya, null, new SFPoint(n, n2), new SFSize(n3, 22), bl ? atym : this.atya.awvu, string);
        this.atyi.aal(sFComponentText);
    }

    private void aaa(int n, int n2, int n3, String string) {
        SFComponentText sFComponentText = new SFComponentText(this.atya, null, new SFPoint(n, n2), new SFSize(n3, 18), this.atya.awvu, string);
        this.aal(sFComponentText);
    }

    private nkh dbo(int n) {
        try {
            if (n <= 0) {
                return null;
            }
            if (!SFGamelogicInfo.sby().dxh(n)) {
                return null;
            }
            hry hry2 = hry.cxk(n);
            return hry2 != null ? hry2.fja() : null;
        }
        catch (Throwable throwable) {
            return null;
        }
    }

    private void nww() {
        int n = 458;
        this.atyk = new SFComponentText(this.atya, null, new SFPoint(16, n), new SFSize(360, 22), this.atya.awvu, nfb.bslh.aad(new nly(atxl.format(this.nwx()))).fjh());
        this.aal(this.atyk);
        SFComponentText sFComponentText = new SFComponentText(this.atya, null, new SFPoint(16, n + 24), new SFSize(360, 22), this.atya.awvu, nfb.bsli.aad(new nly(atxl.format(this.atyg))).fjh());
        this.aal(sFComponentText);
        if (this.atyb == SFComponentLoadoutPurchasePopup$Mode.CONFIRM) {
            this.atls = new lfr((kbr)this.atya, null, new SFPoint(510, n + 12), new SFSize(110, 32), SFControlButton$Mode.Click, this.atya.awyx, nfb.bslj.fjh());
            this.nwz();
            this.atls.pti().aaa(true, new jhr(this));
            this.aal(this.atls);
            lfr lfr2 = new lfr((kbr)this.atya, null, new SFPoint(630, n + 12), new SFSize(110, 32), SFControlButton$Mode.Click, this.atya.awyx, nfb.bslk.fjh());
            lfr2.pti().aaa(true, new jhs(this));
            this.aal(lfr2);
        } else {
            lfr lfr3 = new lfr((kbr)this.atya, null, new SFPoint(630, n + 12), new SFSize(110, 32), SFControlButton$Mode.Click, this.atya.awyx, nfb.bsll.fjh());
            lfr3.pti().aaa(true, new jht(this));
            this.aal(lfr3);
        }
    }

    public void close() {
        if (this.atyd != null && this.atyd.ouu() && this.atyd.ovj() != null) {
            this.atya.aav(this.atyd);
        }
    }

    public void dbp(int n) {
        if (n < 0 || n >= this.atye.size()) {
            return;
        }
        jhu jhu2 = (jhu)this.atye.get(n);
        lez lez2 = (lez)this.atyj.get(n);
        if (lez2 == null) {
            return;
        }
        boolean bl = !lez2.ptk();
        lez2.bgn(bl);
        boolean bl2 = jhu2.atza = !bl;
        if (!jhu2.atyx) {
            for (int i = n + 1; i < this.atye.size(); ++i) {
                jhu jhu3 = (jhu)this.atye.get(i);
                if (!jhu3.atzb) break;
                jhu3.atza = jhu2.atza;
                lez lez3 = (lez)this.atyj.get(i);
                if (lez3 == null) continue;
                lez3.bgn(bl);
                lez3.bga(!bl);
            }
        }
        this.nwy();
        this.nwz();
    }

    private long nwx() {
        long l = 0L;
        for (jhu jhu2 : this.atye) {
            if (jhu2.atza || jhu2.atyw < 0L) continue;
            l += jhu2.atyw;
        }
        return l;
    }

    private void nwy() {
        if (this.atyk == null) {
            return;
        }
        this.atyk.bdx(nfb.bslh.aad(new nly(atxl.format(this.nwx()))).fjh());
    }

    private void nwz() {
        if (this.atls == null) {
            return;
        }
        long l = this.nwx();
        boolean bl = false;
        for (jhu jhu2 : this.atye) {
            if (jhu2.atza || jhu2.atyw < 0L || jhu2.gjm <= 0) continue;
            bl = true;
            break;
        }
        boolean bl2 = bl && l <= this.atyg;
        this.atls.bga(!bl2);
    }

    @Override
    public boolean cww(int n) {
        if (this.atyh != null && this.atyh.pvk().ouf() instanceof kkd) {
            kkd kkd2 = (kkd)this.atyh.pvk().ouf();
            int n2 = Math.max(1, this.atya.pac());
            int n3 = kkd2.aai(SFDimension.VERTICAL);
            int n4 = n3 - n * 30 * n2;
            kkd2.aah(SFDimension.VERTICAL, n4);
            return true;
        }
        return super.cww(n);
    }

    static {
        DecimalFormat decimalFormat = new DecimalFormat();
        decimalFormat.setGroupingUsed(true);
        decimalFormat.setGroupingSize(3);
        atxl = decimalFormat;
        atyl = new SFColorRGBA(0.95f, 0.35f, 0.35f, 1.0f);
        atym = new kxa(new jze().awin, atyl, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE);
    }
}

