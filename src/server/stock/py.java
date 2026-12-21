// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gui.framework.components.controls.SFControlButton$Mode;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class py
extends lvr {
    private final kkb lg;
    private final eqs KR;
    private final gus KS;
    private final gh KT;
    private final gh KU;
    private final iio KV;
    private final double KW;
    public final hcz KX = new za(this);
    public final hcz KY = new ze(this);
    public final hcz KZ = new zd(this);
    private final kii La = new zg(this);
    private final kii Lb = new zf(this);
    private boolean Initialized;

    public py(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, iio iio2, double d2, double d3, double d4, int n2, double d5) {
        super(hnf2, string, sFPoint, sFSize, iio2.cvK);
        assert (d2 <= d4);
        assert (d4 <= d3);
        assert (d5 > 0.0);
        this.KV = iio2;
        this.KW = d5;
        int n3 = this.KV.iTa.ang.W;
        this.lg = new kkb(hnf2, null, SFPoint.ZERO, new SFSize(sFSize.W - n3, sFSize.H), this.KV.Tl);
        this.c(this.lg);
        double d6 = Math.max(Math.abs(d3), Math.abs(d2));
        int n4 = (int)Math.log10(d6) + 1;
        if (d2 < 0.0) {
            ++n4;
        }
        if (n2 > 0) {
            n4 += 1 + n2;
        }
        this.KR = new eqs(hnf2, null, this.b(this.lg, this.lg.getClientRect().getLocation()), this.lg.getClientRect().getSize(), this.KV.aGm, ++n4);
        this.c(this.KR);
        this.i(this.KR);
        this.KS = new gus(this.KR, d2, d3, d4, n2);
        this.KR.a(this.KS.bkj());
        this.KT = new jat(hnf2, null, new SFPoint(sFSize.W - n3, 0), new SFSize(n3, sFSize.H / 2), SFControlButton$Mode.Keyboard, this.KV.esR, this.KV.iTa);
        this.c(this.KT);
        this.KU = new jat(hnf2, null, new SFPoint(sFSize.W - n3, sFSize.H / 2), new SFSize(n3, sFSize.H / 2), SFControlButton$Mode.Keyboard, this.KV.esR, this.KV.iTb);
        this.c(this.KU);
    }

    public final jwz lT() {
        return this.KS.lT();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void lU() {
        this.refresh();
        super.lU();
    }

    @Override
    protected void H() {
        assert (this.Initialized);
        super.H();
        if (this.KR.isInitialized()) {
            this.KR.hB(this.isFocusOwner());
        }
        if (!this.isFocusOwner() && this.KR.fxt.aMd()) {
            this.KS.bkk();
        }
    }

    @Override
    protected boolean ar(int n2) {
        assert (this.Initialized);
        if (super.ar(n2)) {
            return true;
        }
        this.o((double)n2 * this.KW);
        return true;
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        return this.KR.b(n2, bl2, set);
    }

    @Override
    protected boolean bL(int n2) {
        assert (this.Initialized);
        if (super.bL(n2)) {
            return true;
        }
        return this.KR.rl(n2);
    }

    protected void lV() {
        this.lW();
    }

    protected void lW() {
        this.refresh();
    }

    private void refresh() {
        double d2 = this.KS.lT().bpd();
        double d3 = this.KS.lT().bpe();
        double d4 = this.KS.lT().bpf();
        boolean bl2 = this.KR.fxt.aMd() || this.crl();
        this.KT.pv(bl2 || d2 >= d4);
        this.KU.pv(bl2 || d2 <= d3);
    }

    private void o(double d2) {
        double d3;
        double d4;
        double d5 = this.KS.lT().bpd();
        double d6 = d5 + d2;
        if (d6 < (d4 = this.KS.lT().bpe())) {
            d6 = d4;
        }
        if (d6 > (d3 = this.KS.lT().bpf())) {
            d6 = d3;
        }
        if (!this.KS.lT().aO(d6)) {
            return;
        }
        this.KR.fxt.selectAll();
    }

    private void d(boolean bl2) {
        this.KS.lT().bpc().a(bl2, this.KX);
        this.a(bl2, this.La, 38, SFKeyModifier.SetOfNone);
        this.a(bl2, this.Lb, 40, SFKeyModifier.SetOfNone);
        this.KT.eB().a(bl2, this.KY);
        this.KU.eB().a(bl2, this.KZ);
    }

    static /* synthetic */ double a(py py2) {
        return py2.KW;
    }

    static /* synthetic */ void a(py py2, double d2) {
        py2.o(d2);
    }

    static /* synthetic */ boolean b(py py2) {
        return py2.Initialized;
    }
}

