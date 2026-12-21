// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class am
extends ani {
    private final lsw bb;
    private final iap[] bc;
    private boolean Initialized;

    public am(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, lsw lsw2, boolean bl2, iap[] iapArray, eck eck2) {
        super(hnf2, string, sFPoint, sFSize, lsw2.aj, bl2, eck2, lsw2.hsi, am.a(iapArray));
        this.bb = lsw2;
        this.bc = new iap[iapArray.length];
        System.arraycopy(iapArray, 0, this.bc, 0, iapArray.length);
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.A();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    protected kdb h(int n2) {
        return new kdb(this.fvt, null, SFPoint.ZERO, SFSize.llm, this.aJH.kLs, this);
    }

    protected dck a(int n2, int n3) {
        return new dck(this.fvt, null, SFPoint.ZERO, SFSize.llm, this.bc[n3].eqb, "");
    }

    protected jjz C() {
        return new jjz(this);
    }

    private static int[] a(iap[] iapArray) {
        int[] nArray = new int[iapArray.length];
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            nArray[i2] = iapArray[i2].hFm;
        }
        return nArray;
    }

    static /* synthetic */ lsw a(am am2) {
        return am2.bb;
    }
}

