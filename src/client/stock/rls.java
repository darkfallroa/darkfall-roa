// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGUID;

public final class rls {
    private rls() {
    }

    public static String aaa(SFRaceAlliance sFRaceAlliance, SFGUID sFGUID, String string, String string2) {
        if (sFRaceAlliance != null && sFRaceAlliance != SFRaceAlliance.UNKNOWN) {
            String string3 = sFRaceAlliance.dsz();
            if (string3 != null && string3.length() > 0) {
                return string3;
            }
            return string2;
        }
        if (rls.bwa(sFGUID)) {
            return string;
        }
        return string2;
    }

    public static boolean aaa(SFRaceAlliance sFRaceAlliance, SFGUID sFGUID) {
        return (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) && rls.bwa(sFGUID);
    }

    public static boolean aaa(boolean bl, SFGUID sFGUID, SFGUID sFGUID2, String string) {
        return bl && rls.bwa(sFGUID) && sFGUID.equals(sFGUID2) && string != null && string.trim().length() > 0;
    }

    private static boolean bwa(SFGUID sFGUID) {
        return sFGUID != null && !sFGUID.equals(SFGUID.DUMMY_GUID);
    }
}

