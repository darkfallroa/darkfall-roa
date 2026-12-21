// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import java.util.UUID;

public final class rcw {
    private static final String[] clkh = new String[]{"r_Title Scroll", "r_ut_Title Scroll", "r_Item Skin Scroll", "r_ut_Item Skin Scroll", "r_Spell Skin Scroll", "r_ut_Spell Skin Scroll", "r_Emote Scroll", "r_ut_Emote Scroll", "r_Mount Skin Scroll", "r_ut_Mount Skin Scroll"};
    private static final Set cqnn = new HashSet<String>(Arrays.asList("r_Spell Skin Scroll", "r_ut_Spell Skin Scroll", "r_Emote Scroll", "r_ut_Emote Scroll", "r_Mount Skin Scroll", "r_ut_Mount Skin Scroll"));
    private final String clki;
    private final String clkj;

    private rcw(String string, String string2) {
        this.clki = string;
        this.clkj = string2;
    }

    public static rcw cgw(String string) {
        int n;
        if (string == null || string.trim().length() == 0) {
            return null;
        }
        for (n = 0; n < string.length(); ++n) {
            if (!Character.isISOControl(string.charAt(n))) continue;
            return null;
        }
        n = string.indexOf(58);
        String string2 = n < 0 ? string.trim() : string.substring(0, n).trim();
        for (int i = 0; i < clkh.length; ++i) {
            if (!clkh[i].equalsIgnoreCase(string2)) continue;
            if (n < 0 || string.indexOf(58, n + 1) >= 0) {
                return null;
            }
            String string3 = string.substring(n + 1).trim();
            if (string3.length() == 0) {
                return null;
            }
            return new rcw(clkh[i], string3);
        }
        return new rcw(string, null);
    }

    public String getResourceName() {
        return this.clki;
    }

    public String wfx() {
        return this.clkj;
    }

    public boolean wfy() {
        return this.wfz() && cqnn.contains(this.clki);
    }

    public static boolean cgx(String string) {
        return string != null && string.matches("[0-9a-f]{8}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{4}-[0-9a-f]{12}");
    }

    public boolean wfz() {
        return this.clkj != null;
    }

    public afm[] aam(afm[] afmArray) {
        if (!this.wfz() || afmArray == null) {
            return null;
        }
        int n = -1;
        int n2 = -1;
        for (int i = 0; i < afmArray.length; ++i) {
            if (afmArray[i] == null) {
                return null;
            }
            if (afmArray[i].getType() == 3082) {
                if (n2 >= 0 || !(afmArray[i] instanceof agi)) {
                    return null;
                }
                n2 = i;
            }
            if (afmArray[i].getType() != 3079) continue;
            if (n >= 0 || !(afmArray[i] instanceof agi)) {
                return null;
            }
            n = i;
        }
        if (n < 0) {
            return null;
        }
        afm[] afmArray2 = new afm[afmArray.length + (this.wfy() && n2 < 0 ? 1 : 0)];
        for (int i = 0; i < afmArray.length; ++i) {
            afmArray2[i] = afmArray[i].anj();
        }
        ((agi)afmArray2[n]).ach(this.clkj);
        if (this.wfy()) {
            agi agi2 = new agi();
            agi2.setType(3082);
            agi2.ach(UUID.randomUUID().toString());
            afmArray2[n2 < 0 ? afmArray.length : n2] = agi2;
        }
        return afmArray2;
    }
}

