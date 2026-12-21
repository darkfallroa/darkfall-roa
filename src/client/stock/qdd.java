// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class qdd {
    public final boolean cduu;
    public final int cduv;
    public final int cduw;
    public final int cdux;

    qdd(boolean bl, int n, int n2, int n3) {
        this.cduu = bl;
        this.cduv = n;
        this.cduw = n2;
        this.cdux = n3;
    }

    public String toString() {
        return (this.cduu ? "H" : "V") + "(" + this.cduv + "," + this.cduw + ")x" + this.cdux;
    }
}

