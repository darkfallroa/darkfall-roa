// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Locale;

public final class rhv {
    private rhv() {
    }

    public static String aaa(rig[] rigArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (int i = 0; rigArray != null && i < rigArray.length; ++i) {
            if (i > 0) {
                stringBuilder.append("; ");
            }
            stringBuilder.append(pzm.cclh[i]).append(' ').append(rigArray[i] != null ? rid.aaa(rigArray[i], 4) : "n/a");
        }
        return stringBuilder.toString();
    }

    public static String aaa(String string, boolean bl, boolean bl2, rhu rhu2, String string2, long l, boolean bl3, rig[] rigArray, long l2) {
        StringBuilder stringBuilder = new StringBuilder("clantasks: '").append(string).append("' ");
        if (!bl) {
            stringBuilder.append("[Capital switched off in clantasks.xml] ");
        }
        if (!bl2) {
            stringBuilder.append("[clan_capital table unavailable, run the #840 DDL] ");
        }
        if (rhu2 == null || rhu2.cmxl == null) {
            stringBuilder.append("has no Capital (daily kills roll world-wide)");
            if (rhu2 != null && rhu2.cmxm > 0L) {
                stringBuilder.append(", cleared ").append(pzo.acp(rhu2.cmxm));
            }
        } else {
            stringBuilder.append("Capital ").append(string2 != null ? "'" + string2 + "'" : String.valueOf(rhu2.cmxl) + " (NOT in its holding list: rolls world-wide)");
            stringBuilder.append(", set ").append(rhu2.cmxm > 0L ? pzo.acp(rhu2.cmxm) : "(cooldown reset)");
            if (bl3) {
                stringBuilder.append(", applies from the next daily roll");
            }
        }
        stringBuilder.append((String)(l > l2 ? ", changeable from " + pzo.acp(l) : ", changeable now"));
        if (rigArray != null) {
            stringBuilder.append(" | ").append(rhv.aaa(rigArray));
        }
        return stringBuilder.toString();
    }

    public static String aaa(String string, float f, float f2, float f3, rig[] rigArray) {
        return String.format(Locale.ROOT, "clantasks: capitalpreview %s (%.0f, %.0f) radius %.0f m | ", string, Float.valueOf(f), Float.valueOf(f2), Float.valueOf(f3)) + rhv.aaa(rigArray);
    }

    public static String aal(int n, List list) {
        StringBuilder stringBuilder = new StringBuilder("clantasks: capitalsweep ").append(n).append(" holdings, ").append(list.size()).append(" with a world-wide daily tier");
        for (int i = 0; i < list.size(); ++i) {
            stringBuilder.append(i == 0 ? ": " : "; ").append((String)list.get(i));
        }
        return stringBuilder.toString();
    }

    public static float[] cjr(String string) {
        if (string == null) {
            return null;
        }
        String[] stringArray = string.trim().split("\\s*,\\s*");
        if (stringArray.length != 2) {
            return null;
        }
        try {
            return new float[]{Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1])};
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
    }
}

