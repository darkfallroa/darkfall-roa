// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ivb
extends ebm
implements hbm {
    public static final int jir = 0;
    public static final int jis = 1;
    public static final int jit = 2;
    public static final int jiu = 3;
    public static final int jiv = 4;
    public static final int jiw = 5;
    public static final int jix = 6;
    public static final int jiy = 7;
    private int bu = -1;
    private boolean jiz = false;
    private int fmS = -1;
    private int[] fmT = null;
    private long fmU = -1L;
    public int gcv = -1;

    ivb() {
        super(10268);
    }

    @Override
    public int ac() {
        return this.bu;
    }

    @Override
    public void j(int n2) {
        this.bu = n2;
    }

    public boolean bKw() {
        return this.jiz;
    }

    public void mu(boolean bl2) {
        this.jiz = bl2;
    }

    public int aPY() {
        return this.fmS;
    }

    public void DU(int n2) {
        this.fmS = n2;
    }

    public int[] bKx() {
        return this.fmT;
    }

    public void X(int[] nArray) {
        this.fmT = nArray;
    }

    public long bKy() {
        return this.fmU;
    }

    public void w(long l2) {
        this.fmU = l2;
    }
}

