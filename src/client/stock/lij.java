// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;

public class lij
extends lig
implements kaf {
    public static final hhq bcdv = hhq.akxy;
    private boolean Initialized;
    private String gnq = "";
    private int vtx = 1;
    private kbp alkj = kbp.axjx;
    private SFColorRGBA Color = SFColorRGBA.BRIGHT_WHITE;
    private lhq bcdw;

    public lij(lhy lhy2) {
        super(lhy2);
    }

    @Override
    public final kad oue() {
        return this;
    }

    @Override
    public final boolean bcs(String string) {
        if (string.equals(this.gnq)) {
            return false;
        }
        this.gnq = string;
        if (this.Initialized) {
            this.pzb();
        }
        return true;
    }

    @Override
    public final void aaa(kwy kwy2) {
        this.aah(kwy2.bapz);
        this.setColor(kwy2.baqa);
        this.setDisplayMethod(lij.aaf(kwy2));
    }

    @Override
    protected void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
        this.bal(true);
        this.pyz();
    }

    @Override
    protected void cne() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.pxj();
            this.bcdw = null;
        }
        this.bal(false);
        super.cne();
        this.Initialized = false;
    }

    @Override
    protected void pyk() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdw.acm(this.pyp());
        }
    }

    @Override
    protected void pyl() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.aat(this.pyq());
        }
    }

    @Override
    protected void pym() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdw.bhi(!this.pyr());
        }
    }

    @Override
    protected void psf() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.acg(this.Color.newShiftedBy(this.pyo()));
        }
    }

    @Override
    protected void mum() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdw.aan(this.pyt());
        }
    }

    protected void pzb() {
        assert (this.Initialized);
        if (this.pyz()) {
            this.bcdw.bek(this.gnq);
        }
    }

    protected void pzc() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.djk(this.vtx);
        }
    }

    protected void pzd() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.bas(this.aag(this.alkj));
        }
    }

    protected void pze() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.acg(this.Color.newShiftedBy(this.pyo()));
        }
    }

    @Override
    protected void owz() {
        assert (this.Initialized);
        if (this.bcdw != null) {
            this.bcdw.atx(this.pys());
        }
    }

    @Override
    protected void pyn() {
        if (this.bcdw != null) {
            this.bcdw.djl(this.pyj());
        }
    }

    public String toString() {
        return super.toString();
    }

    private boolean pyz() {
        assert (this.Initialized);
        boolean bl = this.pza();
        if (bl == (this.bcdw != null)) {
            return bl;
        }
        if (!bl) {
            this.bcdw.pxj();
            this.bcdw = null;
            return false;
        }
        this.bcdw = new lhq(this.bcdh.bcbx, null);
        this.bcdw.djk(this.vtx);
        this.bcdw.bek(this.gnq);
        this.bcdw.acg(this.Color.newShiftedBy(this.pyo()));
        this.bcdw.bas(this.aag(this.alkj));
        this.bcdw.acm(this.pyp());
        this.bcdw.aat(this.pyq());
        this.bcdw.bhi(!this.pyr());
        this.bcdw.atx(this.pys());
        this.bcdw.aan(this.pyt());
        return true;
    }

    private boolean pza() {
        if (this.gnq.length() == 0) {
            return false;
        }
        if (this.pyr()) {
            return false;
        }
        SFRectangle sFRectangle = this.pyt();
        SFPoint sFPoint = this.pyp();
        sFRectangle.X += sFPoint.X;
        sFRectangle.Y += sFPoint.Y;
        return sFRectangle.intersects(this.bcdh.axln.ovv());
    }

    private SFGUID aag(kbp kbp2) {
        lhn lhn2 = this.bcdh.aaf(kbp2);
        return lhn2.pxn();
    }

    private static int aaf(kwy kwy2) {
        int n = 0;
        if (kwy2 instanceof kwz) {
            kwz kwz2 = (kwz)kwy2;
            n |= lij.aab(kwz2);
        } else if (kwy2 instanceof kxa) {
            kxa kxa2 = (kxa)kwy2;
            n |= 0x10;
            n |= lij.aab(kxa2);
        } else assert (false);
        return n;
    }

    private static int aab(kxa kxa2) {
        int n = 0;
        switch (kxa2.baqd) {
            case LEFT: {
                n |= 4;
                break;
            }
            case RIGHT: {
                n |= 8;
                break;
            }
            case CENTER: {
                n |= 0x20;
                break;
            }
            default: {
                assert (false) : kxa2.baqd;
                break;
            }
        }
        switch (kxa2.baqe) {
            case TOP: {
                n |= 0x40;
                break;
            }
            case BOTTOM: {
                n |= 2;
                break;
            }
            case MIDDLE: {
                n |= 0x100;
                break;
            }
            default: {
                assert (false) : kxa2.baqe;
                break;
            }
        }
        return n;
    }

    private void aah(kbp kbp2) {
        if (kbp2.aac(this.alkj)) {
            return;
        }
        this.alkj = kbp2;
        if (this.Initialized) {
            this.pzd();
        }
    }

    private void setColor(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.Color)) {
            return;
        }
        this.Color = sFColorRGBA;
        if (this.Initialized) {
            this.pze();
        }
    }

    private void setDisplayMethod(int n) {
        if (n == this.vtx) {
            return;
        }
        this.vtx = n;
        if (this.Initialized) {
            this.pzc();
        }
    }

    private void bal(boolean bl) {
        assert (nfe.bpc(bl));
    }
}

