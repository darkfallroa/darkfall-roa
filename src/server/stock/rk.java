// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class rk
implements Comparable {
    private String Filename;
    private int LY = 0;

    public rk(String string, int n2) {
        this.Filename = string;
        this.LY = n2;
    }

    public String ms() {
        return this.Filename;
    }

    public void aL(String string) {
        this.Filename = string;
    }

    public int mt() {
        return this.LY;
    }

    public void bN(int n2) {
        this.LY = n2;
    }

    public int compareTo(Object object) {
        assert (object instanceof rk);
        rk rk2 = (rk)object;
        if (this.LY < rk2.LY) {
            return -1;
        }
        if (this.LY > rk2.LY) {
            return 1;
        }
        return 0;
    }
}

