// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Collections;
import java.util.List;

public final class rqy {
    private final int cqbs;
    private final int cqbt;
    private final int cqbu;
    private final int cqbv;
    private final int cqbw;
    private final int cqbx;
    private final String cqby;
    private final List cqbz;
    private final int cqca;

    private rqy(int n, int n2, int n3, int n4, int n5, int n6, String string, int n7) {
        this.cqca = n7;
        this.cqbs = n;
        this.cqbt = n2;
        this.cqbu = n3;
        this.cqbv = n4;
        this.cqbw = n5;
        this.cqbx = n6;
        this.cqby = string == null ? "" : string;
        this.cqbz = Collections.unmodifiableList(rqr.cnl(this.cqby));
    }

    public static rqy aaa(int n, int n2, int n3, int n4, int n5, int n6, String string) {
        return new rqy(n, n2, n3, n4, n5, n6, string, 0);
    }

    public static rqy aaa(int n, int n2, int n3, int n4, int n5, int n6, String string, int n7) {
        return new rqy(n, n2, n3, n4, n5, n6, string, n7);
    }

    public rqy fjk(int n) {
        return new rqy(this.cqbs, this.cqbt, this.cqbu, this.cqbv, this.cqbw, this.cqbx, this.cqby, n);
    }

    public int xos() {
        return this.cqca;
    }

    public int xot() {
        return rpc.fhm(this.cqca);
    }

    public boolean xou() {
        int n = this.xot();
        return n == 5 || n == 6;
    }

    public int ele() {
        return rqr.fjb(this.cqbs);
    }

    public int xov() {
        return rqr.fjc(this.cqbs);
    }

    public boolean xow() {
        return rqr.fjd(this.cqbs);
    }

    public int xox() {
        return rqr.fje(this.cqbs);
    }

    public int xnq() {
        return rqr.fjg(this.cqbs);
    }

    public int xoy() {
        return Math.max(0, this.cqbt);
    }

    public int xoz() {
        return rqr.fjh(this.cqbu);
    }

    public int xpa() {
        return rqr.fji(this.cqbu);
    }

    public int xpb() {
        return rqr.fjf(this.cqbs);
    }

    public double xpc() {
        return rqr.fjj(this.cqbv);
    }

    public int fjl(int n) {
        return rqy.fjs(n) ? rqr.apl(this.cqbw, n) : 0;
    }

    public int fjm(int n) {
        return rqy.fjs(n) ? rqr.apm(this.cqbw, n) : 0;
    }

    public int fhv(int n) {
        return rqy.fjs(n) ? Math.min(100, rqr.apn(this.cqbx, n)) : 0;
    }

    public boolean fjn(int n) {
        return rqy.fjs(n) && rqr.apo(this.cqbx, n);
    }

    public rrq fjo(int n) {
        if (n <= 0 || n >= 15 || n > this.cqbz.size()) {
            return null;
        }
        return (rrq)this.cqbz.get(n - 1);
    }

    public rrq xnn() {
        return this.fjo(this.xox());
    }

    public rrq xnm() {
        return this.fjo(this.xov());
    }

    public rrq fjp(int n) {
        return this.fjo(this.fjl(n));
    }

    public rrq fjq(int n) {
        return this.fjo(this.fjm(n));
    }

    public int fjr(int n) {
        if (n == 0) {
            return 0;
        }
        int n2 = 0;
        for (int i = 0; i < 3; ++i) {
            if (this.fjl(i) != n) continue;
            ++n2;
        }
        return n2;
    }

    public List xnp() {
        return this.cqbz;
    }

    public boolean xms() {
        int n = this.ele();
        return n == 1 || n == 2 || n == 3;
    }

    public int xpd() {
        return this.cqbu;
    }

    public boolean aab(rqy rqy2) {
        return rqy2 != null && this.cqbs == rqy2.cqbs && this.cqbt == rqy2.cqbt && this.cqbu == rqy2.cqbu && this.cqbv == rqy2.cqbv && this.cqbw == rqy2.cqbw && this.cqbx == rqy2.cqbx && this.cqby.equals(rqy2.cqby) && this.xot() == rqy2.xot();
    }

    private static boolean fjs(int n) {
        return n >= 0 && n < 3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("phase ").append(this.ele()).append(this.xow() ? " (regroup)" : "").append(", ").append(this.xoy()).append(" s, stability ").append(this.xoz()).append('/').append(this.xpa()).append(" rate ").append(this.xpc()).append(", owner ").append(this.xox()).append(", drainer ").append(this.xov()).append(", result ").append(this.xnq());
        for (int i = 0; i < 3; ++i) {
            stringBuilder.append(", altar ").append(i).append(' ').append(this.fjl(i)).append('/').append(this.fjm(i)).append(' ').append(this.fhv(i)).append('%').append(this.fjn(i) ? " contested" : "");
        }
        stringBuilder.append(", sides [").append(this.cqby).append(']');
        return stringBuilder.toString();
    }
}

