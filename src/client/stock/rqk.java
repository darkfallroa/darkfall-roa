// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public final class rqk {
    public static volatile rqk cpwl = null;
    private static final double cpwm = 10.0;
    public static final double cpwn = 290.0;
    public static final double cpwo = 300.0;
    private final SFGUID cpwp;
    private final String cpwq;
    private final String cpwr;
    private final double cpws;
    private final rqy cpwt;
    private final long cpwu;
    private final long cpwv;

    public static boolean aaf(boolean bl, double d) {
        if (Double.isNaN(d)) {
            return false;
        }
        return d <= (bl ? 300.0 : 290.0);
    }

    public rqk(SFGUID sFGUID, String string, String string2, double d, rqy rqy2, long l, long l2) {
        this.cpwp = sFGUID;
        this.cpwq = string == null ? "" : string;
        this.cpwr = string2 == null ? "" : string2;
        this.cpws = d;
        this.cpwt = rqy2;
        this.cpwu = l;
        this.cpwv = l2;
    }

    public SFGUID xmm() {
        return this.cpwp;
    }

    public String kvb() {
        return this.cpwq;
    }

    public String xmn() {
        return this.cpwr;
    }

    public double xmo() {
        return this.cpws;
    }

    public rqy xmp() {
        return this.cpwt;
    }

    public long xmq() {
        return this.cpwu;
    }

    public long xmr() {
        return this.cpwv;
    }

    public boolean xms() {
        return this.cpwt != null && this.cpwt.xms();
    }

    public int afs(long l) {
        if (this.cpwt == null) {
            return 0;
        }
        int n = this.cpwt.xoy();
        if (this.cpwt.xow()) {
            return n;
        }
        long l2 = Math.max(0L, l - this.cpwu) / 1000L;
        return (int)Math.max(0L, (long)n - l2);
    }

    public double aft(long l) {
        if (this.cpwt == null) {
            return 0.0;
        }
        double d = this.cpwt.xoz();
        int n = this.cpwt.ele();
        if (this.cpwt.xow() || n != 2 && n != 3) {
            return d;
        }
        double d2 = (double)Math.max(0L, l - this.cpwv) / 1000.0;
        double d3 = d + this.cpwt.xpc() * d2;
        int n2 = this.cpwt.xpa();
        double d4 = d >= (double)n2 ? (double)Math.max(n2, this.cpwt.xpb()) : (double)n2;
        return Math.max(0.0, Math.min(d4, d3));
    }

    public boolean aaa(rqk rqk2) {
        boolean bl;
        if (rqk2 == null) {
            return false;
        }
        boolean bl2 = this.cpwp == null ? rqk2.cpwp == null : (bl = this.cpwp.equals(rqk2.cpwp));
        boolean bl3 = this.cpwt == null ? rqk2.cpwt == null : this.cpwt.aab(rqk2.cpwt);
        return bl && bl3 && this.cpwq.equals(rqk2.cpwq) && this.cpwr.equals(rqk2.cpwr) && this.cpwu == rqk2.cpwu && this.cpwv == rqk2.cpwv;
    }

    public static synchronized void aaa(SFGUID sFGUID, rqk rqk2) {
        if (sFGUID == null) {
            return;
        }
        if (rqk2 == null) {
            rqk.bxo(sFGUID);
            return;
        }
        rqk rqk3 = cpwl;
        if (rqk3 == null) {
            cpwl = rqk2;
            return;
        }
        if (sFGUID.equals(rqk3.cpwp)) {
            if (!rqk3.aaa(rqk2) || Math.abs(rqk3.cpws - rqk2.cpws) >= 10.0) {
                cpwl = rqk2;
            }
            return;
        }
        if (rqk2.cpws < rqk3.cpws) {
            cpwl = rqk2;
        }
    }

    public static synchronized void bxo(SFGUID sFGUID) {
        rqk rqk2 = cpwl;
        if (sFGUID != null && rqk2 != null && sFGUID.equals(rqk2.cpwp)) {
            cpwl = null;
        }
    }

    public String toString() {
        return "HUD " + this.cpwq + " at " + Math.round(this.cpws) + " m, owner '" + this.cpwr + "', " + String.valueOf(this.cpwt);
    }
}

