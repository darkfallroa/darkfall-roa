// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ftx
extends ftr
implements ekp {
    public static final int aifh = 1;
    public static final int aifi = 2;
    public static final int aifj = 4;
    public static final int aifk = 8;
    public int nhn = -1;
    public int aifl;

    @Deprecated
    private ftx() {
        super(0);
    }

    protected ftx(int n) {
        super(n);
    }

    @Override
    public int hqo() {
        return this.nhn;
    }

    @Override
    public void blt(int n) {
        this.nhn = n;
    }
}

