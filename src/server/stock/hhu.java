// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class hhu
extends gyr {
    private final Object[] hYI;

    public hhu(Object[] objectArray) {
        super(1, new ghx(objectArray.length));
        this.hYI = objectArray;
    }

    @Override
    public Object cb(int n2) {
        return this.hYI[n2];
    }

    @Override
    public abstract Object b(Object var1, int var2);
}

