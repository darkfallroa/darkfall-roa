// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class evz
extends jnu {
    public static final int fDG = 1;
    public static final int fDH = 2;
    public static final int fDI = 4;
    public static final int fDJ = 8;
    public static final int fDK = 16;
    private int fDL = 0;

    public evz() {
        super(8004);
    }

    public int aJk() {
        return this.fDL;
    }

    public void rG(int n2) {
        this.fDL = n2;
    }

    public boolean rH(int n2) {
        return (this.fDL & n2) != 0;
    }

    public void rI(int n2) {
        this.fDL |= n2;
    }

    public void rJ(int n2) {
        this.fDL &= ~n2;
    }
}

