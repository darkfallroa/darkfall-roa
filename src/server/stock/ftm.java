// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;

public class ftm {
    public int ResourceType = 0;
    public List gUh = null;

    public String getResourceName() {
        return hsj.bvJ().getName(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFChestInventoryInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

