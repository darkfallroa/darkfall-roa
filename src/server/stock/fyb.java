// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fyb {
    public int AttributeType = 0;
    public boolean gZl = true;
    public float gZm = 0.0f;
    public float gZn = 0.0f;
    public float gZo = 0.0f;
    public float gZp = 0.0f;

    public final String getAttributeName() {
        if (this.AttributeType == 0) {
            return "Protections";
        }
        return nc.bg(this.AttributeType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeModificationRule: AttributeName='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' ModificationAddition=");
        stringBuilder.append(this.gZl);
        stringBuilder.append(" MaxLevel_0=");
        stringBuilder.append(this.gZm);
        stringBuilder.append(" MaxLevel_100=");
        stringBuilder.append(this.gZn);
        stringBuilder.append(" MinLevel_0=");
        stringBuilder.append(this.gZo);
        stringBuilder.append(" MinLevel_100=");
        stringBuilder.append(this.gZp);
        return stringBuilder.toString();
    }
}

