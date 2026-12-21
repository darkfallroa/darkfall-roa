// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFRectangle;

public abstract class bji {
    public static final xr bK = xr.Xf;
    public final dsu JP;
    public final bkv cvq;
    public final SFGUID abu;
    public final aup cvr;
    public final jav baK;
    public final blq cvs;
    public final kki fq;
    public final kki cvt;
    public final esj gN;
    private final SFGUID cvu;
    private final aps cvv = new idh(this);
    private final aps cvw = new idg(this);
    public final lrc cvx = new ide(this);
    private final aps cvy = new idb(this);
    public final emf cvz = new idj(this);
    private boolean bO;
    private aps cvA;
    private double cvB = 0.25;
    private double cvC = 0.033;
    private int cvD;
    private double cvE;

    public bji(SFGUID sFGUID, aup aup2, dsu dsu2, jav jav2, blq blq2, esj esj2, kki kki2, kki kki3) {
        this.JP = dsu2;
        this.abu = sFGUID;
        this.cvr = aup2;
        this.baK = jav2;
        this.gN = esj2;
        this.cvs = blq2;
        this.fq = kki2;
        this.cvt = kki3;
        this.cvq = new bkv(dsu2);
        this.cvu = this.cvr.EQ();
        this.bO = true;
        this.d(true);
        this.fq.kyU.l(ish.o(this.fq.kyT, bvd.cVS));
        this.cvs.c(null);
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final void c(gdn gdn2) {
        assert (this.bO);
        this.cvs.c(gdn2);
    }

    public final double Oe() {
        assert (this.bO);
        return this.cvE;
    }

    public final int Of() {
        assert (this.bO);
        return this.cvD;
    }

    public final void cN(boolean bl2) {
        assert (this.bO);
        this.cvs.cN(bl2);
    }

    public final void cO(boolean bl2) {
        assert (this.bO);
        this.cvs.cO(bl2);
    }

    public final boolean Og() {
        assert (this.bO);
        return this.cvs.Og();
    }

    public final void cP(boolean bl2) {
        assert (this.bO);
        this.cvs.cP(bl2);
    }

    public final void a(lex lex2) {
        assert (this.bO);
        if (lex2 == lex.kWs) {
            return;
        }
    }

    protected void ah() {
        assert (this.bO);
        this.d(false);
        this.cvr.bZ(this.cvu);
        this.cvq.dispose();
        this.bO = false;
    }

    private void cQ(boolean bl2) {
        kpi kpi2 = new kpi();
        kpi2.HH(bl2 ? 1 : 2);
        kpi2.y(this.cvr.EQ());
        kpi2.a(this.cvu);
        this.cvt.kyU.l(kpi2);
    }

    protected void a(boolean bl2, SFRectangle sFRectangle) {
    }

    protected final boolean isConstructed() {
        return this.bO;
    }

    private void d(boolean bl2) {
        this.cQ(bl2);
        this.cvt.dIH.a(bl2, fmm.class, this.cvv);
        this.fq.dIH.a(bl2, idy.class, this.cvw);
        this.fq.dIH.a(bl2, bvg.class, this.cvy);
    }

    static /* synthetic */ boolean a(bji bji2) {
        return bji2.bO;
    }

    static /* synthetic */ SFGUID b(bji bji2) {
        return bji2.cvu;
    }

    static /* synthetic */ aps c(bji bji2) {
        return bji2.cvA;
    }

    static /* synthetic */ aps a(bji bji2, aps aps2) {
        bji2.cvA = aps2;
        return bji2.cvA;
    }

    static /* synthetic */ double a(bji bji2, double d2) {
        bji2.cvB = d2;
        return bji2.cvB;
    }

    static /* synthetic */ double d(bji bji2) {
        return bji2.cvB;
    }

    static /* synthetic */ double b(bji bji2, double d2) {
        bji2.cvC = d2;
        return bji2.cvC;
    }

    static /* synthetic */ double e(bji bji2) {
        return bji2.cvC;
    }

    static /* synthetic */ double c(bji bji2, double d2) {
        bji2.cvE = d2;
        return bji2.cvE;
    }

    static /* synthetic */ int a(bji bji2, int n2) {
        bji2.cvD = n2;
        return bji2.cvD;
    }
}

