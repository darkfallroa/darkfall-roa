// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iup
extends kay {
    private final iuh asdx;
    private final kau asdy = new kau(null);
    private iur asdz;
    private final ndk asea = new iuq(this);
    boolean Initialized;
    private boolean ypm;
    private double gnu;
    private double ogn;
    private double ogo;
    private kvo cuii;
    private boolean crni = true;
    private boolean cuij;
    private static final SFColorRGBA cuik = new SFColorRGBA(1.0f, 0.85f, 0.35f, 1.0f);

    public iup(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iur iur2, double d, double d2, double d3, nlg nlg2) {
        this(sFGuiDarkfall, string, sFPoint, sFSize, iur2, d, d2, d3, nlg2, SFDimension.HORIZONTAL);
    }

    public final void bzq(boolean bl) {
        this.cuij = bl;
        if (bl && this.cuii == null) {
            this.cuii = new kvo(this.axfv, null, SFPoint.ZERO, new SFSize(2, 1), ((SFGuiDarkfall)this.axfv).annr.awhl);
            this.cuii.abw(cuik);
            this.aal(this.cuii);
        }
        if (this.cuii != null) {
            this.cuii.bew(!bl || !this.ypm);
            this.yhk();
        }
    }

    private void yhk() {
        boolean bl;
        if (this.cuii == null) {
            return;
        }
        boolean bl2 = bl = this.crni && this.ogo > this.gnu && this.ogn > this.gnu && this.ogn < this.ogo;
        if (!bl) {
            this.cuii.ahm(0, 0);
            return;
        }
        int n = (int)Math.round((double)this.ovt() * (this.ogn - this.gnu) / (this.ogo - this.gnu));
        this.cuii.aaj(Math.max(0, n - 1), 0, 2, this.ovu());
    }

    public iup(SFGuiDarkfall sFGuiDarkfall, String string, SFPoint sFPoint, SFSize sFSize, iur iur2, double d, double d2, double d3, nlg nlg2, SFDimension sFDimension) {
        super(sFGuiDarkfall, string, sFPoint, sFSize);
        this.asdz = iur2;
        this.gnu = d;
        this.ogn = d2;
        this.ogo = d3;
        this.asdx = new iuh(sFGuiDarkfall, null, SFPoint.ZERO, sFSize, iur2.asee, (float)this.gnu, (float)this.ogo, 0.0f, nlg2, sFDimension);
        this.aal(this.asdx);
    }

    public void aaa(SFDimension sFDimension, iur iur2) {
        this.asdz = iur2;
        this.crni = sFDimension == SFDimension.HORIZONTAL;
        this.asdx.aaa(sFDimension, iur2.asee);
        this.yhk();
    }

    @Override
    public void lzw() {
        super.lzw();
        if (this.asdx != null) {
            this.asdx.aak(this.ovl());
        }
        this.yhk();
    }

    public final double nmz() {
        assert (this.Initialized);
        return this.gnu;
    }

    public final boolean aab(double d, double d2, double d3) {
        assert (this.Initialized);
        if (d == this.gnu && d3 == this.ogo) {
            return false;
        }
        this.gnu = d;
        this.ogn = d2;
        this.ogo = d3;
        this.asdx.abh((float)this.gnu, (float)this.ogo);
        this.yhk();
        this.nmu();
        return true;
    }

    public final double nna() {
        assert (this.Initialized);
        return this.ogo;
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.asdx.aak(this.ovl());
        this.bcy(true);
        this.nmu();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        if (this.ypm) {
            this.axfv.axkj.rym().aaa(false, this.asea);
        }
        this.ypm = false;
        this.bcy(false);
        super.cne();
        this.Initialized = false;
    }

    void nmu() {
        double d = this.axfv.axkj.ryj();
        this.asdx.ahn(d);
        boolean bl = this.ogo != 0.0;
        this.asdx.bew(!bl);
        if (this.cuii != null) {
            this.cuii.bew(!bl || !this.cuij);
        }
        this.asdy.abn(d < this.ogn ? this.asdz.asef : this.asdz.aseg);
        if (bl != this.ypm) {
            this.axfv.axkj.rym().aaa(bl, this.asea);
            this.ypm = bl;
        }
    }

    private void bcy(boolean bl) {
        this.asdx.aab(bl, this.asdy);
    }
}

