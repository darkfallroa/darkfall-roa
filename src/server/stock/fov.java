// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;
import spenefett.util.jni.SFJNIUtils;

public class fov
extends alc {
    public static final lzk cNR = new lzk(88, 26, "gui/vendor/vendor_value_field.dds");
    public static final lzk gkj = new lzk(16, 11, "gui/vendor/vendor_button_up_normal.dds");
    public static final lzk gkk = new lzk(16, 11, "gui/vendor/vendor_button_up_pressed.dds");
    public static final lzk gkl = new lzk(16, 11, "gui/vendor/vendor_button_down_normal.dds");
    public static final lzk gkm = new lzk(16, 11, "gui/vendor/vendor_button_down_pressed.dds");
    public final bcs aK;
    private final czi gkn;
    private att cNV;
    private att gko;
    private att gkp;
    private dck gkq;
    private dck NV;
    private eqs gkr;
    private final int gks;
    private final int gkt;
    private final int gku;
    private final int cCE;
    private int gkv;
    private gus gkw;
    private evp gkx;
    private evp gky;
    private fnr gkz;
    private boolean gkA;
    private boolean gkB;
    private int gkC = 5;
    private int gkD = 18;
    private hcz gkE = new yz(this);
    private hcz gkF = new zb(this);
    private hcz gkG = new ys(this);
    private hcz gkH = new yt(this);
    private hcz gkI = new yv(this);
    private hcz gkJ = new yx(this);

    public fov(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, czi czi2, int n2, int n3, int n4, int n5, String string2) {
        super(bcs2, string, sFPoint, sFSize);
        this.aK = bcs2;
        this.gkn = czi2;
        this.gkx = this.aK.kDk;
        this.gky = this.aK.kDk;
        this.gkz = this.aK.kEo.aGm;
        this.gks = n2;
        this.gkt = n3;
        this.gkv = 0;
        this.gku = n4;
        this.cCE = n5;
        this.gkD = SFJNIUtils.lsb.getSinglelineTextSize((String)this.gkx.axJ.era, (int)this.gkx.axJ.erb, (int)this.gkx.axJ.erc, (boolean)this.gkx.axJ.erd, (String)string2).W + this.gkC;
        this.cNV = new att((hnf)bcs2, string, SFPoint.ZERO, fov.cNR.ang, cNR);
        this.c(this.cNV);
        this.gkq = new dck(bcs2, "Prefix", this.aRQ(), this.aRR(), this.gkx, string2);
        this.c(this.gkq);
        this.aRZ();
    }

    public SFSize aRP() {
        return fov.cNR.ang;
    }

    private SFPoint aRQ() {
        return new SFPoint(this.gkC, (fov.cNR.ang.H - this.gkx.axJ.erb - 6) / 2);
    }

    private SFSize aRR() {
        return new SFSize(this.gkD - this.gkC, this.gkx.axJ.erb + 6);
    }

    private SFPoint aRS() {
        return new SFPoint(this.gkD, (fov.cNR.ang.H - this.gkx.axJ.erb - 4) / 2);
    }

    private SFSize aRT() {
        return new SFSize(fov.cNR.ang.W - this.gkD - 5 - fov.gkl.ang.W, this.gkx.axJ.erb + 4);
    }

    private SFPoint aRU() {
        return new SFPoint(this.gkD + 2, 6);
    }

    private SFSize aRV() {
        return new SFSize(fov.cNR.ang.W - 2 - fov.gkl.ang.W - this.gkD, this.getHeight() - 4);
    }

    private SFPoint aRW() {
        return new SFPoint(fov.cNR.ang.W - fov.gkj.ang.W, 1);
    }

    private SFPoint aRX() {
        return new SFPoint(fov.cNR.ang.W - fov.gkl.ang.W, fov.cNR.ang.H - fov.gkl.ang.H - 2);
    }

    public boolean isReadOnly() {
        return this.gkr == null;
    }

    @Override
    protected void B() {
        this.aSd();
        this.aRY();
        super.B();
    }

    private void aRY() {
        if (this.gkr != null) {
            this.gkw.lT().bpc().a(false, this.gkE);
            this.gkr.remove();
            this.gkr = null;
            this.gkw = null;
        }
        if (this.gko != null) {
            this.gko.aFR().a(false, this.gkF);
            this.gko.aFS().a(false, this.gkG);
            this.gko.remove();
            this.gko = null;
        }
        if (this.gkp != null) {
            this.gkp.aFR().a(false, this.gkH);
            this.gkp.aFS().a(false, this.gkI);
            this.gkp.remove();
            this.gkp = null;
        }
        if (this.NV != null) {
            this.NV.remove();
            this.NV = null;
        }
    }

    private void aRZ() {
        this.aRY();
        this.NV = new dck(this.fvt, "Label", this.aRS(), this.aRT(), this.gkx, "");
        this.c(this.NV);
    }

    private void aSa() {
        this.aRY();
        this.gko = new att((hnf)this.aK, "Up", this.aRW(), fov.gkj.ang, gkj);
        this.c(this.gko);
        this.gko.aFR().a(true, this.gkF);
        this.gko.aFS().a(true, this.gkG);
        this.gkp = new att((hnf)this.aK, "Down", this.aRX(), fov.gkl.ang, gkl);
        this.c(this.gkp);
        this.gkp.aFR().a(true, this.gkH);
        this.gkp.aFS().a(true, this.gkI);
        this.gkr = new eqs(this.aK, "Editor", this.aRU(), this.aRV(), this.gkz, 10);
        this.gkw = new gus(this.gkr, (double)this.gks / 10.0, (double)this.gkt / 10.0, (double)this.gkv / 10.0, this.gku);
        this.gkr.a(this.gkw.bkj());
        this.gkw.lT().bpc().a(true, this.gkE);
        this.c(this.gkr);
    }

    public void setReadOnly(boolean bl2) {
        if (bl2 == this.isReadOnly()) {
            return;
        }
        if (bl2) {
            this.aRZ();
        } else {
            this.aSa();
        }
    }

    private void aSb() {
        int n2 = (int)(this.gkw.lT().bpd() * 10.0);
        if (n2 != this.gkv) {
            this.gkv = n2;
            this.gkn.a(this);
        }
    }

    public int getIncrement() {
        return this.cCE;
    }

    public int aSc() {
        return this.gkv;
    }

    public void tX(int n2) {
        if (n2 != this.gkv) {
            if (n2 < this.gks) {
                n2 = this.gks;
            }
            if (n2 > this.gkt) {
                n2 = this.gkt;
            }
            this.gkv = n2;
            if (this.gkr != null) {
                this.gkw.lT().aO((double)this.gkv / 10.0);
            }
            if (this.NV != null) {
                if (this.gku == 0) {
                    this.NV.D("" + this.gkv / 10);
                } else {
                    this.NV.D("" + this.gkv / 10 + "." + this.gkv % 10);
                }
            }
            this.gkn.a(this);
        }
    }

    private void aSd() {
        if (this.gkB) {
            this.aK.iqJ.a(false, this.gkJ);
        }
        this.gkB = false;
    }

    private void iT(boolean bl2) {
        this.aSd();
        this.gkA = bl2;
        this.aK.iqJ.a(true, this.gkJ);
        this.gkB = true;
    }

    @Override
    protected void G() {
        super.G();
        if (this.gkr != null && !this.gkr.isFocusOwner()) {
            alc alc2 = this;
            for (alc alc3 = this.aFV(); alc3 != null; alc3 = alc3.aFV()) {
                alc3.i(alc2);
                alc2 = alc3;
            }
            this.aK.JP.a(new yq(this));
        }
    }

    private void aSe() {
        if (!this.gkB) {
            return;
        }
        if (this.gkA) {
            this.tX(this.aSc() + this.getIncrement());
        } else {
            this.tX(this.aSc() - this.getIncrement());
        }
    }

    private void aSf() {
        if (this.gko != null) {
            this.gko.b(gkj);
        }
        this.aSd();
    }

    private void aSg() {
        if (this.gkp != null) {
            this.gkp.b(gkl);
        }
        this.aSd();
    }

    private void aSh() {
        if (this.gko == null) {
            return;
        }
        if (this.aK.btm()) {
            this.gko.b(gkk);
            this.tX(this.aSc() + this.getIncrement());
            this.iT(true);
        } else {
            this.gko.b(gkj);
            this.aSd();
        }
    }

    private void aSi() {
        if (this.gkp == null) {
            return;
        }
        if (this.aK.btm()) {
            this.gkp.b(gkm);
            this.tX(this.aSc() - this.getIncrement());
            this.iT(false);
        } else {
            this.gkp.b(gkl);
            this.aSd();
        }
    }

    static /* synthetic */ void b(fov fov2) {
        fov2.aSb();
    }

    static /* synthetic */ void c(fov fov2) {
        fov2.aSh();
    }

    static /* synthetic */ void d(fov fov2) {
        fov2.aSf();
    }

    static /* synthetic */ void e(fov fov2) {
        fov2.aSi();
    }

    static /* synthetic */ void f(fov fov2) {
        fov2.aSg();
    }

    static /* synthetic */ void g(fov fov2) {
        fov2.aSe();
    }

    static /* synthetic */ eqs h(fov fov2) {
        return fov2.gkr;
    }
}

