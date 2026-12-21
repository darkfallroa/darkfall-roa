// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class bcd
extends ggb {
    private boolean Initialized;

    public bcd(bcs bcs2, String string, int n2, ffu ffu2) {
        super(bcs2, string, SFPoint.ZERO, SFSize.llm, ggb.hjy);
        int n3 = 0;
        int n4 = 8;
        int n5 = n3;
        Object object = bcs2.kDN;
        String string2 = ffu2.aOx().h();
        int n6 = bcs2.c(((evp)object).axJ, string2, true, n2, true);
        dck dck2 = new dck(bcs2, null, new SFPoint(n4, n5), new SFSize(n2, n6), (evp)object, string2);
        this.c(dck2);
        n5 += n6;
        object = new SFSize(64, 64);
        int n7 = 10;
        n6 = 10;
        int n8 = n4;
        int n9 = n5 += n3;
        boolean bl2 = false;
        dux dux2 = hsj.bvJ();
        this.e(new SFSize(n4 + n2 + n4, n5 += n3));
    }

    protected final bcs cM() {
        return (bcs)this.fvt;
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
        this.Initialized = false;
        super.B();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

