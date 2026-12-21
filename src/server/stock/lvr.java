// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lvr
extends alc {
    private final iiv bd = new iiv(null);
    private final aes lzr;
    private boolean Initialized;
    private boolean lzs;
    private boolean lzt;
    private boolean lzu;
    private boolean lzv;

    public lvr(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, aes aes2) {
        super(hnf2, string, sFPoint, sFSize);
        assert (aes2 != null);
        this.lzr = aes2;
    }

    public final boolean crl() {
        return this.lzv;
    }

    public final boolean pv(boolean bl2) {
        if (bl2 == this.lzv) {
            return false;
        }
        this.lzv = bl2;
        if (this.Initialized) {
            this.lU();
        }
        return true;
    }

    public final boolean crm() {
        assert (this.Initialized);
        return this.lzs;
    }

    public final boolean crn() {
        assert (this.Initialized);
        this.crs();
        return this.lzt;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.k(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.k(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        if (this.lzt) {
            return;
        }
        if (this.lzv) {
            this.brv();
            return;
        }
        this.aGy();
        this.crr();
        this.crs();
        super.G();
    }

    @Override
    protected void cJ() {
        assert (this.Initialized);
        if (this.aGA()) {
            this.aGz();
        }
        this.crr();
        this.crs();
        super.cJ();
    }

    @Override
    protected void eG() {
        assert (this.Initialized);
        super.eG();
        this.crr();
        this.crs();
    }

    @Override
    protected void di() {
        assert (this.Initialized);
        super.di();
        this.crq();
    }

    @Override
    protected void cI() {
        assert (this.Initialized);
        super.cI();
        this.crq();
    }

    @Override
    protected void dj() {
        assert (this.Initialized);
        super.dj();
        this.crq();
    }

    @Override
    protected void a(boolean bl2, eqi eqi2, int n2) {
        super.a(bl2, eqi2, n2);
        if (eqi2 instanceof ifs) {
            this.bd.a(bl2, (ifs)eqi2);
        }
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        this.crr();
    }

    protected void lU() {
        this.aKK();
    }

    protected void cro() {
        this.aKK();
    }

    protected void eH() {
    }

    protected void crp() {
        this.aKK();
    }

    protected void eI() {
        this.crr();
    }

    protected void brv() {
        this.fvt.a(this.lzr.anx);
    }

    protected void aKK() {
        SFColorRGBA sFColorRGBA = this.J();
        this.bd.T(sFColorRGBA);
    }

    protected SFColorRGBA J() {
        if (this.lzv) {
            return this.lzr.anw;
        }
        if (this.lzu) {
            return this.lzr.aq;
        }
        return SFColorRGBA.COLORSHIFT_NEUTRAL;
    }

    private final void crq() {
        boolean bl2 = this.aGp();
        if (bl2 != this.lzs) {
            this.lzs = bl2;
            this.eI();
        }
    }

    private final void crr() {
        boolean bl2 = this.akT();
        if (bl2 != this.lzu) {
            this.lzu = bl2;
            this.crp();
        }
    }

    private final void crs() {
        boolean bl2;
        boolean bl3 = bl2 = this.fvt.btm() && this.aGA();
        if (bl2 != this.lzt) {
            this.lzt = bl2;
            this.eH();
        }
    }

    protected final void crt() {
        boolean bl2 = this.lzs;
        this.lzs = false;
        this.crs();
        this.lzs = bl2;
        this.crs();
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

