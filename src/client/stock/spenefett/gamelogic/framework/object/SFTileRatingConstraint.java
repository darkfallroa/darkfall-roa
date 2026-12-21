// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object;

import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFGamelogicInfo$TileRating;
import spenefett.util.SFVector3;

public final class SFTileRatingConstraint
extends Enum {
    public static final /* enum */ SFTileRatingConstraint None = new SFTileRatingConstraint("None", 0);
    public static final /* enum */ SFTileRatingConstraint Lawful = new SFTileRatingConstraint("Lawful", 1);
    public static final /* enum */ SFTileRatingConstraint Lawless = new SFTileRatingConstraint("Lawless", 2);
    private static final /* synthetic */ SFTileRatingConstraint[] hyl;

    public static SFTileRatingConstraint[] values() {
        return (SFTileRatingConstraint[])hyl.clone();
    }

    public static SFTileRatingConstraint valueOf(String string) {
        return Enum.valueOf(SFTileRatingConstraint.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFTileRatingConstraint() {
        void var2_-1;
        void var1_-1;
    }

    public static boolean validateConstraint(SFTileRatingConstraint sFTileRatingConstraint, SFVector3 sFVector3) {
        SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating = SFGamelogicInfo.ajq(sFVector3);
        return SFTileRatingConstraint.validateConstraint(sFTileRatingConstraint, sFGamelogicInfo$TileRating);
    }

    public static boolean validateConstraint(SFTileRatingConstraint sFTileRatingConstraint, SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (sFTileRatingConstraint == None) {
            return true;
        }
        if (sFTileRatingConstraint == Lawful) {
            return sFGamelogicInfo$TileRating.isLawful();
        }
        if (sFTileRatingConstraint == Lawless) {
            return sFGamelogicInfo$TileRating.isLawless();
        }
        return false;
    }

    private static /* synthetic */ SFTileRatingConstraint[] coz() {
        return new SFTileRatingConstraint[]{None, Lawful, Lawless};
    }

    static {
        hyl = SFTileRatingConstraint.coz();
    }
}

