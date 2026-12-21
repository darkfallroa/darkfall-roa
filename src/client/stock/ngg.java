// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ngg {
    private final int btfn;

    private ngg() {
        this.btfn = 0;
    }

    public ngg(int n) {
        this.btfn = n;
    }

    public int sfk() {
        return this.btfn;
    }

    public boolean equals(Object object) {
        if (object instanceof ngg) {
            ngg ngg2 = (ngg)object;
            return this.btfn == ngg2.sfk();
        }
        assert (false);
        return false;
    }

    public String toString() {
        return "[" + this.btfn + "]";
    }
}

