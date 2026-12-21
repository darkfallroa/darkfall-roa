// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eu {
    public int ResourceType = 0;
    public int[] hW = null;

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String N(int n2) {
        return lut.N(n2);
    }

    public String toString() {
        assert (this.ResourceType > 0);
        assert (this.hW != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(this.getClass().getSimpleName());
        stringBuilder.append(": Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' SpecialEffects=[");
        int n2 = this.hW.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(this.N(this.hW[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

