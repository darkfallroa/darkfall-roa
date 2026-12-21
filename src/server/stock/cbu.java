// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cbu
extends fua {
    public int AttributeType = 0;

    @Override
    public boolean kP(int n2) {
        return this.AttributeType == n2;
    }

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    @Override
    public String getPropertyName() {
        return this.getAttributeName();
    }

    @Override
    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFRuleForAttribute: AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' ");
        stringBuilder.append(super.toString());
        return stringBuilder.toString();
    }
}

