// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class jyi
extends bjg {
    private static SFSize jVz = new SFSize(100, 32);
    private static int jVA = 22;
    private final gh jVB;
    private final gh jVC;
    private boolean jVD = true;
    private fal jVE;
    private boolean Initialized;

    public static SFSize bVR() {
        return new SFSize(jyi.jVz.W + jyi.jVz.W + jVA, jyi.jVz.H);
    }

    public jyi(fna fna2, SFPoint sFPoint, int n2, boolean bl2) {
        super(fna2, "", sFPoint, jyi.bVR(), new SFSize(3, 1), new SFPoint(1, 0));
        luq luq2 = new luq(this, n2 << 8 | 5, bl2);
        luq luq3 = new luq(this, n2 << 8 | 4, bl2);
        SFPoint sFPoint2 = new SFPoint(sFPoint.X + jyi.jVz.W + jVA, sFPoint.Y);
        this.jVB = new bua(fna2, "", sFPoint, jVz, SFControlButton$Mode.Click, fna2.giA, imk.iWq.h());
        this.jVB.eB().a(true, luq2);
        this.jVC = new bua(fna2, "", sFPoint2, jVz, SFControlButton$Mode.Click, fna2.giB, imk.iWp.h());
        this.jVC.eB().a(true, luq3);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.a(SFDimension.VERTICAL, 0, jyi.jVz.H);
        this.a(SFDimension.HORIZONTAL, 0, jyi.jVz.W);
        this.a(SFDimension.HORIZONTAL, 2, jyi.jVz.W);
        if (this.jVD) {
            this.b(0, 0, this.jVB);
        }
        this.b(0, 2, this.jVC);
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private void d(boolean bl2) {
    }

    public void fn(boolean bl2) {
        this.jVB.pv(!bl2);
        this.jVC.pv(!bl2);
    }

    private fna OT() {
        return (fna)this.fvt;
    }

    public boolean bVS() {
        return this.jVD;
    }

    public void nr(boolean bl2) {
        this.jVD = bl2;
    }

    public fal bVT() {
        return this.jVE;
    }

    public void a(fal fal2) {
        this.jVE = fal2;
    }

    static /* synthetic */ fal a(jyi jyi2) {
        return jyi2.jVE;
    }

    static /* synthetic */ gh b(jyi jyi2) {
        return jyi2.jVB;
    }

    static /* synthetic */ gh c(jyi jyi2) {
        return jyi2.jVC;
    }

    static /* synthetic */ fna d(jyi jyi2) {
        return jyi2.OT();
    }
}

