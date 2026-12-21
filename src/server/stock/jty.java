// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class jty
extends bjg {
    private static final SFSize VW = new SFSize(64, 64);
    private int hRE = 0;
    private int gjG = 0;
    private final gh hRF;
    private final kac gQT;
    private final gh hRG;
    private boolean Initialized;

    public static SFSize a(fna fna2, String string) {
        iwf iwf2 = fna2.aRd();
        SFSize sFSize = fna2.b(iwf2.eqb.axJ, string);
        return new SFSize(jty.VW.W + sFSize.W + jty.VW.W + 10, jty.VW.H);
    }

    public jty(fna fna2, SFRectangle sFRectangle, hcz hcz2, hcz hcz3, String string, boolean bl2) {
        super(fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(3, 1), new SFPoint(1, 0));
        SFSize sFSize = null;
        if (bl2) {
            sFRectangle.X = 0;
            sFSize = jty.a(fna2, string);
            sFSize = new SFSize(220, sFSize.H);
            sFRectangle.setSize(fna2.iqK.getSize());
            SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
            sFRectangle.X = sFPoint.X;
        }
        this.hRF = new jat(fna2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, fna2.Tm, cvh.eaW);
        this.hRF.eB().a(true, hcz2);
        this.gQT = new kac(fna2, "", SFPoint.ZERO, sFRectangle.getSize(), fna2.ghY, SFPoint.ZERO, string);
        this.hRG = new jat(fna2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, fna2.Tm, cvh.eaV);
        this.hRG.eB().a(true, hcz3);
        this.a(SFDimension.VERTICAL, 0, jty.VW.H);
        this.a(SFDimension.HORIZONTAL, 0, jty.VW.W);
        this.a(SFDimension.HORIZONTAL, 2, jty.VW.W);
        this.b(0, 0, this.hRF);
        this.b(0, 1, this.gQT);
        this.b(0, 2, this.hRG);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    public void id(String string) {
        this.gQT.setText(string);
    }

    private void d(boolean bl2) {
    }

    public int bnP() {
        return this.gjG;
    }

    public void yD(int n2) {
        this.gjG = n2;
    }

    public int bnQ() {
        return this.hRE;
    }

    public void yE(int n2) {
        this.hRE = n2;
    }

    public void fn(boolean bl2) {
        this.hRF.pv(!bl2);
        this.hRG.pv(!bl2);
    }
}

