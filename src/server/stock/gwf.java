// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDirection1D;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gwf
extends hfa {
    private final dle bbV;
    public final hcz dem;
    public final String hKP;
    private final bua hKQ;
    private final bua hKR;
    private final bua hKS;
    private final bua or;
    private final int hKT;
    private boolean Initialized;
    private kca hKU;
    private ljj hKV;
    private ljj hKW;
    private final hcz hKX = new ejy(this);
    private final hcz hKY = new ekf(this);
    private final hcz hKZ = new ekg(this);
    private final hcz ow = new ekb(this);
    private final kii btX = new ekd(this);
    private final kii Wd = new eki(this);
    private final hcz hLa = new ekk(this);

    public gwf(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, dle dle2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, hcz hcz2, String string2) {
        super(hnf2, string, sFPoint, sFSize, dle2.end);
        this.bbV = dle2;
        this.dem = hcz2;
        this.hKP = string2;
        if (!bl5) {
            this.hKQ = null;
        } else {
            this.hKQ = new bua(this.fvt, null, SFPoint.ZERO, this.bbV.euu, SFControlButton$Mode.Click, this.bbV.aLH, this.bbV.eut.h());
            this.hKQ.eB().a(true, this.hKX);
            this.c(this.hKQ);
        }
        if (!bl2) {
            this.hKS = null;
        } else {
            this.hKS = new bua(this.fvt, null, SFPoint.ZERO, this.bbV.euo, SFControlButton$Mode.Click, this.bbV.aLH, this.bbV.eun.h());
            this.hKS.eB().a(true, this.hKY);
            this.c(this.hKS);
        }
        if (!bl3) {
            this.or = null;
        } else {
            this.or = new bua(this.fvt, null, SFPoint.ZERO, this.bbV.euq, SFControlButton$Mode.Click, this.bbV.aLH, this.bbV.eup.h());
            this.or.eB().a(true, this.ow);
            this.c(this.or);
        }
        if (!bl4) {
            this.hKR = null;
        } else {
            this.hKR = new bua(this.fvt, null, SFPoint.ZERO, this.bbV.eus, SFControlButton$Mode.Click, this.bbV.aLH, this.bbV.eur.h());
            this.hKR.eB().a(true, this.hKZ);
            this.c(this.hKR);
        }
        this.hKT = this.yk().size();
    }

    public final int bkY() {
        return this.bbV.end.Rc.Y + this.blb() + this.bbV.end.Rd.Y;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.oZ();
        this.oY();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.hKU != null) {
            this.bla();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void nh() {
        super.nh();
        this.oY();
    }

    @Override
    protected void cL() {
        super.cL();
        this.oZ();
    }

    @Override
    protected lvr bkZ() {
        int n2 = this.a(this.hKT - 1, SFDirection1D.FORWARD);
        return n2 == -1 ? null : (lvr)this.yk().get(n2);
    }

    protected boolean biZ() {
        return false;
    }

    protected boolean aHV() {
        return true;
    }

    protected boolean aHU() {
        return false;
    }

    protected void aHS() {
    }

    protected void bja() {
    }

    protected void aHT() {
    }

    private void oZ() {
        int n2 = this.bbV.end.Rc.X;
        int n3 = this.getHeight() - (this.blb() + this.bbV.end.Rc.Y);
        if (this.hKQ != null) {
            this.hKQ.aI(n2, n3);
            n2 += this.hKQ.getWidth() + this.bbV.end.Rd.X;
        }
        n2 = this.getWidth() - this.bbV.end.Rc.X;
        if (this.hKR != null) {
            this.hKR.aI(n2 -= this.bbV.eus.W, n3);
            n2 -= this.bbV.end.Rd.X;
        }
        if (this.or != null) {
            this.or.aI(n2 -= this.bbV.euq.W, n3);
            n2 -= this.bbV.end.Rd.X;
        }
        if (this.hKS != null) {
            this.hKS.aI(n2 -= this.bbV.euo.W, n3);
            n2 -= this.bbV.end.Rd.X;
        }
    }

    private void oY() {
        boolean bl2;
        boolean bl3 = this.aHV();
        boolean bl4 = bl2 = bl3 && this.aHU();
        if (this.hKQ != null) {
            this.hKQ.pv(!bl3 || this.biZ());
        }
        if (this.hKS != null) {
            this.hKS.pv(!bl3 || bl2);
        }
        if (this.hKR != null) {
            this.hKR.pv(!bl3 || bl2);
        }
        if (this.or != null) {
            hbe hbe2 = !bl3 || !bl2 ? this.bbV.eup : this.bbV.euv;
            this.or.setText(hbe2.h());
        }
    }

    private void close() {
        if (this.dem != null) {
            this.dem.w();
        }
    }

    private void bla() {
        assert (this.Initialized);
        assert (this.hKU != null);
        this.fvt.v(this.hKU);
        assert (this.hKU == null);
    }

    private int blb() {
        int n2 = 0;
        if (this.hKS != null && this.bbV.euo.H > n2) {
            n2 = this.bbV.euo.H;
        }
        if (this.or != null && this.bbV.euq.H > n2) {
            n2 = this.bbV.euq.H;
        }
        if (this.hKR != null && this.bbV.eus.H > n2) {
            n2 = this.bbV.eus.H;
        }
        if (this.hKQ != null && this.bbV.euu.H > n2) {
            n2 = this.bbV.euu.H;
        }
        return n2;
    }

    private void d(boolean bl2) {
        this.a(bl2, this.btX, 13, SFKeyModifier.SetOfNone);
        this.a(bl2, this.Wd, 27, SFKeyModifier.SetOfNone);
    }

    static /* synthetic */ boolean a(gwf gwf2) {
        return gwf2.Initialized;
    }

    static /* synthetic */ ljj a(gwf gwf2, ljj ljj2) {
        gwf2.hKV = ljj2;
        return gwf2.hKV;
    }

    static /* synthetic */ dle b(gwf gwf2) {
        return gwf2.bbV;
    }

    static /* synthetic */ ljj b(gwf gwf2, ljj ljj2) {
        gwf2.hKW = ljj2;
        return gwf2.hKW;
    }

    static /* synthetic */ kca a(gwf gwf2, kca kca2) {
        gwf2.hKU = kca2;
        return gwf2.hKU;
    }

    static /* synthetic */ ljj c(gwf gwf2) {
        return gwf2.hKV;
    }

    static /* synthetic */ ljj d(gwf gwf2) {
        return gwf2.hKW;
    }

    static /* synthetic */ hcz e(gwf gwf2) {
        return gwf2.hLa;
    }

    static /* synthetic */ void f(gwf gwf2) {
        gwf2.close();
    }

    static /* synthetic */ kca g(gwf gwf2) {
        return gwf2.hKU;
    }
}

