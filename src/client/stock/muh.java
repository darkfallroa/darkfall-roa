// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class muh
extends muj {
    public int AttributeType = 0;

    @Override
    public boolean duw(int n) {
        return this.AttributeType == n;
    }

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    @Override
    public String ccy() {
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

