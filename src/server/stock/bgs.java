// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFRectangle;
import spenefett.util.SFSize;

public class bgs
extends lf {
    private final fow crl;
    private final bmw crm;
    private final lvx crn;
    private final bmw cro;
    private final bmw crp;
    private final bmw crq;
    private final bmw crr;
    private final bmw lHu;
    private final fow crs;
    private final hcz crt = new dpx(this);
    private final hcz cru = new dpw(this);
    private final hcz crv = new dpu(this);
    private final hcz crw = new dqa(this);
    private boolean Initialized;
    private egc crx;

    public bgs(bcs bcs2, String string) {
        super(bcs2, string);
        SFRectangle sFRectangle = this.Se();
        this.crl = new fow(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kbV).newTranslated(bcs2.byg.kbW), bcs2.byg.kbV, bcs2.kDx, "");
        this.c(this.crl);
        this.crm = new bmw(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdF).newTranslated(bcs2.byg.kdE), bcs2.byg.kdF, bcs2.byq, 0.0, 0.0, 0.0, lns.loC);
        this.c(this.crm);
        this.crm.ht(true);
        this.crn = new hzv(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdN).newTranslated(bcs2.byg.kdM), bcs2.byg.kdN, bcs2.byr, 0.0f, 0.0f, 0.0f, lns.loC);
        this.c(this.crn);
        this.crn.ht(true);
        this.cro = new bmw(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdW).newTranslated(bcs2.byg.kdV), bcs2.byg.kdW, bcs2.byt, 0.0, 0.0, 0.0, lns.loC);
        this.c(this.cro);
        this.cro.ht(true);
        this.crs = new fow(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kca).newTranslated(bcs2.byg.kbZ), bcs2.byg.kca, bcs2.kDq, "");
        this.c(this.crs);
        this.crp = new bmw(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdW).newTranslated(bcs2.byg.kdV), bcs2.byg.kdW, bcs2.byt, 0.0, 0.0, 0.0, lns.loC);
        this.c(this.crp);
        this.crp.ht(true);
        this.crq = new bmw(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdW).newTranslated(bcs2.byg.kdV), bcs2.byg.kdW, bcs2.byt, 0.0, 0.0, 0.0, lns.loC);
        this.c(this.crq);
        this.crq.ht(true);
        this.crr = new bmw(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdW).newTranslated(bcs2.byg.kdV), bcs2.byg.kdW, bcs2.byt, 0.0, 0.0, 0.0, lns.loC);
        this.c(this.crr);
        this.crr.ht(true);
        this.lHu = new bmw(bcs2, null, sFRectangle.getPointToCenter(bcs2.byg.kdW).newTranslated(bcs2.byg.kdV), bcs2.byg.kdW, bcs2.byt, 0.0, 0.0, 0.0, lns.loC);
        this.c(this.lHu);
        this.lHu.ht(true);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.d(true);
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    private void a(izs izs2) {
        boolean bl2 = izs2.jrg && izs2.jrh;
        if (bl2 == (this.crx != null)) {
            return;
        }
        if (bl2) {
            assert (this.crx == null);
            fkr fkr2 = this.cM().byE;
            hbn hbn2 = new hbn(this.cM(), (String)null, izs2.jrf.aDl(), this.crw);
            SFSize sFSize = hbn2.getSize();
            sFSize = sFSize.h(fkr2.ggb.iWk.Tl.bIy());
            this.crx = new egc(this.cM(), (String)null, this.fvt.iqK.Se().getPointToCenter(sFSize), sFSize, fkr2, new kfn(izs2.jrf.aDl()), new coz(this.crv));
            this.crx.y(hbn2);
            this.cM().bAF.c(this.crx);
        } else {
            assert (this.crx != null);
            this.crx.remove();
            this.crx = null;
        }
    }

    private bmw LZ() {
        if (this.crx == null) {
            return null;
        }
        hbn hbn2 = (hbn)this.crx.bTL();
        return hbn2.hRv;
    }

    private void d(boolean bl2) {
        this.cN().aHI.bxh().a(bl2, this.crt);
        this.cN().zE().a(bl2, this.cru);
    }

    static /* synthetic */ void a(bgs bgs2, izs izs2) {
        bgs2.a(izs2);
    }

    static /* synthetic */ bmw a(bgs bgs2) {
        return bgs2.LZ();
    }

    static /* synthetic */ bmw b(bgs bgs2) {
        return bgs2.crm;
    }

    static /* synthetic */ bmw c(bgs bgs2) {
        return bgs2.cro;
    }

    static /* synthetic */ lvx d(bgs bgs2) {
        return bgs2.crn;
    }

    static /* synthetic */ bmw e(bgs bgs2) {
        return bgs2.crp;
    }

    static /* synthetic */ bmw f(bgs bgs2) {
        return bgs2.crq;
    }

    static /* synthetic */ bmw g(bgs bgs2) {
        return bgs2.crr;
    }

    static /* synthetic */ bmw h(bgs bgs2) {
        return bgs2.lHu;
    }

    static /* synthetic */ fow i(bgs bgs2) {
        return bgs2.crs;
    }

    static /* synthetic */ egc j(bgs bgs2) {
        return bgs2.crx;
    }
}

