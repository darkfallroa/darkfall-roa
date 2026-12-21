// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import java.util.List;
import java.util.Set;
import spenefett.gui.framework.SFComponent$ClipToParentEnum;
import spenefett.util.SFCursor;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class SFComponent {
    public static final hhq axfu = hhq.akxy;
    public final kbr axfv;
    private final nfo axfw = new nfo();
    private final nfo axfx = new nfo();
    private final nfo axfy = new nfo();
    private final nfo axfz = new nfo();
    private final nfo axga = new nfo();
    private final nfo axgb = new nfo();
    private final nfo axgc = new nfo();
    private final nfo axgd = new nfo();
    private final nfo axge = new nfo();
    private final nfo axgf = new nfo();
    private final SFRectangle axgg = new SFRectangle();
    protected final nkq axgh;
    private final double axgi = 1.0;
    private final ndk axgj = new kaw(this);
    private final ndk axgk = new kax(this);
    public String amkn;
    public boolean Initialized;
    private kay astk;
    private SFComponent$ClipToParentEnum axgl = SFComponent$ClipToParentEnum.INHERIT;
    private boolean axgm;
    private kcj axgn;
    private boolean axgo;
    private SFPoint axgp;
    private SFSize erd;
    private kca axgq;
    private boolean axgr;
    private boolean axgs;
    private boolean axgt;
    private boolean axgu;
    private boolean axgv = true;
    protected boolean axgw = false;

    public SFComponent(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize) {
        assert (kbr2 != null);
        assert (sFPoint != null);
        assert (sFSize != null);
        this.axfv = kbr2;
        this.amkn = string;
        this.axgp = sFPoint;
        this.erd = sFSize;
        this.axgh = new nkq(this.axfv.axkk, false);
    }

    public final void ous() {
        kay kay2;
        assert (this.Initialized);
        if (this.ouu()) {
            this.ouw();
        }
        if ((kay2 = this.ovj()) != null) {
            kay2.aaa(this, true);
        }
    }

    public final void aaa(SFComponent$ClipToParentEnum sFComponent$ClipToParentEnum) {
        if (sFComponent$ClipToParentEnum == this.axgl) {
            return;
        }
        this.axgl = sFComponent$ClipToParentEnum;
        this.bey(false);
    }

    public final SFComponent$ClipToParentEnum out() {
        return this.axgl;
    }

    public final void aeh(List list) {
        this.aei(list);
    }

    public final boolean ouu() {
        return this.Initialized;
    }

    public final void aac(kay kay2) {
        assert (kay2 != this);
        assert (kay2 == null || !kay2.ouu() || !kay2.aaq(this));
        if (kay2 == this.astk) {
            return;
        }
        this.astk = kay2;
        if (this.Initialized) {
            this.owy();
        }
    }

    public final void ouv() {
        assert (!this.Initialized);
        assert (!this.axgs) : this.getClass().getName();
        this.cnd();
        assert (this.axgs) : this.getClass().getName();
        this.axgs = false;
        if (!this.axgo && this.ovz()) {
            this.oxk();
        }
    }

    public final void ouw() {
        assert (this.Initialized);
        if (this.axgn != null) {
            assert (this.axgn.pbm());
            this.axgn.pbn();
            assert (this.axgn == null);
        }
        if (this.axgo) {
            this.oxl();
        }
        assert (!this.axgt) : this.getClass().getName();
        this.cne();
        assert (this.axgt) : this.getClass().getName();
        this.axgt = false;
        if (this.axgq != null) {
            this.axgq.pbf();
        }
        this.axfw.sbc();
        this.axfx.sbc();
        this.axfy.sbc();
        this.axge.sbc();
    }

    public final ndi oux() {
        return this.axfw;
    }

    public final ndi ouy() {
        return this.axfx;
    }

    public final ndi ouz() {
        return this.axfy;
    }

    public final ndi ova() {
        return this.axfz;
    }

    public final ndi ovb() {
        return this.axga;
    }

    public final ndi ovc() {
        return this.axgb;
    }

    public final ndi ovd() {
        return this.axgf;
    }

    public final ndi ove() {
        return this.axgc;
    }

    public nfo ovf() {
        return this.axgd;
    }

    public final ndi ovg() {
        return this.axge;
    }

    public final boolean ovh() {
        assert (this.Initialized);
        return this.axgn != null;
    }

    public final void ovi() {
        assert (this.Initialized);
        assert (this.axgn != null);
        this.axgn.pbn();
    }

    public final int aae(SFDimension sFDimension, int n) {
        if (this.astk != null) {
            n = this.astk.aae(sFDimension, n);
        }
        return n -= this.axgp.getCoordinate(sFDimension);
    }

    public final SFPoint abi(SFPoint sFPoint) {
        return new SFPoint(this.aae(SFDimension.HORIZONTAL, sFPoint.X), this.aae(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final SFRectangle aag(SFRectangle sFRectangle) {
        return new SFRectangle(this.aae(SFDimension.HORIZONTAL, sFRectangle.X), this.aae(SFDimension.VERTICAL, sFRectangle.Y), sFRectangle.W, sFRectangle.H);
    }

    public final int aaf(SFDimension sFDimension, int n) {
        n += this.axgp.getCoordinate(sFDimension);
        if (this.astk != null) {
            n = this.astk.aaf(sFDimension, n);
        }
        return n;
    }

    public final SFPoint abj(SFPoint sFPoint) {
        return new SFPoint(this.aaf(SFDimension.HORIZONTAL, sFPoint.X), this.aaf(SFDimension.VERTICAL, sFPoint.Y));
    }

    public final SFRectangle aah(SFRectangle sFRectangle) {
        return new SFRectangle(this.aaf(SFDimension.HORIZONTAL, sFRectangle.X), this.aaf(SFDimension.VERTICAL, sFRectangle.Y), sFRectangle.W, sFRectangle.H);
    }

    public final kay ovj() {
        return this.astk;
    }

    public final SFPoint ovk() {
        SFPoint sFPoint = this.axfv.pah();
        sFPoint = this.abi(sFPoint);
        return sFPoint;
    }

    public final SFSize ovl() {
        return this.erd;
    }

    public final SFPoint ovm() {
        return this.axgp;
    }

    public final int ovn() {
        return this.axgp.X;
    }

    public final int ovo() {
        return this.axgp.Y;
    }

    public final int aae(SFDimension sFDimension) {
        return this.axgp.getCoordinate(sFDimension);
    }

    public final boolean abk(SFPoint sFPoint) {
        return this.ahl(sFPoint.X, sFPoint.Y);
    }

    public final boolean ahl(int n, int n2) {
        return this.aaj(n, n2, this.erd.W, this.erd.H);
    }

    public final boolean ddu(int n) {
        return this.aaj(n, this.axgp.Y, this.erd.W, this.erd.H);
    }

    public final boolean ddv(int n) {
        return this.aaj(this.axgp.X, n, this.erd.W, this.erd.H);
    }

    public final boolean aak(SFSize sFSize) {
        return this.ahm(sFSize.W, sFSize.H);
    }

    public final boolean ahm(int n, int n2) {
        return this.aaj(this.axgp.X, this.axgp.Y, n, n2);
    }

    public final boolean ddw(int n) {
        return this.aaj(this.axgp.X, this.axgp.Y, n, this.erd.H);
    }

    public final boolean ddx(int n) {
        return this.aaj(this.axgp.X, this.axgp.Y, this.erd.W, n);
    }

    public final void ovp() {
        this.mpr();
    }

    public final boolean aaj(int n, int n2, int n3, int n4) {
        if (n3 < 0 || n4 < 0) {
            nhv.aav(5, "SFComponent", "setRectangleInParent: W: " + n3 + " H: " + n4);
            n3 = Math.max(n3, 0);
            n4 = Math.max(n4, 0);
        }
        boolean bl = false;
        boolean bl2 = false;
        if (n != this.axgp.X || n2 != this.axgp.Y) {
            this.axgp = new SFPoint(n, n2);
            bl = true;
        }
        if (n3 != this.erd.W || n4 != this.erd.H) {
            SFSize sFSize = new SFSize(n3, n4);
            if (this.Initialized) {
                sFSize = this.aad(sFSize);
            }
            if (!sFSize.aaw(this.erd)) {
                this.erd = sFSize;
                bl2 = true;
            }
        }
        boolean bl3 = false;
        if (bl || bl2) {
            bl3 = this.oxh();
        }
        if (this.Initialized) {
            if (bl3) {
                this.mum();
            }
            if (bl) {
                this.mpr();
            }
            if (bl2) {
                this.lzw();
            }
        }
        return bl || bl2;
    }

    public final boolean aai(SFRectangle sFRectangle) {
        return this.aaj(sFRectangle.X, sFRectangle.Y, sFRectangle.W, sFRectangle.H);
    }

    public final void aac(int n, int n2, float f) {
        this.aaa(new SFPoint(n, n2), f);
    }

    public final void aaa(SFDimension sFDimension, int n, float f) {
        int n2 = this.ovq().getCoordinate(sFDimension.other());
        SFPoint sFPoint = new SFPoint(sFDimension, n, n2);
        this.aaa(sFPoint, f);
    }

    public final boolean aaa(SFPoint sFPoint, float f) {
        assert (this.Initialized);
        assert (sFPoint != null);
        if (nfu.abs(f, 0.0f)) {
            this.abk(sFPoint);
        } else if (this.axgn == null) {
            if (sFPoint.equals(this.axgp)) {
                return false;
            }
            this.axgn = new kcj(this.axfv.axkj, this);
            this.axgn.aab(sFPoint, f);
        } else {
            assert (this.axgn.pbm());
            if (sFPoint.equals(this.axgp)) {
                this.axgn.pbk();
                return false;
            }
            if (sFPoint.equals(this.axgn.pbl())) {
                return false;
            }
            this.axgn.aab(sFPoint, f);
        }
        return true;
    }

    public final SFPoint ovq() {
        if (this.axgn == null) {
            return this.ovm();
        }
        return this.axgn.pbl();
    }

    public final boolean aaa(SFSize sFSize, float f) {
        assert (this.Initialized);
        SFPoint sFPoint = new SFPoint(this.axgp.X + sFSize.W, this.axgp.Y + sFSize.H);
        return this.aaa(sFPoint, f);
    }

    public final boolean ovr() {
        assert (this.Initialized);
        return this.axgm;
    }

    public final boolean bew(boolean bl) {
        if (bl == this.axgm) {
            return false;
        }
        this.axgm = bl;
        if (this.Initialized) {
            this.oxg();
        }
        return true;
    }

    public final boolean ovs() {
        return this.axgv;
    }

    public final int ovt() {
        return this.erd.W;
    }

    public final int ovu() {
        return this.erd.H;
    }

    public final SFRectangle ovv() {
        return new SFRectangle(this.axgp, this.erd);
    }

    public final SFRectangle ovw() {
        return new SFRectangle(0, 0, this.erd.W, this.erd.H);
    }

    public final int aaf(SFDimension sFDimension) {
        return this.erd.aaf(sFDimension);
    }

    public final void ovx() {
        assert (this.astk != null);
        this.astk.aam(this);
    }

    public final void ovy() {
        assert (this.astk != null);
        this.astk.aan(this);
    }

    public final boolean abl(SFPoint sFPoint) {
        return this.ahn(sFPoint.X, sFPoint.Y);
    }

    public final boolean ahn(int n, int n2) {
        assert (this.Initialized);
        if (!this.axgv) {
            return false;
        }
        return this.agi(n, n2);
    }

    public final boolean ovz() {
        return this.abl(this.ovk());
    }

    public final boolean aab(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        return this.aaa(n, bl, set2);
    }

    public final boolean ddy(int n) {
        assert (this.Initialized);
        return this.cwx(n);
    }

    public final void owa() {
        assert (this.Initialized);
        if (!this.axgo && this.ovz()) {
            this.oxk();
        }
        this.lxy();
    }

    public final void owb() {
        assert (this.Initialized);
        this.njf();
    }

    public final SFCursor owc() {
        assert (this.Initialized);
        return this.mpq();
    }

    public final void owd() {
        assert (this.Initialized);
        this.lyq();
    }

    public final void owe() {
        assert (this.Initialized);
        this.lxz();
    }

    public final void owf() {
        assert (this.Initialized);
        this.lyr();
    }

    public final void owg() {
        assert (this.Initialized);
        this.lzj();
    }

    public final void owh() {
        assert (this.Initialized);
        this.owv();
    }

    public final void owi() {
        assert (this.Initialized);
        this.oww();
    }

    public final boolean ddz(int n) {
        assert (this.Initialized);
        return this.cww(n);
    }

    public final void owj() {
        assert (this.Initialized);
        this.lzu();
    }

    public final void owk() {
        assert (this.Initialized);
        this.mgl();
    }

    public final void aad(kay kay2) {
        assert (this.Initialized);
        assert (kay2 != this);
        assert (kay2 != null);
        assert (this.astk != null);
        if (kay2 == this.astk) {
            return;
        }
        SFPoint sFPoint = this.astk.abj(this.axgp);
        this.astk.aaa(this, true);
        this.astk = kay2;
        this.astk.aas(this);
        sFPoint = this.astk.abi(sFPoint);
        this.abk(sFPoint);
        this.owy();
    }

    public final void aaa(boolean bl, ndn ndn2, int n, Set set2) {
        if (this.axgq == null) {
            assert (bl);
            this.axgq = new kca();
        }
        this.axgq.aab(bl, ndn2, n, set2);
    }

    public final SFSize owl() {
        assert (this.Initialized);
        return this.owx();
    }

    protected boolean owm() {
        return this.own() || this.oxe() || this.owp();
    }

    public final boolean own() {
        assert (this.Initialized);
        return this.axgo;
    }

    public final boolean aaj(SFComponent sFComponent) {
        assert (nfe.ahn(sFComponent));
        assert (this.Initialized);
        return this.aak(sFComponent);
    }

    public final boolean owo() {
        assert (this.Initialized);
        return this.astk == null || this.astk.oxr() == this;
    }

    public final boolean owp() {
        assert (this.Initialized);
        return this.axgr;
    }

    public final void owq() {
        assert (this.Initialized);
        boolean bl = this.astk == null || this.astk.owp() && this.astk.oxr() == this;
        this.bex(bl);
    }

    public final kom owr() {
        assert (this.Initialized);
        SFComponent sFComponent = this;
        while (!(sFComponent instanceof kom)) {
            sFComponent = sFComponent.ovj();
        }
        return (kom)sFComponent;
    }

    public final SFRectangle ows() {
        return new SFRectangle(this.axgg);
    }

    public final int aaa(SFComponent sFComponent, SFDimension sFDimension, int n) {
        n = sFComponent.aaf(sFDimension, n);
        n = this.aae(sFDimension, n);
        return n;
    }

    public final SFPoint aaa(SFComponent sFComponent, SFPoint sFPoint) {
        sFPoint = sFComponent.abj(sFPoint);
        sFPoint = this.abi(sFPoint);
        return sFPoint;
    }

    public final SFRectangle aaa(SFComponent sFComponent, SFRectangle sFRectangle) {
        sFRectangle = sFComponent.aah(sFRectangle);
        sFRectangle = this.aag(sFRectangle);
        return sFRectangle;
    }

    public final void owt() {
        kay kay2;
        SFComponent sFComponent = this;
        while ((kay2 = sFComponent.ovj()) != null) {
            kay2.aar(sFComponent);
            sFComponent = kay2;
        }
    }

    public final void aab(boolean bl, kau kau2) {
        this.aaa(bl, kau2);
    }

    public void cnd() {
        assert (!this.Initialized);
        assert (!this.axgs);
        this.axgs = true;
        this.Initialized = true;
        this.bez(true);
        this.oxf();
        this.oxh();
    }

    public void cne() {
        assert (this.Initialized);
        assert (!this.axgt);
        if (this.axgr) {
            this.bex(false);
        }
        if (this.oxe()) {
            this.oxd();
        }
        this.bez(false);
        if (this.axgo) {
            this.axfv.oyv().aaa(false, this.axgj);
        }
        this.Initialized = false;
        this.axfw.say();
        this.axgt = true;
    }

    public boolean agi(int n, int n2) {
        return this.axgg.contains(n, n2);
    }

    public boolean aak(SFComponent sFComponent) {
        assert (nfe.ahn(sFComponent));
        assert (this.Initialized);
        return false;
    }

    public void owu() {
        assert (this.Initialized);
        assert (!this.axgu);
        this.axgu = true;
    }

    public void mum() {
        assert (this.Initialized);
        this.oxn();
    }

    public void mpr() {
        this.axfx.say();
    }

    public SFSize aad(SFSize sFSize) {
        return sFSize;
    }

    public void lzw() {
        this.axfy.say();
    }

    public void mug() {
        assert (this.Initialized);
    }

    public void muh() {
        assert (this.Initialized);
        this.axgf.say();
    }

    public void lxy() {
        assert (this.Initialized);
        if (this.axgh.sla()) {
            this.axgh.slc();
        }
        this.axgc.say();
    }

    public void njf() {
        assert (this.Initialized);
        this.axgd.say();
    }

    public void lyq() {
        assert (this.Initialized);
        if (this.axgw) {
            if (this.axgh.sla()) {
                this.axgh.slc();
            }
            this.axgh.aiw(1.0);
        }
        this.axfz.say();
    }

    public void lxz() {
        assert (this.Initialized);
        if (this.axgh.sla()) {
            this.axgh.slc();
        }
        this.axfz.say();
    }

    public void lyr() {
        assert (this.Initialized);
        this.axga.say();
    }

    public void lzj() {
        assert (this.Initialized);
        this.axga.say();
    }

    public void owv() {
        assert (this.Initialized);
        this.axgb.say();
    }

    protected void oww() {
        assert (this.Initialized);
        this.axgb.say();
    }

    public boolean cww(int n) {
        assert (this.Initialized);
        assert (nfe.dwt(n));
        return false;
    }

    public void lzu() {
        assert (this.Initialized);
    }

    public void mgl() {
        assert (this.Initialized);
        if (this.axgo) {
            this.oxn();
        }
    }

    public SFCursor mpq() {
        assert (this.Initialized);
        assert (this.axfv.ozq() != this);
        return this.axfv.axkn;
    }

    public boolean aaa(int n, boolean bl, Set set2) {
        assert (this.Initialized);
        assert (nfe.bpc(bl));
        return this.axgq != null && this.axgq.aab(n, set2);
    }

    public boolean cwx(int n) {
        assert (this.Initialized);
        assert (nfe.dwt(n));
        return false;
    }

    protected SFSize owx() {
        return new SFSize(this.erd);
    }

    protected void aei(List list) {
    }

    public void lzy() {
        assert (this.Initialized);
        this.axge.say();
        if (this.axgh.sla()) {
            this.axgh.slc();
        }
    }

    protected void owy() {
        assert (this.Initialized);
    }

    protected abstract void aaa(boolean var1, kau var2);

    public void owz() {
        assert (this.Initialized);
    }

    public void mps() {
    }

    public String toString() {
        return super.toString();
    }

    public void oxa() {
        if (this.axgw) {
            this.lzj();
        }
    }

    public final void oxb() {
        this.owz();
    }

    private void bex(boolean bl) {
        if (bl == this.axgr) {
            return;
        }
        this.axgr = bl;
        this.lzy();
    }

    protected final void oxc() {
        assert (this.Initialized);
        this.axfv.aau(this);
    }

    protected final void oxd() {
        assert (this.Initialized);
        this.axfv.aat(this);
    }

    protected final boolean oxe() {
        assert (this.Initialized);
        return this.axfv.ozq() == this;
    }

    private boolean oxf() {
        boolean bl;
        boolean bl2 = bl = !this.axgm;
        if (bl && this.astk != null) {
            bl &= this.astk.ovs();
        }
        if (bl == this.axgv) {
            return false;
        }
        this.axgv = bl;
        return true;
    }

    public final void oxg() {
        assert (this.Initialized);
        if (this.oxf()) {
            assert (!this.axgu);
            this.owu();
            assert (this.axgu) : this.getClass().getName();
            this.axgu = false;
        }
    }

    private boolean oxh() {
        SFRectangle sFRectangle = this.ovw();
        if (this.astk != null && this.oxm()) {
            SFRectangle sFRectangle2 = this.astk.ows();
            sFRectangle2 = this.aaa((SFComponent)this.astk, sFRectangle2);
            sFRectangle = sFRectangle.newIntersection(sFRectangle2);
        }
        if (this.axgg.equals(sFRectangle)) {
            return false;
        }
        this.axgg.set(sFRectangle);
        return true;
    }

    public final void bey(boolean bl) {
        boolean bl2 = this.oxh();
        if (this.Initialized && (bl2 || bl)) {
            this.mum();
        }
    }

    public final void oxi() {
        assert (!this.axgn.pbm());
        this.axgn = null;
    }

    public final void oxj() {
        this.mps();
    }

    private void oxk() {
        assert (this.Initialized);
        assert (!this.axgo);
        this.axgo = true;
        this.axfv.oyv().aaa(true, this.axgj);
        this.mug();
    }

    private void oxl() {
        assert (this.Initialized);
        assert (this.axgo);
        this.axgo = false;
        this.axfv.oyv().aaa(false, this.axgj);
        this.muh();
    }

    protected final boolean oxm() {
        if (this.axgl == SFComponent$ClipToParentEnum.INHERIT) {
            if (this.astk == null) {
                return true;
            }
            return this.astk.oxm();
        }
        return this.axgl == SFComponent$ClipToParentEnum.ON;
    }

    public void oxn() {
        boolean bl = this.ovz();
        if (bl != this.axgo) {
            if (bl) {
                this.oxk();
            } else {
                this.oxl();
            }
        }
    }

    private void bez(boolean bl) {
        assert (nfe.bpc(bl));
        this.axgh.slb().aaa(bl, this.axgk);
    }
}

