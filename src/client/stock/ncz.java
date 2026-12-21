// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ncz
implements ncw {
    public final Class booe;
    public final boolean boof;

    public ncz(Class clazz) {
        this(clazz, false);
    }

    public ncz(Class clazz, boolean bl) {
        this.booe = clazz;
        this.boof = bl;
    }

    @Override
    public boolean aax(Object object) {
        return this.booe.isInstance(object) ^ this.boof;
    }
}

