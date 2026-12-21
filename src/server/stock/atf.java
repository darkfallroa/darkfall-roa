// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Set;
import spenefett.input.framework.winmsg.SFKeyModifier;
import spenefett.util.SFDimension;
import spenefett.util.SFPoint;
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class atf
extends gru {
    private static final int bbS = 2;
    private final ljj bbT = new ljj(eab.eRi);
    private final ljj bbU = new ljj(eab.eRj, true);
    private final dle bbV;
    private final lzf bbW;
    private final cvv bbX;
    private final lei bbY;
    private final dck bbZ;
    private final eek bca;
    private final eni aJK;
    private final hcz bcb = new bop(this);
    private final hcz bcc = new bok(this);
    private final hcz bcd = new bom(this);
    private final kii bce = new boh(this);
    private final hcz bcf = new boi(this);
    private final hcz bcg = new bof(this);
    private boolean Initialized;
    private kca bch;
    private kca bci;
    private boolean bcj;
    private lmh F;
    private bet bbp;

    public atf(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, lzf lzf2, gq gq2, hcz hcz2) {
        this(bcs2, string, sFPoint, sFSize, bcs2.aLF, lzf2, gq2, hcz2, eab.eVE.h());
    }

    private atf(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize, dle dle2, lzf lzf2, gq gq2, hcz hcz2, String string2) {
        super(bcs2, string, sFPoint, sFSize, dle2, true, true, true, true, hcz2, string2);
        hmy hmy2 = new hmy(this, lzf2, false);
        this.a(hmy2);
        this.bbW = (lzf)hmy2.bsD();
        this.bbV = dle2;
        this.bca = new eek(this.bbW, gq2);
        this.aJK = new eni(this.bca.a(SFDimension.VERTICAL));
        this.bbZ = new dck(this.fvt, null, SFPoint.ZERO, SFSize.llm, bcs2.kDL, eab.eVD.h());
        this.c(this.bbZ);
        this.bbX = new cvv(this.fvt, (String)null, SFPoint.ZERO, SFSize.llm, bcs2.kEn);
        this.c(this.bbX);
        this.bbY = new lei(this.fvt, null, SFPoint.ZERO, SFSize.llm, bcs2.kEK, new dfv[]{bcs2.kEO, bcs2.kEO}, new int[]{230, 300}, this.bca, this.aJK);
        this.bbX.akR().bPe().a(this.bbY);
        this.oZ();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.d(true);
        this.bbY.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        if (this.bch != null) {
            this.DD();
        }
        if (this.bci != null) {
            this.DE();
        }
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cK() {
        assert (this.Initialized);
        int n2 = this.bbY.Es();
        if (n2 != -1) {
            bet bet2 = this.bca.pX(n2);
            LinkedList<az> linkedList = new LinkedList<az>();
            linkedList.add(new az(this.cM().kEC, bet2.KQ().h()));
            linkedList.add(new az(this.cM().dEE, bet2.KR().h()));
            hbe hbe2 = bet2.cnP == null ? eab.eNV : this.c(bet2);
            aky aky2 = eab.eXs;
            linkedList.add(new az(this.cM().dED, aky2.a(hbe2).h()));
            this.fvt.a(null, linkedList);
            return;
        }
        super.cK();
    }

    @Override
    protected void nh() {
        super.nh();
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.oZ();
    }

    @Override
    protected boolean a(int n2, boolean bl2, Set set) {
        assert (this.Initialized);
        if (super.a(n2, bl2, set)) {
            return true;
        }
        return this.bbX.b(n2, bl2, set);
    }

    private bcs cM() {
        return (bcs)this.fvt;
    }

    private void a(bet bet2) {
        assert (this.Initialized);
        assert (this.bch == null);
        lnm lnm2 = this.cM().kEV;
        SFSize sFSize = this.DF().kcv.h(lnm2.Tl.bIy());
        this.bch = new kca(this.fvt, (String)null, this.fvt.iqK.Se().getPointToCenter(sFSize), sFSize, lnm2, new yh[0]);
        this.bch.y(this.b(bet2));
        this.fvt.a("Binding Prompt", (eqi)this.bch);
        this.bch.aGt();
        this.bD(true);
    }

    private void bD(boolean bl2) {
        fav fav2 = (fav)this.bch.bTL();
        fav2.aFO().a(bl2, this.bcb);
    }

    private void a(lmh lmh2, bet bet2) {
        assert (lmh2 != null);
        assert (bet2 != null);
        bet bet3 = this.bbW.b(lmh2);
        if (bet3 == bet2) {
            return;
        }
        if (bet3 != null) {
            if (this.cM().bAJ.sE().getValue()) {
                this.a(lmh2, bet3, bet2);
                return;
            }
            this.bbW.a(bet3, null);
        }
        this.bbW.a(bet2, lmh2);
    }

    private void a(lmh lmh2, bet bet2, bet bet3) {
        this.bci = this.cM().a(eab.eXr.a(lmh2.KQ(), bet2.KQ(), bet3.KQ()).h(), null, new ljj[]{this.bbT, this.bbU}, eab.eRt.h(), !this.cM().bAJ.sE().getValue(), new p(lmh2, bet2, bet3), this.bbT, this.bbU, this.bcd);
    }

    private fav DC() {
        assert (this.Initialized);
        assert (this.bch != null);
        return (fav)this.bch.bTL();
    }

    private void DD() {
        assert (this.Initialized);
        assert (this.bch != null);
        this.fvt.v(this.bch);
        assert (this.bch == null);
    }

    private void DE() {
        assert (this.Initialized);
        assert (this.bci != null);
        this.fvt.v(this.bci);
        assert (this.bci == null);
    }

    private amh cN() {
        return this.cM().cN();
    }

    protected final kcc DF() {
        return this.cM().byg;
    }

    private fav b(bet bet2) {
        hbe hbe2 = bet2.KQ();
        if (bet2 instanceof cef) {
            return new bxh(this.fvt, null, SFPoint.ZERO, this.DF().kcv, this.cM().byu, eab.eXj.a(hbe2), new jjt(bet2));
        }
        if (bet2 instanceof kdn) {
            return new dlf(this.fvt, null, SFPoint.ZERO, this.DF().kcv, this.cM().byu, eab.eXk.a(hbe2), new jjt(bet2));
        }
        assert (false);
        return null;
    }

    private hbe c(bet bet2) {
        lmh lmh2;
        jav jav2 = this.bbW.csw().egg;
        try {
            lmh2 = lmh.a(bet2.cnP, jav2);
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return lns.loC;
        }
        return lmh2.KQ();
    }

    private void oZ() {
        int n2 = this.getWidth() - this.bbV.end.Rc.X * 2;
        int n3 = this.bbV.end.Rc.X;
        int n4 = this.bbV.end.Rc.Y;
        this.bbZ.j(new SFRectangle(n3, n4, n2, 64));
        n4 += this.bbZ.getHeight();
        int n5 = this.getHeight() - ((n4 += this.bbV.end.Rd.Y) + this.bkY());
        this.bbX.j(new SFRectangle(n3, n4, n2, n5));
        n4 += n5;
        n4 += this.bbV.end.Rd.Y;
    }

    private void DG() {
        int n2 = this.bbY.Es();
        if (n2 != -1) {
            bet bet2 = this.bca.pX(n2);
            this.a(bet2);
        }
    }

    private void d(boolean bl2) {
        this.a(bl2, this.bce, 46, SFKeyModifier.SetOfNone);
        this.fvt.aFR().a(bl2, this.bcf);
        this.bbY.aqV().a(bl2, this.bcg);
    }

    static /* synthetic */ boolean a(atf atf2) {
        return atf2.Initialized;
    }

    static /* synthetic */ kca b(atf atf2) {
        return atf2.bch;
    }

    static /* synthetic */ fav c(atf atf2) {
        return atf2.DC();
    }

    static /* synthetic */ void a(atf atf2, boolean bl2) {
        atf2.bD(bl2);
    }

    static /* synthetic */ kca a(atf atf2, kca kca2) {
        atf2.bch = kca2;
        return atf2.bch;
    }

    static /* synthetic */ lmh a(atf atf2, lmh lmh2) {
        atf2.F = lmh2;
        return atf2.F;
    }

    static /* synthetic */ bet a(atf atf2, bet bet2) {
        atf2.bbp = bet2;
        return atf2.bbp;
    }

    static /* synthetic */ hcz d(atf atf2) {
        return atf2.bcc;
    }

    static /* synthetic */ lmh e(atf atf2) {
        return atf2.F;
    }

    static /* synthetic */ bet f(atf atf2) {
        return atf2.bbp;
    }

    static /* synthetic */ void a(atf atf2, lmh lmh2, bet bet2) {
        atf2.a(lmh2, bet2);
    }

    static /* synthetic */ kca g(atf atf2) {
        return atf2.bci;
    }

    static /* synthetic */ bcs h(atf atf2) {
        return atf2.cM();
    }

    static /* synthetic */ ljj i(atf atf2) {
        return atf2.bbT;
    }

    static /* synthetic */ lzf j(atf atf2) {
        return atf2.bbW;
    }

    static /* synthetic */ kca b(atf atf2, kca kca2) {
        atf2.bci = kca2;
        return atf2.bci;
    }

    static /* synthetic */ eni k(atf atf2) {
        return atf2.aJK;
    }

    static /* synthetic */ eek l(atf atf2) {
        return atf2.bca;
    }

    static /* synthetic */ boolean m(atf atf2) {
        return atf2.bcj;
    }

    static /* synthetic */ boolean b(atf atf2, boolean bl2) {
        atf2.bcj = bl2;
        return atf2.bcj;
    }

    static /* synthetic */ void n(atf atf2) {
        atf2.DG();
    }
}

