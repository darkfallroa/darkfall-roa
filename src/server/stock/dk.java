// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dk
extends lqh {
    public int ResourceType = 0;

    public final String getResourceName() {
        return this.io(this.ResourceType);
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFilterRuleSingle: Resource='");
        stringBuilder.append(this.getResourceName());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

