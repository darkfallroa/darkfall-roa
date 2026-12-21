// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class kzf
extends kyz {
    private boolean Initialized;

    public kzf(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, kze kze2, lgr lgr2, int[] nArray) {
        super(kbr2, string, sFPoint, sFSize, kze2, true, lgr2, 0, nArray);
    }

    @Override
    public void cnd() {
        assert (!this.Initialized);
        this.Initialized = true;
        super.cnd();
    }

    @Override
    public void cne() {
        assert (this.Initialized);
        super.cne();
        this.Initialized = false;
    }

    protected kzy dhz(int n) {
        return new kzy(this.axfv, null, SFPoint.ZERO, SFSize.btwg, this.bavd.bavs, this);
    }

    protected kvo aio(int n, int n2) {
        assert (nfe.dwt(n + n2));
        return null;
    }

    protected kzg prp() {
        return new kzg(this);
    }

    protected abstract void aab(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8);

    @Override
    protected /* synthetic */ SFComponent dgn(int n) {
        return this.dhz(n);
    }

    @Override
    protected /* synthetic */ kpy nqv() {
        return this.prp();
    }

    @Override
    protected /* synthetic */ SFComponent aic(int n, int n2) {
        return this.aio(n, n2);
    }
}

