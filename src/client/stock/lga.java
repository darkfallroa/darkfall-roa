// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class lga
extends lfz {
    private final Object[] bbvr;

    public lga(Object[] objectArray) {
        super(1, new lgm(objectArray.length));
        this.bbvr = objectArray;
    }

    @Override
    public Object cxb(int n) {
        return this.bbvr[n];
    }

    @Override
    public abstract Object aaa(Object var1, int var2);
}

