// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;

public final class rhb {
    private rhb() {
    }

    public static int cjm(String string) {
        if (string == null) {
            return -1;
        }
        String string2 = string.trim();
        if (string2.length() == 0) {
            return -1;
        }
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromName(string2);
        if (sFRaceAlliance == null) {
            try {
                sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromOrdinal(Integer.parseInt(string2));
            }
            catch (NumberFormatException numberFormatException) {
                sFRaceAlliance = null;
            }
        }
        return sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN ? -1 : sFRaceAlliance.ordinal();
    }

    public static String acq(String string, int n) {
        return (string == null ? "" : string.trim()) + ":" + n;
    }
}

