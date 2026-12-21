// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iaq
extends alc {
    public static final lzk cNR = new lzk(452, 123, "gui/vendor/vendor_background_category.dds");
    private final int hqo;
    private final int hqq = 4;
    private final int hqr = 0;
    private final int aXR;
    private final hnr iIb;
    private final att eeQ;
    private final boolean hqs;
    private adk hqt;
    private final bcs aK;
    private int awL;
    private int aXM;
    private ArrayList hqv;
    private final hcz aXS;
    private final hcz aXT;
    private final hcz aXU;
    private final hcz aXV;
    private final hcz aXW;

    public iaq(bcs bcs2, SFPoint sFPoint, SFSize sFSize, boolean bl2, hnr hnr2) {
        super(bcs2, null, sFPoint, sFSize);
        this.hqo = guo.cNR.ang.H;
        this.hqq = 4;
        this.hqr = 0;
        this.aXR = this.hqo + 4 + 0;
        this.awL = -1;
        this.aXM = 0;
        this.hqv = kvs.cgy();
        this.aXS = new lst(this);
        this.aXT = new lsr(this);
        this.aXU = new lsn(this);
        this.aXV = new lsl(this);
        this.aXW = new lsh(this);
        this.aK = bcs2;
        this.hqs = bl2;
        this.iIb = hnr2;
        this.eeQ = new att((hnf)this.aK, "Background", SFPoint.ZERO, iaq.cNR.ang, cNR);
        this.c(this.eeQ);
        this.hqt = new adk(this.aK, null, SFPoint.ZERO, SFSize.llm, this.aK.kEk, SFDimension.VERTICAL, this.aXS, this.aXT, this.aXW, this.aXV, this.aXU);
        int n2 = this.aK.kEk.esS.ang.getExtent(SFDimension.HORIZONTAL);
        this.hqt.f(sFSize.W - n2, 0, n2, sFSize.H);
        this.c(this.hqt);
    }

    @Override
    public void cL() {
        super.cL();
        this.hqt.f(this.getWidth() - this.hqt.getWidth(), 0, this.hqt.getWidth(), this.getHeight());
        this.fv(this.aXM);
    }

    @Override
    public void A() {
        super.A();
        this.bfg();
    }

    private void Zg() {
        this.fv(this.aXM - this.aXR);
    }

    private void Zh() {
        this.fv(this.aXM + this.aXR);
    }

    private void Zi() {
        this.fv(this.aXM - this.aXR * 5);
    }

    private void Zj() {
        this.fv(this.aXM + this.aXR * 5);
    }

    private void Zk() {
        this.fv(this.hqt.tT());
    }

    @Override
    protected boolean ar(int n2) {
        if (super.ar(n2)) {
            return true;
        }
        this.fv(this.aXM + this.aXR * -n2);
        return true;
    }

    int bff() {
        if (this.hqs) {
            return this.hqv.size();
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.hqv.size(); ++i2) {
            if (((guo)this.hqv.get(i2)).aGc()) continue;
            ++n2;
        }
        return n2;
    }

    void fv(int n2) {
        int n3;
        int n4 = this.bff() * this.aXR;
        if (n2 > n4 - (n3 = this.getHeight())) {
            n2 = n4 - n3;
        }
        if (n2 < 0) {
            n2 = 0;
        }
        this.aXM = n2;
        this.bfg();
    }

    void setSelectedIndex(int n2) {
        if (n2 >= this.hqv.size()) {
            n2 = -1;
        } else if (n2 < 0) {
            n2 = -1;
        }
        if (n2 == this.awL) {
            return;
        }
        for (int i2 = 0; i2 < this.hqv.size(); ++i2) {
            ((guo)this.hqv.get(i2)).setPressed(n2 == i2);
        }
        this.awL = n2;
        this.iIb.wF(n2);
    }

    public int getSelectedIndex() {
        return this.awL;
    }

    void c(guo guo2) {
        this.setSelectedIndex(this.hqv.indexOf(guo2));
    }

    void d(guo guo2) {
        int n2 = this.hqv.indexOf(guo2);
        if (n2 < 0) {
            return;
        }
        this.iIb.B(n2, guo2.getLabel());
    }

    public int getCount() {
        return this.hqv.size();
    }

    public void wn(int n2) {
        if (n2 > this.hqv.size()) {
            for (int i2 = this.hqv.size(); i2 < n2; ++i2) {
                guo guo2 = new guo(this.aK, "Button " + i2, SFPoint.ZERO, SFSize.llm, this, this.hqs);
                this.c((eqi)guo2);
                this.hqv.add(guo2);
            }
        } else if (n2 < this.hqv.size()) {
            while (n2 < this.hqv.size()) {
                ((guo)this.hqv.get(n2)).remove();
                this.hqv.remove(n2);
            }
            if (this.awL >= n2) {
                this.awL = n2 - 1;
            }
        }
        this.setSelectedIndex(this.awL);
        this.fv(this.aXM);
    }

    public void F(int n2, boolean bl2) {
        ((guo)this.hqv.get(n2)).ht(!bl2);
        this.bfg();
    }

    public void E(int n2, String string) {
        ((guo)this.hqv.get(n2)).setLabel(string);
    }

    public String BB(int n2) {
        return ((guo)this.hqv.get(n2)).getLabel();
    }

    private void bfg() {
        int n2 = 4;
        for (int i2 = 0; i2 < this.hqv.size(); ++i2) {
            int n3 = n2;
            int n4 = 5;
            int n5 = guo.cNR.ang.W;
            int n6 = this.hqo;
            ((guo)this.hqv.get(i2)).f(n4, n3 -= this.aXM, n5, n6);
            if (((guo)this.hqv.get(i2)).aGc()) continue;
            n2 += this.aXR;
        }
        this.hqt.r(n2, this.aXM);
    }

    static /* synthetic */ void a(iaq iaq2) {
        iaq2.Zg();
    }

    static /* synthetic */ void b(iaq iaq2) {
        iaq2.Zi();
    }

    static /* synthetic */ void c(iaq iaq2) {
        iaq2.Zh();
    }

    static /* synthetic */ void d(iaq iaq2) {
        iaq2.Zj();
    }

    static /* synthetic */ void e(iaq iaq2) {
        iaq2.Zk();
    }
}

