// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class rqe {
    public static final int cpsb = 1;
    public static final int cpsc = 2;
    public static final int cpsd = 3;
    public static final int cpse = 4;
    public static final int cpsf = 5;
    public static final int cpsg = 6;
    public static final int cpsh = 7;
    public static final int cpsi = 8;
    public static final int cpsj = 9;
    public static final int cpsk = 10;
    public static final int cpsl = 11;
    public static final int cpsm = 12;
    private final int cpsn;
    private final int cpso;
    private final rrq cpsp;
    private final rrq cpsq;

    public rqe(int n, int n2, rrq rrq2, rrq rrq3) {
        this.cpsn = n;
        this.cpso = n2;
        this.cpsp = rrq2;
        this.cpsq = rrq3;
    }

    public int getType() {
        return this.cpsn;
    }

    public int xlo() {
        return this.cpso;
    }

    public rrq xlp() {
        return this.cpsp;
    }

    public rrq xlq() {
        return this.cpsq;
    }

    public static String fit(int n) {
        switch (n) {
            case 1: {
                return "BATTLE_STARTED";
            }
            case 2: {
                return "ALTAR_CAPTURED";
            }
            case 3: {
                return "ALTAR_NEUTRALISED";
            }
            case 4: {
                return "GLYPH_VULNERABLE";
            }
            case 5: {
                return "DRAIN_ACCELERATED";
            }
            case 6: {
                return "CONNECTION_DISRUPTED";
            }
            case 7: {
                return "NEARING_COMPLETION";
            }
            case 8: {
                return "OVERTIME_STARTED";
            }
            case 9: {
                return "CONQUERED";
            }
            case 10: {
                return "DEFENDED";
            }
            case 11: {
                return "VOIDED";
            }
            case 12: {
                return "PROTECTION_ENDED";
            }
        }
        return "UNKNOWN(" + n + ")";
    }

    public String toString() {
        return rqe.fit(this.cpsn) + (String)(this.cpso >= 0 ? " altar=" + this.cpso : "") + " side=" + String.valueOf(this.cpsp) + " previous=" + String.valueOf(this.cpsq);
    }
}

