// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gyb
extends chz {
    public static final gyb hNk;
    public final Class hNl;
    static final /* synthetic */ boolean s;

    private gyb() {
        super(chz.dFy);
        this.hNl = null;
    }

    protected gyb(chz chz2, Class clazz) {
        super(chz2);
        this.hNl = clazz;
    }

    @Override
    protected iya Ro() {
        if (!s && this.hNl == null) {
            throw new AssertionError();
        }
        return this.lP();
    }

    protected jt lP() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected String BT() {
        return this.hNl.getSimpleName();
    }

    static {
        s = !jt.class.desiredAssertionStatus();
        hNk = new gyb();
    }
}

