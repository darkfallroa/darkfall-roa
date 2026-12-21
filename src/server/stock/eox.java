// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eox
extends gyb {
    public static final eox fuy;
    static final /* synthetic */ boolean s;

    private eox() {
        super(gyb.hNk, null);
    }

    public eox(Class clazz) {
        super(fuy, clazz);
        if (!s && clazz == null) {
            throw new AssertionError();
        }
    }

    @Override
    protected iya Ro() {
        return this.aFu();
    }

    public final gwu aFu() {
        return new gwu(this);
    }

    @Override
    protected chz aA() {
        return gyb.hNk;
    }

    static {
        s = !gwu.class.desiredAssertionStatus();
        fuy = new eox();
    }
}

