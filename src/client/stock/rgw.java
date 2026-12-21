// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;

public final class rgw {
    public static final int cmrf = 0;
    public static final int cmrg = 1;
    public static final int cmrh = 2;
    private static final int cmri = 16;
    private static final int cmrj = 65535;
    private static final int cmrk = 65535;

    private rgw() {
    }

    public static int aaf(SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        if (sFPlayerAccessLevelType == null) {
            return 0;
        }
        if (sFPlayerAccessLevelType.isAdmin()) {
            return 2;
        }
        if (sFPlayerAccessLevelType.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            return 1;
        }
        return 0;
    }

    public static int aaa(int n, SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        return rgw.amv(rgw.ewd(n), rgw.aaf(sFPlayerAccessLevelType));
    }

    public static int amu(int n, int n2) {
        return rgw.amv(n2, rgw.ewe(n));
    }

    public static int ewd(int n) {
        if (n < 0 || n >>> 16 == 0) {
            return n;
        }
        int n2 = n & 0xFFFF;
        return n2 == 65535 ? -1 : n2;
    }

    public static int ewe(int n) {
        if (n < 0) {
            return 0;
        }
        int n2 = n >>> 16;
        return n2 == 1 || n2 == 2 ? n2 : 0;
    }

    private static int amv(int n, int n2) {
        if (n2 == 0) {
            return n;
        }
        return (n < 0 ? 65535 : n) & 0xFFFF | n2 << 16;
    }
}

