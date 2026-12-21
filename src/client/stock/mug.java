// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.tools.crafting.SFFilterRule;

public class mug
extends SFFilterRule {
    public int ResourceType = 0;

    public final String rqh() {
        return this.duy(this.ResourceType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFilterRuleSingle: Resource='");
        stringBuilder.append(this.rqh());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

