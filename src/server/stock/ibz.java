// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ibz
extends alc {
    private final att iJO;
    private final fow iJP;
    private final fow iJQ;
    private final fow iJR;
    private final bhz iJS;
    private final dsj iJT;
    private final iaz cov;
    private final iiv bd = new iiv(null);
    private final hcz iJU = new jcd(this);
    private final hcz hUZ = new jce(this);
    private final hcz iJV = new jcg(this);
    private boolean Initialized;
    private SFColorRGBA iJW;
    private float iJX;

    public ibz(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize);
        this.iJW = this.DF().kbS;
        this.iJX = 1.0f;
        dsu dsu2 = bcs2.JP;
        bcs2.byg.getClass();
        this.cov = new iaz(dsu2, this.bd, 5.0f, bcs2.byg.kbO);
        this.iJT = new dsj(bcs2.JP);
        int n2 = this.DF().kbM;
        int n3 = 16;
        aht aht2 = bcs2.kDu;
        this.iJP = new fow(bcs2, null, new SFPoint(n2, n3), new SFSize(800, aht2.axJ.erb * 2), aht2, "");
        this.c(this.iJP);
        this.iJO = new att((hnf)bcs2, (String)null, new SFPoint(0, n3 += this.iJP.getHeight()).newAdded(this.DF().kbL), hip.ikt, lzk.lEn);
        this.c(this.iJO);
        aht2 = bcs2.kDx;
        this.iJQ = new fow(bcs2, null, new SFPoint(n2, n3), new SFSize(800, aht2.axJ.erb * 2), aht2, "");
        this.c(this.iJQ);
        this.iJS = new bhz(bcs2, null, new SFPoint(n2, n3 += this.iJQ.getHeight()), this.DF().kcS, this.cM().byk, 0.0f, 0.0f, 0.0f, eab.eUt);
        this.iJS.ht(true);
        this.c(this.iJS);
        aht2 = bcs2.kDu;
        this.iJR = new fow(bcs2, null, new SFPoint(n2, n3 += this.iJS.getHeight()), new SFSize(800, aht2.axJ.erb * 2), aht2, "");
        this.c(this.iJR);
        n3 += this.iJR.getHeight();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    protected void bBc() {
        SFColorRGBA sFColorRGBA = new SFColorRGBA(this.iJW.r, this.iJW.g, this.iJW.b, this.iJW.a * this.iJX, true);
        this.iJO.b(sFColorRGBA);
    }

    private void refresh() {
        this.bBd();
        this.bBe();
        this.bBf();
    }

    private void bBd() {
        boolean bl2 = this.cN().aHO.aWn();
        this.cov.lL(bl2);
        if (bl2) {
            this.bBh();
        }
    }

    private void bBe() {
        lzk lzk2;
        aur aur2 = this.cN().aHO.aWk();
        lzk lzk3 = lzk2 = aur2 == null ? null : aur2.zw();
        if (lzk2 == null) {
            this.iJO.b(lzk.lEn);
            if (this.iJT.isStarted()) {
                this.iJT.stop();
            }
            this.S(this.DF().kbS);
        } else {
            this.iJO.b(lzk2);
        }
        this.bBg();
    }

    private void bBf() {
        boolean bl2 = this.cN().aHO.aWl();
        this.S(bl2 ? this.DF().kbR : this.DF().kbS);
        if (this.iJT.isStarted() != bl2) {
            this.iJT.setStarted(bl2);
        }
        this.bBg();
    }

    private void S(SFColorRGBA sFColorRGBA) {
        if (sFColorRGBA.equals(this.iJW)) {
            return;
        }
        this.iJW = sFColorRGBA;
        this.bBc();
    }

    private void bBg() {
        float f2 = 0.0f;
        if (this.cN().aHO.aWl()) {
            f2 = 1.0f;
        } else if (this.cM().bAJ.sK().getValue()) {
            f2 = 1.0f;
        }
        this.hK(f2);
    }

    private void hK(float f2) {
        if (koz.E(f2, this.iJX)) {
            return;
        }
        this.iJX = f2;
        this.bBc();
    }

    private void bBh() {
        Comparable comparable;
        kcv kcv2;
        block22: {
            block19: {
                Comparable<Integer> comparable2;
                Object object;
                Comparable comparable3;
                block21: {
                    boolean bl2;
                    block20: {
                        assert (this.cN().aHO.aWn());
                        dsy[] dsyArray = this.cN().aHO.aWj();
                        kcv2 = new kcv(dsyArray, null);
                        aur aur2 = this.cN().aHO.aWk();
                        if (!aur2.c(aur.biN) && !aur2.c(aur.biO)) break block19;
                        hbe hbe2 = lns.loC;
                        comparable = kcv2.GC(9744);
                        if (comparable != null) {
                            comparable3 = kcv2.GC(9776);
                            hbe2 = comparable3 != null ? eab.eXP.a(new hbe[]{comparable3, comparable}) : eab.eXQ.a(new hbe[]{comparable});
                        }
                        this.iJP.D(((hbe)hbe2).h());
                        hbe2 = kcv2.GC(9712);
                        if (hbe2 == null) {
                            hbe2 = lns.loC;
                        }
                        if ((comparable = kcv2.GC(9728)) == null) {
                            comparable = lns.loC;
                        }
                        comparable3 = hbe2 == null && comparable == null ? lns.loC : (hbe2 == null ? comparable : (comparable == null ? hbe2 : eab.eXR.a(new hbe[]{hbe2, comparable})));
                        this.iJQ.D(((hbe)comparable3).h());
                        bl2 = kcv2.GF(9792);
                        comparable = kcv2.GE(9760);
                        comparable3 = SFColorRGBA.COLORSHIFT_NEUTRAL;
                        if (comparable == null || (Integer)comparable == 0) break block20;
                        switch ((Integer)comparable) {
                            case 2: {
                                comparable3 = this.DF().kdu;
                                break block21;
                            }
                            case 1: {
                                comparable3 = this.DF().kdv;
                                break block21;
                            }
                            case 3: {
                                comparable3 = this.DF().kdw;
                                break block21;
                            }
                            default: {
                                assert (false);
                                break block21;
                            }
                        }
                    }
                    if (bl2) {
                        comparable3 = this.DF().kdx;
                    } else {
                        object = kcv2.GF(1312);
                        if (object != null && ((Boolean)object).booleanValue()) {
                            comparable3 = this.DF().kdt;
                        } else {
                            comparable2 = kcv2.GE(1296);
                            if (comparable2 != null) {
                                comparable3 = (Integer)comparable2 < 0 ? this.DF().kds : this.DF().kdr;
                            }
                        }
                    }
                }
                object = ((SFColorRGBA)((Object)comparable3)).newShiftedBy(this.bBj().asr);
                this.iJQ.a((SFColorRGBA)((Object)comparable3), (SFColorRGBA)object);
                comparable2 = kcv2.GC(9808);
                comparable2 = comparable2 == null ? lns.loC : eab.eXS.a(new hbe[]{comparable2});
                this.iJR.D(((hbe)comparable2).h());
                break block22;
            }
            this.iJP.D("");
            String string = kcv2.GB(1328);
            this.iJQ.D(string == null ? "" : string);
            this.iJQ.a(SFColorRGBA.COLORSHIFT_NEUTRAL, SFColorRGBA.COLORSHIFT_NEUTRAL);
            this.iJR.D("");
        }
        Float f2 = kcv2.GD(352);
        if (f2 == null) {
            this.bBi();
        } else {
            comparable = kcv2.GD(354);
            if (comparable == null) {
                this.bBi();
            } else {
                this.y(f2.floatValue(), ((Float)comparable).floatValue());
            }
        }
    }

    private void y(float f2, float f3) {
        this.iJS.K(0.0f, f3);
        this.iJS.aP(f2);
        this.iJS.ht(false);
    }

    private void bBi() {
        this.iJS.ht(true);
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    protected final kcc DF() {
        return this.cM().byg;
    }

    protected final agd bBj() {
        return this.cM().kCZ;
    }

    private void d(boolean bl2) {
        this.iJT.adX().a(bl2, this.iJU);
        this.b(bl2, this.bd);
        this.cN().aHO.aWi().a(bl2, this.hUZ);
        this.cM().bAJ.gO().a(bl2, this.iJV);
    }

    static /* synthetic */ boolean a(ibz ibz2) {
        return ibz2.Initialized;
    }

    static /* synthetic */ dsj b(ibz ibz2) {
        return ibz2.iJT;
    }

    static /* synthetic */ void a(ibz ibz2, float f2) {
        ibz2.hK(f2);
    }

    static /* synthetic */ void c(ibz ibz2) {
        ibz2.refresh();
    }
}

