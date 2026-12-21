// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public final class rov {
    public static final int cphl = 3210330;
    public static final int cphm = 3210331;
    public static final int cphn = 3210332;
    public static final int cpho = 3210333;
    public static final int cphp = 3210334;
    public static final int cphq = 3210335;
    public static final int cphr = 3210336;

    private rov() {
    }

    public static boolean fhi(int n) {
        return n >= 3210330 && n <= 3210336;
    }

    public static boolean aat(eon eon2) {
        return eon2 != null && rov.fhi(eon2.hqo());
    }

    public static int afi(long l) {
        if (l <= 0L) {
            return 0;
        }
        long l2 = l / 1000L;
        return l2 > Integer.MAX_VALUE ? Integer.MAX_VALUE : (int)l2;
    }

    public static long fhj(int n) {
        return n <= 0 ? 0L : (long)n * 1000L;
    }

    public static eon aaa(eon eon2, int n, int n2, String string) {
        eon2.blt(3210330);
        eon2.avm(true);
        rov.aab(eon2, n);
        eon2.atu(n2);
        eon2.aev(string);
        return eon2;
    }

    public static eon aaa(eon eon2, int n, int n2, int n3, String string) {
        eon2.blt(3210331);
        eon2.avm(n2 == 0);
        eon2.atu(n);
        eon2.cis(n2);
        eon2.cit(n3);
        eon2.aev(string);
        return eon2;
    }

    public static eon aaa(eon eon2, int n, String string, int n2) {
        eon2.blt(3210332);
        eon2.avm(true);
        rov.aab(eon2, n);
        eon2.aev(string);
        eon2.atu(n2);
        return eon2;
    }

    public static eon aaa(eon eon2, int n, int n2, int n3, int n4, String string, long l) {
        boolean bl = n2 == 0;
        eon2.blt(3210333);
        eon2.avm(bl);
        eon2.atu(n);
        eon2.cis(n2);
        eon2.cit(bl ? 0 : n3);
        rov.aab(eon2, n4);
        eon2.aev(string);
        eon2.egu(bl ? rov.afi(l) : 0);
        return eon2;
    }

    public static eon aaa(eon eon2, int n, String string, long l) {
        eon2.blt(3210334);
        eon2.avm(true);
        rov.aab(eon2, n);
        eon2.aev(string);
        eon2.cit(rov.afi(l));
        return eon2;
    }

    public static eon aab(eon eon2, int n, String string, long l) {
        eon2.blt(3210335);
        eon2.avm(true);
        rov.aab(eon2, n);
        eon2.aev(string);
        eon2.cit(rov.afi(l));
        return eon2;
    }

    public static eon aaa(eon eon2, int n) {
        eon2.blt(3210336);
        eon2.avm(true);
        rov.aab(eon2, n);
        return eon2;
    }

    public static int aau(eon eon2) {
        SFRaceAlliance sFRaceAlliance = eon2.eae();
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return -1;
        }
        return sFRaceAlliance.ordinal();
    }

    public static int aav(eon eon2) {
        return eon2.dxg();
    }

    public static String aaw(eon eon2) {
        return eon2.dxa();
    }

    public static String aax(eon eon2) {
        return eon2.dxa();
    }

    public static boolean aay(eon eon2) {
        return eon2.kqb();
    }

    public static boolean aaz(eon eon2) {
        return eon2.kqb();
    }

    public static int aba(eon eon2) {
        return eon2.kqd();
    }

    public static int abb(eon eon2) {
        return eon2.kqd();
    }

    public static int abc(eon eon2) {
        return eon2.kqe();
    }

    public static int aaq(eon eon2) {
        return eon2.kqe();
    }

    public static long abd(eon eon2) {
        return rov.fhj(eon2.kqe());
    }

    public static long abe(eon eon2) {
        return rov.fhj(eon2.usb());
    }

    private static void aab(eon eon2, int n) {
        eon2.aad(SFRaceAlliance.getRaceAllianceFromOrdinal(n));
    }
}

