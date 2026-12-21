// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ece
extends alc {
    private final dck fdU;
    private final hkk fdV;
    private final hkk fdW;
    private final eha fdX;
    private final hcz fdY = new lcd(this);
    private final hcz fdZ = new lcb(this);
    private boolean Initialized;

    public static final SFSize n(bcs bcs2) {
        int n2 = bcs2.byg.kaf.W;
        bcs2.byg.getClass();
        int n3 = n2 + 16 + bcs2.byg.kaf.W;
        bcs2.byg.getClass();
        int n4 = 16 + bcs2.byg.kaf.H;
        bcs2.byg.getClass();
        return new SFSize(n3, n4 + 32);
    }

    public ece(bcs bcs2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(bcs2, string, sFPoint, sFSize);
        int n2 = bcs2.byg.kaf.W;
        bcs2.byg.getClass();
        SFSize sFSize2 = new SFSize(n2, 16);
        int n3 = bcs2.byg.kaf.W;
        bcs2.byg.getClass();
        SFSize sFSize3 = new SFSize(n3, 32);
        Object object = new att((hnf)bcs2, (String)null, new SFPoint(0, 0), sFSize2, bcs2.byg.kaj);
        this.c((eqi)object);
        object = new dck(bcs2, null, new SFPoint(0, 0), sFSize2, bcs2.kDm, "You Offer");
        this.c((eqi)object);
        object = new eio(bcs2, null, new SFPoint(0, sFSize2.H), bcs2.byg.kaf, bcs2.kDp, bcs2.cN().aHH.fK(), null);
        this.c((eqi)object);
        String string2 = null;
        int n4 = sFSize2.W;
        bcs2.byg.getClass();
        object = new att((hnf)bcs2, string2, new SFPoint(n4 + 16, 0), sFSize2, bcs2.byg.kaj);
        this.c((eqi)object);
        String string3 = null;
        int n5 = sFSize2.W;
        bcs2.byg.getClass();
        this.fdU = new dck(bcs2, string3, new SFPoint(n5 + 16, 0), sFSize2, bcs2.kDm, "");
        this.c(this.fdU);
        String string4 = null;
        int n6 = sFSize2.W;
        bcs2.byg.getClass();
        object = new eio(bcs2, string4, new SFPoint(n6 + 16, sFSize2.H), bcs2.byg.kaf, bcs2.kDp, bcs2.cN().aHH.fM(), null);
        this.c((eqi)object);
        object = new bsp(bcs2.byg.kak, SFColorRGBA.COLORSHIFT_NEUTRAL);
        eqi eqi2 = new ggb(bcs2, null, new SFPoint(0, sFSize2.H + bcs2.byg.kaf.H), sFSize3, (bsp)object);
        this.c(eqi2);
        String string5 = null;
        bcs2.byg.getClass();
        SFPoint sFPoint2 = new SFPoint(4, 0);
        int n7 = sFSize3.W;
        bcs2.byg.getClass();
        this.fdV = new hkk((hnf)bcs2, string5, sFPoint2, new SFSize(n7 - 4, sFSize3.H), bcs2.gkd, "Accept");
        eqi2.c(this.fdV);
        String string6 = null;
        int n8 = sFSize3.W;
        bcs2.byg.getClass();
        eqi2 = new ggb(bcs2, string6, new SFPoint(n8 + 16, sFSize2.H + bcs2.byg.kaf.H), sFSize3, (bsp)object);
        this.c(eqi2);
        String string7 = null;
        bcs2.byg.getClass();
        SFPoint sFPoint3 = new SFPoint(4, 0);
        int n9 = sFSize3.W;
        bcs2.byg.getClass();
        this.fdW = new hkk((hnf)bcs2, string7, sFPoint3, new SFSize(n9 - 4, sFSize3.H), bcs2.gkd, "Accepted");
        eqi2.c(this.fdW);
        this.fdW.pv(true);
        eqi2 = new att((hnf)bcs2, (String)null, new SFPoint(sFSize2.W, 0), bcs2.byg.kal.ang, bcs2.byg.kal);
        this.c(eqi2);
        String string8 = null;
        int n10 = sFSize3.W;
        bcs2.byg.getClass();
        this.fdX = new eha(bcs2, string8, new SFPoint(n10 + 16 + sFSize3.W - bcs2.byg.kah.W, sFSize2.H + bcs2.byg.kaf.H + (sFSize3.H - bcs2.byg.kah.H) / 2), bcs2.byg.kah, false, eab.eUP, this.aAc());
        this.c(this.fdX);
    }

    private hbe aAc() {
        ig ig2 = this.cN().aHH;
        return eab.eUQ.a(new hya(ig2.fP()), new hya(ig2.fQ()));
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.d(true);
        this.refresh();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
        super.B();
    }

    @Override
    protected gdn eF() {
        assert (this.Initialized);
        if (this.cN().aHH.fO()) {
            return this.cM().iqF;
        }
        return super.eF();
    }

    private void refresh() {
        ig ig2 = this.cN().aHH;
        this.fdV.p(ig2.fL());
        this.fdX.dK(ig2.fP() > ig2.fQ());
        this.fdX.f(this.aAc());
        hbe hbe2 = ig2.fR();
        this.fdU.D(eab.eXT.a(hbe2).h());
        boolean bl2 = ig2.fN();
        this.fdW.ht(!bl2);
        this.fdW.p(bl2);
        this.fdW.setText(eab.eXU.a(hbe2).h());
        if (this.cM().IY()) {
            this.fvt.btr();
        }
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
    }

    protected final amh cN() {
        return this.cM().cN();
    }

    private void d(boolean bl2) {
        this.cN().aHH.fI().a(bl2, this.fdZ);
        this.fdV.eB().a(bl2, this.fdY);
    }

    static /* synthetic */ boolean a(ece ece2) {
        return ece2.Initialized;
    }

    static /* synthetic */ hkk b(ece ece2) {
        return ece2.fdV;
    }

    static /* synthetic */ void c(ece ece2) {
        ece2.refresh();
    }
}

