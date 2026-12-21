// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hkh
extends gzh {
    public final int inD;

    public hkh(ge ge2, int n2) {
        super(ge2);
        this.inD = n2;
    }

    @Override
    public int getFieldCount() {
        return this.inD;
    }

    @Override
    public Object b(Object object, int n2) {
        assert (n2 >= 0 && n2 < this.inD);
        return object;
    }
}

