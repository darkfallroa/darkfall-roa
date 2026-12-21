// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cea
extends dcd
implements hze {
    public static final cea dAf;
    public final Class cB;
    static final /* synthetic */ boolean s;

    private cea() {
        super(dcd.eni);
        this.cB = null;
    }

    public cea(Class clazz) {
        super(dAf);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
        this.cB = clazz;
    }

    @Override
    protected final fcz ack() {
        if (!s) {
            throw new AssertionError();
        }
        return null;
    }

    @Override
    public final iya a(ezj ezj2, int n2) {
        return this.d(ezj2, n2);
    }

    @Override
    public final Class az() {
        return this.cB.getComponentType();
    }

    public final fbn d(ezj ezj2, int n2) {
        if (!s && this.cB == null) {
            throw new AssertionError();
        }
        if (!s && ezj2 == null) {
            throw new AssertionError();
        }
        if (!s && !this.cB.isAssignableFrom(ezj2.aKY().BS())) {
            throw new AssertionError();
        }
        return new fbn(this, ezj2, n2);
    }

    @Override
    protected final chz aA() {
        return dcd.eni;
    }

    static {
        s = !fbn.class.desiredAssertionStatus();
        dAf = new cea();
    }
}

