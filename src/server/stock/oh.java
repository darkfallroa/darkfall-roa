// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class oh {
    private int JK = 0;
    private int JL = 0;

    public int ll() {
        return this.JK;
    }

    public void bC(int n2) {
        this.JK = n2;
    }

    public int lm() {
        return this.JL;
    }

    public void bD(int n2) {
        this.JL = n2;
    }

    public oh ln() {
        oh oh2 = new oh();
        oh2.bC(this.JK);
        oh2.bD(this.JL);
        return oh2;
    }

    public boolean equals(Object object) {
        if (object instanceof oh) {
            oh oh2 = (oh)object;
            return this.JK == oh2.ll() && this.JL == oh2.lm();
        }
        return false;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFStateChange: Mode='");
        stringBuilder.append(bwm.jL(this.JK));
        stringBuilder.append("' NewModeValue='");
        stringBuilder.append(bwm.N(this.JK, this.JL));
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

