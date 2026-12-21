// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.util.SFGamelogicInfo;

public class deq {
    public int ResourceType = 0;
    public Map vjm = ner.rzk();

    public ddx aac(String string, float f) {
        ddx[] ddxArray = (ddx[])this.vjm.get(string);
        assert (ddxArray != null);
        float f2 = 0.0f;
        int n = ddxArray.length;
        for (int i = 0; i < n; ++i) {
            if (!((f2 += ddxArray[i].Probability) >= f)) continue;
            return ddxArray[i];
        }
        return null;
    }

    public final String igu() {
        return SFGamelogicInfo.sby().dww(this.ResourceType);
    }

    public String toString() {
        assert (this.vjm != null);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFResourceHarvestingInfo: Resource='");
        stringBuilder.append(this.igu());
        stringBuilder.append("' HarvestingItem Area Count=");
        stringBuilder.append(this.vjm.size());
        return stringBuilder.toString();
    }
}

