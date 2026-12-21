// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class boo {
    public static final int cIR = 1;
    public static final int cIS = 2;
    public static final int cIT = 3;
    private int cIU = 0;
    private String cIV = null;
    private String cIW = "";
    private String cIX = "";
    private boo cIY = null;

    public int Ub() {
        return this.cIU;
    }

    public void iJ(int n2) {
        this.cIU = n2;
    }

    public String Uc() {
        return this.cIV;
    }

    public void eg(String string) {
        this.cIV = string;
    }

    public String Ud() {
        return this.cIW;
    }

    public void eh(String string) {
        this.cIW = string;
    }

    public String Ue() {
        return this.cIX;
    }

    public void ei(String string) {
        this.cIX = string;
    }

    public boo Uf() {
        return this.cIY;
    }

    public void a(boo boo2) {
        this.cIY = boo2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFunctionTerm: TermName='");
        stringBuilder.append(this.cIV);
        stringBuilder.append("' CodeString='");
        stringBuilder.append(this.cIW);
        stringBuilder.append("' DebugString='");
        stringBuilder.append(this.cIX);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

