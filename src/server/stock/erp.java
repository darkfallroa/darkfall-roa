// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class erp
extends hdu {
    public static final erp fza;
    public final chz fzb;
    static final /* synthetic */ boolean s;

    private erp() {
        super(chz.dFy);
        this.fzb = null;
    }

    protected erp(chz chz2, chz chz3) {
        super(chz2);
        this.fzb = chz3;
    }

    public final chz aHB() {
        if (!s && this.fzb == null) {
            throw new AssertionError();
        }
        return this.fzb;
    }

    public final gpg aHC() {
        if (!s && this.fzb == null) {
            throw new AssertionError();
        }
        return this.BQ();
    }

    protected gpg BQ() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected final iie iz() {
        if (!s && this.fzb == null) {
            throw new AssertionError();
        }
        return this.BQ();
    }

    public boolean a(erp erp2) {
        if (!s && this.fzb == null) {
            throw new AssertionError();
        }
        if (erp2 == this) {
            return true;
        }
        return this.fzb.b(erp2.fzb);
    }

    static {
        s = !gpg.class.desiredAssertionStatus();
        fza = new erp();
    }
}

