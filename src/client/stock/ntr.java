// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ntr
implements Comparable {
    private String Filename;
    private int bvrf = 0;

    public ntr(String string, int n) {
        this.Filename = string;
        this.bvrf = n;
    }

    public String lfj() {
        return this.Filename;
    }

    public void avo(String string) {
        this.Filename = string;
    }

    public int sxa() {
        return this.bvrf;
    }

    public void ebc(int n) {
        this.bvrf = n;
    }

    public int compareTo(Object object) {
        assert (object instanceof ntr);
        ntr ntr2 = (ntr)object;
        if (this.bvrf < ntr2.bvrf) {
            return -1;
        }
        if (this.bvrf > ntr2.bvrf) {
            return 1;
        }
        return 0;
    }
}

