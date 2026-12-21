// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class hzv
extends lvx {
    private final bjg imW;
    private final att iHp;
    private final att iHq;
    private final att iHr;
    private final alc hc;
    private final att iHs;
    private final hcz iHt = new cil(this);
    private hbe Ou;

    public hzv(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, cax cax2, float f2, float f3, float f4, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize, f2, f3, f4);
        this.Ou = hbe2;
        this.imW = new bjg(bcs2, null, new SFPoint(0, (this.getHeight() - cax2.dvM.ang.H) / 2), new SFSize(this.getWidth(), cax2.dvM.ang.H), new SFSize(3, 1), new SFPoint(1, 0));
        this.c(this.imW);
        this.imW.a(SFDimension.HORIZONTAL, 0, cax2.dvL.ang.W);
        this.imW.a(SFDimension.HORIZONTAL, 1, this.getWidth() - (cax2.dvL.ang.W + cax2.dvN.ang.W));
        this.imW.a(SFDimension.HORIZONTAL, 2, cax2.dvN.ang.W);
        this.imW.a(SFDimension.VERTICAL, 0, this.getHeight());
        this.iHp = new att((hnf)bcs2, (String)null, SFPoint.ZERO, null, cax2.dvL);
        this.iHp.b(cax2.cOE);
        this.imW.b(0, 0, this.iHp);
        this.iHq = new att((hnf)bcs2, (String)null, SFPoint.ZERO, new SFSize(0, this.getHeight()), cax2.dvM);
        this.iHq.b(cax2.cOE);
        this.imW.b(0, 1, this.iHq);
        this.iHr = new att((hnf)bcs2, (String)null, SFPoint.ZERO, null, cax2.dvN);
        this.iHr.b(cax2.cOE);
        this.imW.b(0, 2, this.iHr);
        this.hc = new alc(bcs2, null, SFPoint.ZERO, new SFSize(0, this.getHeight()));
        this.c(this.hc);
        this.iHs = new att((hnf)bcs2, (String)null, SFPoint.ZERO, null, cax2.dvO);
        this.iHs.b(cax2.dvP);
        this.hc.c(this.iHs);
        this.nh();
    }

    public void a(hbe hbe2) {
        this.Ou = hbe2;
    }

    @Override
    protected void A() {
        super.A();
        this.d(true);
        this.zE(this.iHq.getWidth());
        this.nh();
    }

    @Override
    protected void B() {
        this.d(false);
        super.B();
    }

    @Override
    protected void cK() {
        LinkedList<az> linkedList = new LinkedList<az>();
        hbe hbe2 = eab.eXm.a(new jhx((float)this.aci()), new jhx((float)this.bpf()), this.Ou);
        linkedList.add(new az(this.cM().dED, hbe2.h()));
        this.fvt.a(null, linkedList);
    }

    @Override
    protected void nh() {
        this.hc.j(new SFRectangle(this.iHp.getWidth(), 0, this.crA(), this.getHeight()));
        int n2 = this.iHs.getHeight();
        this.iHs.j(new SFRectangle(0, (this.getHeight() - n2) / 2, this.iHq.getSize().W, n2));
    }

    public bcs cM() {
        return (bcs)this.fvt;
    }

    public amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.iHq.aFQ().a(bl2, this.iHt);
    }

    static /* synthetic */ att a(hzv hzv2) {
        return hzv2.iHq;
    }

    static /* synthetic */ boolean a(hzv hzv2, int n2) {
        return hzv2.zE(n2);
    }
}

