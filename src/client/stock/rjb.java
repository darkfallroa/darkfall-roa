// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.util.SFGamelogicInfo$TileRating;

public final class rjb {
    public static final int cncs = 0;
    public static final int cnct = 1;
    public static final int cncu = 2;

    private rjb() {
    }

    public static int aaj(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (sFGamelogicInfo$TileRating == null) {
            return 0;
        }
        if (sFGamelogicInfo$TileRating.isBlueZone()) {
            return 2;
        }
        if (sFGamelogicInfo$TileRating.isYellowZone()) {
            return 1;
        }
        return 0;
    }

    public static boolean aaa(boolean bl, boolean bl2, SFRaceAlliance sFRaceAlliance, boolean bl3, boolean bl4, SFRaceAlliance sFRaceAlliance2, boolean bl5, boolean bl6, boolean bl7, int n, boolean bl8) {
        boolean bl9;
        if (!bl || bl2) {
            return false;
        }
        if (sFRaceAlliance == null || sFRaceAlliance == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        if (bl5 || bl6 || bl7) {
            return false;
        }
        if (n == 0 && !bl8) {
            return false;
        }
        boolean bl10 = bl9 = !bl3 || bl4;
        if (bl9) {
            return true;
        }
        if (sFRaceAlliance2 == null || sFRaceAlliance2 == SFRaceAlliance.UNKNOWN) {
            return false;
        }
        return sFRaceAlliance2 != sFRaceAlliance;
    }

    public static float abo(int n, float f) {
        return n == 2 ? f : 1.0f;
    }
}

