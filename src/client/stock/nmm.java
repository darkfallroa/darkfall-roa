// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public class nmm {
    public static final int budz = 65536;
    public static final int buea = 32768;
    public static final int bueb = Integer.MAX_VALUE;
    public static final int buec = Integer.MIN_VALUE;
    public static final int bued = 0x3FFFFFFF;
    public static final int buee = -1073741823;
    public int bann = 0;
    public int axxb = 0;
    public int buef = 0;

    public nmm() {
    }

    public nmm(SFVector3 sFVector3) {
        this.set(sFVector3);
    }

    public nmm(nmm nmm2) {
        this.bann = nmm2.bann;
        this.axxb = nmm2.axxb;
        this.buef = nmm2.buef;
    }

    public nmm(int n, int n2, int n3) {
        this.dlh(n);
        this.dli(n2);
        this.dxe(n3);
    }

    public boolean smk() {
        if (this.bann < -1073741823 || this.bann > 0x3FFFFFFF) {
            return false;
        }
        if (this.axxb < -1073741823 || this.axxb > 0x3FFFFFFF) {
            return false;
        }
        return this.buef >= -1073741823 && this.buef <= 0x3FFFFFFF;
    }

    public void dlh(int n) {
        this.bann = n;
    }

    public int qdc() {
        return this.bann;
    }

    public void dli(int n) {
        this.axxb = n;
    }

    public int qdd() {
        return this.axxb;
    }

    public void dxe(int n) {
        this.buef = n;
    }

    public int sfn() {
        return this.buef;
    }

    public void nullify() {
        this.buef = 0;
        this.axxb = 0;
        this.bann = 0;
    }

    public void aab(nmm nmm2) {
        this.bann = nmm2.qdc();
        this.axxb = nmm2.qdd();
        this.buef = nmm2.sfn();
    }

    public void set(SFVector3 sFVector3) {
        this.bann = (int)(65536.0f * sFVector3.x);
        this.axxb = (int)(65536.0f * sFVector3.y);
        this.buef = (int)(65536.0f * sFVector3.z);
    }

    public SFVector3 sml() {
        SFVector3 sFVector3 = new SFVector3();
        sFVector3.x = (float)this.bann / 65536.0f;
        sFVector3.y = (float)this.axxb / 65536.0f;
        sFVector3.z = (float)this.buef / 65536.0f;
        return sFVector3;
    }

    public void aac(nmm nmm2) {
        this.bann += nmm2.bann;
        this.axxb += nmm2.axxb;
        this.buef += nmm2.buef;
    }

    public void aad(nmm nmm2) {
        this.bann -= nmm2.bann;
        this.axxb -= nmm2.axxb;
        this.buef -= nmm2.buef;
    }

    public float length() {
        double d = this.bann;
        double d2 = this.axxb;
        double d3 = this.buef;
        double d4 = d * d + d2 * d2 + d3 * d3;
        return (float)(Math.sqrt(d4) / 65536.0);
    }

    public static final float aaa(nmm nmm2, nmm nmm3) {
        double d = nmm3.bann - nmm2.bann;
        double d2 = nmm3.axxb - nmm2.axxb;
        double d3 = nmm3.buef - nmm2.buef;
        double d4 = d * d + d2 * d2 + d3 * d3;
        return (float)(Math.sqrt(d4) / 65536.0);
    }

    public float smm() {
        double d = this.bann;
        double d2 = this.axxb;
        double d3 = this.buef;
        double d4 = d * d + d2 * d2 + d3 * d3;
        return (float)(d4 / 65536.0);
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (object == null) {
            return false;
        }
        if (this.getClass() != object.getClass()) {
            return false;
        }
        nmm nmm2 = (nmm)object;
        if (this.bann != nmm2.bann) {
            return false;
        }
        if (this.axxb != nmm2.axxb) {
            return false;
        }
        return this.buef == nmm2.buef;
    }

    public nmm smn() {
        nmm nmm2 = new nmm();
        nmm2.bann = this.bann;
        nmm2.axxb = this.axxb;
        nmm2.buef = this.buef;
        return nmm2;
    }

    public void aae(nmm nmm2) {
        this.bann = nmm2.bann;
        this.axxb = nmm2.axxb;
        this.buef = nmm2.buef;
    }

    public String toString() {
        return "[" + this.bann + "," + this.axxb + "," + this.buef + "]";
    }

    public boolean isZero() {
        return this.bann == 0 && this.axxb == 0 && this.buef == 0;
    }

    public void setZero() {
        this.buef = 0;
        this.axxb = 0;
        this.bann = 0;
    }
}

