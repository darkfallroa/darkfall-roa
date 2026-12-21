// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFScrollMode;
import spenefett.util.SFDimension;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public abstract class kpv
extends laz {
    private final ndk azoz = new kpw(this);
    private final nfo azpa = new nfo();
    private final kbf[] azpb;
    private final ncs azpc = new ncs();
    private boolean Initialized;
    private SFPoint azpd;

    public kpv(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kpz kpz2, kbf[] kbfArray) {
        super(kbr2, string, sFPoint, sFSize, kpz2.azpk);
        assert (kbfArray != null);
        assert (kbfArray.length == SFDimension.values().length);
        assert (kbfArray[SFDimension.HORIZONTAL.ordinal()] != null);
        assert (kbfArray[SFDimension.VERTICAL.ordinal()] != null);
        this.azpb = kbfArray;
    }

    public final kbf aal(SFDimension sFDimension) {
        return this.azpb[sFDimension.ordinal()];
    }

    public final ndi plh() {
        return this.azpa;
    }

    public final int aal(SFDimension sFDimension, int n) {
        if (n < 0 || n >= this.azpb[sFDimension.ordinal()].oyc()) {
            return -1;
        }
        int n2 = this.azpb[sFDimension.ordinal()].dec(n);
        assert (n2 >= 0 && n2 < this.azpb[sFDimension.ordinal()].oya());
        return n2;
    }

    public final int aam(SFDimension sFDimension, int n) {
        assert (n >= 0 && n < this.azpb[sFDimension.ordinal()].oya());
        return this.azpb[sFDimension.ordinal()].deb(n);
    }

    public final SFPoint aby(SFPoint sFPoint) {
        int n = this.aal(SFDimension.HORIZONTAL, sFPoint.X);
        int n2 = this.aal(SFDimension.VERTICAL, sFPoint.Y);
        if (n == -1 || n2 == -1) {
            return null;
        }
        assert (n >= 0 && n < this.azpb[SFDimension.HORIZONTAL.ordinal()].oya());
        assert (n2 >= 0 && n2 < this.azpb[SFDimension.VERTICAL.ordinal()].oya());
        return new SFPoint(n, n2);
    }

    public final SFPoint abz(SFPoint sFPoint) {
        assert (sFPoint.X >= 0 && sFPoint.X < this.azpb[SFDimension.HORIZONTAL.ordinal()].oya());
        assert (sFPoint.Y >= 0 && sFPoint.Y < this.azpb[SFDimension.VERTICAL.ordinal()].oya());
        int n = this.azpb[SFDimension.HORIZONTAL.ordinal()].deb(sFPoint.X);
        int n2 = this.azpb[SFDimension.VERTICAL.ordinal()].deb(sFPoint.Y);
        return new SFPoint(n, n2);
    }

    public final int aam(SFDimension sFDimension) {
        if (this.azpd == null) {
            return -1;
        }
        return this.azpd.getCoordinate(sFDimension);
    }

    public final int aan(SFDimension sFDimension, int n) {
        return this.azpb[sFDimension.ordinal()].dea(n);
    }

    public final int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, SFScrollMode sFScrollMode, int n) {
        assert (sFDirection1D == SFDirection1D.FORWARD || sFDirection1D == SFDirection1D.BACKWARD);
        assert (n >= 0 && n < this.aal(SFDimension.VERTICAL).oya());
        int n2 = this.aal(SFDimension.VERTICAL).oya();
        block0 : switch (sFScrollMode) {
            case LINE: {
                if (sFDirection1D == SFDirection1D.FORWARD) {
                    if (n >= n2 - 1) break;
                    ++n;
                    break;
                }
                if (n <= 0) break;
                --n;
                break;
            }
            case PAGE: {
                int n3;
                int n4;
                int n5 = this.aaq(sFDimension);
                int n6 = n4 = this.aam(sFDimension, n);
                while ((n3 = this.aab(sFDimension, sFDirection1D, n6)) != n6) {
                    n6 = n3;
                    n3 = n6 - n4;
                    assert (Math.signum(n3) == Math.signum(sFDirection1D.SignValue));
                    assert (Math.signum(n3 *= sFDirection1D.SignValue) == 1.0f);
                    if (n3 >= n5) break block0;
                    if (sFDirection1D == SFDirection1D.FORWARD) {
                        if (n >= n2 - 1) break block0;
                        ++n;
                        continue;
                    }
                    if (n <= 0) break block0;
                    --n;
                }
                break;
            }
            case END: {
                n = sFDirection1D == SFDirection1D.BACKWARD ? 0 : n2 - 1;
                break;
            }
            default: {
                assert (false) : sFScrollMode;
                break;
            }
        }
        return n;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bat(true);
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        this.bat(false);
        super.cne();
        assert (this.azpa.saz());
        this.Initialized = false;
    }

    @Override
    protected int aaa(SFDimension sFDimension, SFDirection1D sFDirection1D, int n) {
        int n2 = this.azpb[sFDimension.ordinal()].oya();
        if (n2 == 0) {
            return 0;
        }
        int n3 = this.azpb[sFDimension.ordinal()].oyc();
        if (n3 == 0) {
            return 0;
        }
        if (n >= n3) {
            n = n3 - 1;
        }
        if (n < 0) {
            n = 0;
        }
        int n4 = this.azpb[sFDimension.ordinal()].dec(n);
        assert (n4 >= 0 && n4 < n2);
        switch (sFDirection1D) {
            case BACKWARD: {
                if (n4 <= 0) break;
                --n4;
                break;
            }
            case FORWARD: {
                if (n4 + 1 >= n2) break;
                ++n4;
                break;
            }
        }
        return this.azpb[sFDimension.ordinal()].deb(n4);
    }

    @Override
    public void lzw() {
        assert (this.Initialized);
        super.lzw();
    }

    @Override
    public void mum() {
        assert (this.Initialized);
        super.mum();
        this.pli();
        this.psm();
    }

    @Override
    public void lxy() {
        assert (this.Initialized);
        super.lxy();
        this.pli();
    }

    @Override
    public void lyq() {
        assert (this.Initialized);
        super.lyq();
        if (this.azpd == null) {
            return;
        }
        if (this.axfv.paf()) {
            this.azpa.say();
        }
    }

    @Override
    public void lxz() {
        assert (this.Initialized);
        super.lxz();
    }

    @Override
    public void muh() {
        assert (this.Initialized);
        super.muh();
        this.pli();
    }

    @Override
    protected void lzv() {
        int n;
        int n2;
        assert (this.Initialized);
        super.lzv();
        for (kbf kbf2 : this.azpb) {
            kbf2.oxz();
        }
        this.ahm(this.aal(SFDimension.HORIZONTAL).oyc(), this.aal(SFDimension.VERTICAL).oyc());
        SFRectangle sFRectangle = this.ows();
        SFDimension[] sFDimensionArray = SFDimension.values();
        int n3 = sFDimensionArray.length;
        for (n2 = 0; n2 < n3; ++n2) {
            int n4;
            SFDimension sFDimension = sFDimensionArray[n2];
            int n5 = sFRectangle.getCoordinate(sFDimension);
            int n6 = sFRectangle.getExtent(sFDimension);
            if (n5 < 0) {
                n6 += n5;
                n5 = 0;
            }
            if (n5 > (n4 = this.aal(sFDimension).oyc())) {
                return;
            }
            assert (n6 >= 0);
            if (n5 + n6 > n4) {
                n6 = n4 - n5;
            }
            sFRectangle.setCoordinate(sFDimension, n5);
            sFRectangle.setExtent(sFDimension, n6);
            assert (sFRectangle.W >= 0);
            assert (sFRectangle.H >= 0);
        }
        if (sFRectangle.W == 0 || sFRectangle.H == 0) {
            return;
        }
        int n7 = this.aal(SFDimension.HORIZONTAL).oya() == 0 ? 0 : this.aal(SFDimension.HORIZONTAL).dec(sFRectangle.X);
        int n8 = n3 = sFRectangle.W == 0 ? n7 : this.aal(SFDimension.HORIZONTAL).dec(sFRectangle.X + sFRectangle.W - 1);
        assert (n3 >= n7);
        n2 = this.aal(SFDimension.VERTICAL).oya() == 0 ? 0 : this.aal(SFDimension.VERTICAL).dec(sFRectangle.Y);
        int n9 = n = sFRectangle.H == 0 ? n2 : this.aal(SFDimension.VERTICAL).dec(sFRectangle.Y + sFRectangle.H - 1);
        assert (n >= n2);
        this.aag(n2, n7, n, n3);
        if (!sFRectangle.isEmpty()) {
            kpy kpy2 = this.nqv();
            kpy2.aaf(n2, n7, n, n3);
        }
        this.pli();
    }

    protected void aag(int n, int n2, int n3, int n4) {
        int n5;
        int n6;
        assert (this.Initialized);
        int n7 = this.azpc.getRowCount();
        int n8 = n3 - n + 1;
        int n9 = n7 == 0 ? 0 : this.azpc.pbg();
        int n10 = n4 - n2 + 1;
        int n11 = Math.min(n8, n7);
        int n12 = Math.min(n10, n9);
        for (n6 = 0; n6 < n11; ++n6) {
            for (n5 = n10; n5 < n9; ++n5) {
                this.aif(n6, n5);
            }
        }
        for (n6 = n8; n6 < n7; ++n6) {
            for (n5 = 0; n5 < n12; ++n5) {
                this.aif(n6, n5);
            }
        }
        for (n6 = n8; n6 < n7; ++n6) {
            for (n5 = n10; n5 < n9; ++n5) {
                this.aif(n6, n5);
            }
        }
        this.azpc.aab(n8, n10);
        for (n6 = 0; n6 < n11; ++n6) {
            for (n5 = n9; n5 < n10; ++n5) {
                this.aie(n6, n5);
            }
        }
        for (n6 = n7; n6 < n8; ++n6) {
            for (n5 = 0; n5 < n12; ++n5) {
                this.aie(n6, n5);
            }
        }
        for (n6 = n7; n6 < n8; ++n6) {
            for (n5 = n9; n5 < n10; ++n5) {
                this.aie(n6, n5);
            }
        }
    }

    protected abstract SFComponent aic(int var1, int var2);

    protected abstract kpy nqv();

    protected final SFComponent aid(int n, int n2) {
        return (SFComponent)this.azpc.ajm(n, n2);
    }

    private void pli() {
        SFPoint sFPoint;
        if (!this.own()) {
            sFPoint = null;
        } else {
            SFPoint sFPoint2 = this.ovk();
            sFPoint = this.aby(sFPoint2);
        }
        if (nle.aaj(sFPoint, this.azpd)) {
            return;
        }
        this.azpd = sFPoint;
        this.psm();
    }

    private void aie(int n, int n2) {
        SFComponent sFComponent = this.aic(n, n2);
        this.azpc.aaa(n, n2, sFComponent);
        if (sFComponent != null) {
            this.aal(sFComponent);
        }
    }

    private void aif(int n, int n2) {
        SFComponent sFComponent = (SFComponent)this.azpc.ajm(n, n2);
        if (sFComponent != null) {
            sFComponent.ous();
        }
    }

    private void bat(boolean bl) {
        for (kbf kbf2 : this.azpb) {
            kbf2.oyb().aaa(bl, this.azoz);
        }
    }
}

