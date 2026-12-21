// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.TreeMap;
import spenefett.util.SFColorRGBA;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class byd
extends ggb {
    private final hcz aXS = new kry(this);
    private final hcz aXT = new krz(this);
    private final hcz aXU = new ksb(this);
    private final hcz aXV = new ksc(this);
    private final hcz aXW = new krv(this);
    public final ecy del;
    private final hcz cxf = new krw(this);
    private final iiv bd = new iiv(null);
    private List dff = kvs.cgy();
    private final TreeMap dfg = kvs.cgJ();
    private int dfh = 0;
    private int dfi = 0;
    private int dfj = 0;
    private int dfk = -1;
    private int dfl = -1;
    private adk aXL = null;
    private boolean Initialized = false;
    private int dfm = 0;
    private int dfn = 0;

    private egc Zd() {
        alc alc2;
        for (alc2 = this.aFV(); alc2 != null && !(alc2 instanceof egc); alc2 = alc2.aFV()) {
        }
        return (egc)alc2;
    }

    public byd(ecy ecy2, SFPoint sFPoint, SFSize sFSize) {
        super(ecy2.ffv.aK, null, sFPoint, sFSize, ecy2.ffv.aK.kDp);
        this.del = ecy2;
        this.dfi = sFSize.W;
        if (this.dfi <= ecv.ffh.W) {
            this.dfi = ecv.ffh.W + 1;
        }
        this.aXL = new adk(this.del.ffv.aK, null, SFPoint.ZERO, SFSize.llm, this.del.ffv.aK.kEk, SFDimension.VERTICAL, this.aXS, this.aXT, this.aXW, this.aXV, this.aXU);
        int n2 = this.del.ffv.aK.kEk.esS.ang.getExtent(SFDimension.HORIZONTAL);
        this.aXL.f(sFSize.W - n2, 0, n2, sFSize.H);
        this.c(this.aXL);
    }

    private int Ze() {
        return this.getWidth() - this.aXL.getWidth();
    }

    private int Zf() {
        int n2 = this.getHeight() - 1;
        if (n2 <= 0) {
            n2 = 1;
        }
        return n2;
    }

    @Override
    protected boolean ar(int n2) {
        block3: {
            block2: {
                if (n2 >= 0) break block2;
                n2 = -n2;
                for (int i2 = 0; i2 < n2; ++i2) {
                    this.Zh();
                }
                break block3;
            }
            if (n2 <= 0) break block3;
            for (int i3 = 0; i3 < n2; ++i3) {
                this.Zg();
            }
        }
        return true;
    }

    private void Zg() {
        int n2 = this.Zo();
        if (n2 < 0) {
            return;
        }
        if (n2 >= this.dfh) {
            return;
        }
        int n3 = this.kn(n2);
        fcm fcm2 = (fcm)this.dff.get(n3);
        if (fcm2.fWh == n2) {
            if (--n3 >= 0) {
                n2 = ((fcm)this.dff.get((int)n3)).fWh;
            }
        } else {
            n2 = fcm2.fWh;
        }
        this.ko(n2 + this.Zf());
    }

    public void kl(int n2) {
        while (n2 != 0) {
            if (n2 < 0) {
                this.Zh();
                ++n2;
                continue;
            }
            this.Zg();
            --n2;
        }
    }

    private void Zh() {
        int n2 = this.dfj;
        if (n2 <= 1) {
            return;
        }
        int n3 = this.kn(n2 - 1);
        fcm fcm2 = (fcm)this.dff.get(n3);
        if (fcm2.fWh + fcm2.fWi == n2) {
            ++n3;
        }
        if (n3 >= this.dff.size()) {
            return;
        }
        fcm2 = (fcm)this.dff.get(n3);
        this.ko(fcm2.fWh + fcm2.fWi);
    }

    private void Zi() {
        this.ko(this.dfj - this.Zf());
    }

    private void Zj() {
        this.ko(this.dfj + this.Zf());
    }

    private void Zk() {
        this.ko(this.aXL.tT() + this.Zf());
    }

    public void km(int n2) {
        int n3;
        int n4 = this.dff.size();
        if (n4 <= n2 + 50) {
            return;
        }
        int n5 = n4 - n2;
        int n6 = this.Zo();
        if (n6 < 0) {
            n6 = 0;
        }
        int n7 = this.Zl();
        int n8 = this.kn(n6);
        if (n5 > n8) {
            n5 = n8;
        }
        if (n5 <= 5) {
            return;
        }
        ArrayList arrayList = kvs.Il(n2 + 50);
        for (n3 = n5; n3 < this.dff.size(); ++n3) {
            arrayList.add(this.dff.get(n3));
        }
        for (n3 = 0; n3 < n5; ++n3) {
            fcm fcm2 = (fcm)this.dff.get(n3);
            this.dfj -= fcm2.fWi;
            fcm2.aMT();
            --n7;
        }
        this.dff = arrayList;
        this.dfi = 0;
        this.Zn();
        if (n7 >= this.dff.size()) {
            this.ko(this.dfh);
        } else {
            fcm fcm3 = (fcm)this.dff.get(n7);
            this.ko(fcm3.fWh + fcm3.fWi);
        }
    }

    public void a(String string, SFColorRGBA sFColorRGBA, long l2) {
        boolean bl2 = this.dfj == this.dfh;
        fcm fcm2 = new fcm(this, string, this.del.ffv.aK.byh, sFColorRGBA, l2);
        this.dff.add(fcm2);
        fcm2.fWh = this.dfh;
        this.dfh += fcm2.sy(this.dfi);
        this.dfg.put(fcm2.fWh, this.dff.size() - 1);
        if (!this.Initialized) {
            this.dfj = this.dfh;
            return;
        }
        if (bl2) {
            this.ko(this.dfh);
        } else {
            this.ko(this.dfj);
        }
    }

    @Override
    protected void a(boolean bl2, eqi eqi2, int n2) {
        super.a(bl2, eqi2, n2);
        if (eqi2 instanceof ifs) {
            this.bd.a(bl2, (ifs)eqi2);
        }
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    @Override
    protected void di() {
        super.di();
        this.bd.T(this.cM().kCZ.arq);
    }

    @Override
    protected void dj() {
        super.dj();
        this.bd.T(SFColorRGBA.COLORSHIFT_NEUTRAL);
    }

    @Override
    protected void B() {
        super.B();
        this.Zd().aFU().a(false, this.cxf);
        this.del.l(this);
    }

    @Override
    protected void A() {
        super.A();
        this.Initialized = true;
        this.aXL.r(1, 0);
        this.Zd().aFU().a(true, this.cxf);
        this.Zm();
    }

    @Override
    protected void H() {
        super.H();
    }

    @Override
    protected void cL() {
        super.cL();
        this.Zm();
    }

    private int Zl() {
        int n2;
        if (this.dfj >= this.dfh) {
            n2 = this.dff.size();
        } else {
            assert (this.dfj >= 0);
            assert (this.dfj < this.dfh);
            n2 = this.kn(this.dfj);
        }
        return n2;
    }

    protected void Zm() {
        this.aXL.f(this.getWidth() - this.aXL.getWidth(), 0, this.aXL.getWidth(), this.Zf());
        int n2 = this.Zl();
        this.Zn();
        if (n2 >= this.dff.size()) {
            this.ko(this.dfh);
        } else {
            fcm fcm2 = (fcm)this.dff.get(n2);
            this.ko(fcm2.fWh + fcm2.fWi);
        }
    }

    private void Zn() {
        if (this.Ze() == this.dfi) {
            return;
        }
        this.dfi = this.Ze();
        this.dfh = 0;
        this.dfg.clear();
        int n2 = 0;
        for (fcm fcm2 : this.dff) {
            fcm2.fWh = this.dfh;
            this.dfg.put(fcm2.fWh, n2);
            this.dfh += fcm2.sy(this.dfi);
            ++n2;
        }
    }

    private int Zo() {
        return this.dfj - this.Zf();
    }

    private int kn(int n2) {
        if (n2 < 0) {
            return -1;
        }
        if (n2 > this.dfh) {
            return this.dff.size();
        }
        return (Integer)this.dfg.floorEntry(n2).getValue();
    }

    private void ko(int n2) {
        int n3;
        fcm fcm2;
        int n4;
        this.dfl = this.Zf();
        this.dfk = this.Ze();
        if (n2 < this.Zf()) {
            n2 = this.Zf();
        }
        if (n2 > this.dfh) {
            n2 = this.dfh;
        } else if (n2 < 0) {
            n2 = 0;
        }
        this.dfj = n2;
        int n5 = this.Zo();
        if (n5 < 0) {
            n5 = 0;
        }
        if (this.dfh <= 1) {
            this.aXL.r(1, 0);
            return;
        }
        if (this.dfh == n5) {
            this.aXL.r(this.dfh, n5 - 1);
        } else {
            this.aXL.r(this.dfh, n5);
        }
        int n6 = this.kn(n5);
        n5 = ((fcm)this.dff.get((int)n6)).fWh;
        for (n4 = n6; n5 < this.dfj && n4 < this.dff.size(); ++n4, n5 += fcm2.sy(this.dfi)) {
            fcm2 = (fcm)this.dff.get(n4);
            assert (fcm2.fWh == n5);
            int n7 = fcm2.sy(this.dfi);
            if (n7 + n5 > this.dfj) {
                n7 = this.dfj - n5;
            }
            fcm2.c(new SFPoint(0, fcm2.fWh - this.Zo()), new SFSize(this.dfi, n7));
        }
        for (n3 = this.dfm; n3 < n6; ++n3) {
            fcm fcm3 = (fcm)this.dff.get(n3);
            fcm3.aMT();
        }
        for (n3 = n4; n3 < this.dfn && n3 < this.dff.size(); ++n3) {
            fcm fcm4 = (fcm)this.dff.get(n3);
            fcm4.aMT();
        }
        this.dfm = n6;
        this.dfn = n4;
        assert (this.dfn - this.dfm < 50);
    }

    static /* synthetic */ void a(byd byd2) {
        byd2.Zg();
    }

    static /* synthetic */ void b(byd byd2) {
        byd2.Zi();
    }

    static /* synthetic */ void c(byd byd2) {
        byd2.Zh();
    }

    static /* synthetic */ void d(byd byd2) {
        byd2.Zj();
    }

    static /* synthetic */ void e(byd byd2) {
        byd2.Zk();
    }

    static /* synthetic */ boolean f(byd byd2) {
        return byd2.Initialized;
    }

    static /* synthetic */ egc g(byd byd2) {
        return byd2.Zd();
    }
}

