// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hrj {
    public final int amQ;
    public final int ivy;

    public hrj(int n2, int n3) {
        this.amQ = n2;
        this.ivy = n3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFPatternMatch: Start=");
        stringBuilder.append(this.amQ);
        stringBuilder.append(" End=");
        stringBuilder.append(this.ivy);
        return stringBuilder.toString();
    }
}

