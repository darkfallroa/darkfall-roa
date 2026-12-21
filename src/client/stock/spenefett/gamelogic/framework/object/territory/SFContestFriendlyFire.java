// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.territory;

import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.framework.object.territory.SFContestFriendlyFire$Decision;
import spenefett.util.SFGUID;

public final class SFContestFriendlyFire {
    private SFContestFriendlyFire() {
    }

    public static SFGUID aaa(boolean bl, boolean bl2, boolean bl3, int n, int n2) {
        if (!bl || !SFDarkfallAlignmentRules.aaz(bl2, bl3)) {
            return null;
        }
        return azk.ams(n, n2);
    }

    public static boolean bxs(boolean bl) {
        return !bl;
    }

    public static SFContestFriendlyFire$Decision adx(SFGUID sFGUID, SFGUID sFGUID2) {
        if (sFGUID == null) {
            return sFGUID2 == null ? SFContestFriendlyFire$Decision.NONE : SFContestFriendlyFire$Decision.TAG;
        }
        if (sFGUID2 == null) {
            return SFContestFriendlyFire$Decision.UNTAG;
        }
        return sFGUID.equals(sFGUID2) ? SFContestFriendlyFire$Decision.NONE : SFContestFriendlyFire$Decision.RETAG;
    }
}

