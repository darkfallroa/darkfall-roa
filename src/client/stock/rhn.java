// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Locale;

public final class rhn {
    public static final int cmvp = 0;
    public static final int cmvq = 1;
    public static final int cmvr = 2;
    public static final int cmvs = 3;
    public static final int cmvt = 4;
    public static final int cmvu = 5;
    public static final int cmvv = 6;
    public static final int cmvw = 7;
    public static final int cmvx = 8;
    public static final int cmvy = 9;
    public static final int cmvz = 10;
    public static final int cmwa = 11;
    public static final int cmwb = 12;
    public static final int cmwc = 13;
    private static final String[] cmwd = new String[]{"NONE", "NOT_FACTION_HOLDING", "NEUTRAL_HOLDING", "NOT_ELIGIBLE", "OWN_OR_ALLIED", "NOT_IN_AREA", "NO_WINDOW", "PROTECTED", "ALREADY_UNDER_SIEGE", "FACTION_ON_COOLDOWN", "COOLDOWN_UNCONFIRMED", "TRIAL_ACCOUNT", "BUSY", "USE_CLAN_SHARD"};

    private rhn() {
    }

    public static String ewx(int n) {
        if (n <= 0 || n >= cmwd.length) {
            return null;
        }
        return "faction_siege_refused_" + cmwd[n].toLowerCase(Locale.ROOT);
    }

    public static boolean ewy(int n) {
        return n == 6 || n == 7 || n == 9;
    }

    public static String nameOf(int n) {
        if (n < 0 || n >= cmwd.length) {
            return "UNKNOWN(" + n + ")";
        }
        return cmwd[n];
    }
}

