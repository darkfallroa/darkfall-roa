// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

final class kgn
extends alc {
    private final att kqZ;
    private final dck hP;
    private edp kra;
    final /* synthetic */ huw krb;

    public kgn(huw huw2, hnf hnf2, String string, edp edp2) {
        this.krb = huw2;
        super(hnf2, string, SFPoint.ZERO, SFSize.llm);
        this.kra = edp2;
        this.kqZ = new att(hnf2, (String)null, SFPoint.ZERO, SFSize.llm, edp2.kS());
        this.c(this.kqZ);
        this.hP = new dck(hnf2, null, SFPoint.ZERO, SFSize.llm, huw.a((huw)huw2).cIf, "");
        if (huw.a((huw)huw2).cIe) {
            this.c(this.hP);
        }
        this.layout();
    }

    public void b(edp edp2) {
        this.kra = edp2;
    }

    private void layout() {
        lzk lzk2 = this.kra.kS();
        String string = this.kra.getName();
        this.hP.D(string);
        int n2 = lzk2.ang.W + huw.a((huw)this.krb).cIc.X * 2;
        int n3 = this.fvt.c(huw.a((huw)this.krb).cIf.axJ, string, true, n2, true);
        this.aJ(lzk2.ang.W + huw.a((huw)this.krb).cIc.X * 2, lzk2.ang.H + n3 + huw.a((huw)this.krb).cIc.Y * 2);
        this.kqZ.x(huw.a((huw)this.krb).cIc);
        this.kqZ.e(lzk2.ang);
        this.hP.aI(0, huw.a((huw)this.krb).cIc.Y + lzk2.ang.H);
        this.hP.aJ(n2, n3);
    }

    @Override
    protected void cK() {
        LinkedList linkedList = new LinkedList();
        this.kra.D(linkedList);
        this.fvt.a(this.kra.kS(), linkedList);
    }

    static /* synthetic */ edp b(kgn kgn2) {
        return kgn2.kra;
    }
}

