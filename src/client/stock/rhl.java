// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rhl {
    public static final int cmuo = 0;
    public static final int cmup = 1;
    public static final int cmuq = 2;
    public static final int cmur = 3;
    public static final int cmus = -1;
    public static final int cmut = 0;
    public static final int cmuu = 1;
    public static final int cmuv = 2;
    public static final int cmuw = 3;
    private final long cmux;
    private final long cmuy;
    private final long cmuz;
    private int lrz = 0;
    private int cmtq = -1;
    private long cmva = 0L;
    private int cmvb = -1;
    private long cmvc = 0L;

    public rhl(long l, long l2, long l3) {
        this.cmux = Math.max(0L, l);
        this.cmuy = Math.max(0L, l2);
        this.cmuz = Math.max(0L, l3);
    }

    public boolean aac(int n, int n2, long l) {
        if (this.lrz != 0 || n < 0) {
            return false;
        }
        this.lrz = 1;
        this.cmtq = n;
        this.cmva = l + this.cmux;
        this.cmvb = n2 < 0 ? -1 : n2;
        this.cmvc = l;
        return true;
    }

    public int aeb(long l) {
        if (this.lrz == 0 || l < this.cmva) {
            return 0;
        }
        switch (this.lrz) {
            case 1: {
                this.lrz = 2;
                this.cmva += this.cmuy;
                return 1;
            }
            case 2: {
                this.lrz = 3;
                this.cmva += this.cmuz;
                return 2;
            }
        }
        this.wry();
        return 3;
    }

    public boolean aec(long l) {
        if (this.lrz != 3) {
            return false;
        }
        this.wry();
        return true;
    }

    public void wrx() {
        this.wry();
    }

    public void aaa(int n, int n2, long l, int n3, long l2) {
        boolean bl;
        this.cmvb = n3 < 0 ? -1 : n3;
        this.cmvc = Math.max(0L, l2);
        boolean bl2 = bl = n == 1 || n == 2 || n == 3;
        if (!bl || n2 < 0) {
            this.wry();
            return;
        }
        this.lrz = n;
        this.cmtq = n2;
        this.cmva = l;
    }

    private void wry() {
        this.lrz = 0;
        this.cmtq = -1;
        this.cmva = 0L;
    }

    public int ele() {
        return this.lrz;
    }

    public boolean isActive() {
        return this.lrz != 0;
    }

    public int wrz() {
        return this.cmtq;
    }

    public long wsa() {
        return this.cmva;
    }

    public int aed(long l) {
        if (this.lrz == 0) {
            return -1;
        }
        long l2 = this.cmva - l;
        if (l2 <= 0L) {
            return 0;
        }
        long l3 = (l2 + 999L) / 1000L;
        return l3 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l3;
    }

    public int wsb() {
        return this.cmvb;
    }

    public long wsc() {
        return this.cmvc;
    }

    public static String eww(int n) {
        switch (n) {
            case 0: {
                return "IDLE";
            }
            case 1: {
                return "DECLARED";
            }
            case 2: {
                return "PREPARATION";
            }
            case 3: {
                return "SIEGE";
            }
        }
        return "UNKNOWN(" + n + ")";
    }

    public String toString() {
        return "SFFactionSiegeMachine{" + rhl.eww(this.lrz) + ", attacker=" + this.cmtq + ", phaseEndsAtMs=" + this.cmva + ", lastDefender=" + this.cmvb + ", lastDeclaredAtMs=" + this.cmvc + "}";
    }
}

