// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class muv {
    private int bnlc = -1;
    private String abvg = null;
    private String bnld = null;
    private byte bnle = (byte)-1;
    private String bnlf = null;

    public muv(int n, String string, byte by, String string2) {
        this(n, string, null, by, string2);
    }

    public muv(int n, String string, String string2, byte by, String string3) {
        this.bnlc = n;
        this.abvg = string;
        this.bnld = string2;
        this.bnle = by;
        this.bnlf = string3;
    }

    public int rqx() {
        return this.bnlc;
    }

    public int rqy() {
        return this.bnle;
    }

    public String rqz() {
        return this.abvg;
    }

    public String rra() {
        return this.bnld;
    }

    public String rrb() {
        return this.bnlf;
    }

    public String rrc() {
        if (this.bnlc < 10) {
            return "000" + this.bnlc;
        }
        if (this.bnlc < 100) {
            return "00" + this.bnlc;
        }
        if (this.bnlc < 1000) {
            return "0" + this.bnlc;
        }
        return "" + this.bnlc;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFLogItem: ");
        stringBuilder.append(this.abvg);
        stringBuilder.append(" ");
        stringBuilder.append(this.bnld);
        stringBuilder.append(" ");
        stringBuilder.append("(");
        stringBuilder.append(nhv.btjb[this.bnle]);
        stringBuilder.append(")  ");
        stringBuilder.append(this.bnlf);
        return stringBuilder.toString();
    }
}

