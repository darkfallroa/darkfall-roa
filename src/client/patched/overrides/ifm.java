// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gui.darkfall.SFHudBarLayout;
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ifm
extends jzd
implements hjg {
    private final iuv apzl;
    private final iuv cthc;
    private static final int cthd = 8;
    kvo apzm;
    kvo apzn;
    private jdz apzo;
    rxu cthe;
    private static final int cthf = 4;
    private final ndk cthg = new ifn(this);
    private final ndk apzp = new ifo(this);
    private final ndk apzq = new ryq(this);
    private boolean Initialized;
    private int cthh = -1;
    private int cthi = -1;
    private int cthj = -1;

    public ifm(SFGuiDarkfall sFGuiDarkfall, String string) {
        super((jzh)sFGuiDarkfall, string, false);
        this.apzm = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        this.aal(this.apzm);
        this.apzn = new kvo((kbr)((Object)sFGuiDarkfall), null, SFPoint.ZERO, SFSize.btwg, nkh.btxu);
        this.aal(this.apzn);
        this.apzl = new iuv(sFGuiDarkfall, null, SFPoint.ZERO, false);
        this.aal((SFComponent)this.apzl);
        this.cthc = new iuv(sFGuiDarkfall, null, SFPoint.ZERO, true);
        this.aal((SFComponent)this.cthc);
        this.apzo = null;
        this.cthe = new rxu(sFGuiDarkfall, null);
        this.aal((SFComponent)this.cthe);
        this.cthe.bew(!sFGuiDarkfall.anvb.mdt().sse());
        this.moy();
    }

    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.bal(true);
        this.Initialized = true;
    }

    public void cne() {
        assert (this.Initialized);
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    protected boolean aae(SFComponent sFComponent) {
        assert (this.Initialized);
        assert (sFComponent != null);
        if (super.aae(sFComponent)) {
            return true;
        }
        if (this.aaa(this.ovk(), lay.class) != null) {
            return false;
        }
        if (sFComponent instanceof hjp) {
            return true;
        }
        if (sFComponent instanceof hjr) {
            return true;
        }
        if (sFComponent instanceof hjs) {
            return true;
        }
        if (sFComponent instanceof ipb) {
            return true;
        }
        if (sFComponent instanceof ipi) {
            return true;
        }
        return sFComponent instanceof huk;
    }

    public void lzw() {
        assert (this.Initialized);
        super.lzw();
        this.moy();
    }

    protected void mym() {
        assert (this.Initialized);
        if (this.myp().mgd()) {
            super.mym();
        } else {
            this.aar(null);
        }
    }

    public final boolean aac(ipi ipi2, boolean bl) {
        if (ipi2.ngk()) {
            return false;
        }
        if (bl) {
            return true;
        }
        return this.myp().anti.aah(ipi2, bl);
    }

    public final void aaa(hsc hsc2, int n, int n2, SFPoint sFPoint) {
        assert (nfe.ahn((Object[])new Object[]{sFPoint}));
        this.myp().anti.aab(hsc2, n, this.myp().anru.ory(), n2, sFPoint);
    }

    public final boolean myn() {
        for (ipe ipe2 : this.ybz()) {
            if (ipe2.arjo.cff() != 10464) continue;
            return true;
        }
        return false;
    }

    public final boolean myo() {
        for (ipe ipe2 : this.ybz()) {
            if (ipe2.arjo.cff() != 10050) continue;
            return true;
        }
        return false;
    }

    private List ybz() {
        ArrayList arrayList = new ArrayList(nle.aaa((Collection)this.apzl.oxp(), ipe.class));
        arrayList.addAll(nle.aaa((Collection)this.cthc.oxp(), ipe.class));
        return arrayList;
    }

    protected final SFGuiDarkfall myp() {
        return (SFGuiDarkfall)((Object)this.axfv);
    }

    protected final SFGuiManagerDarkfall myq() {
        return this.myp().mfz();
    }

    void myr() {
        if (this.apzo == null) {
            return;
        }
        if (this.myq().aofz.oem()) {
            this.apzo.agx(20, 0);
        } else {
            this.apzo.agx(0, 20);
        }
    }

    public final SFPoint yca() {
        return new SFPoint(this.ovt() / 2, 104);
    }

    public final void abt(SFComponent sFComponent) {
        this.cthh = this.aaa((SFComponent)this.apzl, sFComponent, this.cthh);
        this.apzl.bzr(sFComponent != null);
    }

    public final void abu(SFComponent sFComponent) {
        this.cthi = this.aaa((SFComponent)this.cthc, sFComponent, this.cthi);
        this.cthc.bzr(sFComponent != null);
    }

    public final void abv(SFComponent sFComponent) {
        if (this.cthe == null) {
            return;
        }
        this.cthj = this.aaa((SFComponent)this.cthe, sFComponent, this.cthj);
        this.cthe.byv(sFComponent != null);
    }

    private int aaa(SFComponent sFComponent, SFComponent sFComponent2, int n) {
        if (sFComponent2 != null) {
            if (n < 0) {
                n = this.aao(sFComponent);
            }
            if (sFComponent2.ovj() == this && this.aao(sFComponent) < this.aao(sFComponent2)) {
                this.aam(sFComponent);
            }
            return n;
        }
        if (n >= 0) {
            this.aab(sFComponent, n);
        }
        return -1;
    }

    public final SFPoint ycb() {
        return new SFPoint(this.ovt() / 2, 4);
    }

    public final void ycc() {
        if (this.cthe == null) {
            return;
        }
        SFHudBarLayout sFHudBarLayout = this.myp().cgyh;
        this.cthe.aaa(this.ovl(), 4, sFHudBarLayout.crpv, sFHudBarLayout.crpw, sFHudBarLayout.crpx, sFHudBarLayout.crpy);
        int n = ifm.acm(this.cthe.ovn(), this.cthe.ovt(), this.ovt());
        int n2 = ifm.acm(this.cthe.ovo(), this.cthe.ovu(), this.ovu());
        if (n != 0 || n2 != 0) {
            sFHudBarLayout.crpv += n;
            sFHudBarLayout.crpw += n2;
            this.cthe.aaa(this.ovl(), 4, sFHudBarLayout.crpv, sFHudBarLayout.crpw, sFHudBarLayout.crpx, sFHudBarLayout.crpy);
        }
    }

    private static int acm(int n, int n2, int n3) {
        if (n3 <= 0) {
            return 0;
        }
        int n4 = Math.max(0, Math.min(n, n3 - n2));
        return n4 - n;
    }

    public final int ycd() {
        return this.cthe != null ? this.cthe.ovu() : 96;
    }

    public final int yce() {
        return this.cthe != null ? this.cthe.ovt() : 480;
    }

    public final SFSize ycf() {
        SFHudBarLayout sFHudBarLayout = this.myp().cgyh;
        SFSize sFSize = this.myp().annr.amrl;
        int n = sFHudBarLayout.crpb > 0 ? sFHudBarLayout.crpb : sFSize.W;
        int n2 = sFHudBarLayout.crpc > 0 ? sFHudBarLayout.crpc : sFSize.H;
        return new SFSize(Math.max(54, Math.min(1600, n)), Math.max(54, Math.min(1000, n2)));
    }

    public final void ycg() {
        SFPoint sFPoint = this.yca();
        SFHudBarLayout sFHudBarLayout = this.myp().cgyh;
        this.apzl.abm(this.ycf());
        int n = sFPoint.X + sFHudBarLayout.croz - this.apzl.ovt() / 2;
        int n2 = sFPoint.Y + sFHudBarLayout.crpa;
        int n3 = ifm.acm(n, this.apzl.ovt(), this.ovt());
        int n4 = ifm.acm(n2, this.apzl.ovu(), this.ovu());
        sFHudBarLayout.croz += n3;
        sFHudBarLayout.crpa += n4;
        this.apzl.ahl(n + n3, n2 + n4);
        this.ycj();
    }

    public final SFPoint ych() {
        SFPoint sFPoint = this.yca();
        SFHudBarLayout sFHudBarLayout = this.myp().cgyh;
        return new SFPoint(sFPoint.X + sFHudBarLayout.croz, sFPoint.Y + sFHudBarLayout.crpa + this.ycf().H + 8);
    }

    public final SFSize yci() {
        SFHudBarLayout sFHudBarLayout = this.myp().cgyh;
        int n = sFHudBarLayout.crpl > 0 ? sFHudBarLayout.crpl : this.myp().annr.amrl.W;
        int n2 = sFHudBarLayout.crpm > 0 ? sFHudBarLayout.crpm : iuv.aaf(this.myp(), 2, sFHudBarLayout.crpo);
        return new SFSize(Math.max(54, Math.min(1600, n)), Math.max(54, Math.min(1000, n2)));
    }

    public final void ycj() {
        SFPoint sFPoint = this.ych();
        SFHudBarLayout sFHudBarLayout = this.myp().cgyh;
        this.cthc.abm(this.yci());
        int n = sFPoint.X + sFHudBarLayout.crpj - this.cthc.ovt() / 2;
        int n2 = sFPoint.Y + sFHudBarLayout.crpk;
        int n3 = 0;
        int n4 = 0;
        if (sFHudBarLayout.crpi) {
            n3 = ifm.acm(n, this.cthc.ovt(), this.ovt());
            n4 = ifm.acm(n2, this.cthc.ovu(), this.ovu());
            sFHudBarLayout.crpj += n3;
            sFHudBarLayout.crpk += n4;
        }
        this.cthc.ahl(n + n3, n2 + n4);
    }

    public final void yck() {
        this.ycj();
        this.apzl.yhp();
        this.cthc.yhp();
    }

    private void moy() {
        if (this.apzo != null) {
            this.apzo.ahl(this.ovv().getPointToCenter((SFSize)this.apzo.ovl()).X, -10);
        }
        this.ycc();
        this.ycg();
        this.apzm.abk(SFPoint.ZERO);
        this.apzm.aak(new SFSize(this.ovt(), 100));
        this.apzn.abk(new SFPoint(0, this.ovu() - 100));
        this.apzn.aak(new SFSize(this.ovt(), 100));
    }

    private void bal(boolean bl) {
        assert (nfe.bpc((boolean)bl));
        this.myp().mgb().aaa(bl, (ndm)this.apzq);
        this.myp().anvb.mdt().sqw().aaa(bl, (ndm)this.cthg);
        this.myp().mfz().aofz.oeb().aaa(bl, (ndm)this.apzp);
    }
}

