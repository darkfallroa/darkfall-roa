// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class rqm {
    public static final int cpxk = 0;
    public static final int cpxl = 1;
    public static final int cpxm = 2;
    public static final int cpxn = 3;
    public static final int cpxo = 4;
    public static final int cpxp = 0;
    public static final int cpxq = 1;
    public static final int cpxr = 2;
    public static final int cpxs = 3;
    public static final int cpxt = 3;
    public static final int cpxu = 14;
    private final rqp cpxv;
    private final rpt[] cpxw = new rpt[3];
    private final ArrayList cpxx = new ArrayList();
    private final List cpxy = Collections.unmodifiableList(this.cpxx);
    private final Set cpxz = new HashSet();
    private int lrz = 0;
    private long cpya;
    private long cpyb;
    private long cpyc;
    private long cpyd;
    private double cpye;
    private double cpyf;
    private int cpyg;
    private boolean cpyh;
    private boolean cpyi;
    private long cpyj;
    private double cpyk;
    private boolean cpyl;
    private rrq cpym;
    private int cpyn;
    private rrq cppj;
    private rrq cppi;
    private int cpyo = 0;

    public rqm(rqp rqp2) {
        if (rqp2 == null) {
            throw new IllegalArgumentException("rules must not be null");
        }
        this.cpxv = rqp2;
        for (int i = 0; i < 3; ++i) {
            this.cpxw[i] = new rpt();
        }
        this.reset();
    }

    private void reset() {
        this.lrz = 0;
        this.cpya = 0L;
        this.cpyb = 0L;
        this.cpyc = 0L;
        this.cpyd = 0L;
        this.cpyf = this.cpye = this.cpxv.xoe();
        this.cpyg = 0;
        this.cpyh = false;
        this.cpyi = false;
        this.cpyk = 0.0;
        this.cpyl = false;
        this.cpym = null;
        this.cpyn = 0;
        this.cppj = null;
        this.cppi = null;
        this.cpyo = 0;
        this.cpxx.clear();
        this.cpxz.clear();
        for (rpt rpt2 : this.cpxw) {
            rpt2.xkv();
        }
    }

    public boolean aaa(rrq rrq2, rrq rrq3, long l) {
        if (this.lrz != 0 || rrq2 == null || rrq2.equals(rrq3)) {
            return false;
        }
        this.reset();
        this.cppj = rrq3;
        this.cppi = rrq2;
        for (rpt rpt2 : this.cpxw) {
            rpt2.aac(rrq3);
        }
        if (rrq3 != null) {
            this.cpxx.add(rrq3);
        }
        this.cpxx.add(rrq2);
        this.lrz = 1;
        this.cpya = this.cpxv.xny();
        return true;
    }

    public List aaa(long l, long l2, List list, rrt rrt2) {
        Object object;
        int n;
        double d;
        long l3;
        ArrayList<rqe> arrayList = new ArrayList<rqe>();
        rrt rrt3 = rrt2 == null ? rrt.cqjb : rrt2;
        long l4 = l3 = l2 > 0L ? l2 : 0L;
        if (this.lrz == 4) {
            if (l >= this.cpyc) {
                this.lrz = 0;
                this.cpyc = 0L;
                arrayList.add(new rqe(12, -1, null, null));
            }
            return arrayList;
        }
        if (!this.xmy()) {
            return arrayList;
        }
        if (this.cpyb > 0L) {
            long l5 = Math.min(this.cpyb, l3);
            this.cpyb -= l5;
            if (this.cpyb > 0L || (l3 -= l5) == 0L) {
                return arrayList;
            }
        }
        if (!((d = Math.min((double)l3 / 1000.0, this.cpxv.xoo())) > 0.0)) {
            d = 0.0;
        }
        if (this.lrz == 1) {
            this.cpyk = 0.0;
            this.cpya -= l3;
            if (this.cpya <= 0L) {
                this.lrz = 2;
                this.cpya = this.cpxv.xnz();
                this.cpyf = this.cpye = this.cpxv.xoe();
                this.cpyg = 0;
                this.cpyh = false;
                this.cpyi = false;
                for (rpt rpt2 : this.cpxw) {
                    rpt2.xkv();
                }
                arrayList.add(new rqe(1, -1, this.cppi, this.cppj));
            }
            return arrayList;
        }
        for (n = 0; n < 3; ++n) {
            object = this.cpxw[n].xkq();
            if (object != null && (this.cpxz.contains(object) || this.aaa((rrq)object, rrt3) || this.aab((rrq)object, rrt3))) {
                this.cpxw[n].xkv();
                arrayList.add(new rqe(3, n, null, (rrq)object));
                continue;
            }
            if (!this.aab(this.cpxw[n].xkr(), rrt3)) continue;
            this.cpxw[n].aaa((rrq)object, null, 0.0);
        }
        for (n = 0; n < 3; ++n) {
            object = this.aaa(list, n, rrt3);
            if (this.cpxw[n].aaa(d, (LinkedHashMap)object, this.cppj, rrt3, this.cpxv) != 1) continue;
            rrq rrq2 = this.cpxw[n].xkq();
            if (rrq2 != null && !rrq2.equals(this.cppj)) {
                this.cpyg |= 1 << n;
            }
            arrayList.add(new rqe(2, n, rrq2, this.cpxw[n].xks()));
        }
        this.aiu(arrayList);
        double d2 = this.cpxv.xoe();
        if (this.cpym != null) {
            this.cpyk = -(this.cpyn >= 3 ? this.cpxv.xog() : this.cpxv.xof());
            this.cpye += this.cpyk * d;
        } else if (this.cpye < d2) {
            double d3 = this.xmt();
            this.cpye = Math.min(d2, this.cpye + d3 * d);
            this.cpyk = this.cpye < d2 ? d3 : (this.xmv() ? this.cpxv.xnv() : 0.0);
        } else if (this.xmv()) {
            this.cpye = Math.min(this.cpxv.xnu(), this.cpye + this.cpxv.xnv() * d);
            this.cpyk = this.cpye < this.cpxv.xnu() ? this.cpxv.xnv() : 0.0;
        } else {
            this.cpyk = 0.0;
        }
        if (this.cpye < 0.0) {
            this.cpye = 0.0;
        }
        if (this.cpye < this.cpyf) {
            this.cpyf = this.cpye;
        }
        if (!this.cpyl && this.cpym != null && this.cpye <= this.cpxv.xor() * d2) {
            this.cpyl = true;
            arrayList.add(new rqe(7, -1, this.cpym, null));
        }
        if (this.cpym != null && this.cpye <= 0.0) {
            arrayList.add(new rqe(9, -1, this.cpym, this.cppj));
            this.cpyo = 1;
            this.xmx();
            this.lrz = 4;
            this.cpyc = l + this.cpxv.xob();
            return arrayList;
        }
        if (this.xmv() && this.cppj != null && this.cpym == null && this.cpye >= this.cpxv.xnu()) {
            this.aaa(l, arrayList, false, true);
            return arrayList;
        }
        this.cpya -= l3;
        if (this.lrz == 2) {
            if (this.cpya <= 0L) {
                if (this.xmw()) {
                    this.lrz = 3;
                    this.cpya = this.cpxv.xoa();
                    this.cpyd = 0L;
                    arrayList.add(new rqe(8, -1, this.cppi, this.cppj));
                } else {
                    this.aaa(l, arrayList, false, false);
                }
            }
        } else {
            boolean bl;
            this.cpyd = Math.min(this.cpyd + l3, this.cpxv.xoa());
            boolean bl2 = bl = !this.xmw();
            if (this.cpya <= 0L || bl) {
                this.aaa(l, arrayList, bl, false);
            }
        }
        return arrayList;
    }

    private boolean aaa(rrq rrq2, rrt rrt2) {
        return this.cppj != null && !rrq2.equals(this.cppj) && rrt2.areAllied(rrq2, this.cppj);
    }

    private boolean aab(rrq rrq2, rrt rrt2) {
        return rrq2 != null && !rrq2.equals(this.cppj) && !rrq2.equals(this.cppi) && rrt2.aan(rrq2);
    }

    public boolean aac(rrq rrq2, rrt rrt2) {
        return rrq2 != null && !this.cpxz.contains(rrq2) && !this.aaa(rrq2, rrt2) && !this.aab(rrq2, rrt2);
    }

    private LinkedHashMap aaa(List list, int n, rrt rrt2) {
        LinkedHashMap linkedHashMap;
        LinkedHashMap<rrq, Integer> linkedHashMap2 = new LinkedHashMap<rrq, Integer>();
        LinkedHashMap linkedHashMap3 = linkedHashMap = list != null && n < list.size() ? (LinkedHashMap)list.get(n) : null;
        if (linkedHashMap == null) {
            return linkedHashMap2;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            rrq rrq2 = (rrq)entry.getKey();
            Integer n2 = (Integer)entry.getValue();
            if (rrq2 == null || n2 == null || n2 <= 0 || !this.aac(rrq2, rrt2)) continue;
            linkedHashMap2.put(rrq2, n2);
            if (this.cpxx.contains(rrq2)) continue;
            this.cpxx.add(rrq2);
        }
        return linkedHashMap2;
    }

    private double xmt() {
        int n = this.xmu();
        if (n >= 3) {
            return this.cpxv.xoj();
        }
        return n == 2 ? this.cpxv.xoi() : this.cpxv.xoh();
    }

    private int xmu() {
        int n = 0;
        if (this.cppj != null) {
            for (rpt rpt2 : this.cpxw) {
                if (!this.cppj.equals(rpt2.xkq())) continue;
                ++n;
            }
        }
        return n;
    }

    private boolean xmv() {
        return this.cpxv.xnx() && this.xmu() >= 3;
    }

    private void aiu(List list) {
        int n;
        rrq rrq2 = null;
        int n2 = 0;
        for (int i = 0; i < 3 && rrq2 == null; ++i) {
            rrq rrq3 = this.cpxw[i].xkq();
            if (rrq3 == null || rrq3.equals(this.cppj)) continue;
            n = 0;
            for (rpt rpt2 : this.cpxw) {
                if (!rrq3.equals(rpt2.xkq())) continue;
                ++n;
            }
            if (n < 2) continue;
            rrq2 = rrq3;
            n2 = n;
        }
        rrq rrq4 = this.cpym;
        int n3 = this.cpyn;
        this.cpym = rrq2;
        this.cpyn = n2;
        if (list == null) {
            return;
        }
        if (rrq2 == null) {
            if (rrq4 != null) {
                list.add(new rqe(6, -1, null, rrq4));
            }
            return;
        }
        int n4 = n = rrq4 == null || !rrq4.equals(rrq2) ? 1 : 0;
        if (n != 0) {
            list.add(new rqe(4, -1, rrq2, null));
        }
        if (n2 >= 3 && (n != 0 || n3 < 3)) {
            list.add(new rqe(5, -1, rrq2, null));
        }
    }

    private boolean xmw() {
        if (this.cpym != null) {
            return true;
        }
        for (rpt rpt2 : this.cpxw) {
            rrq rrq2 = rpt2.xkr();
            if (rrq2 == null || rrq2.equals(this.cppj) || !rpt2.xku() || rpt2.gyj()) continue;
            return true;
        }
        return false;
    }

    private void aaa(long l, List list, boolean bl, boolean bl2) {
        list.add(new rqe(10, -1, this.cppj, this.cppi));
        this.cpyo = 2;
        this.cpyh = bl;
        this.cpyi = bl2;
        boolean bl3 = this.cppj != null && this.xnf();
        this.xmx();
        if (bl3) {
            this.lrz = 4;
            this.cpyc = l + this.cpxv.xoc();
        } else {
            this.lrz = 0;
            this.cpyc = 0L;
        }
    }

    private void xmx() {
        this.cpya = 0L;
        this.cpyb = 0L;
        this.cpyk = 0.0;
        this.cpym = null;
        this.cpyn = 0;
    }

    public rqe afu(long l) {
        if (!this.xmy()) {
            return null;
        }
        rqe rqe2 = new rqe(11, -1, this.cppi, this.cppj);
        this.cpyo = 3;
        this.xmx();
        this.lrz = 0;
        this.cpyc = 0L;
        return rqe2;
    }

    public List aai(rrq rrq2) {
        ArrayList<rqe> arrayList = new ArrayList<rqe>();
        if (rrq2 == null || !this.xmy()) {
            return arrayList;
        }
        this.cpxz.add(rrq2);
        for (int i = 0; i < 3; ++i) {
            rpt rpt2 = this.cpxw[i];
            if (rrq2.equals(rpt2.xkq())) {
                rpt2.xkv();
                arrayList.add(new rqe(3, i, null, rrq2));
                continue;
            }
            if (!rrq2.equals(rpt2.xkr())) continue;
            rpt2.aaa(rpt2.xkq(), null, 0.0);
        }
        if (rrq2.equals(this.cppj)) {
            this.cppj = null;
        }
        if (this.lrz == 2 || this.lrz == 3) {
            this.aiu(arrayList);
        }
        return arrayList;
    }

    public int ele() {
        return this.lrz;
    }

    public boolean xmy() {
        return this.lrz == 1 || this.lrz == 2 || this.lrz == 3;
    }

    public long xmz() {
        return this.xmy() ? Math.max(0L, this.cpya) : 0L;
    }

    public long xna() {
        return this.cpyb;
    }

    public long xnb() {
        return this.lrz == 4 ? this.cpyc : 0L;
    }

    public long xnc() {
        return this.cpyd;
    }

    public double xnd() {
        return this.cpye;
    }

    public double xne() {
        return this.cpyf;
    }

    public boolean xnf() {
        return this.cpyf < this.cpxv.xod() * this.cpxv.xoe();
    }

    public int xng() {
        return (int)Math.round(this.cpxv.xod() * 100.0);
    }

    public boolean xnh() {
        return this.cpyi;
    }

    public long xni() {
        return this.cpyj;
    }

    public void afv(long l) {
        this.cpyj = Math.max(0L, l);
    }

    public boolean xnj() {
        return this.cpyh;
    }

    public int xnk() {
        return this.cpyg;
    }

    public double xnl() {
        if (this.lrz != 2 && this.lrz != 3 || this.cpyb > 0L) {
            return 0.0;
        }
        return this.cpyk;
    }

    public rrq xnm() {
        return this.cpym;
    }

    public rrq xnn() {
        return this.cppj;
    }

    public rrq xno() {
        return this.cppi;
    }

    public rpt fix(int n) {
        return this.cpxw[n];
    }

    public List xnp() {
        return this.cpxy;
    }

    public int xnq() {
        return this.cpyo;
    }

    public rqp xnr() {
        return this.cpxv;
    }

    public rqq afw(long l) {
        int n;
        rqq rqq2 = new rqq();
        rqq2.cqal = this.lrz;
        rqq2.cqam = this.xmz();
        rqq2.cqan = this.cpyb;
        rqq2.cqao = this.cpyd;
        rqq2.cqap = this.xnb();
        rqq2.cqaq = l;
        rqq2.cqar = this.cpyo;
        rqq2.cqas = this.cpye;
        rqq2.cqat = this.cpyf;
        rqq2.cqau = this.cpyg;
        rqq2.cqav = this.cpyj;
        rqq2.cqaw = this.cpyl;
        rqq2.cqax = rqm.aad(this.cppj);
        rqq2.cqay = rqm.aad(this.cppi);
        rqq2.cqaz = new String[this.cpxx.size()];
        rqq2.cqba = new String[this.cpxx.size()];
        for (n = 0; n < this.cpxx.size(); ++n) {
            rqq2.cqaz[n] = ((rrq)this.cpxx.get(n)).xqg();
            rqq2.cqba[n] = ((rrq)this.cpxx.get(n)).getDisplayName();
        }
        rqq2.cqbb = new String[3];
        rqq2.cqbc = new String[3];
        rqq2.cqbd = new double[3];
        for (n = 0; n < 3; ++n) {
            rqq2.cqbb[n] = rqm.aad(this.cpxw[n].xkq());
            rqq2.cqbc[n] = rqm.aad(this.cpxw[n].xkr());
            rqq2.cqbd[n] = this.cpxw[n].xkt();
        }
        return rqq2;
    }

    private static String aad(rrq rrq2) {
        return rrq2 == null ? null : rrq2.xqg();
    }

    public static List aaa(rqm rqm2, rqq rqq2, long l) {
        rrq rrq2;
        Object object;
        int n;
        ArrayList<rqe> arrayList = new ArrayList<rqe>();
        rqm2.reset();
        if (rqq2 == null) {
            return arrayList;
        }
        rqp rqp2 = rqm2.cpxv;
        int n2 = rqq2.cqaz == null ? 0 : rqq2.cqaz.length;
        for (n = 0; n < n2; ++n) {
            object = rqq2.cqba != null && n < rqq2.cqba.length ? rqq2.cqba[n] : "";
            rrq2 = rrq.aft(rqq2.cqaz[n], (String)object);
            if (rrq2 == null || rqm2.cpxx.contains(rrq2)) continue;
            rqm2.cpxx.add(rrq2);
        }
        rqm2.cppj = rqm2.cni(rqq2.cqax);
        rqm2.cppi = rqm2.cni(rqq2.cqay);
        for (n = 0; n < 3; ++n) {
            object = rqm2.cni(rqm.aaf(rqq2.cqbb, n));
            rrq2 = rqm2.cni(rqm.aaf(rqq2.cqbc, n));
            double d = rqq2.cqbd != null && n < rqq2.cqbd.length ? rqq2.cqbd[n] : 0.0;
            rqm2.cpxw[n].aaa((rrq)object, rrq2, rqm.aaa(d, 0.0, rqp2.xok(), 0.0));
        }
        double d = rqp2.xoe();
        double d2 = rqp2.xnx() ? rqp2.xnu() : d;
        rqm2.cpye = rqm.aaa(rqq2.cqas, 0.0, d2, d);
        rqm2.cpyf = rqm.aaa(rqq2.cqat, 0.0, rqm2.cpye, rqm2.cpye);
        rqm2.cpyg = rqq2.cqau & 7;
        rqm2.cpyj = Math.max(0L, rqq2.cqav);
        rqm2.cpyl = rqq2.cqaw;
        rqm2.cpyo = rqq2.cqar >= 0 && rqq2.cqar <= 3 ? rqq2.cqar : 0;
        rqm2.cpyd = Math.max(0L, Math.min(rqq2.cqao, rqp2.xoa()));
        switch (rqq2.cqal) {
            case 1: 
            case 2: 
            case 3: {
                if (l - rqq2.cqaq > rqp2.xoq()) {
                    arrayList.add(new rqe(11, -1, rqm2.cppi, rqm2.cppj));
                    rqm2.cpyo = 3;
                    rqm2.xmx();
                    rqm2.lrz = 0;
                    break;
                }
                rqm2.lrz = rqq2.cqal;
                rqm2.cpya = Math.max(0L, rqq2.cqam);
                rqm2.cpyb = Math.max(0L, rqp2.xop());
                if (rqq2.cqal == 1) break;
                rqm2.aiu(null);
                break;
            }
            case 4: {
                rqm2.lrz = 4;
                rqm2.cpyc = rqq2.cqap;
                break;
            }
            default: {
                rqm2.lrz = 0;
            }
        }
        return arrayList;
    }

    private static String aaf(String[] stringArray, int n) {
        return stringArray != null && n < stringArray.length ? stringArray[n] : null;
    }

    private static double aaa(double d, double d2, double d3, double d4) {
        if (Double.isNaN(d)) {
            return d4;
        }
        return Math.max(d2, Math.min(d3, d));
    }

    private rrq cni(String string) {
        if (string == null) {
            return null;
        }
        for (rrq rrq2 : this.cpxx) {
            if (!rrq2.xqg().equals(string)) continue;
            return rrq2;
        }
        rrq rrq3 = rrq.aft(string, "");
        if (rrq3 != null) {
            this.cpxx.add(rrq3);
        }
        return rrq3;
    }

    public static String eww(int n) {
        switch (n) {
            case 0: {
                return "IDLE";
            }
            case 1: {
                return "PREP";
            }
            case 2: {
                return "BATTLE";
            }
            case 3: {
                return "OVERTIME";
            }
            case 4: {
                return "PROTECTED";
            }
        }
        return "UNKNOWN(" + n + ")";
    }

    public static String fiy(int n) {
        switch (n) {
            case 0: {
                return "NONE";
            }
            case 1: {
                return "CONQUERED";
            }
            case 2: {
                return "DEFENDED";
            }
            case 3: {
                return "VOIDED";
            }
        }
        return "UNKNOWN(" + n + ")";
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(rqm.eww(this.lrz)).append(" left=").append(this.xmz()).append("ms");
        if (this.cpyb > 0L) {
            stringBuilder.append(" regroup=").append(this.cpyb).append("ms");
        }
        if (this.lrz == 4) {
            stringBuilder.append(" protectedUntil=").append(this.cpyc);
        }
        stringBuilder.append(" stability=").append(this.cpye).append(" min=").append(this.cpyf).append(" taken=").append(this.cpyg).append(" rate=").append(this.xnl()).append(" drainer=").append(this.cpym).append(" owner=").append(this.cppj).append(" declarer=").append(this.cppi).append(" overtimeUsed=").append(this.cpyd).append("ms last=").append(rqm.fiy(this.cpyo));
        for (int i = 0; i < 3; ++i) {
            stringBuilder.append(" altar").append(i).append("[").append(this.cpxw[i]).append("]");
        }
        stringBuilder.append(" sides=").append(this.cpxx);
        return stringBuilder.toString();
    }
}

