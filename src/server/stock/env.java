// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class env
extends bjg {
    private static final SFSize ftL = new SFSize(90, 32);
    private final dck hP;
    private final py ftM;
    private boolean Initialized;
    private ktt ftN;

    public env(fna fna2, SFRectangle sFRectangle, hcz hcz2, boolean bl2, ktt ktt2) {
        super(fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(2, 1), new SFPoint(1, 0));
        hcz hcz3 = hcz2;
        this.ftN = ktt2;
        SFSize sFSize = null;
        this.hP = new dck(fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), fna2.gia, this.ftN.getName());
        iio iio2 = fna2.giv;
        SFRectangle sFRectangle2 = new SFRectangle(sFRectangle.X + env.ftL.W, sFRectangle.Y, sFRectangle.W - env.ftL.W, sFRectangle.H);
        this.ftM = new py(fna2, "", sFRectangle2.getLocation(), sFRectangle2.getSize(), iio2, this.ftN.cgm(), this.ftN.cgl(), this.ftN.cgp(), 0, 1.0);
        this.ftM.lT().bpc().a(true, hcz3);
        if (bl2) {
            this.e(sFSize);
            this.x(sFRectangle.getLocation());
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.a(SFDimension.VERTICAL, 0, env.ftL.H);
        this.a(SFDimension.HORIZONTAL, 0, env.ftL.W);
        this.b(0, 0, this.hP);
        this.b(0, 1, this.ftM);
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
        this.hP.D(string);
    }

    public void qW(int n2) {
        this.ftM.lT().aO(n2);
    }

    public int aFf() {
        return (int)this.ftM.lT().bpd();
    }

    private void d(boolean bl2) {
    }
}

