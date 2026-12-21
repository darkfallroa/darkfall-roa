// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class aat {
    public int dG = 0;
    public int[] acy = null;

    public boolean rk() {
        return this.acy.length == 1 && this.acy[0] == 5;
    }

    public boolean equals(Object object) {
        if (object instanceof aat) {
            aat aat2 = (aat)object;
            if (aat2.dG == this.dG && aat2.acy.length == this.acy.length) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        assert (this.dG >= 0);
        assert (this.acy != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index='");
        stringBuilder.append(this.dG);
        stringBuilder.append(" KeyTypes=[");
        int n2 = this.acy.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append(awq.gk(this.acy[i2]));
        }
        stringBuilder.append("]");
        return stringBuilder.toString();
    }
}

