// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fft
implements Comparable {
    private int fpM;
    private int gbi;
    private int gbj;

    public int compareTo(Object object) {
        if (object instanceof fft) {
            float f2 = ((fft)object).aOs();
            if ((float)this.gbi < f2) {
                return -1;
            }
            if ((float)this.gbi > f2) {
                return 1;
            }
            return 0;
        }
        throw new IllegalArgumentException("Argument isn't type SFMaterialRange!");
    }

    public int aOr() {
        return this.fpM;
    }

    public void sW(int n2) {
        this.fpM = n2;
    }

    public int aOs() {
        return this.gbi;
    }

    public void sX(int n2) {
        this.gbi = n2;
    }

    public int aOt() {
        return this.gbj;
    }

    public void sY(int n2) {
        this.gbj = n2;
    }
}

