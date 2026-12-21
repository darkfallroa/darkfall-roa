// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ezu
extends lqh {
    public int[] ResourceTypes = null;

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFFilterRuleMulti: Resources=[");
        int n2 = this.ResourceTypes.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (i2 > 0) {
                stringBuilder.append(", ");
            }
            stringBuilder.append("'");
            stringBuilder.append(hsj.bvJ().getName(this.ResourceTypes[i2]));
            stringBuilder.append("'");
        }
        stringBuilder.append("] ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

