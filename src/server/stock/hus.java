// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class hus
extends ddt
implements gc {
    public static final xr bK = xr.Xf;
    private boolean Initialized;
    private String bD = "";
    private int bsH = 1;
    private dhe axJ = dhe.eqZ;
    private SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    private bhi iAk;

    public hus(grc grc2) {
        super(grc2);
    }

    @Override
    public final eue eu() {
        return this;
    }

    @Override
    public final boolean D(String string) {
        if (string.equals(this.bD)) {
            return false;
        }
        this.bD = string;
        if (this.Initialized) {
            this.bxx();
        }
        return true;
    }

    @Override
    public final void a(evp evp2) {
        this.g(evp2.axJ);
        this.setColor(evp2.Color);
        this.setDisplayMethod(hus.d(evp2));
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.bxB();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.cleanup();
            this.iAk = null;
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void ajw() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.iAk.c(this.aoP());
        }
    }

    @Override
    protected void ajx() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.setSize(this.getSize());
        }
    }

    @Override
    protected void ajy() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.iAk.aK(!this.aoQ());
        }
    }

    @Override
    protected void K() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.setColor(this.Color.newShiftedBy(this.F()));
        }
    }

    @Override
    protected void yo() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.iAk.b(this.aoS());
        }
    }

    protected void bxx() {
        assert (this.Initialized);
        if (this.bxB()) {
            this.iAk.setText(this.bD);
        }
    }

    protected void bxy() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.setDisplayMethod(this.bsH);
        }
    }

    protected void bxz() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.cw(this.f(this.axJ));
        }
    }

    protected void bxA() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.setColor(this.Color.newShiftedBy(this.F()));
        }
    }

    @Override
    protected void yp() {
        assert (this.Initialized);
        if (this.iAk != null) {
            this.iAk.aO(this.aoR());
        }
    }

    @Override
    protected void aoO() {
        if (this.iAk != null) {
            this.iAk.dF(this.afY());
        }
    }

    public String toString() {
        return super.toString();
    }

    private boolean bxB() {
        assert (this.Initialized);
        boolean bl2 = this.bxC();
        if (bl2 == (this.iAk != null)) {
            return bl2;
        }
        if (!bl2) {
            this.iAk.cleanup();
            this.iAk = null;
            return false;
        }
        this.iAk = new bhi(this.eoR.aHz, null);
        this.iAk.setDisplayMethod(this.bsH);
        this.iAk.setText(this.bD);
        this.iAk.setColor(this.Color.newShiftedBy(this.F()));
        this.iAk.cw(this.f(this.axJ));
        this.iAk.c(this.aoP());
        this.iAk.setSize(this.getSize());
        this.iAk.aK(!this.aoQ());
        this.iAk.aO(this.aoR());
        this.iAk.b(this.aoS());
        return true;
    }

    private boolean bxC() {
        if (this.bD.length() == 0) {
            return false;
        }
        if (this.aoQ()) {
            return false;
        }
        SFRectangle sFRectangle = this.aoS();
        SFPoint sFPoint = this.aoP();
        sFRectangle.X += sFPoint.X;
        sFRectangle.Y += sFPoint.Y;
        return sFRectangle.intersects(this.eoR.iqK.aGe());
    }

    private SFGUID f(dhe dhe2) {
        dto dto2 = this.eoR.e(dhe2);
        return dto2.getGUID();
    }

    private static int d(evp evp2) {
        int n2 = 0;
        if (evp2 instanceof hbq) {
            hbq hbq2 = (hbq)evp2;
            n2 |= hus.a(hbq2);
        } else if (evp2 instanceof ilv) {
            ilv ilv2 = (ilv)evp2;
            n2 |= 0x10;
            n2 |= hus.a(ilv2);
        } else assert (false);
        return n2;
    }

    private static int a(ilv ilv2) {
        int n2 = 0;
        switch (ilv2.axM) {
            case LEFT: {
                n2 |= 4;
                break;
            }
            case RIGHT: {
                n2 |= 8;
                break;
            }
            case CENTER: {
                n2 |= 0x20;
                break;
            }
            default: {
                assert (false) : ilv2.axM;
                break;
            }
        }
        switch (ilv2.axN) {
            case TOP: {
                n2 |= 0x40;
                break;
            }
            case BOTTOM: {
                n2 |= 2;
                break;
            }
            case MIDDLE: {
                n2 |= 0x100;
                break;
            }
            default: {
                assert (false) : ilv2.axN;
                break;
            }
        }
        return n2;
    }

    private void g(dhe dhe2) {
        if (dhe2.c(this.axJ)) {
            return;
        }
        this.axJ = dhe2;
        if (this.Initialized) {
            this.bxz();
        }
    }

    private void setColor(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.Color)) {
            return;
        }
        this.Color = sFColorRGBA;
        if (this.Initialized) {
            this.bxA();
        }
    }

    private void setDisplayMethod(int n2) {
        if (n2 == this.bsH) {
            return;
        }
        this.bsH = n2;
        if (this.Initialized) {
            this.bxy();
        }
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

