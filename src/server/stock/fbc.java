// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class fbc
extends ani {
    private boolean Initialized;

    public fbc(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, kvn kvn2, eck eck2, int[] nArray) {
        super(hnf2, string, sFPoint, sFSize, kvn2, true, eck2, 0, nArray);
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

    protected att aT(int n2, int n3) {
        assert (kax.Gm(n2 + n3));
        return null;
    }

    protected eib aLQ() {
        return new eib(this);
    }

    protected abstract void c(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);
}

