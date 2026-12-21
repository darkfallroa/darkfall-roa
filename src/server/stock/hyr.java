// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class hyr {
    private static final int iFZ = -2;
    public final int aGI;
    public int wb = -2;
    final /* synthetic */ fui iGa;

    public hyr(fui fui2, int n2) {
        this.iGa = fui2;
        this.aGI = n2;
    }

    public void reset() {
        this.wb = -2;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(" EventType='");
        stringBuilder.append(this.iGa.dQ(this.aGI));
        stringBuilder.append("' TimeSliceNumber=");
        stringBuilder.append(this.wb);
        return stringBuilder.toString();
    }
}

