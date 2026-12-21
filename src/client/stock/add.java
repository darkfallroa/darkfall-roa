// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;

public class add {
    public static int aaf(adi adi2) {
        switch (adi2.adp()) {
            case ALIGNMENT_MODIFICATION_KILL: {
                return add.aah(adi2);
            }
            case ALIGNMENT_MODIFICATION_GANK: {
                return add.aag(adi2);
            }
            case ALIGNMENT_MODIFICATION_REVIVE: {
                return add.aai(adi2);
            }
        }
        nhv.acz("SFDarkfallAlignmentRules", "calculateAlignmentChange: UNHANDLED TYPE " + String.valueOf((Object)adi2.adp()));
        return 0;
    }

    private static int aag(adi adi2) {
        if (adi2.adx()) {
            return 0;
        }
        if (!adi2.adc()) {
            return 0;
        }
        if (!SFDarkfallAlignmentRules.aac(adi2.adb(), adi2.add())) {
            return 0;
        }
        if (add.aal(adi2)) {
            return 0;
        }
        return -50;
    }

    private static int aah(adi adi2) {
        if (adi2.adx()) {
            return 0;
        }
        if (!adi2.adc()) {
            return 0;
        }
        if (!SFDarkfallAlignmentRules.aac(adi2.adb(), adi2.add())) {
            return 0;
        }
        if (add.aal(adi2)) {
            return 0;
        }
        int n = adi2.adt();
        if (n > 100) {
            return -(n / 2);
        }
        if (n <= 0) {
            return -50;
        }
        return Math.min(-n, -50);
    }

    private static int aai(adi adi2) {
        return 0;
    }

    private static boolean aal(adi adi2) {
        azk azk2 = adi2.aea();
        if (azk2 == null) {
            return false;
        }
        if (azk2.vnn()) {
            return true;
        }
        return azk2.wnb() && adi2.aec();
    }
}

