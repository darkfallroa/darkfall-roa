// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fkp {
    public final asb gfX;
    public final int[] gfY;

    public fkp(asb asb2, int[] nArray) {
        this.gfX = asb2;
        this.gfY = nArray;
    }

    public String toString() {
        assert (this.gfX != null);
        assert (this.gfY != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFWorkStationInfo: Key=[");
        stringBuilder.append(this.gfX);
        stringBuilder.append("] Roots=[");
        int n2 = this.gfY.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(hsj.bvJ().getName(this.gfY[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

