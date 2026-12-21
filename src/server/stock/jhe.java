// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class jhe {
    public int ResourceType = 0;
    public lfh[] jzF = null;

    public lfh iI(float f2) {
        assert (this.jzF != null);
        float f3 = 0.0f;
        int n2 = this.jzF.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!((f3 += this.jzF[i2].Probability) >= f2)) continue;
            return this.jzF[i2];
        }
        return null;
    }

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        assert (this.jzF != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceHarvestingInfo: Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' HarvestingItemCount=");
        stringBuilder.append(this.jzF.length);
        return stringBuilder.toString();
    }
}

