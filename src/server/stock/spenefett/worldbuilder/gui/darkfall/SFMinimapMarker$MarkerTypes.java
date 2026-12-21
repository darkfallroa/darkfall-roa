// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall;

public enum SFMinimapMarker$MarkerTypes {
    VENDOR,
    SPAWN_POINT,
    CITY,
    BINDSTONE,
    GUARDTOWERS,
    QUEST_ITEMS,
    PORTALS,
    FREE;


    public static SFMinimapMarker$MarkerTypes getValueByOrdinal(int n2) {
        if (n2 == VENDOR.ordinal()) {
            return VENDOR;
        }
        if (n2 == SPAWN_POINT.ordinal()) {
            return SPAWN_POINT;
        }
        if (n2 == QUEST_ITEMS.ordinal()) {
            return QUEST_ITEMS;
        }
        if (n2 == PORTALS.ordinal()) {
            return PORTALS;
        }
        if (n2 == FREE.ordinal()) {
            return FREE;
        }
        return null;
    }

    public static SFMinimapMarker$MarkerTypes getValueByName(String string) {
        if (string.equals(VENDOR.name())) {
            return VENDOR;
        }
        if (string.equals(SPAWN_POINT.name())) {
            return SPAWN_POINT;
        }
        if (string.equals(QUEST_ITEMS.name())) {
            return QUEST_ITEMS;
        }
        if (string.equals(PORTALS.name())) {
            return PORTALS;
        }
        if (string.equals(FREE.name())) {
            return FREE;
        }
        return null;
    }
}

