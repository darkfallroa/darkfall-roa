// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import spenefett.util.SFGUID;

public final class rmt {
    private final HashMap[] cofy = new HashMap[8];
    private final int[] cofz = new int[8];
    private final long[] coga = new long[8];

    private static boolean faj(int n) {
        return n > 0 && n <= 7;
    }

    public boolean aaa(int n, SFGUID sFGUID, int n2, long l, float f, float f2, float f3) {
        rmu rmu2;
        if (!rmt.faj(n) || sFGUID == null || n2 <= 0) {
            return false;
        }
        if (this.cofy[n] == null) {
            this.cofy[n] = new HashMap();
        }
        if ((rmu2 = (rmu)this.cofy[n].get(sFGUID)) == null) {
            rmu2 = new rmu();
            this.cofy[n].put(sFGUID, rmu2);
        }
        rmu2.aamw = n2;
        rmu2.cogb = l;
        rmu2.aisz = f;
        rmu2.aita = f2;
        rmu2.Z = f3;
        return this.fan(n);
    }

    public boolean abr(int n, SFGUID sFGUID) {
        if (!rmt.faj(n) || sFGUID == null || this.cofy[n] == null) {
            return false;
        }
        if (this.cofy[n].remove(sFGUID) == null) {
            return false;
        }
        return this.fan(n);
    }

    public boolean aaa(int n, long l, float f, float f2, float f3, float f4, boolean bl) {
        if (!rmt.faj(n) || this.cofy[n] == null || this.cofy[n].isEmpty()) {
            return false;
        }
        float f5 = f4 * f4;
        Iterator iterator = this.cofy[n].entrySet().iterator();
        while (iterator.hasNext()) {
            float f6;
            float f7;
            float f8;
            rmu rmu2 = (rmu)iterator.next().getValue();
            if (l >= rmu2.cogb) {
                iterator.remove();
                continue;
            }
            if (!bl || !((f8 = rmu2.aisz - f) * f8 + (f7 = rmu2.aita - f2) * f7 + (f6 = rmu2.Z - f3) * f6 > f5)) continue;
            iterator.remove();
        }
        return this.fan(n);
    }

    public boolean fak(int n) {
        if (!rmt.faj(n) || this.cofy[n] == null || this.cofy[n].isEmpty()) {
            return false;
        }
        this.cofy[n].clear();
        return this.fan(n);
    }

    public void tpf() {
        for (int i = 1; i <= 7; ++i) {
            this.fak(i);
        }
    }

    public int diq(int n) {
        return rmt.faj(n) ? this.cofz[n] : 0;
    }

    public long fal(int n) {
        return rmt.faj(n) ? this.coga[n] : 0L;
    }

    public int fam(int n) {
        if (!rmt.faj(n) || this.cofy[n] == null) {
            return 0;
        }
        return this.cofy[n].size();
    }

    private boolean fan(int n) {
        int n2 = 0;
        long l = 0L;
        if (this.cofy[n] != null) {
            for (rmu rmu2 : this.cofy[n].values()) {
                if (rmu2.aamw > n2) {
                    n2 = rmu2.aamw;
                }
                if (rmu2.cogb <= l) continue;
                l = rmu2.cogb;
            }
        }
        boolean bl = n2 != this.cofz[n] || l != this.coga[n];
        this.cofz[n] = n2;
        this.coga[n] = l;
        return bl;
    }
}

