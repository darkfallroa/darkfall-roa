// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clantask;

import spenefett.gamelogic.framework.object.clantask.SFClanCapitalRules$Change;
import spenefett.util.SFGUID;

public final class SFClanCapitalRules {
    public static final long cmxn = 86400000L;

    private SFClanCapitalRules() {
    }

    public static long aaa(rhu rhu2, boolean bl, int n) {
        if (rhu2 == null || rhu2.cmxm <= 0L || n <= 0) {
            return 0L;
        }
        if (rhu2.cmxl != null && !bl) {
            return 0L;
        }
        return rhu2.cmxm + (long)n * 86400000L;
    }

    public static SFClanCapitalRules$Change aaa(boolean bl, boolean bl2, boolean bl3, rhu rhu2, boolean bl4, SFGUID sFGUID, boolean bl5, long l, int n) {
        SFGUID sFGUID2;
        if (!bl) {
            return SFClanCapitalRules$Change.DISABLED;
        }
        if (!bl2) {
            return SFClanCapitalRules$Change.UNAVAILABLE;
        }
        if (!bl3) {
            return SFClanCapitalRules$Change.NO_RIGHT;
        }
        if (sFGUID != null && !bl5) {
            return SFClanCapitalRules$Change.NOT_OWNED;
        }
        SFGUID sFGUID3 = sFGUID2 = rhu2 != null ? rhu2.cmxl : null;
        if (sFGUID == null ? sFGUID2 == null : sFGUID.equals(sFGUID2)) {
            return SFClanCapitalRules$Change.UNCHANGED;
        }
        if (l < SFClanCapitalRules.aaa(rhu2, bl4, n)) {
            return SFClanCapitalRules$Change.COOLDOWN;
        }
        return SFClanCapitalRules$Change.OK;
    }

    public static boolean aaa(rhu rhu2, long l) {
        return rhu2 != null && rhu2.cmxm > l;
    }
}

