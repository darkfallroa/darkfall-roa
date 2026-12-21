// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ld {
    public static final float ro = 0.25f;
    private String rp;
    private int rq = -1;
    private List rr = kvs.cgy();
    private List rs = kvs.cgy();
    private List rt = kvs.cgy();
    private int ru = -1;
    private int rv = -1;
    private int rw = -1;
    private int rx = -1;
    private int ry = -1;
    private int rz = -1;
    private int rA = -1;
    private int rB = -1;
    private int rC = -1;
    private int rD = -1;
    private boolean rE;
    private String rF = null;

    public void N(String string) {
        int n2 = this.a(string, true);
        this.rs.add(n2);
    }

    public void O(String string) {
        int n2 = this.a(string, true);
        this.rr.add(n2);
    }

    public void a(hjo hjo2) {
        this.rt.add(hjo2);
    }

    public String hn() {
        String string = hsj.bvJ().getName(this.rq);
        return string;
    }

    public int ho() {
        return this.rq;
    }

    public void ay(int n2) {
        this.rq = n2;
    }

    public String hp() {
        return this.rp;
    }

    public void P(String string) {
        this.rp = string;
    }

    private int Q(String string) {
        return this.a(string, true);
    }

    private int a(String string, boolean bl2) {
        int n2;
        if (string == null || string.equals("")) {
            if (!bl2) {
                return -1;
            }
            dkh.c(5, "SFStructureInfo", "getSpecialEffectType() Unknown EffectName: " + string);
            assert (false);
        }
        if ((n2 = lut.Q(string)) <= 0 && bl2) {
            dkh.c(5, "SFStructureInfo", "getSpecialEffectType() Unknown Effect: " + string);
            assert (false);
        }
        return n2;
    }

    public boolean hq() {
        return this.rE;
    }

    public void G(boolean bl2) {
        this.rE = bl2;
    }

    public List hr() {
        return this.rr;
    }

    public void h(List list) {
        this.rr = list;
    }

    public int hs() {
        return this.rz;
    }

    public void az(int n2) {
        this.rz = n2;
    }

    public int ht() {
        return this.ry;
    }

    public void aA(int n2) {
        this.ry = n2;
    }

    public int hu() {
        return this.rv;
    }

    public void aB(int n2) {
        this.rv = n2;
    }

    public int hv() {
        return this.ru;
    }

    public void aC(int n2) {
        this.ru = n2;
    }

    public List hw() {
        return this.rt;
    }

    public hjo aD(int n2) {
        for (hjo hjo2 : this.rt) {
            if (hjo2.DY() != n2) continue;
            return hjo2;
        }
        return null;
    }

    public void i(List list) {
        this.rt = list;
    }

    public int hx() {
        return this.rx;
    }

    public void aE(int n2) {
        this.rx = n2;
    }

    public int hy() {
        return this.rw;
    }

    public void aF(int n2) {
        this.rw = n2;
    }

    public int hz() {
        return this.rA;
    }

    public void aG(int n2) {
        this.rA = n2;
    }

    public int hA() {
        return this.rB;
    }

    public void aH(int n2) {
        this.rB = n2;
    }

    public int hB() {
        return this.rC;
    }

    public void aI(int n2) {
        this.rC = n2;
    }

    public int hC() {
        return this.rD;
    }

    public void aJ(int n2) {
        this.rD = n2;
    }

    public final String hD() {
        return this.rF;
    }

    public final void R(String string) {
        this.rF = string;
    }
}

