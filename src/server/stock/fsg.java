// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class fsg
extends bjg {
    private static final SFSize gQP = new SFSize(51, 45);
    private static final SFSize gQQ = new SFSize(256, 45);
    private static final SFSize gQR = new SFSize(61, 45);
    private final att gQS;
    private final kac gQT;
    private final att gQU;
    private boolean Initialized;

    public static SFSize a(fna fna2, String string) {
        iwf iwf2 = fna2.aRd();
        SFSize sFSize = fna2.b(iwf2.eqb.axJ, string);
        return new SFSize(fsg.gQP.W + sFSize.W + fsg.gQR.W, fsg.gQP.H);
    }

    public fsg(fna fna2, SFRectangle sFRectangle, String string) {
        super(fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), new SFSize(3, 1), new SFPoint(1, 0));
        sFRectangle.X = 0;
        SFSize sFSize = fsg.a(fna2, string);
        sFRectangle.setSize(fna2.iqK.getSize());
        SFPoint sFPoint = sFRectangle.getPointToCenter(sFSize);
        sFRectangle.X = sFPoint.X;
        lzk lzk2 = new lzk(gQP, "gui/char_textfield_cap_left.dds");
        lzk lzk3 = new lzk(gQR, "gui/char_textfield_cap_right.dds");
        gbq gbq2 = new gbq(fna2.kDY, fna2.kCZ.aqU);
        this.gQS = new att((hnf)fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), lzk2);
        this.gQS.b(fna2.kCZ.arq);
        this.gQT = new kac(fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), fna2.gir, SFPoint.ZERO, string);
        this.gQU = new att((hnf)fna2, "", sFRectangle.getLocation(), sFRectangle.getSize(), lzk3);
        this.gQU.b(fna2.kCZ.arq);
        this.e(sFSize);
        this.x(sFRectangle.getLocation());
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.a(SFDimension.VERTICAL, 0, fsg.gQP.H);
        this.a(SFDimension.HORIZONTAL, 0, fsg.gQP.W);
        this.a(SFDimension.HORIZONTAL, 2, fsg.gQR.W);
        this.b(0, 0, this.gQS);
        this.b(0, 1, this.gQT);
        this.b(0, 2, this.gQU);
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
}

