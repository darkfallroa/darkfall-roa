// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ddi
extends ddg {
    public static final int tvf = 200;
    private int tvg = 200;
    public static final int tvh = 100;
    public static final int tvi = 400;
    public static final int tvj = 600000;
    private int tvk = 600000;
    public static final int tvl = 200000;
    public static final int tvm = 1200000;
    private static final int comq = 200;
    private boolean jmk = false;

    @Override
    public void aaa(dbk dbk2) {
        boolean bl = !this.jmk;
        this.jmk = true;
        if (bl || dbk2.iap().sti() != this.iez()) {
            this.bpq(dbk2.iap().sti());
            this.ifb();
        }
        if (bl || dbk2.iaq().sti() != this.ifa()) {
            this.bpr(dbk2.iaq().sti());
            this.ifb();
        }
    }

    @Override
    public void aab(dbk dbk2) {
        dbk2.iap().eag(this.iez());
        dbk2.iaq().eag(this.ifa());
    }

    public int iez() {
        return this.tvg;
    }

    public int bpq(int n) {
        if (n < 100) {
            n = 100;
        }
        if (n > 400) {
            n = 400;
        }
        this.tvg = n;
        return this.tvg;
    }

    public int ifa() {
        return this.tvk;
    }

    public int bpr(int n) {
        if (n < 200000) {
            n = 200000;
        }
        if (n > 1200000) {
            n = 1200000;
        }
        this.tvk = n;
        return this.tvk;
    }

    private int xfh() {
        int n = this.iez();
        if (n >= 200) {
            return this.ifa();
        }
        long l = 200L;
        return (int)((long)this.ifa() * (long)n * (long)n / (l * l));
    }

    private void ifb() {
        mfh mfh2 = this.idu();
        mfh2.dnt(3);
        mfh2.avv(this.iez());
        mfh2.dns(this.xfh());
        this.MessageDelegator.aab(mfh2);
    }
}

