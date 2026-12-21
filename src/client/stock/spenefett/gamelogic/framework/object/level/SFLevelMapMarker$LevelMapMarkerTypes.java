// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.level;

import spenefett.gamelogic.framework.object.resource.SFResourceConstants;

final class SFLevelMapMarker$LevelMapMarkerTypes
extends Enum {
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes ENCHANTMENT_STATION = new SFLevelMapMarker$LevelMapMarkerTypes("ENCHANTMENT_STATION", 0, "map_marker_enchantment_station", SFResourceConstants.upz);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes LABORATORY = new SFLevelMapMarker$LevelMapMarkerTypes("LABORATORY", 1, "map_marker_laboratory", SFResourceConstants.uqa);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes ANVIL = new SFLevelMapMarker$LevelMapMarkerTypes("ANVIL", 2, "map_marker_anvil", SFResourceConstants.uqb);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes OVEN = new SFLevelMapMarker$LevelMapMarkerTypes("OVEN", 3, "map_marker_oven", SFResourceConstants.uqc);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes SMELTER = new SFLevelMapMarker$LevelMapMarkerTypes("SMELTER", 4, "map_marker_smelter", SFResourceConstants.uqd);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes WORKBENCH = new SFLevelMapMarker$LevelMapMarkerTypes("WORKBENCH", 5, "map_marker_workbench", SFResourceConstants.uqe);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes BANK = new SFLevelMapMarker$LevelMapMarkerTypes("BANK", 6, "map_marker_bank", SFResourceConstants.uqf);
    public static final /* enum */ SFLevelMapMarker$LevelMapMarkerTypes UNKNOWN = new SFLevelMapMarker$LevelMapMarkerTypes("UNKNOWN", 7, "Marker", -1);
    private final String ouh;
    private final int oui;
    private static final /* synthetic */ SFLevelMapMarker$LevelMapMarkerTypes[] ouj;

    public static SFLevelMapMarker$LevelMapMarkerTypes[] values() {
        return (SFLevelMapMarker$LevelMapMarkerTypes[])ouj.clone();
    }

    public static SFLevelMapMarker$LevelMapMarkerTypes valueOf(String string) {
        return Enum.valueOf(SFLevelMapMarker$LevelMapMarkerTypes.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFLevelMapMarker$LevelMapMarkerTypes() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.ouh = new nmc((String)var3_1).fjh();
        this.oui = var4_2;
    }

    public String getUtteredLabel() {
        return this.ouh;
    }

    public int getResourceType() {
        return this.oui;
    }

    private static /* synthetic */ SFLevelMapMarker$LevelMapMarkerTypes[] fuj() {
        return new SFLevelMapMarker$LevelMapMarkerTypes[]{ENCHANTMENT_STATION, LABORATORY, ANVIL, OVEN, SMELTER, WORKBENCH, BANK, UNKNOWN};
    }

    static {
        ouj = SFLevelMapMarker$LevelMapMarkerTypes.fuj();
    }
}

