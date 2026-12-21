// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class muo {
    public static final int bnko = 1;
    public static final int bnkp = 2;
    public static final int bnkq = 3;
    private int bnkr = 0;
    private String bnks = null;
    private String bnkt = "";
    private String bnku = "";
    private muo bnkv = null;

    public int rqq() {
        return this.bnkr;
    }

    public void dvd(int n) {
        this.bnkr = n;
    }

    public String rqr() {
        return this.bnks;
    }

    public void bnj(String string) {
        this.bnks = string;
    }

    public String rqs() {
        return this.bnkt;
    }

    public void bnk(String string) {
        this.bnkt = string;
    }

    public String rqt() {
        return this.bnku;
    }

    public void bnl(String string) {
        this.bnku = string;
    }

    public muo rqu() {
        return this.bnkv;
    }

    public void aac(muo muo2) {
        this.bnkv = muo2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFunctionTerm: TermName='");
        stringBuilder.append(this.bnks);
        stringBuilder.append("' CodeString='");
        stringBuilder.append(this.bnkt);
        stringBuilder.append("' DebugString='");
        stringBuilder.append(this.bnku);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

