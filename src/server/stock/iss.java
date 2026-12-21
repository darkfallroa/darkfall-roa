// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class iss
extends ids {
    private static final lhn[] jfB = new lhn[]{new lhn(new SFPoint(11, 72), kwk.kNr), new lhn(new SFPoint(11, 86), kwk.kNs), new lhn(new SFPoint(11, 100), kwk.kNt), new lhn(new SFPoint(11, 114), kwk.kNu), new lhn(new SFPoint(11, 128), kwk.kNv), new lhn(new SFPoint(11, 142), kwk.kNw), new lhn(new SFPoint(11, 236), kwk.kNx), new lhn(new SFPoint(11, 260), kwk.kNP), new lhn(new SFPoint(11, 274), kwk.kNO), new lhn(new SFPoint(11, 288), kwk.kNN), new lhn(new SFPoint(166, 72), kwk.kNy), new lhn(new SFPoint(166, 86), kwk.kNz), new lhn(new SFPoint(166, 100), kwk.kNA), new lhn(new SFPoint(166, 114), kwk.kNB), new lhn(new SFPoint(166, 138), kwk.kNC), new lhn(new SFPoint(166, 152), kwk.kND), new lhn(new SFPoint(166, 166), kwk.kNE), new lhn(new SFPoint(166, 180), kwk.kNF), new lhn(new SFPoint(166, 194), kwk.kNG), new lhn(new SFPoint(166, 208), kwk.kNH), new lhn(new SFPoint(166, 222), kwk.kNI), new lhn(new SFPoint(166, 236), kwk.kNJ), new lhn(new SFPoint(166, 260), kwk.kNK), new lhn(new SFPoint(166, 274), kwk.kNL), new lhn(new SFPoint(166, 288), kwk.kNM)};
    private final dck bxS;
    private final dck jfC;
    private final dck jfD;
    private final dck jfE;
    private final hcz jfF = new jtd(this);
    private boolean Initialized;

    public iss(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize, bcs2.bzj);
        this.bxS = new dck(this.fvt, null, bcs2.byg.key, bcs2.byg.kez, this.cM().kDC, "");
        this.c(this.bxS);
        this.jfC = new dck(this.fvt, null, bcs2.byg.keF, bcs2.byg.keI, this.cM().kDC, eab.eYv.h());
        this.c(this.jfC);
        this.jfD = new dck(this.fvt, null, bcs2.byg.keG, bcs2.byg.keI, this.cM().kDC, eab.eYw.h());
        this.c(this.jfD);
        this.jfE = new dck(this.fvt, null, bcs2.byg.keH, bcs2.byg.keI, this.cM().kDC, eab.eYx.h());
        this.c(this.jfE);
        for (lhn lhn2 : jfB) {
            String string2 = null;
            SFPoint sFPoint2 = lhn2.anf;
            SFSize sFSize2 = bcs2.byg.keA;
            int n2 = bcs2.byg.keB;
            bcs2.byg.getClass();
            cro cro2 = new cro(bcs2, string2, sFPoint2, sFSize2, n2, 4, lhn2.ljz.Name, lhn2.ljz.bkL, lhn2.ljz.LG);
            this.c(cro2);
        }
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.bIO();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        return this.fvt.iqD;
    }

    @Override
    protected void G() {
        assert (this.Initialized);
        this.IR().aBZ();
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    protected final void bIO() {
        assert (this.Initialized);
        this.bxS.D(this.cN().aHN.rx());
    }

    private egc IR() {
        return (egc)this.aFV();
    }

    private void d(boolean bl2) {
        this.cN().aHN.kOi.hx(kwk.kNh.Name).gO().a(bl2, this.jfF);
    }

    static /* synthetic */ boolean a(iss iss2) {
        return iss2.Initialized;
    }
}

