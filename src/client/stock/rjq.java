// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rjq {
    private static final long cnfq = 5000L;
    private static final long cnfr = 10000L;
    private static final long cnfs = 30000L;
    private static final long cnft = 300000L;
    private final long cnfu;
    private long cnfv = 0L;
    private long cnfw = -4611686018427387904L;
    private boolean cnfx = false;

    public rjq(long l) {
        this.cnfu = l <= 0L ? 300000L : Math.max(10000L, l);
    }

    public boolean ael(long l) {
        return this.cnfx && l - this.cnfw < 30000L;
    }

    public boolean aem(long l) {
        return !this.ael(l) && l >= this.cnfv && l - this.cnfw >= 10000L;
    }

    public void aen(long l) {
        this.cnfx = true;
        this.cnfw = l;
        this.cnfv = l + 30000L;
    }

    public void aeo(long l) {
        this.cnfx = false;
        this.cnfv = l + this.cnfu;
    }

    public void aep(long l) {
        long l2 = Math.max(l + 5000L, this.cnfw + 10000L);
        if (l2 < this.cnfv) {
            this.cnfv = l2;
        }
    }
}

