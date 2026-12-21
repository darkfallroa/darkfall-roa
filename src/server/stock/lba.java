// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class lba
extends am {
    private static final int kTy = 0;
    private static final int kTz = 1;
    private static final int bbS = 2;
    private final ge kTA;
    private final gzh bbk;
    private boolean Initialized;

    public lba(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gqk gqk2, ge ge2) {
        this(hnf2, string, sFPoint, sFSize, gqk2, ge2, new jou(ge2));
    }

    private lba(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, gqk gqk2, ge ge2, jou jou2) {
        super(hnf2, string, sFPoint, sFSize, lba.b(gqk2), true, lba.a(gqk2), jou2);
        this.kTA = ge2;
        this.bbk = jou2;
    }

    public void b(eqi eqi2, eqi eqi3) {
        this.kTA.clear();
        lba.a(this.kTA, eqi2, eqi3);
        this.bbk.notifyChanged();
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    private static iap[] a(gqk gqk2) {
        iap[] iapArray = new iap[]{new iap(400, gqk2.hsj), new iap(150, gqk2.hsk)};
        assert (iapArray.length == 2);
        return iapArray;
    }

    private static void a(ge ge2, eqi eqi2, eqi eqi3) {
        ge2.a((Object)eqi3, (Object)eqi2, null);
        if (eqi3 instanceof alc) {
            alc alc2 = (alc)eqi3;
            for (eqi eqi4 : alc2.yk()) {
                lba.a(ge2, alc2, eqi4);
            }
        }
    }

    private static lsw b(gqk gqk2) {
        return new lsw(gqk2.aj, gqk2.hsg, gqk2.hsh, gqk2.hsi);
    }
}

