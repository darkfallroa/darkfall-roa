// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class mvv {
    public final int bntn;
    public final int bnto;

    public mvv(int n, int n2) {
        this.bntn = n;
        this.bnto = n2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPatternMatch: Start=");
        stringBuilder.append(this.bntn);
        stringBuilder.append(" End=");
        stringBuilder.append(this.bnto);
        return stringBuilder.toString();
    }
}

