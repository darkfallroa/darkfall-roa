// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class jbs
extends iwc {
    public static final int juB = 1;
    public static final int juC = 2;
    public int juD = 0;
    public int AttributeType = 0;
    public SFGUID aau = null;

    jbs() {
        super(8197);
    }

    @Override
    public String toString() {
        String string = null;
        switch (this.juD) {
            case 1: {
                string = "Attribute Not Found";
                break;
            }
            case 2: {
                string = "Attribute Removed";
                break;
            }
            default: {
                string = "Unknown StatusType: " + this.juD;
            }
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(super.toString());
        stringBuilder.append(" Attribute='");
        stringBuilder.append(nc.bg(this.AttributeType));
        stringBuilder.append("' Status='");
        stringBuilder.append(string);
        stringBuilder.append("'");
        return stringBuilder.toString();
    }
}

