// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

public final class rpt {
    public static final int cpoc = 0;
    public static final int cpod = 1;
    private rrq cpoe;
    private rrq cpof;
    private rrq cpog;
    private double axqz;
    private boolean qzs;
    private boolean cpoh;

    public int aaa(double d, LinkedHashMap linkedHashMap, rrq rrq2, rrt rrt2, rqp rqp2) {
        rrq rrq3;
        int n;
        boolean bl;
        this.qzs = false;
        this.cpoh = false;
        rrt rrt3 = rrt2 == null ? rrt.cqjb : rrt2;
        double d2 = d > 0.0 ? d : 0.0;
        int n2 = 0;
        ArrayList<rrq> arrayList = new ArrayList<rrq>(4);
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>(4);
        if (linkedHashMap != null) {
            for (Map.Entry entry : linkedHashMap.entrySet()) {
                rrq rrq4 = (rrq)entry.getKey();
                Integer n3 = (Integer)entry.getValue();
                if (rrq4 == null || n3 == null || n3 <= 0 || rrq2 != null && !rrq4.equals(rrq2) && rrt3.areAllied(rrq4, rrq2) || this.cpoe != null && !rrq4.equals(this.cpoe) && rrt3.areAllied(rrq4, this.cpoe)) continue;
                if (rrq4.equals(this.cpoe)) {
                    n2 = n3;
                    continue;
                }
                arrayList.add(rrq4);
                arrayList2.add(n3);
            }
        }
        boolean bl2 = bl = n2 > 0;
        if (arrayList.isEmpty()) {
            if (bl && this.cpof != null) {
                this.axqz -= rqp2.fja(n2) * d2;
                if (this.axqz <= 0.0) {
                    this.axqz = 0.0;
                    this.cpof = null;
                }
            }
            return 0;
        }
        if (bl) {
            this.qzs = true;
            return 0;
        }
        for (n = 0; n < arrayList.size(); ++n) {
            for (int i = n + 1; i < arrayList.size(); ++i) {
                if (rrt3.areAllied((rrq)arrayList.get(n), (rrq)arrayList.get(i))) continue;
                this.qzs = true;
                return 0;
            }
        }
        int n4 = n = this.cpof == null ? -1 : arrayList.indexOf(this.cpof);
        if (n < 0) {
            n = 0;
            for (int i = 1; i < arrayList.size(); ++i) {
                if ((Integer)arrayList2.get(i) <= (Integer)arrayList2.get(n)) continue;
                n = i;
            }
        }
        if (!(rrq3 = (rrq)arrayList.get(n)).equals(this.cpof)) {
            this.cpof = rrq3;
            this.axqz = 0.0;
        }
        this.axqz += rqp2.fja((Integer)arrayList2.get(n)) * d2;
        this.cpoh = true;
        if (this.axqz >= rqp2.xok()) {
            this.cpog = this.cpoe;
            this.cpoe = this.cpof;
            this.cpof = null;
            this.axqz = 0.0;
            return 1;
        }
        return 0;
    }

    public rrq xkq() {
        return this.cpoe;
    }

    public rrq xkr() {
        return this.cpof;
    }

    public rrq xks() {
        return this.cpog;
    }

    public double xkt() {
        return this.axqz;
    }

    public boolean gyj() {
        return this.qzs;
    }

    public boolean xku() {
        return this.cpoh;
    }

    public void aac(rrq rrq2) {
        this.cpoe = rrq2;
        this.cpof = null;
        this.axqz = 0.0;
        this.qzs = false;
        this.cpoh = false;
    }

    public void xkv() {
        this.aac(null);
    }

    public void aaa(rrq rrq2, rrq rrq3, double d) {
        this.cpoe = rrq2;
        this.cpof = rrq3;
        double d2 = this.axqz = d > 0.0 ? d : 0.0;
        if (this.cpof == null || this.cpof.equals(this.cpoe)) {
            this.cpof = null;
            this.axqz = 0.0;
        }
        this.qzs = false;
        this.cpoh = false;
    }

    public String toString() {
        return "holder=" + String.valueOf(this.cpoe) + " challenger=" + String.valueOf(this.cpof) + " progress=" + this.axqz + (this.qzs ? " CONTESTED" : "") + (this.cpoh ? " rising" : "");
    }
}

