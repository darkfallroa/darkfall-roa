// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class pzm {
    public static final int cclb = 0;
    public static final int cclc = 1;
    public static final int ccld = 2;
    public static final int ccle = 3;
    public static final int cclf = 4;
    public static final int cjnz = 5;
    public static final int cjoa = 6;
    public static final int cclg = 7;
    public static final String[] cclh = new String[]{"easy", "medium", "hard", "elite", "champion", "gather-daily", "gather-weekly"};
    private final int[] ccli = new int[]{100, 60, 40, 5, 1, 200, 300};
    private final int[] cclj = new int[]{400, 700, 1100, 2500, 4000, 700, 2500};
    private final int[] cclk = new int[]{50, 100, 200, 500, 1000, 100, 500};
    private int ccll = 10000;
    private int cclm = 5000;
    private int ccln = 5;
    private int cclo = 1;
    private int cclp = 5;
    private final Set cclq = new HashSet();
    private final List cjob = new ArrayList();
    private final List cjoc = new ArrayList();
    private final Map awfh = new HashMap();
    private final Map cmxu = new HashMap();
    private final Map awfi = new HashMap();
    private boolean cmxv = false;
    private boolean cmxw = false;
    private final Set cmxx = new HashSet();
    private final Set cmxy = new HashSet();
    private boolean cmxz = false;
    private float cmya = 5000.0f;
    private float cmyb = 1.0f;
    private int cmyc = 3;
    private int cmyd = 7;

    public int ees(int n) {
        if (!pzm.efa(n)) {
            return 0;
        }
        return this.ccli[n];
    }

    public void akn(int n, int n2) {
        if (!pzm.efa(n)) {
            return;
        }
        this.ccli[n] = n2;
    }

    public int eet(int n) {
        if (!pzm.efa(n)) {
            return 0;
        }
        return this.cclj[n];
    }

    public void ako(int n, int n2) {
        if (!pzm.efa(n)) {
            return;
        }
        this.cclj[n] = n2;
    }

    public int eeu(int n) {
        if (!pzm.efa(n)) {
            return 0;
        }
        return this.cclk[n];
    }

    public void akp(int n, int n2) {
        if (!pzm.efa(n)) {
            return;
        }
        this.cclk[n] = n2;
    }

    public int ulg() {
        return this.ccll;
    }

    public void eev(int n) {
        this.ccll = n;
    }

    public int ulh() {
        return this.cclm;
    }

    public void eew(int n) {
        this.cclm = n;
    }

    public int uli() {
        return this.ccln;
    }

    public void eex(int n) {
        this.ccln = n;
    }

    public int ulj() {
        return this.cclo;
    }

    public void eey(int n) {
        this.cclo = n;
    }

    public int ulk() {
        return this.cclp;
    }

    public void eez(int n) {
        this.cclp = n;
    }

    public static boolean epc(int n) {
        return n == 5 || n == 6;
    }

    public void acp(int n, String string) {
        if (!pzm.epc(n) || string == null || string.isEmpty()) {
            return;
        }
        if (n == 5) {
            this.cjob.add(string);
        } else {
            this.cjoc.add(string);
        }
    }

    public void aac(int n, String string, int n2) {
        this.acp(n, string);
        if (n2 > 0 && pzm.epc(n) && string != null && !string.isEmpty()) {
            this.awfh.put(pzm.acs(n, string), n2);
        }
    }

    public int ack(int n, String string) {
        Integer n2;
        Integer n3 = n2 = string != null ? (Integer)this.awfh.get(pzm.acs(n, string)) : null;
        if (n2 != null && n2 > 0) {
            return n2;
        }
        return this.ees(n);
    }

    private static String acs(int n, String string) {
        return n + "|" + string;
    }

    public void acs(String string, int n) {
        if (string == null || string.isEmpty() || n <= 0) {
            return;
        }
        this.cmxu.put(string, n);
    }

    public int act(int n, String string) {
        Integer n2;
        Integer n3 = n2 = string != null ? (Integer)this.cmxu.get(string) : null;
        if (n2 != null && n2 > 0) {
            return n2;
        }
        return this.ees(n);
    }

    public void acj(String string, int n) {
        if (string == null || string.isEmpty() || !pzm.efa(n)) {
            return;
        }
        this.awfi.put(string, n);
    }

    public int cgj(String string) {
        Integer n = string != null ? (Integer)this.awfi.get(string) : null;
        return n != null ? n : -1;
    }

    public List epd(int n) {
        if (n == 5) {
            return Collections.unmodifiableList(this.cjob);
        }
        if (n == 6) {
            return Collections.unmodifiableList(this.cjoc);
        }
        return Collections.emptyList();
    }

    public void bzn(String string) {
        if (string != null && !string.isEmpty()) {
            this.cclq.add(string);
        }
    }

    public boolean bzo(String string) {
        return string != null && this.cclq.contains(string);
    }

    public Set ull() {
        return Collections.unmodifiableSet(this.cclq);
    }

    public boolean wsw() {
        return this.cmxv;
    }

    public void bwh(boolean bl) {
        this.cmxv = bl;
    }

    public boolean wsx() {
        return this.cmxw;
    }

    public void bwi(boolean bl) {
        this.cmxw = bl;
    }

    public void cju(String string) {
        if (string != null && !string.isEmpty()) {
            this.cmxx.add(string);
        }
    }

    public Set wsy() {
        return Collections.unmodifiableSet(this.cmxx);
    }

    public void cjv(String string) {
        if (string != null && !string.isEmpty()) {
            this.cmxy.add(string);
        }
    }

    public boolean cjw(String string) {
        return string != null && this.cmxy.contains(string);
    }

    public Set wsz() {
        return Collections.unmodifiableSet(this.cmxy);
    }

    public boolean wta() {
        return this.cmxz;
    }

    public void bwj(boolean bl) {
        this.cmxz = bl;
    }

    public float wtb() {
        return this.cmya;
    }

    public void bfg(float f) {
        if (f > 0.0f) {
            this.cmya = f;
        }
    }

    public float wtc() {
        return this.cmyb;
    }

    public void bfh(float f) {
        if (f >= 0.0f) {
            this.cmyb = f;
        }
    }

    public int wtd() {
        return this.cmyc;
    }

    public void exf(int n) {
        if (n >= 1) {
            this.cmyc = n;
        }
    }

    public int wte() {
        return this.cmyd;
    }

    public void exg(int n) {
        if (n >= 0) {
            this.cmyd = n;
        }
    }

    private static boolean efa(int n) {
        return n >= 0 && n < 7;
    }
}

