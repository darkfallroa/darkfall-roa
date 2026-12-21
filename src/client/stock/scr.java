// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFHudBarLayout;
import spenefett.gui.darkfall.chat.SFChatHighlightLevel;
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class scr
extends kay {
    private static final int culc = 170;
    private static final int culd = 24;
    private static final int ckeo = 0;
    private static final int cule = 3;
    private static final int culf = 10;
    private static final int culg = 190;
    private static final int culh = 8;
    private static final int culi = 8;
    private static final int culj = 6;
    private static final int culk = 18;
    public static final int cull = 10;
    final SFGuiDarkfall culm;
    final hyl culn;
    private final List culo = new ArrayList();
    private final List culp = new ArrayList();
    String culq;
    private hzc culr;
    private int culs;
    private static final double cult = 1.5;
    private static final float culu = 0.25f;
    private static final float culv = 0.99f;
    private final ndk culw = new scs(this);
    private final ndk culx = new sct(this);
    private final kvo culy;
    private final SFComponentBorder culz;
    private slr cuma;
    private scv cumb;
    private scu cumc;
    static final nkh cumd = new nkh(32, 32, "gui/test_32x32_bright_white.dds", true, true);
    static final nkh cume = new nkh(5, 5, "gui/button/row/edge_bottom.dds", true, true);
    static final nkh cumf = new nkh(16, 16, "gui/icons/pop_out.dds", true, true);
    private static final int cumg = 16;
    private static final int cumh = 4;
    private static final int cumi = 420;

    public scr(SFGuiDarkfall sFGuiDarkfall, hyl hyl2) {
        super(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(190, 10));
        this.culm = sFGuiDarkfall;
        this.culn = hyl2;
        this.culy = new kvo((kbr)sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(190, 60), sFGuiDarkfall.awtk.awmg);
        this.culy.abw(qyi.ckbm);
        this.aal(this.culy);
        this.culz = new SFComponentBorder(sFGuiDarkfall, null, SFPoint.ZERO, new SFSize(190, 60), sFGuiDarkfall.axcr);
        this.aal(this.culz);
        this.bew(true);
    }

    @Override
    public void cnd() {
        super.cnd();
        this.culm.axkj.rym().aaa(true, this.culw);
        this.culm.mgb().aaa(true, this.culx);
        this.wgb();
    }

    @Override
    public void cne() {
        this.culm.axkj.rym().aaa(false, this.culw);
        this.culm.mgb().aaa(false, this.culx);
        super.cne();
    }

    public final void aac(hzc hzc2, boolean bl) {
        String string = hzc2.aper;
        if (bl) {
            if (!this.culo.contains(string)) {
                this.culo.add(string);
            }
        } else {
            this.culo.remove(string);
            this.culo.add(0, string);
        }
        while (this.culo.size() > 10) {
            hzc hzc3;
            String string2 = (String)this.culo.remove(this.culo.size() - 1);
            if (string2.equals(this.culq)) {
                this.yhu();
            }
            if ((hzc3 = this.culn.cpn(string2)) == null) continue;
            this.culn.aaq(hzc3);
        }
        this.wgb();
    }

    public final List yhs() {
        return new ArrayList(this.culo);
    }

    public final void cqd(String string) {
        if (string.equals(this.culq)) {
            this.yhu();
        }
        this.culo.remove(string);
        this.wgb();
    }

    public final void yht() {
        this.wgb();
    }

    public final void aaw(hzc hzc2) {
        if (this.culq != null && !this.culq.equals(hzc2.aper)) {
            this.yhu();
        }
        if (!this.culo.contains(hzc2.aper)) {
            this.culo.add(0, hzc2.aper);
        }
        this.culq = hzc2.aper;
        this.culr = hzc2;
        this.wgb();
        scw scw2 = this.cqf(hzc2.aper);
        SFPoint sFPoint = this.abj(new SFPoint(0, scw2 != null ? scw2.ovm().Y - 10 : 0));
        SFPoint sFPoint2 = this.culm.anux.abi(sFPoint);
        this.culn.aaa(hzc2, sFPoint2.X - 4, sFPoint2.X + this.ovt() + 4, sFPoint2.Y);
    }

    public final void yhu() {
        if (this.culq == null) {
            return;
        }
        hzc hzc2 = this.culr != null ? this.culr : this.culn.cpn(this.culq);
        this.culq = null;
        this.culr = null;
        if (hzc2 != null) {
            this.culn.aao(hzc2);
        }
        this.wgb();
    }

    public final boolean cqe(String string) {
        return string.equals(this.culq);
    }

    void wgb() {
        int n;
        boolean bl;
        if (!this.ouu()) {
            return;
        }
        for (Object object : this.culp) {
            ((SFComponent)object).ous();
        }
        this.culp.clear();
        Iterator iterator = this.culo.iterator();
        while (iterator.hasNext()) {
            Object object;
            object = this.culn.cpn((String)iterator.next());
            if (object != null && hyl.cpl(((hzc)object).mtd())) continue;
            iterator.remove();
        }
        this.culs = Math.max(0, Math.min(this.culs, this.culo.size() - 8));
        if (this.cumb == null || this.cumb.ovj() == null) {
            this.cumb = new scv(this);
            this.aal(this.cumb);
            this.cumc = new scu(this);
            this.aal(this.cumc);
            this.cuma = new slr(this.culm, null, new SFPoint(10, 0), 170, false);
            this.aal(this.cuma);
        }
        this.cumb.bew(!(bl = true));
        this.cuma.bew(!bl);
        int n2 = 5;
        if (bl) {
            this.cumb.ahl(10, n2);
            this.cumc.ahl(160, n2 + 1);
            this.cumc.ovx();
            this.cumc.yhx();
            this.cuma.ahl(10, (n2 += 18) - 6 + 2);
            n2 += 6;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        boolean bl2 = this.culm.mgd();
        for (String string : this.culo) {
            hzc hzc2 = this.culn.cpn(string);
            if (!bl2 && (hzc2 == null || hzc2.mtc() == SFChatHighlightLevel.LEVEL_NONE)) continue;
            arrayList.add(string);
        }
        int n3 = bl2 ? this.culs : 0;
        int n4 = Math.min(8, arrayList.size() - n3);
        for (n = 0; n < n4; ++n) {
            hzc hzc3 = this.culn.cpn((String)arrayList.get(n3 + n));
            scw scw2 = new scw(this, hzc3, n2 + n * 24);
            this.aal(scw2);
            this.culp.add(scw2);
        }
        n = n2 + Math.max(1, n4 * 24 - 0) + 5;
        this.ahm(190, n);
        this.culz.aak(this.ovl());
        qyi.aaa(this.culy, 190, n);
        this.yab();
        this.yhv();
        this.yhw();
    }

    void yab() {
        if (this.ovj() == null) {
            return;
        }
        SFHudBarLayout sFHudBarLayout = this.culm.cgyh;
        int n = sFHudBarLayout.crpz >= 0 ? sFHudBarLayout.crpz : this.ovj().ovt() - this.ovt() - 8;
        int n2 = sFHudBarLayout.crqa >= 0 ? sFHudBarLayout.crqa : (this.ovj().ovu() - this.ovu()) / 2;
        n = Math.max(0, Math.min(n, this.ovj().ovt() - this.ovt()));
        n2 = Math.max(0, Math.min(n2, this.ovj().ovu() - this.ovu()));
        this.ahl(n, n2);
    }

    public final SFPoint fox(int n) {
        SFPoint sFPoint = this.abj(SFPoint.ZERO);
        return new SFPoint(Math.max(0, sFPoint.X - 420 + 24 * n), Math.max(0, sFPoint.Y + 24 * n));
    }

    private void yhv() {
        boolean bl = !this.culo.isEmpty();
        boolean bl2 = false;
        for (String string : this.culo) {
            hzc hzc2 = this.culn.cpn(string);
            if (hzc2 == null || hzc2.mtc() == SFChatHighlightLevel.LEVEL_NONE) continue;
            bl2 = true;
        }
        boolean bl3 = this.culm.mgd();
        this.bew(!bl && !bl3 || !this.culm.mgd() && !bl2);
        if (this.cumb != null) {
            this.cumb.bew(!this.culm.mgd());
        }
        if (this.cumc != null) {
            this.cumc.bew(!this.culm.mgd());
        }
        if (!this.ovr()) {
            this.ovx();
        }
    }

    private scw cqf(String string) {
        for (scw scw2 : this.culp) {
            if (!scw2.cumr.aper.equals(string)) continue;
            return scw2;
        }
        return null;
    }

    public final boolean foy(int n) {
        if (this.ovr() || !this.culm.mgd() || !this.ovz() || this.culo.size() <= 8) {
            return false;
        }
        this.culs = Math.max(0, Math.min(this.culo.size() - 8, this.culs - Integer.signum(n)));
        this.wgb();
        return true;
    }

    void tick() {
        if (!(this.culq == null || this.culr != null && this.culn.aap(this.culr))) {
            this.culq = null;
            this.culr = null;
            this.wgb();
            return;
        }
        this.yhw();
    }

    private void yhw() {
        double d = this.culm.axkj.ryj() % 1.5 / 1.5;
        double d2 = 0.5 - 0.5 * Math.cos(d * 2.0 * Math.PI);
        float f = (float)(0.25 + (double)0.74f * d2);
        for (scw scw2 : this.culp) {
            scw2.bhc(f);
        }
    }
}

