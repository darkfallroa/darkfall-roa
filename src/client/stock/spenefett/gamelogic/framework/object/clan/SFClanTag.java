// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.clan;

import spenefett.gamelogic.framework.object.clan.SFClanTag$Category;

public final class SFClanTag
extends Enum {
    public static final /* enum */ SFClanTag PVP = new SFClanTag("PVP", 0, SFClanTag$Category.PLAYSTYLE, (nlg)new nmc("PvP"));
    public static final /* enum */ SFClanTag PVE = new SFClanTag("PVE", 1, SFClanTag$Category.PLAYSTYLE, (nlg)new nmc("PvE"));
    public static final /* enum */ SFClanTag SMALL_SCALE = new SFClanTag("SMALL_SCALE", 2, SFClanTag$Category.PLAYSTYLE, (nlg)new nmc("Small Scale"));
    public static final /* enum */ SFClanTag LARGE_SCALE = new SFClanTag("LARGE_SCALE", 3, SFClanTag$Category.PLAYSTYLE, (nlg)new nmc("Large Scale"));
    public static final /* enum */ SFClanTag CASUAL = new SFClanTag("CASUAL", 4, SFClanTag$Category.CULTURE, (nlg)new nmc("Casual"));
    public static final /* enum */ SFClanTag COMPETITIVE = new SFClanTag("COMPETITIVE", 5, SFClanTag$Category.CULTURE, (nlg)new nmc("Competitive"));
    public static final /* enum */ SFClanTag HARDCORE = new SFClanTag("HARDCORE", 6, SFClanTag$Category.CULTURE, (nlg)new nmc("Hardcore"));
    public static final /* enum */ SFClanTag SOCIAL = new SFClanTag("SOCIAL", 7, SFClanTag$Category.CULTURE, (nlg)new nmc("Social"));
    public static final /* enum */ SFClanTag NEW_PLAYER_FRIENDLY = new SFClanTag("NEW_PLAYER_FRIENDLY", 8, SFClanTag$Category.CULTURE, (nlg)new nmc("New Player Friendly"));
    public static final /* enum */ SFClanTag VETERAN = new SFClanTag("VETERAN", 9, SFClanTag$Category.CULTURE, (nlg)new nmc("Veteran"));
    public static final /* enum */ SFClanTag ROLE_PLAYING = new SFClanTag("ROLE_PLAYING", 10, SFClanTag$Category.CULTURE, (nlg)new nmc("Role-Playing"));
    public static final /* enum */ SFClanTag DUNGEONS = new SFClanTag("DUNGEONS", 11, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Dungeons"));
    public static final /* enum */ SFClanTag CRAFTING = new SFClanTag("CRAFTING", 12, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Crafting"));
    public static final /* enum */ SFClanTag TRADING = new SFClanTag("TRADING", 13, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Trading"));
    public static final /* enum */ SFClanTag POLITICS = new SFClanTag("POLITICS", 14, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Politics"));
    public static final /* enum */ SFClanTag TERRITORY_CONTROL = new SFClanTag("TERRITORY_CONTROL", 15, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Territory Control"));
    public static final /* enum */ SFClanTag MERCENARIES = new SFClanTag("MERCENARIES", 16, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Mercenaries"));
    public static final /* enum */ SFClanTag NAVAL = new SFClanTag("NAVAL", 17, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Naval"));
    public static final /* enum */ SFClanTag VILLAGES = new SFClanTag("VILLAGES", 18, SFClanTag$Category.ACTIVITIES, (nlg)new nmc("Villages"));
    private final SFClanTag$Category azfz;
    private final nlg azgd;
    public static final SFClanTag[] Values;
    private static final /* synthetic */ SFClanTag[] azge;

    public static SFClanTag[] values() {
        return (SFClanTag[])azge.clone();
    }

    public static SFClanTag valueOf(String string) {
        return Enum.valueOf(SFClanTag.class, string);
    }

    /*
     * WARNING - void declaration
     */
    private SFClanTag() {
        void var4_2;
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.azfz = var3_1;
        this.azgd = var4_2;
    }

    public SFClanTag$Category category() {
        return this.azfz;
    }

    public nlg displayName() {
        return this.azgd;
    }

    public static boolean isValidOrdinal(int n) {
        return n >= 0 && n < Values.length;
    }

    public static SFClanTag getValueByOrdinal(int n) {
        return SFClanTag.isValidOrdinal(n) ? Values[n] : null;
    }

    private static /* synthetic */ SFClanTag[] pji() {
        return new SFClanTag[]{PVP, PVE, SMALL_SCALE, LARGE_SCALE, CASUAL, COMPETITIVE, HARDCORE, SOCIAL, NEW_PLAYER_FRIENDLY, VETERAN, ROLE_PLAYING, DUNGEONS, CRAFTING, TRADING, POLITICS, TERRITORY_CONTROL, MERCENARIES, NAVAL, VILLAGES};
    }

    static {
        azge = SFClanTag.pji();
        Values = (SFClanTag[])SFClanTag.class.getEnumConstants();
    }
}

