// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGamelogicInfo;

public class ddx {
    public int ResourceType = 0;
    public int gjm = 0;
    public float Probability = 0.0f;

    public final String ift() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFHarvestingItem: Resource='");
        stringBuilder.append(this.ift());
        stringBuilder.append("' Quantity=");
        stringBuilder.append(this.gjm);
        stringBuilder.append(" Probability=");
        stringBuilder.append(this.Probability);
        return stringBuilder.toString();
    }
}

