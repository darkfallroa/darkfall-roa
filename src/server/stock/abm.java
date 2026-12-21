// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class abm {
    public int AttributeType = 0;
    public float ado = 0.0f;

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeAlteration: AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' MagnitudeFraction=");
        stringBuilder.append(this.ado);
        return stringBuilder.toString();
    }
}

