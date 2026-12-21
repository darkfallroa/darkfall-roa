// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.windowfactories;

import spenefett.gui.darkfall.windowfactories.SFMaintenanceCapitalColumn$Action;
import spenefett.util.SFGUID;

public final class SFMaintenanceCapitalColumn {
    public static final long cwag = 5000L;
    public static final long cwah = 400L;
    private static final long cwai = 3600000L;
    private int cwaj = -1;
    private long cwak = 0L;

    public static boolean aea(SFGUID sFGUID, SFGUID sFGUID2) {
        return sFGUID != null && sFGUID.equals(sFGUID2);
    }

    public static sjf aaa(SFGUID sFGUID, boolean bl, boolean bl2, SFGUID sFGUID2, double d, long l, boolean bl3) {
        boolean bl4 = SFMaintenanceCapitalColumn.aea(sFGUID, sFGUID2);
        long l2 = Math.max(0L, (long)d - l);
        long l3 = (l2 + 3600000L - 1L) / 3600000L;
        return new sjf(sFGUID != null && bl && bl2, l2 == 0L, bl3, bl4, bl4 ? SFMaintenanceCapitalColumn$Action.CLEAR : SFMaintenanceCapitalColumn$Action.MAKE, (int)(l3 / 24L), (int)(l3 % 24L));
    }

    public boolean aan(int n, long l) {
        if (this.aga(l) == n) {
            if (l - this.cwak < 400L) {
                return false;
            }
            this.reset();
            return true;
        }
        this.cwaj = n;
        this.cwak = l;
        return false;
    }

    public int aga(long l) {
        return this.cwaj >= 0 && l - this.cwak < 5000L ? this.cwaj : -1;
    }

    public void reset() {
        this.cwaj = -1;
        this.cwak = 0L;
    }
}

