// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiController$ModeEnum;
import spenefett.util.SFGUID;

public class eaf {
    public static final xr bK = xr.Xf;
    public final SFGUID abu;
    public final aup cvr;
    public final kki fq;
    public final kki cDq;
    public final kki cvt;
    private final blq cvs;
    private final how aHz;
    private final kmy faP;
    private final lsu faQ = new lsu();
    private final hcz faR = new fix(this);
    private final aps faS = new fjc(this);
    private final aps faT = new fje(this);
    private final aps faU = new fjf(this);
    private final fak faV = new fjg(this);
    private boolean bO;
    private SFGUID gQ;
    private int M;
    private SFGUID faW;
    private SFGUID faX;
    private SFGUID faY;
    private SFGUID faZ;
    private boolean Playing;
    private boolean fba = true;
    private String[] aHF;
    private bji fbb;
    public jav baK;
    private cxs aIb;
    private SFGuiController$ModeEnum fbc = SFGuiController$ModeEnum.NONE;
    private boolean fbd;
    private int fbe;

    public eaf(SFGUID sFGUID, aup aup2, kki kki2, kki kki3, kki kki4, kki kki5) {
        assert (hip.idP.x < hip.idQ.x);
        assert (hip.idP.y < hip.idQ.y);
        assert (hip.idP.z < hip.idQ.z);
        this.abu = sFGUID;
        this.cvr = aup2;
        this.fq = kki2;
        this.cDq = kki3;
        this.cvt = kki4;
        this.faP = new kmy(bvd.cVS, this.fq);
        this.cvs = new blq(this.faQ, this.fq, this.cDq);
        String string = eab.eNS.h();
        if (hip.bqA()) {
            string = string + " (Standalone)";
        }
        this.cvs.setTitle(string);
        this.aHz = new how(this.abu, this.cvr, this.faQ, kki5, "gui/generic_error.dds");
        this.bO = true;
        this.d(true);
        this.fq.kyU.l(jdo.p(this.fq.kyT, bvd.cUM));
    }

    public final void dispose() {
        assert (this.bO);
        this.a(SFGuiController$ModeEnum.NONE);
        this.cvs.dispose();
        this.faP.dispose();
        this.d(false);
        this.bO = false;
    }

    public final void b(double d2, double d3, int n2) {
        assert (this.bO);
        this.faQ.b(d2, d3, n2);
        this.aHz.UQ();
    }

    private void gz(boolean bl2) {
        if (bl2 == this.Playing) {
            return;
        }
        this.Playing = bl2;
        this.ayk();
    }

    private void gA(boolean bl2) {
        if (bl2 == this.fba) {
            return;
        }
        this.fba = bl2;
        this.ayl();
    }

    private void ayk() {
        if (this.Playing && this.aHF == null) {
            this.fq.kyU.l(lwf.t(this.fq.kyT, bvd.cXN));
        }
        this.aym();
    }

    private void ayl() {
        this.aym();
    }

    private void aym() {
        SFGuiController$ModeEnum sFGuiController$ModeEnum = this.ayn();
        this.a(sFGuiController$ModeEnum);
    }

    private SFGuiController$ModeEnum ayn() {
        if (!this.fba) {
            return SFGuiController$ModeEnum.NONE;
        }
        if (this.baK == null) {
            return SFGuiController$ModeEnum.NONE;
        }
        if (hip.fHv && !this.fbd) {
            return SFGuiController$ModeEnum.CHCR;
        }
        if (this.aHF == null) {
            return SFGuiController$ModeEnum.NONE;
        }
        if (!this.Playing) {
            return SFGuiController$ModeEnum.NONE;
        }
        return SFGuiController$ModeEnum.GAME;
    }

    private void a(SFGuiController$ModeEnum sFGuiController$ModeEnum) {
        if (sFGuiController$ModeEnum == this.fbc) {
            return;
        }
        this.fbc = sFGuiController$ModeEnum;
        this.ayo();
    }

    private void ayo() {
        switch (this.fbc) {
            case NONE: {
                assert (this.fbb != null);
                if (this.fbb != null) {
                    this.fbb.dispose();
                }
                this.fbb = null;
                assert (this.fq.dIH.rl() == this.fbe);
                break;
            }
            case GAME: {
                assert (this.fbb == null);
                this.fbe = this.fq.dIH.rl();
                this.fbb = new amh(this.abu, this.cvr, this.faQ, this.baK, this.aIb, this.cvs, this.faP.gN, this.fq, this.cvt, this.aHz, this.gQ, this.M, this.faW, this.faX, this.faY, this.faZ, this.aHF);
                this.fq.kyU.l(fdi.k(this.fq.kyT, bvd.cUM));
                break;
            }
            case CHCR: {
                assert (this.fbb == null);
                this.fbe = this.fq.dIH.rl();
                this.fbb = new lww(this.abu, this.cvr, this.faQ, this.baK, this.cvs, this.faP.gN, this.fq, this.cvt, this.aHz, this.faR);
                break;
            }
            default: {
                assert (false) : this.fbc;
                break;
            }
        }
    }

    private void a(boolean bl2, SFGUID sFGUID, int n2) {
        this.fq.kyU.l(bl2 ? ive.f(this.fq.kyT, sFGUID, n2) : cyp.c(this.fq.kyT, sFGUID, n2));
    }

    private void a(lgb lgb2) {
        this.gQ = lgb2.lif;
        this.M = lgb2.M;
        this.faW = lgb2.faW;
        this.faX = lgb2.faX;
        this.faY = lgb2.faY;
        this.faZ = lgb2.lii;
    }

    private void d(boolean bl2) {
        this.a(bl2, bvd.cUM, 1);
        esj esj2 = this.faP.gN;
        esj2.a(bl2, fti.gSi, this.faV);
        this.fq.dIH.a(bl2, bqw.class, this.faT);
        this.fq.dIH.a(bl2, ejm.class, this.faU);
        this.fq.dIH.a(bl2, fwv.class, this.faS);
    }

    static /* synthetic */ boolean a(eaf eaf2) {
        return eaf2.bO;
    }

    static /* synthetic */ boolean a(eaf eaf2, boolean bl2) {
        eaf2.fbd = bl2;
        return eaf2.fbd;
    }

    static /* synthetic */ void b(eaf eaf2) {
        eaf2.aym();
    }

    static /* synthetic */ cxs a(eaf eaf2, cxs cxs2) {
        eaf2.aIb = cxs2;
        return eaf2.aIb;
    }

    static /* synthetic */ void b(eaf eaf2, boolean bl2) {
        eaf2.gz(bl2);
    }

    static /* synthetic */ void a(eaf eaf2, lgb lgb2) {
        eaf2.a(lgb2);
    }

    static /* synthetic */ String[] a(eaf eaf2, String[] stringArray) {
        eaf2.aHF = stringArray;
        return stringArray;
    }

    static /* synthetic */ String[] c(eaf eaf2) {
        return eaf2.aHF;
    }

    static /* synthetic */ boolean d(eaf eaf2) {
        return eaf2.fba;
    }

    static /* synthetic */ void c(eaf eaf2, boolean bl2) {
        eaf2.gA(bl2);
    }
}

