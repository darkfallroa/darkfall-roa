// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public final class rhc {
    private rhc() {
    }

    public static int ady(long l) {
        if (l <= 0L) {
            return 0;
        }
        long l2 = (l + 59999L) / 60000L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static String emn(int n) {
        int n2 = Math.max(0, n);
        int n3 = n2 / 3600;
        int n4 = n2 % 3600 / 60;
        int n5 = n2 % 60;
        StringBuilder stringBuilder = new StringBuilder(10);
        stringBuilder.append(n3).append(':');
        if (n4 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n4).append(':');
        if (n5 < 10) {
            stringBuilder.append('0');
        }
        stringBuilder.append(n5);
        return stringBuilder.toString();
    }

    public static nlg cjn(String string) {
        return new nmc(string == null ? "" : string);
    }

    public static nlg aam(SFRaceAlliance sFRaceAlliance) {
        return (sFRaceAlliance == null ? SFRaceAlliance.UNKNOWN : sFRaceAlliance).getDisplayUtterance();
    }

    public static nlg ewm(int n) {
        return rhc.aam(SFRaceAlliance.getRaceAllianceFromOrdinal(n));
    }

    public static nlg[] aaa(int n, String string, long l, long l2) {
        return new nlg[]{rhc.ewm(n), rhc.cjn(string), new nls(rhc.ady(l)), new nls(rhc.ady(l2))};
    }

    public static nlg[] aae(String string, long l) {
        return new nlg[]{rhc.cjn(string), new nls(rhc.ady(l))};
    }

    public static nlg[] aaf(String string, long l) {
        return new nlg[]{rhc.cjn(string), new nls(rhc.ady(l))};
    }

    public static nlg[] acr(String string, int n) {
        return new nlg[]{rhc.cjn(string), rhc.ewm(n)};
    }

    public static nlg[] cjo(String string) {
        return new nlg[]{rhc.cjn(string)};
    }

    public static nlg[] amx(int n, int n2) {
        return new nlg[]{rhc.amy(n, n2)};
    }

    public static nlg amy(int n, int n2) {
        String string = rhn.ewx(n);
        if (string == null) {
            return new nmc(rhn.ewx(10));
        }
        if (!rhn.ewy(n)) {
            return new nmc(string);
        }
        return new nmd(string, new nlg[]{new nly(rhc.emn(n2))});
    }
}

