// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;

public final class ros {
    public static final int cpgz = 0;
    public static final int cpha = 1;
    public static final int cphb = 2;
    private final long cphc;
    private final long cphd;
    private final long cphe;
    private final Map cphf = new HashMap();
    private final Map cphg = new HashMap();

    public ros(long l, long l2, long l3) {
        this.cphc = Math.max(0L, l);
        this.cphd = Math.max(0L, l2);
        this.cphe = l3;
    }

    public boolean afh(long l) {
        return l < this.cphe + this.cphd;
    }

    public int aaa(int n, String string, long l) {
        if (n < 0 || this.afh(l)) {
            return 2;
        }
        rot rot2 = (rot)this.cphf.get(n);
        if (rot2 != null && this.aaa(rot2, l) > 0L) {
            return 1;
        }
        this.cphf.put(n, new rot(l, string));
        return 0;
    }

    public int aal(int n, long l) {
        long l2;
        rot rot2;
        long l3 = 0L;
        rot rot3 = rot2 = n < 0 ? null : (rot)this.cphf.get(n);
        if (rot2 != null) {
            l3 = this.aaa(rot2, l);
        }
        if (this.afh(l)) {
            l3 = Math.max(l3, this.cphe + this.cphd - l);
        }
        return (l2 = (l3 + 999L) / 1000L) > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public void aab(int n, String string, long l) {
        rot rot2;
        rot rot3 = rot2 = n < 0 ? null : (rot)this.cphf.get(n);
        if (rot2 == null || !ros.afl(rot2.cphi, string)) {
            return;
        }
        if (rot2.cphh / 1000L != l / 1000L) {
            return;
        }
        this.cphf.remove(n);
    }

    public void aac(int n, String string, long l) {
        if (n < 0 || l <= 0L) {
            return;
        }
        Integer n2 = n;
        Long l2 = (Long)this.cphg.get(n2);
        if (l2 != null && l / 1000L <= l2 / 1000L) {
            return;
        }
        rot rot2 = (rot)this.cphf.get(n2);
        if (rot2 != null && rot2.cphh >= l) {
            return;
        }
        this.cphf.put(n2, new rot(l, string));
    }

    public void fhb(int n) {
        if (n < 0) {
            return;
        }
        Integer n2 = n;
        rot rot2 = (rot)this.cphf.remove(n2);
        if (rot2 == null) {
            return;
        }
        Long l = (Long)this.cphg.get(n2);
        if (l == null || l < rot2.cphh) {
            this.cphg.put(n2, rot2.cphh);
        }
    }

    public long fhc(int n) {
        rot rot2 = n < 0 ? null : (rot)this.cphf.get(n);
        return rot2 == null ? 0L : rot2.cphh;
    }

    public String fhd(int n) {
        rot rot2 = n < 0 ? null : (rot)this.cphf.get(n);
        return rot2 == null ? null : rot2.cphi;
    }

    private long aaa(rot rot2, long l) {
        long l2 = Math.max(0L, l - rot2.cphh);
        return l2 >= this.cphc ? 0L : this.cphc - l2;
    }

    private static boolean afl(String string, String string2) {
        return string == null ? string2 == null : string.equalsIgnoreCase(string2);
    }
}

