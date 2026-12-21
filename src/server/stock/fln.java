// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class fln {
    public final int[] ggS;
    public final int[] ggT;
    public final boolean fXI;
    public final boolean fXJ;

    public fln(int[] nArray, int[] nArray2, boolean bl2, boolean bl3) {
        this.ggS = nArray2;
        this.ggT = nArray;
        this.fXI = bl2;
        this.fXJ = bl3;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWiretapParams: ServerAttributeTypes=[");
        int n2 = this.ggT.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(nc.bg(this.ggT[i2]));
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

