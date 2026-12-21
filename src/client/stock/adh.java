// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallAlignmentRules;
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;
import spenefett.util.SFGamelogicInfo$TileRating;

public class adh {
    public static boolean aaa(boolean bl, int n, SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag, SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (!SFDarkfallAlignmentRules.aaa(bl, n, sFDarkfallConstants$PvpFlag)) {
            return true;
        }
        if (bl) {
            return true;
        }
        return !sFGamelogicInfo$TileRating.isBlueZone();
    }

    public static boolean aab(boolean bl, int n, SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag, SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (!SFDarkfallAlignmentRules.aaa(bl, n, sFDarkfallConstants$PvpFlag)) {
            return true;
        }
        if (bl) {
            return true;
        }
        return !sFGamelogicInfo$TileRating.isLawful();
    }

    public static boolean aac(boolean bl, int n, SFDarkfallConstants$PvpFlag sFDarkfallConstants$PvpFlag, SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (bl) {
            return true;
        }
        return !sFGamelogicInfo$TileRating.isBlueZone();
    }
}

