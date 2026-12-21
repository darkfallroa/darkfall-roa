// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class auy {
    private static final int grl = -2;
    public final int grm;
    public int gli = -2;
    final /* synthetic */ auw grn;

    public auy(auw auw2, int n) {
        this.grn = auw2;
        this.grm = n;
    }

    public void reset() {
        this.gli = -2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" EventType='");
        stringBuilder.append(this.grn.amb(this.grm));
        stringBuilder.append("' TimeSliceNumber=");
        stringBuilder.append(this.gli);
        return stringBuilder.toString();
    }
}

