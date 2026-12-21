// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lfh {
    public int ResourceType = 0;
    public int jW = 0;
    public float Probability = 0.0f;

    public final String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFHarvestingItem: Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.jW);
        stringBuilder.append(" Probability=");
        stringBuilder.append(this.Probability);
        return stringBuilder.toString();
    }
}

