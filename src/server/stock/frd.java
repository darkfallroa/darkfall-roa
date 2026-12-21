// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;

public abstract class frd
extends hwv {
    protected dux ResourceTree = hsj.bvJ();
    protected fve gPB = new fve();
    protected dux Xl = hsj.bvK();

    public frd(ahr ahr2) {
        super(ahr2);
    }

    protected final List jv(String string) {
        assert (string != null);
        ArrayList arrayList = kvs.cgy();
        StringTokenizer stringTokenizer = new StringTokenizer(string.trim(), ";");
        String string2 = null;
        ft ft2 = null;
        while (stringTokenizer.hasMoreTokens()) {
            String string3 = stringTokenizer.nextToken().trim();
            ft2 = new ft();
            int n2 = string3.indexOf(58);
            if (n2 < 0) {
                string2 = string3;
                ft2.jW = 0;
            } else {
                string2 = string3.substring(0, n2).trim();
                String string4 = string3.substring(n2 + 1, string3.length()).trim();
                if ((n2 = string4.indexOf(58)) < 0) {
                    if (string4.equalsIgnoreCase("true") || string4.equalsIgnoreCase("false")) {
                        ft2.jX = Boolean.parseBoolean(string4);
                    } else {
                        ft2.jW = this.gO(string4);
                    }
                } else {
                    String string5 = string4.substring(0, n2);
                    ft2.jW = this.gO(string5);
                    String string6 = string4.substring(n2 + 1, string4.length());
                    ft2.jX = Boolean.parseBoolean(string6);
                }
            }
            if (string2.startsWith("*")) {
                string2 = string2.replace("*", "");
                if (ft2.jW > 0) {
                    this.gPB.b(string2, ft2.jW, arrayList);
                    continue;
                }
                this.gPB.a(string2, arrayList);
                continue;
            }
            ft2.ResourceType = this.ResourceTree.getType(string2);
            if (ft2.ResourceType <= 0) {
                dkh.c(5, "SFChatProxyUtil", "createEquipmentItems() ResourceName '" + string2 + "' is invalid.");
                continue;
            }
            this.gPB.a(ft2.ResourceType, ft2.jW, ft2.jX, (List)arrayList);
        }
        return arrayList;
    }

    private int gO(String string) {
        try {
            int n2 = Integer.parseInt(string);
            if (n2 < 0) {
                dkh.c(5, "SFChatProxyUtil", "parseQuantityString() QuantityString '" + string + "' is invalid.");
                return 0;
            }
            return n2;
        }
        catch (NumberFormatException numberFormatException) {
            dkh.c(5, "SFChatProxyUtil", "parseQuantityString() " + numberFormatException);
            return 0;
        }
    }
}

