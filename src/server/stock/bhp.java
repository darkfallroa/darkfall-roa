// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bhp {
    private int csD = -1;
    private String csE = null;
    private String csF = null;
    private byte csG = (byte)-1;
    private String csH = null;

    public bhp(int n2, String string, byte by2, String string2) {
        this(n2, string, null, by2, string2);
    }

    public bhp(int n2, String string, String string2, byte by2, String string3) {
        this.csD = n2;
        this.csE = string;
        this.csF = string2;
        this.csG = by2;
        this.csH = string3;
    }

    public int getLineNumber() {
        return this.csD;
    }

    public int Mj() {
        return this.csG;
    }

    public String Mk() {
        return this.csE;
    }

    public String Ml() {
        return this.csF;
    }

    public String Mm() {
        return this.csH;
    }

    public String Mn() {
        if (this.csD < 10) {
            return "000" + this.csD;
        }
        if (this.csD < 100) {
            return "00" + this.csD;
        }
        if (this.csD < 1000) {
            return "0" + this.csD;
        }
        return "" + this.csD;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLogItem: ");
        stringBuilder.append(this.csE);
        stringBuilder.append(" ");
        stringBuilder.append(this.csF);
        stringBuilder.append(" ");
        stringBuilder.append("(");
        stringBuilder.append(dkh.etx[this.csG]);
        stringBuilder.append(")  ");
        stringBuilder.append(this.csH);
        return stringBuilder.toString();
    }
}

