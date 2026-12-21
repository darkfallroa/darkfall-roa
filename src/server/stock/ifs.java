// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.List;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class ifs
extends eqi {
    private final eue iOi;
    private boolean Initialized;
    private List iOj;
    private SFColorRGBA be;
    private SFColorRGBA iOk;

    public ifs(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, eue eue2) {
        super(hnf2, string, sFPoint, sFSize);
        this.iOi = eue2;
        this.be = SFColorRGBA.COLORSHIFT_NEUTRAL;
        this.iOk = SFColorRGBA.COLORSHIFT_NEUTRAL;
    }

    public final eue eu() {
        return this.iOi;
    }

    public final SFColorRGBA F() {
        assert (this.Initialized);
        return this.be;
    }

    public final void b(SFColorRGBA sFColorRGBA) {
        this.be = sFColorRGBA;
        this.bCD();
    }

    public final SFColorRGBA bCz() {
        return this.iOk;
    }

    public final void c(boolean bl2, iiv iiv2) {
        assert (iiv2.b(this) == bl2);
        if (bl2) {
            assert (this.iOj == null || !this.iOj.contains(iiv2));
            if (this.iOj == null) {
                this.iOj = new LinkedList();
            }
            this.iOj.add(iiv2);
        } else {
            assert (this.iOj != null);
            assert (this.iOj.contains(iiv2));
            this.iOj.remove(iiv2);
            if (this.iOj.isEmpty()) {
                this.iOj = null;
            }
        }
        if (this.Initialized) {
            this.bCD();
        }
    }

    public final void bCA() {
        this.bCD();
    }

    public final void bCB() {
        this.bCG();
        this.bCF();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.iOk = this.bCE();
        this.bCF();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.bCG();
        this.d(false);
        super.B();
        this.Initialized = false;
        assert (this.iOj == null);
    }

    @Override
    protected void ve() {
        assert (this.Initialized);
        super.ve();
        this.iOi.c(this.w(SFPoint.ZERO));
    }

    @Override
    protected void yo() {
        assert (this.Initialized);
        super.yo();
        this.iOi.b(this.aoS());
    }

    @Override
    protected void cL() {
        super.cL();
        this.iOi.setSize(this.getSize());
    }

    @Override
    protected void yn() {
        assert (this.Initialized);
        super.yn();
        this.iOi.fj(!this.aGd());
    }

    @Override
    protected void C(List list) {
    }

    @Override
    protected void a(boolean bl2, iiv iiv2) {
        assert (this.Initialized);
        iiv2.a(bl2, this);
    }

    protected void bCC() {
        assert (this.Initialized);
        this.iOi.b(this.bCz());
    }

    private void bCD() {
        SFColorRGBA sFColorRGBA = this.bCE();
        if (sFColorRGBA.equals(this.iOk)) {
            return;
        }
        this.iOk = sFColorRGBA;
        if (this.Initialized) {
            this.bCC();
        }
    }

    private final SFColorRGBA bCE() {
        SFColorRGBA sFColorRGBA = this.be;
        if (this.iOj != null) {
            for (iiv iiv2 : this.iOj) {
                SFColorRGBA sFColorRGBA2 = iiv2.getColor();
                sFColorRGBA = sFColorRGBA.newShiftedBy(sFColorRGBA2);
            }
        }
        sFColorRGBA = sFColorRGBA.newShiftedBy(this.fvt.iqp.gke);
        return sFColorRGBA;
    }

    private void bCF() {
        this.iOi.c(this.w(SFPoint.ZERO));
        this.iOi.setSize(this.getSize());
        this.iOi.b(this.aoS());
        this.iOi.fj(!this.aGd());
        this.iOi.b(this.iOk);
        this.iOi.initialize();
    }

    private void bCG() {
        this.iOi.cleanup();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

