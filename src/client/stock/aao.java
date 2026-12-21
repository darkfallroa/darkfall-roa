// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
final class aao {
    public final int acv;
    public final int acw;
    static final /* synthetic */ boolean acx;

    public aao(int n, int n2) {
        this.acv = n;
        this.acw = n2;
    }

    public boolean aaa(aao aao2) {
        return this.acv == aao2.acv && this.acw == aao2.acw;
    }

    public int hashCode() {
        return this.acw * 10 + this.acv;
    }

    public boolean equals(Object object) {
        if (!acx && !(object instanceof aao)) {
            throw new AssertionError();
        }
        return this.aaa((aao)object);
    }

    static {
        acx = !aad.class.desiredAssertionStatus();
    }
}

