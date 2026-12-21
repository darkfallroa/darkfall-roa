// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.framework.components.SFComponentClanHoldingsTab;
import spenefett.gui.framework.components.SFComponentText;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class qmu
extends kay {
    private kvo axhh;
    private kvo cfyj;
    private SFComponentText cgap;
    private SFComponentText cgaq;
    private SFComponentText cgar;
    private SFComponentText cgas;
    private SFComponentText cgat;
    private SFComponentText cgau;
    public SFGUID cgav;
    private boolean hovered;
    private boolean cfyk;
    private final float[] cgaw;
    private final float[] cgax;
    final /* synthetic */ SFComponentClanHoldingsTab cgay;

    public qmu(SFComponentClanHoldingsTab sFComponentClanHoldingsTab, SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize) {
        this.cgay = sFComponentClanHoldingsTab;
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.hovered = false;
        this.cfyk = false;
        this.cgaw = new float[]{0.0f, 0.22f, 0.34f, 0.52f, 0.68f, 0.86f};
        this.cgax = new float[]{0.22f, 0.12f, 0.18f, 0.16f, 0.18f, 0.14f};
        this.axhh = new kvo((kbr)sFGuiDarkfall, "background sprite", SFPoint.ZERO, sFSize, sFGuiDarkfall.annr.awhl);
        this.aal(this.axhh);
        this.axhh.abw(sjj.cwcl);
        this.axhh.bew(true);
        this.cfyj = new kvo((kbr)sFGuiDarkfall, "background sprite", new SFPoint(0, sFSize.H - 1), new SFSize(sFSize.W, 1), sFGuiDarkfall.annr.awhl);
        this.aal(this.cfyj);
        this.cfyj.abw(sjj.cwbu);
        this.cgap = this.aaa(0, sFComponentClanHoldingsTab.azcb);
        this.cgaq = this.aaa(1, sFComponentClanHoldingsTab.azcb);
        this.cgar = this.aaa(2, sFComponentClanHoldingsTab.azcb);
        this.cgas = this.aaa(3, sFComponentClanHoldingsTab.azcb);
        this.cgat = this.aaa(4, sFComponentClanHoldingsTab.azcb);
        this.cgau = this.aaa(5, sFComponentClanHoldingsTab.cfzs);
    }

    private SFComponentText aaa(int n, kwy kwy2) {
        SFComponentText sFComponentText = new SFComponentText(this.cgay.anzq, "text", new SFPoint((int)((float)this.ovt() * this.cgaw[n]), 0), new SFSize((int)((float)this.ovt() * this.cgax[n]), this.ovu()), kwy2, "");
        this.aal(sFComponentText);
        return sFComponentText;
    }

    public void ejs(int n) {
        this.ddw(n);
        this.moy();
    }

    public void aab(qms qms2) {
        this.cgav = qms2.awgi;
        this.cgap.bdx(qms2.amo);
        this.cgaq.bdx(qms2.vct());
        this.cgar.bdx(qms2.cgad);
        this.cgas.bdx((String)(qms2.cftb > 0 ? qms2.cgaf + " / " + qms2.cftb : String.valueOf(qms2.cgaf)));
        this.cgat.bdx(qms2.cgag != null && !qms2.cgag.isEmpty() ? qms2.cgag : "-");
        this.cgau.ous();
        this.cgau = this.aaa(5, qms2.cgah ? this.cgay.cfzt : this.cgay.cfzs);
        this.cgau.bdx(qms2.cgah ? nfb.cgrq.fjh() : nfb.cgrp.fjh());
    }

    @Override
    public void lzw() {
        super.lzw();
        this.moy();
    }

    void moy() {
        this.axhh.aak(this.ovl());
        this.cfyj.ddv(this.ovu() - 1);
        this.cfyj.ddw(this.ovt());
        this.aaa(this.cgap, 0);
        this.aaa(this.cgaq, 1);
        this.aaa(this.cgar, 2);
        this.aaa(this.cgas, 3);
        this.aaa(this.cgat, 4);
        this.aaa(this.cgau, 5);
    }

    private void aaa(SFComponentText sFComponentText, int n) {
        if (sFComponentText == null) {
            return;
        }
        sFComponentText.ddu((int)((float)this.ovt() * this.cgaw[n]));
        sFComponentText.ddw((int)((float)this.ovt() * this.cgax[n]));
    }

    public void aap(boolean bl) {
        this.cfyk = bl;
        this.vcm();
    }

    private void vcm() {
        if (this.cfyk) {
            this.axhh.abw(sjj.cwck);
            this.axhh.bew(false);
        } else if (this.hovered) {
            this.axhh.abw(sjj.cwcl);
            this.axhh.bew(false);
        } else {
            this.axhh.bew(true);
        }
    }

    @Override
    public void mug() {
        super.mug();
        this.hovered = true;
        this.vcm();
    }

    @Override
    public void muh() {
        super.muh();
        this.hovered = false;
        this.vcm();
    }

    @Override
    public void lxz() {
        super.lxz();
        this.cgay.bqd(this.cgav);
    }
}

