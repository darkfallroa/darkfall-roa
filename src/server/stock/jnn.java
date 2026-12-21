// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jnn
implements avu {
    public final Class jLl;
    public final boolean jLm;

    public jnn(Class clazz) {
        this(clazz, false);
    }

    public jnn(Class clazz, boolean bl2) {
        this.jLl = clazz;
        this.jLm = bl2;
    }

    @Override
    public boolean z(Object object) {
        return this.jLl.isInstance(object) ^ this.jLm;
    }
}

