// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lsk
extends am {
    private static final int kTy = 0;
    private static final int lth = 1;
    private static final int lti = 2;
    private static final int bbS = 3;
    private final gle ltj;
    private final dvn ltk;
    private final eau ltl;
    private final hcz amO = new bvs(this);
    private boolean Initialized;

    public lsk(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gle gle2, boolean bl2, dvn dvn2) {
        this(hnf2, string, sFPoint, sFSize, gle2, bl2, dvn2, new eau());
    }

    private lsk(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gle gle2, boolean bl2, dvn dvn2, eau eau2) {
        super(hnf2, string, sFPoint, sFSize, lsk.b(gle2), bl2, lsk.a(gle2), eau2);
        this.ltj = gle2;
        this.ltk = dvn2;
        this.ltl = eau2;
        this.cqG();
    }

    public final int bIC() {
        return this.aJL.aEJ() - this.aJL.qL(2) + this.ltj.dEH;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
        this.aD(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.aD(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        int n2 = this.aJL.aEJ() - this.aJL.qL(2);
        int n3 = this.getWidth() - n2;
        int n4 = Math.max(n3, this.ltj.dEH);
        this.aJL.bt(2, n4);
        super.cL();
    }

    private void cqG() {
        lsk.a(this.ltl.eHq, null, this.ltk);
        this.ltl.notifyChanged();
    }

    private static void a(ge ge2, cfn cfn2, iie iie2) {
        List list = iie2.bEQ();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            cfn cfn3 = new cfn(iie2.CK(i2), iie2.CL(i2), (iya)list.get(i2));
            ge2.a((Object)cfn3, (Object)cfn2, null);
            if (!(cfn3.dCo instanceof iie)) continue;
            lsk.a(ge2, cfn3, (iie)cfn3.dCo);
        }
    }

    private static iap[] a(gle gle2) {
        iap[] iapArray = new iap[]{new iap(gle2.dEF, gle2.hsj), new iap(gle2.dEG, gle2.hsk), new iap(gle2.dEI, gle2.hsk)};
        assert (iapArray.length == 3);
        return iapArray;
    }

    private static lsw b(gle gle2) {
        return new lsw(gle2.aj, gle2.hsg, gle2.hsh, gle2.hsi);
    }

    private void aD(boolean bl2) {
        this.ltk.gO().a(bl2, this.amO);
    }

    static /* synthetic */ void a(lsk lsk2) {
        lsk2.cqG();
    }
}

