// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class wk
implements Comparable {
    private int dG;
    private String Vp;
    private boolean Vq;

    public boolean oM() {
        return this.Vq;
    }

    public void ae(boolean bl2) {
        this.Vq = bl2;
    }

    public int getIndex() {
        return this.dG;
    }

    public void setIndex(int n2) {
        this.dG = n2;
    }

    public String getType() {
        return this.Vp;
    }

    public void setType(String string) {
        this.Vp = string;
    }

    public int compareTo(Object object) {
        assert (object instanceof wk);
        wk wk2 = (wk)object;
        if (this.dG < wk2.dG) {
            return -1;
        }
        if (this.dG > wk2.dG) {
            return 1;
        }
        return 0;
    }
}

