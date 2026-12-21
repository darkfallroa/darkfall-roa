// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;

public class hhc
implements Serializable {
    private int hXu = 0;
    private int hXv = 0;
    private int hXw = 0;

    public hhc(int n2, int n3) {
        this.hXu = n2;
        this.hXv = n3;
    }

    public hhc(int n2, int n3, int n4) {
        this.hXu = n2;
        this.hXv = n3;
        this.hXw = n4;
    }

    public int getMajor() {
        return this.hXu;
    }

    public int getMinor() {
        return this.hXv;
    }

    public int bpP() {
        return this.hXw;
    }

    public int getVersion() {
        int n2 = this.hXu * 26;
        int n3 = this.hXv * 18;
        return n2 | n3 & 0xFF0000;
    }

    public boolean equals(Object object) {
        hhc hhc2;
        return object instanceof hhc && (hhc2 = (hhc)object).getMajor() == this.hXu && hhc2.getMinor() == this.hXv && hhc2.bpP() == this.hXw;
    }

    public boolean b(hhc hhc2) {
        if (hhc2.getMajor() > this.hXu) {
            return true;
        }
        if (hhc2.getMajor() == this.hXu) {
            if (hhc2.getMinor() > this.hXv) {
                return true;
            }
            if (hhc2.getMinor() == this.hXv && hhc2.bpP() >= this.hXw) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Version [" + Integer.toString(this.hXu) + "," + Integer.toString(this.hXv) + "," + Integer.toString(this.hXw) + "]";
    }
}

