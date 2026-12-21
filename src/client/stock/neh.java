// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;

public class neh {
    public int AttributeType = 0;
    public float bopc = 0.0f;

    public String getAttributeName() {
        return SFAttributeTypes.adx(this.AttributeType);
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("SFAttributeAlteration: AttributeType='");
        stringBuilder.append(this.getAttributeName());
        stringBuilder.append("' MagnitudeFraction=");
        stringBuilder.append(this.bopc);
        return stringBuilder.toString();
    }
}

