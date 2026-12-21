// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import spenefett.util.SFDimension;
import spenefett.util.SFGUID;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gki
extends alc
implements aud {
    public static final lzk cNR = new lzk(452, 361, "gui/vendor/vendor_background_item.dds");
    private final att eeQ;
    private int hqo;
    private int hqp;
    private int hqq;
    private int hqr;
    private int aXR;
    private final boolean hqs;
    private adk hqt;
    private final bcs aK;
    private final gwr hqu;
    private int awL;
    private int aXM;
    private ArrayList hqv;
    private final hcz aXS;
    private final hcz aXT;
    private final hcz aXU;
    private final hcz aXV;
    private final hcz aXW;

    public gki(bcs bcs2, SFPoint sFPoint, SFSize sFSize, boolean bl2, gwr gwr2) {
        super(bcs2, null, sFPoint, sFSize);
        this.hqo = brs.cNR.ang.H - 4;
        this.hqp = brs.cNR.ang.W;
        this.hqq = 2;
        this.hqr = 0;
        this.aXR = this.hqo + this.hqq + this.hqr;
        this.awL = -1;
        this.aXM = 0;
        this.hqv = kvs.cgy();
        this.aXS = new htr(this);
        this.aXT = new htq(this);
        this.aXU = new htp(this);
        this.aXV = new htn(this);
        this.aXW = new htm(this);
        this.aK = bcs2;
        this.hqs = bl2;
        this.hqu = gwr2;
        this.eeQ = new att((hnf)this.aK, "Background", SFPoint.ZERO, gki.cNR.ang, cNR);
        this.c(this.eeQ);
        int n2 = this.aK.kEk.esS.ang.getExtent(SFDimension.HORIZONTAL);
        this.hqt = new adk(this.aK, null, SFPoint.ZERO, SFSize.llm, this.aK.kEk, SFDimension.VERTICAL, this.aXS, this.aXT, this.aXW, this.aXV, this.aXU);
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
        this.fv(0);
    }

    @Override
    protected boolean ar(int n2) {
        if (super.ar(n2)) {
            return true;
        }
        this.fv(this.aXM + this.aXR * -n2);
        return true;
    }

    public void wn(int n2) {
        if (n2 == this.hqv.size()) {
            return;
        }
        while (n2 < this.hqv.size()) {
            int n3 = this.hqv.size() - 1;
            ((brs)this.hqv.get(n3)).remove();
            this.hqv.remove(n3);
        }
        while (n2 > this.hqv.size()) {
            brs brs2 = new brs(this.aK, "Button " + this.hqv.size(), SFPoint.ZERO, SFSize.llm, this, this.hqs);
            this.hqv.add(brs2);
            this.c(brs2);
        }
        this.setSelectedIndex(this.awL);
        this.fv(this.aXM);
    }

    public void bi(int n2, int n3) {
        if (n2 < 0 || n2 >= this.hqv.size()) {
            return;
        }
        ((brs)this.hqv.get(n2)).iZ(n3);
    }

    public void bj(int n2, int n3) {
        if (n2 < 0 || n2 >= this.hqv.size()) {
            return;
        }
        ((brs)this.hqv.get(n2)).aa(n3);
    }

    public void wo(int n2) {
        ((brs)this.hqv.get(n2)).b((ixa)null);
        this.bfg();
    }

    public void c(ixa ixa2) {
        ((brs)this.hqv.get(ixa2.bLf().hPH)).b(ixa2);
        this.bfg();
    }

    private int d(brs brs2) {
        return this.hqv.indexOf(brs2);
    }

    int bff() {
        if (this.hqs) {
            return this.hqv.size();
        }
        int n2 = 0;
        for (int i2 = 0; i2 < this.hqv.size(); ++i2) {
            if (((brs)this.hqv.get(i2)).VB() == null) continue;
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

    private void bfg() {
        int n2 = this.hqq;
        boolean bl2 = false;
        for (int i2 = 0; i2 < this.hqv.size(); ++i2) {
            brs brs2 = (brs)this.hqv.get(i2);
            int n3 = n2;
            int n4 = (this.getWidth() - this.hqt.getWidth() - this.hqp) / 2;
            int n5 = this.hqp;
            int n6 = this.hqo;
            brs2.f(n4, n3 -= this.aXM, n5, n6);
            boolean bl3 = false;
            if (!this.hqs) {
                if (brs2.VB() == null) {
                    bl3 = true;
                } else if (brs2.VC() <= 0) {
                    bl3 = true;
                }
            }
            bl2 = bl2 || brs2.aGc() != bl3;
            brs2.ht(bl3);
            if (bl3) continue;
            n2 += this.aXR;
        }
        this.hqt.r(n2, this.aXM);
        if (bl2) {
            this.fv(0);
        }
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
            ((brs)this.hqv.get(i2)).setPressed(n2 == i2);
        }
        this.awL = n2;
    }

    public void x(int n2, boolean bl2) {
        if (n2 >= 0 && n2 < this.hqv.size()) {
            ((brs)this.hqv.get(n2)).dz(bl2);
        }
    }

    public boolean wp(int n2) {
        if (n2 >= 0 && n2 < this.hqv.size()) {
            return ((brs)this.hqv.get(n2)).VD();
        }
        return false;
    }

    public void bk(int n2, int n3) {
        if (n2 >= 0 && n2 < this.hqv.size()) {
            ((brs)this.hqv.get(n2)).aa(n3);
        }
    }

    public int wq(int n2) {
        if (n2 >= 0 && n2 < this.hqv.size()) {
            return ((brs)this.hqv.get(n2)).VE();
        }
        return 0;
    }

    @Override
    public void a(SFGUID sFGUID, brs brs2) {
        int n2 = this.d(brs2);
        if (n2 < 0) {
            assert (false);
            return;
        }
        this.hqu.l(this.d(brs2), sFGUID);
    }

    @Override
    public void b(ixa ixa2, int n2) {
        this.hqu.b(ixa2, n2);
    }

    @Override
    public void a(ixa ixa2, boolean bl2) {
        this.hqu.b(ixa2, bl2);
    }

    @Override
    public void a(ixa ixa2, int n2) {
        this.hqu.d(ixa2, n2);
    }

    @Override
    public void a(ixa ixa2) {
        this.hqu.a(ixa2);
    }

    @Override
    public void c(ixa ixa2, int n2) {
        this.hqu.c(ixa2, n2);
    }

    @Override
    public void a(brs brs2) {
    }

    static /* synthetic */ int a(gki gki2) {
        return gki2.aXM;
    }

    static /* synthetic */ int b(gki gki2) {
        return gki2.aXR;
    }

    static /* synthetic */ adk c(gki gki2) {
        return gki2.hqt;
    }
}

