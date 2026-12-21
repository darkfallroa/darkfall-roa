// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ss
extends lvx {
    private final ivu Oq;
    private final SFPoint Or;
    private final att Os;
    private final att Ot;
    private final alc hc;
    private hbe Ou;
    private boolean Ov;

    public ss(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, ivu ivu2, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize, -100.0, 10.0, 0.0);
        assert (ivu2.jbc.ang.j(ivu2.jjq.ang));
        assert (ivu2.jbc.ang.j(ivu2.jjp.ang));
        this.Oq = ivu2;
        this.Ou = hbe2;
        this.Or = new SFPoint((this.getWidth() - this.Oq.jbc.ang.W) / 2, (this.getHeight() - this.Oq.jbc.ang.H) / 2);
        this.Os = new att((hnf)bcs2, (String)null, this.Or, null, this.Oq.jbc);
        this.c(this.Os);
        this.Os.b(this.Oq.jjo);
        this.hc = new alc(bcs2, null, this.Or, this.Oq.jbc.ang);
        this.c(this.hc);
        this.Ot = new att((hnf)bcs2, (String)null, SFPoint.ZERO, this.Oq.jbc.ang, lzk.lEn);
        this.hc.c(this.Ot);
        this.zE(this.Oq.jbc.ang.W);
        this.nh();
    }

    public void a(hbe hbe2) {
        this.Ou = hbe2;
    }

    public void X(boolean bl2) {
        if (bl2 == this.Ov) {
            return;
        }
        this.Ov = bl2;
        this.nh();
    }

    @Override
    protected void A() {
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        this.d(false);
        super.B();
    }

    @Override
    protected void cK() {
        LinkedList<az> linkedList = new LinkedList<az>();
        float f2 = (float)this.aci();
        float f3 = f2 >= 0.0f ? (float)this.bpf() : (float)this.bpe();
        hbe hbe2 = eab.eXn.a(new jhx(f2), new jhx(f3), this.Ou);
        linkedList.add(new az(this.cM().dED, hbe2.h()));
        this.fvt.a(null, linkedList);
    }

    @Override
    protected void nh() {
        int n2 = 0;
        int n3 = 0;
        SFColorRGBA sFColorRGBA = SFColorRGBA.COLORSHIFT_NEUTRAL;
        lzk lzk2 = lzk.lEn;
        double d2 = this.aci();
        int n4 = this.p(d2);
        if (d2 < 0.0) {
            lzk2 = this.Oq.jjq;
            sFColorRGBA = this.Oq.jjs;
            n2 = n4;
            n3 = this.Oq.jbc.ang.W / 2 - n2;
        } else if (d2 > 0.0) {
            lzk2 = this.Oq.jjp;
            sFColorRGBA = this.Oq.jjr;
            n2 = this.Oq.jbc.ang.W / 2;
            n3 = n4 - n2;
        }
        if (this.Ov) {
            sFColorRGBA = this.Oq.jjt;
        }
        assert (n2 >= 0);
        assert (n2 <= this.Oq.jbc.ang.W / 2);
        assert (n3 >= 0);
        assert (n3 <= this.Oq.jbc.ang.W / 2);
        assert (n2 + n3 <= this.Oq.jbc.ang.W);
        this.hc.f(this.Or.X + n2, this.Or.Y, n3, this.hc.getHeight());
        this.Ot.aI(-n2, 0);
        this.Ot.b(lzk2);
        this.Ot.b(sFColorRGBA);
    }

    public bcs cM() {
        return (bcs)this.fvt;
    }

    public amh cN() {
        return this.cM().cN();
    }

    protected final int p(double d2) {
        int n2;
        assert (d2 >= this.bpe());
        assert (d2 <= this.bpf());
        int n3 = this.crx() / 2;
        if (d2 < 0.0) {
            double d3 = 0.0 - this.bpe();
            double d4 = (double)n3 / d3;
            if (Double.isNaN(d4) || Double.isInfinite(d4)) {
                d4 = 0.0;
            }
            assert (d4 >= 0.0);
            n2 = n3 - (int)Math.round(-d2 * d4);
        } else if (d2 > 0.0) {
            double d5 = this.bpf() - 0.0;
            double d6 = (double)n3 / d5;
            if (Double.isNaN(d6) || Double.isInfinite(d6)) {
                d6 = 0.0;
            }
            assert (d6 >= 0.0);
            n2 = n3 + (int)Math.round(d2 * d6);
        } else {
            n2 = 0;
        }
        assert (n2 >= 0);
        assert (n2 <= this.crx());
        return n2;
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

