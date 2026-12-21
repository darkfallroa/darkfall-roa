// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

abstract class fds {
    private boolean bO;
    protected final int cDg;
    protected final att cDh;
    protected final dck cDi;
    protected final dck cDj;
    protected cew drs;
    protected att drq;
    protected final dck drr;
    protected bie fXR;
    protected gft fXS;
    private final hcz cDn = new dah(this);
    static final /* synthetic */ boolean s;
    final /* synthetic */ elp NR;

    public fds(elp elp2, int n2, evp evp2, evp evp3) {
        this.NR = elp2;
        this.cDg = n2;
        this.cDh = new att(elp2.fvt, (String)null, SFPoint.ZERO, SFSize.llm, lzk.lEn);
        elp2.c(this.cDh);
        this.cDi = new dck(elp2.fvt, null, SFPoint.ZERO, SFSize.llm, evp2, "");
        elp2.c(this.cDi);
        this.cDj = new dck(elp2.fvt, null, SFPoint.ZERO, SFSize.llm, evp3, "");
        elp2.c(this.cDj);
        this.drr = new dck(elp2.fvt, null, SFPoint.ZERO, SFSize.llm, elp.a((elp)elp2).bho, "");
        elp2.c(this.drr);
        this.drq = new att(elp2.fvt, (String)null, SFPoint.ZERO, SFSize.llm, lzk.lEn);
        elp2.c(this.drq);
        this.bO = true;
    }

    public void dispose() {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (this.fXS != null) {
            this.de(false);
            this.fXS = null;
        }
        this.drr.remove();
        this.cDh.remove();
        this.drs.remove();
        this.cDi.remove();
        this.cDj.remove();
        this.drq.remove();
        this.bO = false;
    }

    private void de(boolean bl2) {
        this.fXS.gO().a(bl2, this.cDn);
    }

    public final void a(bie bie2, int n2, int n3, int n4, int[] nArray, int n5, int n6) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (!s && !kax.Gm(n2)) {
            throw new AssertionError();
        }
        if (!eoq.f(bie2, this.fXR)) {
            if (this.fXS != null) {
                this.de(false);
            }
            this.fXR = bie2;
            this.fXS = this.NR.cN().aHN.d(bie2);
            if (this.fXS != null) {
                this.de(true);
            }
            this.cDi.D(bie2.aDl().h());
            this.cDj.D(bie2.bHg().h());
            if (this.drs != null) {
                this.drs.remove();
            }
            this.drs = new cew(this.NR.cM(), (String)null, SFPoint.ZERO, this.fXR, this.fXS, true, true);
            this.NR.c(this.drs);
        }
        SFRectangle sFRectangle = new SFRectangle(n3, n4, n5, n6);
        this.a(sFRectangle);
        sFRectangle.Y -= 5;
        this.cDh.j(sFRectangle);
        if (this instanceof ilk) {
            this.cDh.b(this.NR.getSelectedItem() == bie2 ? elp.a((elp)this.NR).ap : this.NR.cM().kCZ.arP);
            sFRectangle.W = 0;
            for (int i2 = 0; i2 < nArray.length; ++i2) {
                sFRectangle.X += sFRectangle.W - 6;
                sFRectangle.Y -= 3;
                sFRectangle.W = nArray[i2];
                this.a(i2, new SFRectangle(sFRectangle));
            }
        } else {
            this.cDh.b(this.NR.cM().kCZ.arQ);
            sFRectangle.W = 0;
            for (int i3 = 0; i3 < nArray.length; ++i3) {
                sFRectangle.X += sFRectangle.W + 16;
                sFRectangle.Y += 0;
                sFRectangle.W = nArray[i3];
                this.a(i3, new SFRectangle(sFRectangle));
            }
        }
    }

    protected final void b(SFColorRGBA sFColorRGBA) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        this.cDh.b(sFColorRGBA);
        this.drs.b(sFColorRGBA);
        this.cDi.b(sFColorRGBA);
        this.cDj.b(sFColorRGBA);
    }

    protected void a(SFRectangle sFRectangle) {
        if (!s && !this.bO) {
            throw new AssertionError();
        }
        if (!s && !kax.bz(sFRectangle)) {
            throw new AssertionError();
        }
    }

    protected abstract void a(int var1, SFRectangle var2);

    static /* synthetic */ boolean a(fds fds2) {
        return fds2.bO;
    }

    static {
        s = !elp.class.desiredAssertionStatus();
    }
}

