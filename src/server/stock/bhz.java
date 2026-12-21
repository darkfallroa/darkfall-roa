// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bhz
extends lvx {
    private final lsv ctu;
    private final att Os;
    private final att Ot;
    private hbe Ou;

    public bhz(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, lsv lsv2, float f2, float f3, float f4, hbe hbe2) {
        super(bcs2, string, sFPoint, sFSize, f2, f3, f4);
        this.ctu = lsv2;
        this.Ou = hbe2;
        this.Os = new att((hnf)bcs2, (String)null, this.ctu.ltI, null, this.ctu.jbc);
        this.Os.b(this.ctu.jjo);
        this.c(this.Os);
        this.Ot = new att((hnf)bcs2, (String)null, this.ctu.ltH, null, this.ctu.ltF);
        this.Ot.b(this.ctu.ltG);
        this.c(this.Ot);
        this.zE(this.ctu.ltF.ang.W);
        this.nh();
    }

    public void a(hbe hbe2) {
        this.Ou = hbe2;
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
        hbe hbe2 = eab.eXm.a(new jhx((float)this.aci()), new jhx((float)this.bpf()), this.Ou);
        linkedList.add(new az(this.cM().dED, hbe2.h()));
        this.fvt.a(null, linkedList);
    }

    @Override
    protected void nh() {
        this.Ot.aJ(this.crA(), this.Ot.getHeight());
    }

    public bcs cM() {
        return (bcs)this.fvt;
    }

    public amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

