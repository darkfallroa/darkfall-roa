// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_X;
import spenefett.gui.framework.components.SFComponentText$ALIGNMENT_Y;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class rxy
extends kay {
    private static final int ctch = 360;
    private static final int ctci = 10;
    private static final int ctcj = 8;
    private static final int ctck = 18;
    private static final int ckem = 15;
    private static final int ctcl = 4;
    private static final int ctcm = 96;
    private static final int ctcn = 24;
    private static final int ctco = 4;
    private static final int ctcp = 60;
    private final SFGuiDarkfall ctcq;
    private final kvo ctcr;
    private final SFComponentBorder ctcs;
    private final List ctct = new ArrayList();
    private final List ctcu = new ArrayList();
    private final Map ctcv = new HashMap();
    private final Map ctcw = new HashMap();
    private SFComponentText ctcx;
    private boolean cgzt;
    private final ndk ctcy = new rxz(this);
    private static final nkh ctcz = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);

    public rxy(SFGuiDarkfall sFGuiDarkfall) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(360, 60));
        this.ctcq = sFGuiDarkfall;
        this.ctcr = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(360, 60), sFGuiDarkfall.awtk.awmg);
        this.ctcr.abw(qyi.ckbm);
        this.aal(this.ctcr);
        this.ctcs = new SFComponentBorder(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(360, 60), sFGuiDarkfall.axcr);
        this.aal(this.ctcs);
        this.bew(true);
    }

    public final void aaa(Object object, String string, String string2, String[] stringArray, double d, ryb ryb2) {
        this.aac(object, false);
        double d2 = this.ctcq.axkj.ryj();
        double d3 = d > 0.0 ? d - d2 : 0.0;
        boolean bl = d3 > 0.0 && d3 <= 3600.0;
        this.ctct.add(0, new ryc(object, string, string2, stringArray, bl ? d : 0.0, bl ? d3 : 0.0, ryb2));
        this.wgb();
    }

    public final void afl(Object object) {
        this.aac(object, true);
    }

    private void aac(Object object, boolean bl) {
        Iterator iterator = this.ctct.iterator();
        while (iterator.hasNext()) {
            if (!((ryc)iterator.next()).ctde.equals(object)) continue;
            iterator.remove();
            if (bl) {
                this.wgb();
            }
            return;
        }
    }

    private void wgb() {
        int n;
        for (SFComponent sFComponent : this.ctcu) {
            sFComponent.ous();
        }
        this.ctcu.clear();
        this.ctcv.clear();
        this.ctcw.clear();
        this.ctcx = null;
        this.bew(this.ctct.isEmpty());
        this.byw(!this.ctct.isEmpty());
        if (this.ctct.isEmpty()) {
            return;
        }
        kbp kbp2 = this.ctcq.awtk.awin;
        int n2 = 340;
        int n3 = 16;
        int n4 = Math.min(4, this.ctct.size());
        for (n = 0; n < n4; ++n) {
            int n5;
            int n6;
            Object object;
            ryc ryc2 = (ryc)this.ctct.get(n);
            if (n > 0) {
                this.abs(new slr(this.ctcq, null, new SFPoint(10, n3 - 6 - 4), n2, false));
            }
            this.abs(new SFComponentText(this.ctcq, null, new SFPoint(10, n3), new SFSize(n2 - 50, 18), new kxa(this.ctcq.awtk.awiq, sjj.cwby, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), ryc2.ctdf));
            if (ryc2.ctdi > 0.0) {
                object = new SFComponentText(this.ctcq, null, new SFPoint(300, n3), new SFSize(50, 18), new kxa(kbp2, sjj.cwce, SFComponentText$ALIGNMENT_X.RIGHT, SFComponentText$ALIGNMENT_Y.MIDDLE), "");
                this.abs((SFComponent)object);
                this.ctcv.put(ryc2, object);
            }
            n3 += 20;
            if (ryc2.ctdg.length() > 0) {
                object = new SFComponentText(this.ctcq, null, new SFPoint(10, n3), new SFSize(n2, 400), this.ctcq.awts, ryc2.ctdg);
                n6 = Math.max(1, ((SFComponentText)object).pqn()) * 15;
                ((SFComponent)object).ddx(n6 + 2);
                this.abs((SFComponent)object);
                n3 += n6 + 4;
            }
            if (ryc2.ctdi > 0.0) {
                object = new ium(ctcz, sjj.cwcx, ctcz, sjj.cwby);
                iuk iuk2 = new iuk(this.ctcq, null, new SFPoint(10, n3), new SFSize(n2, 4), (ium)object, 0.0f, 1.0f, 1.0f, nly.bube);
                this.abs(iuk2);
                iuk2.abh(0.0f, 1.0f);
                this.ctcw.put(ryc2, iuk2);
                n3 += 10;
            }
            object = new int[ryc2.ctdh.length];
            n6 = 0;
            for (n5 = 0; n5 < ryc2.ctdh.length; ++n5) {
                object[n5] = Math.max(96, this.ctcq.aaa((kbp)this.ctcq.awtk.awin, (String)ryc2.ctdh[n5]).W + 24);
                n6 += object[n5];
            }
            n5 = Math.max(10, 350 - n6 - (ryc2.ctdh.length - 1) * 6);
            for (int i = 0; i < ryc2.ctdh.length; ++i) {
                int n7 = i;
                lfp lfp2 = new lfp((kbr)this.ctcq, null, new SFPoint(n5, n3), new SFSize((int)object[i], 24), SFControlButton$Mode.Click, this.ctcq.awyx, ryc2.ctdh[i]);
                lfp2.cat(false);
                lfp2.pti().aaa(true, new rya(this, ryc2, n7));
                this.abs(lfp2);
                n5 += object[i] + 6;
            }
            n3 += 38;
        }
        if (this.ctct.size() > n4) {
            this.ctcx = new SFComponentText(this.ctcq, null, new SFPoint(10, n3 - 4), new SFSize(n2, 15), new kxa(kbp2, sjj.cwce, SFComponentText$ALIGNMENT_X.LEFT, SFComponentText$ALIGNMENT_Y.MIDDLE), nfb.cxmg.aad(new nls(this.ctct.size() - n4)).fjh());
            this.abs(this.ctcx);
            n3 += 15;
        }
        n = n3 + 10 - 8;
        this.ahm(360, n);
        this.ctcs.aak(this.ovl());
        qyi.aaa(this.ctcr, 360, n);
        this.yab();
        this.ybs();
        this.ovx();
    }

    private void abs(SFComponent sFComponent) {
        this.aal(sFComponent);
        this.ctcu.add(sFComponent);
    }

    private void yab() {
        if (this.ovj() != null) {
            this.ahl((this.ovj().ovt() - this.ovt()) / 2, 60);
        }
    }

    void ybs() {
        double d = this.ctcq.axkj.ryj();
        for (ryc ryc2 : this.ctct) {
            iuk iuk2;
            if (ryc2.ctdi <= 0.0) continue;
            double d2 = Math.max(0.0, ryc2.ctdi - d);
            SFComponentText sFComponentText = (SFComponentText)this.ctcv.get(ryc2);
            if (sFComponentText != null) {
                int n = (int)Math.ceil(d2);
                sFComponentText.bdx(String.format("%d:%02d", n / 60, n % 60));
            }
            if ((iuk2 = (iuk)this.ctcw.get(ryc2)) == null || !(ryc2.ctdj > 0.0)) continue;
            iuk2.ahn((float)Math.max(0.0, Math.min(1.0, d2 / ryc2.ctdj)));
        }
    }

    private void byw(boolean bl) {
        if (bl == this.cgzt) {
            return;
        }
        this.cgzt = bl;
        this.ctcq.axkj.rym().aaa(bl, this.ctcy);
    }

    @Override
    public void cne() {
        this.byw(false);
        super.cne();
    }
}

