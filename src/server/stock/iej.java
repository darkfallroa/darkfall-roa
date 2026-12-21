// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class iej
extends eqn {
    public final bk iMP;
    private final hcz iMQ = new bys(this);
    private final hcz iMR = new byt(this);
    protected final fak iMS = new bye(this);
    protected final fak iMT = new byc(this);
    private final hcz iMU = new byf(this);
    private boolean iMV;

    public iej(bcs bcs2, String string, String string2, int n2, cef cef2, bk bk2) {
        super(bcs2, string, string2, n2, cef2);
        this.iMP = bk2;
        this.k(true);
    }

    public final void G(int n2, boolean bl2) {
        this.iMV = bl2;
        this.iMP.m(n2);
        this.iMV = false;
    }

    @Override
    protected void ah() {
        this.k(false);
        super.ah();
    }

    @Override
    protected boolean a(SFPersistence sFPersistence) {
        boolean bl2 = false;
        bl2 |= sFPersistence.persist("SelectorOfZoom", this.iMP);
        return bl2 |= super.a(sFPersistence);
    }

    @Override
    protected void aC(boolean bl2) {
        super.aC(bl2);
    }

    protected abstract void bZ(boolean var1);

    protected final jwv bCd() {
        return (jwv)this.aGP();
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
        this.iMP.gO().a(bl2, this.iMU);
    }

    static /* synthetic */ hcz a(iej iej2) {
        return iej2.iMQ;
    }

    static /* synthetic */ bcs b(iej iej2) {
        return iej2.Ud;
    }

    static /* synthetic */ hcz c(iej iej2) {
        return iej2.iMR;
    }

    static /* synthetic */ bcs d(iej iej2) {
        return iej2.Ud;
    }

    static /* synthetic */ boolean e(iej iej2) {
        return iej2.iMV;
    }
}

