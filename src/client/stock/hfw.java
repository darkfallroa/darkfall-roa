// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.attribute.SFAttributeTypes;
import spenefett.util.SFGUID;

public class hfw
extends hfu {
    public static final int akmw = 1;
    public static final int akmx = 2;
    public int akmy = 0;
    public int AttributeType = 0;
    public SFGUID nla = null;

    hfw() {
        super(8197);
    }

    @Override
    public String toString() {
        Object object = null;
        switch (this.akmy) {
            case 1: {
                object = "Attribute Not Found";
                break;
            }
            case 2: {
                object = "Attribute Removed";
                break;
            }
            default: {
                object = "Unknown StatusType: " + this.akmy;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Attribute='");
        stringBuilder.append(SFAttributeTypes.adx(this.AttributeType));
        stringBuilder.append("' Status='");
        stringBuilder.append((String)object);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

