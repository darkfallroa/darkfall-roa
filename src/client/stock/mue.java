// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.crafting.SFFilterRule;
import spenefett.util.SFGamelogicInfo;

public class mue
extends SFFilterRule {
    public int[] ResourceTypes = null;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFilterRuleMulti: Resources=[");
        int n = this.ResourceTypes.length;
        for (int i = 0; i < n; ++i) {
            if (i > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(SFGamelogicInfo.sby().dww(this.ResourceTypes[i]));
            stringBuilder.append("'");
        }
        stringBuilder.append("] ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

