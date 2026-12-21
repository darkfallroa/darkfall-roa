// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dmy {
    public static final int xps = 1;
    public static final int xpt = 2;
    public static final int xpu = 3;
    private static final String[] xpv = new String[]{"Undefined ResistanceInfoName", "Resistance Duration", "Resistance Equal", "Resistance Magnitude"};
    public int xpw = 0;
    public int AttributeType = 0;
    public float gnw = 0.0f;
    public float hbl = 0.0f;

    public static int arg(String string) {
        if (string == null) {
            return -1;
        }
        int n = xpv.length;
        for (int i = 0; i < n; ++i) {
            if (!xpv[i].equalsIgnoreCase(string)) continue;
            return i;
        }
        return -1;
    }

    public String izr() {
        if (this.xpw < 0 || this.xpw >= xpv.length) {
            return null;
        }
        return xpv[this.xpw];
    }
}

