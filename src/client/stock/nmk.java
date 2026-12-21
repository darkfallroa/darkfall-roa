// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;

public class nmk
implements Serializable {
    private int bucf = 0;
    private int bucg = 0;
    private int buch = 0;

    public nmk(int n, int n2) {
        this.bucf = n;
        this.bucg = n2;
    }

    public nmk(int n, int n2, int n3) {
        this.bucf = n;
        this.bucg = n2;
        this.buch = n3;
    }

    public int smh() {
        return this.bucf;
    }

    public int smi() {
        return this.bucg;
    }

    public int smj() {
        return this.buch;
    }

    public int qrp() {
        int n = this.bucf * 26;
        int n2 = this.bucg * 18;
        return n | n2 & 0xFF0000;
    }

    public boolean equals(Object object) {
        nmk nmk2;
        return object instanceof nmk && (nmk2 = (nmk)object).smh() == this.bucf && nmk2.smi() == this.bucg && nmk2.smj() == this.buch;
    }

    public boolean aab(nmk nmk2) {
        if (nmk2.smh() > this.bucf) {
            return true;
        }
        if (nmk2.smh() == this.bucf) {
            if (nmk2.smi() > this.bucg) {
                return true;
            }
            if (nmk2.smi() == this.bucg && nmk2.smj() >= this.buch) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "Version [" + Integer.toString(this.bucf) + "," + Integer.toString(this.bucg) + "," + Integer.toString(this.buch) + "]";
    }
}

