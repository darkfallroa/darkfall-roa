// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.util;

import java.awt.Color;
import spenefett.util.SFColorRGBA;

public final class SFGamelogicInfo$TileRating
extends Enum {
    public static final /* enum */ SFGamelogicInfo$TileRating LAWLESS = new SFGamelogicInfo$TileRating("LAWLESS", 0, "Lawless Area", new SFColorRGBA(new Color(255, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWLESS_DUNGEON = new SFGamelogicInfo$TileRating("LAWLESS_DUNGEON", 1, "Lawless Dungeon", new SFColorRGBA(new Color(255, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWLESS_VILLAGE = new SFGamelogicInfo$TileRating("LAWLESS_VILLAGE", 2, "Lawless Village", new SFColorRGBA(new Color(255, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWLESS_VILLAGE_WELCOME = new SFGamelogicInfo$TileRating("LAWLESS_VILLAGE_WELCOME", 3, "Lawless Village", new SFColorRGBA(new Color(255, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWLESS_PLAYER_CITY_UNWELCOME = new SFGamelogicInfo$TileRating("LAWLESS_PLAYER_CITY_UNWELCOME", 4, "Lawless Player City (Unwelcome!)", new SFColorRGBA(new Color(255, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWLESS_PLAYER_CITY = new SFGamelogicInfo$TileRating("LAWLESS_PLAYER_CITY", 5, "Lawless Player City (Welcome)", new SFColorRGBA(new Color(255, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating MIDDLE = new SFGamelogicInfo$TileRating("MIDDLE", 6, "Neutral Area", new SFColorRGBA(new Color(0, 0, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWFUL_DUNGEON = new SFGamelogicInfo$TileRating("LAWFUL_DUNGEON", 7, "Lawful Dungeon", new SFColorRGBA(new Color(210, 208, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWFUL_VILLAGE = new SFGamelogicInfo$TileRating("LAWFUL_VILLAGE", 8, "Lawful Village", new SFColorRGBA(new Color(210, 208, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWFUL_PLAYER_CITY_UNWELCOME = new SFGamelogicInfo$TileRating("LAWFUL_PLAYER_CITY_UNWELCOME", 9, "Lawful Player City (Unwelcome!)", new SFColorRGBA(new Color(210, 208, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWFUL_PLAYER_CITY = new SFGamelogicInfo$TileRating("LAWFUL_PLAYER_CITY", 10, "Lawful Player City (Welcome)", new SFColorRGBA(new Color(210, 208, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWFUL = new SFGamelogicInfo$TileRating("LAWFUL", 11, "Lawful Area", new SFColorRGBA(new Color(210, 208, 0)));
    public static final /* enum */ SFGamelogicInfo$TileRating LAWFUL_NPC = new SFGamelogicInfo$TileRating("LAWFUL_NPC", 12, "Lawful City", new SFColorRGBA(new Color(20, 125, 210)));
    public static final /* enum */ SFGamelogicInfo$TileRating CAPITAL = new SFGamelogicInfo$TileRating("CAPITAL", 13, "Capital Area", new SFColorRGBA(new Color(20, 125, 210)));
    public static final /* enum */ SFGamelogicInfo$TileRating CAPITAL_NPC = new SFGamelogicInfo$TileRating("CAPITAL_NPC", 14, "Capital City", new SFColorRGBA(new Color(20, 125, 210)));
    private String Name;
    private SFColorRGBA bteu;
    private static final /* synthetic */ SFGamelogicInfo$TileRating[] btev;

    public static SFGamelogicInfo$TileRating[] values() {
        return (SFGamelogicInfo$TileRating[])btev.clone();
    }

    public static SFGamelogicInfo$TileRating valueOf(String string) {
        return Enum.valueOf(SFGamelogicInfo$TileRating.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFGamelogicInfo$TileRating() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.Name = var3_1;
        this.bteu = var4_2;
    }

    public String getName() {
        return this.Name;
    }

    public SFColorRGBA getColor() {
        return this.bteu;
    }

    public boolean isBlueZone() {
        return this.ordinal() > LAWFUL.ordinal();
    }

    public boolean isYellowZone() {
        return this.ordinal() > MIDDLE.ordinal() && this.ordinal() < LAWFUL_NPC.ordinal();
    }

    public boolean isRedZone() {
        return this.ordinal() < MIDDLE.ordinal();
    }

    public boolean isLawful() {
        return this.ordinal() > MIDDLE.ordinal();
    }

    public boolean isLawless() {
        return this.ordinal() < MIDDLE.ordinal();
    }

    public boolean isNpcOrCapitalCity() {
        return this.equals((Object)LAWFUL_NPC) || this.equals((Object)CAPITAL_NPC);
    }

    public boolean isCapital() {
        return this.equals((Object)CAPITAL) || this.equals((Object)CAPITAL_NPC);
    }

    public static SFGamelogicInfo$TileRating valueByOrdinal(int n) {
        if (n < 0) {
            n = 0;
        }
        if (n > SFGamelogicInfo$TileRating.values().length - 1) {
            n = SFGamelogicInfo$TileRating.values().length - 1;
        }
        return SFGamelogicInfo$TileRating.values()[n];
    }

    public boolean isSameColor(SFGamelogicInfo$TileRating sFGamelogicInfo$TileRating) {
        if (sFGamelogicInfo$TileRating == null) {
            return false;
        }
        if (this.isRedZone() && sFGamelogicInfo$TileRating.isRedZone()) {
            return true;
        }
        if (this.isBlueZone() && sFGamelogicInfo$TileRating.isBlueZone()) {
            return true;
        }
        return this.isYellowZone() && sFGamelogicInfo$TileRating.isYellowZone();
    }

    public boolean isVillage() {
        return this == LAWLESS_VILLAGE || this == LAWFUL_VILLAGE || this == LAWLESS_VILLAGE_WELCOME;
    }

    public boolean isPlayerCity() {
        return this == LAWLESS_PLAYER_CITY || this == LAWFUL_PLAYER_CITY || this == LAWFUL_PLAYER_CITY_UNWELCOME || this == LAWLESS_PLAYER_CITY_UNWELCOME;
    }

    private static /* synthetic */ SFGamelogicInfo$TileRating[] sez() {
        return new SFGamelogicInfo$TileRating[]{LAWLESS, LAWLESS_DUNGEON, LAWLESS_VILLAGE, LAWLESS_VILLAGE_WELCOME, LAWLESS_PLAYER_CITY_UNWELCOME, LAWLESS_PLAYER_CITY, MIDDLE, LAWFUL_DUNGEON, LAWFUL_VILLAGE, LAWFUL_PLAYER_CITY_UNWELCOME, LAWFUL_PLAYER_CITY, LAWFUL, LAWFUL_NPC, CAPITAL, CAPITAL_NPC};
    }

    static {
        btev = SFGamelogicInfo$TileRating.sez();
    }
}

