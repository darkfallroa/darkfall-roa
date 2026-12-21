// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lqo
extends eu {
    public int AttributeType = 0;

    public String getAttributeName() {
        return nc.bg(this.AttributeType);
    }

    @Override
    public String toString() {
        assert (this.AttributeType > 0);
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append("Attribute='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

