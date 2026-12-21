// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clantask.SFClanCapitalRules;
import spenefett.util.SFGUID;

public final class rhw {
    private rhw() {
    }

    public static boolean aaa(pzm pzm2, boolean bl) {
        return pzm2 != null && pzm2.wta() && bl;
    }

    public static String aaa(boolean bl, rhu rhu2, String string) {
        return bl && rhu2 != null && rhu2.cmxl != null && string != null ? string : "";
    }

    public static boolean aaa(boolean bl, rhu rhu2, String string, long l) {
        return bl && rhu2 != null && (rhu2.cmxl == null || string != null) && SFClanCapitalRules.aaa(rhu2, l);
    }

    public static SFGUID aaa(boolean bl, rhu rhu2) {
        return bl && rhu2 != null ? rhu2.cmxl : null;
    }

    public static double aaa(boolean bl, rhu rhu2, boolean bl2, int n) {
        return bl ? (double)SFClanCapitalRules.aaa(rhu2, bl2, n) : 0.0;
    }
}

