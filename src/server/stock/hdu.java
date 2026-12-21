// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hdu
extends chz {
    public static final hdu hVa;
    private final boolean uU;
    static final /* synthetic */ boolean s;

    private hdu() {
        super(chz.dFy);
        this.uU = true;
    }

    protected hdu(chz chz2) {
        super(chz2);
        this.uU = false;
    }

    public final iie boY() {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        return this.iz();
    }

    protected iie iz() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    protected final iya Ro() {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        return this.iz();
    }

    @Override
    public final boolean equals(Object object) {
        if (object instanceof hdu) {
            return this.b((hdu)object);
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    public final boolean b(hdu hdu2) {
        if (!s && this.uU) {
            throw new AssertionError();
        }
        if (hdu2 == this) {
            return true;
        }
        return this.a(hdu2);
    }

    protected boolean a(hdu hdu2) {
        if (!s && !kax.bz(hdu2)) {
            throw new AssertionError();
        }
        if (!s) {
            throw new AssertionError();
        }
        return false;
    }

    static {
        s = !iie.class.desiredAssertionStatus();
        hVa = new hdu();
    }
}

