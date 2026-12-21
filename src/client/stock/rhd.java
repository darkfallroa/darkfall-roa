// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.structure.SFStructureStatus;

public final class rhd {
    public static final float cmsx = 2.0f;
    public static final String cmsy = "map_tooltip_faction_siege_declared";
    public static final String cmsz = "map_tooltip_faction_siege_preparation";
    public static final String cmta = "map_tooltip_faction_siege_active";
    public static final String cmtb = "map_tooltip_faction_siege_declared_timer";
    public static final String cmtc = "map_tooltip_faction_siege_preparation_timer";
    public static final String cmtd = "map_tooltip_faction_siege_active_timer";
    public static final String cmte = "structure_status_faction_siege_declared";
    public static final String cmtf = "structure_status_faction_siege_preparation";
    public static final String cmtg = "structure_status_faction_siege_active";

    private rhd() {
    }

    public static SFStructureStatus ewn(int n) {
        return n < 0 ? null : SFStructureStatus.fromOrdinal(n);
    }

    public static boolean aac(SFStructureStatus sFStructureStatus) {
        return sFStructureStatus != null && sFStructureStatus.isFactionSiege();
    }

    public static boolean aad(SFStructureStatus sFStructureStatus) {
        return sFStructureStatus != null && sFStructureStatus.isFactionSiege();
    }

    public static String aae(SFStructureStatus sFStructureStatus) {
        if (sFStructureStatus == null) {
            return null;
        }
        switch (sFStructureStatus) {
            case FACTION_SIEGE_DECLARED: {
                return cmsy;
            }
            case FACTION_SIEGE_PREPARATION: {
                return cmsz;
            }
            case FACTION_SIEGE_ACTIVE: {
                return cmta;
            }
        }
        return null;
    }

    public static String aaf(SFStructureStatus sFStructureStatus) {
        if (sFStructureStatus == null) {
            return null;
        }
        switch (sFStructureStatus) {
            case FACTION_SIEGE_DECLARED: {
                return cmtb;
            }
            case FACTION_SIEGE_PREPARATION: {
                return cmtc;
            }
            case FACTION_SIEGE_ACTIVE: {
                return cmtd;
            }
        }
        return null;
    }

    public static String aag(SFStructureStatus sFStructureStatus) {
        if (sFStructureStatus == null) {
            return null;
        }
        switch (sFStructureStatus) {
            case FACTION_SIEGE_DECLARED: {
                return cmte;
            }
            case FACTION_SIEGE_PREPARATION: {
                return cmtf;
            }
            case FACTION_SIEGE_ACTIVE: {
                return cmtg;
            }
        }
        return null;
    }

    public static float aaa(SFStructureStatus sFStructureStatus, float f) {
        if (sFStructureStatus != SFStructureStatus.FACTION_SIEGE_PREPARATION) {
            return 1.0f;
        }
        if (!(f > 0.0f) || Float.isInfinite(f)) {
            return 1.0f;
        }
        return f;
    }
}

