// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hbu
extends bjg {
    private static final SFSize VW = new SFSize(32, 32);
    private int hRE = 0;
    private int gjG = 0;
    private final gh hRF;
    private final kac gQT;
    private final gh hRG;
    private boolean Initialized;

    public static SFSize a(kns kns2, String string) {
        SFSize sFSize = kns2.b(kns2.ghZ.eqb.axJ, string);
        return new SFSize(hbu.VW.W + sFSize.W + hbu.VW.W, hbu.VW.H);
    }

    public hbu(kns kns2, SFRectangle sFRectangle, hcz hcz2, hcz hcz3, String string, boolean bl2) {
        super(kns2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(3, 1), new SFPoint(1, 0));
        SFSize sFSize = null;
        if (bl2) {
            sFRectangle.X = 0;
            sFSize = hbu.a(kns2, string);
            sFSize = new SFSize(220, sFSize.H);
            sFRectangle.setSize(kns2.iqK.getSize());
            SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
            sFRectangle.X = sFPoint.X;
        }
        this.hRF = new jat(kns2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, kns2.Tm, cvh.eaY);
        this.hRF.eB().a(true, hcz2);
        this.gQT = new kac(kns2, "", SFPoint.ZERO, sFRectangle.getSize(), kns2.ghZ, SFPoint.ZERO, string);
        this.hRG = new jat(kns2, "", SFPoint.ZERO, sFRectangle.getSize(), SFControlButton$Mode.Click, kns2.Tm, cvh.eaX);
        this.hRG.eB().a(true, hcz3);
        this.a(SFDimension.VERTICAL, 0, hbu.VW.H);
        this.a(SFDimension.HORIZONTAL, 0, hbu.VW.W);
        this.a(SFDimension.HORIZONTAL, 2, hbu.VW.W);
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

