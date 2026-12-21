// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nsx
implements Comparable {
    private int bmxw;
    private int bvpb;
    private int bvpc;

    public int compareTo(Object object) {
        if (object instanceof nsx) {
            float f = ((nsx)object).swk();
            if ((float)this.bvpb < f) {
                return -1;
            }
            if ((float)this.bvpb > f) {
                return 1;
            }
            return 0;
        }
        throw new IllegalArgumentException("Argument isn't type SFMaterialRange!");
    }

    public int swj() {
        return this.bmxw;
    }

    public void eav(int n) {
        this.bmxw = n;
    }

    public int swk() {
        return this.bvpb;
    }

    public void eaw(int n) {
        this.bvpb = n;
    }

    public int swl() {
        return this.bvpc;
    }

    public void eax(int n) {
        this.bvpc = n;
    }
}

