// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.util.SFGamelogicInfo;

public class ddk {
    public int ResourceType = 0;
    public double tvt = 0.0;
    public double tvu = 0.0;
    public List tvv = null;
    public String tvw = "";

    public String getResourceName() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFChestInventoryInfo: ResourceType='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

