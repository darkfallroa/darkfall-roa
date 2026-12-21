// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.worldbuilder.gui.darkfall;

public final class SFMinimapMarker$MarkerTypes
extends Enum {
    public static final /* enum */ SFMinimapMarker$MarkerTypes VENDOR = new SFMinimapMarker$MarkerTypes("VENDOR", 0);
    public static final /* enum */ SFMinimapMarker$MarkerTypes SPAWN_POINT = new SFMinimapMarker$MarkerTypes("SPAWN_POINT", 1);
    public static final /* enum */ SFMinimapMarker$MarkerTypes CITY = new SFMinimapMarker$MarkerTypes("CITY", 2);
    public static final /* enum */ SFMinimapMarker$MarkerTypes BINDSTONE = new SFMinimapMarker$MarkerTypes("BINDSTONE", 3);
    public static final /* enum */ SFMinimapMarker$MarkerTypes GUARDTOWERS = new SFMinimapMarker$MarkerTypes("GUARDTOWERS", 4);
    public static final /* enum */ SFMinimapMarker$MarkerTypes QUEST_ITEMS = new SFMinimapMarker$MarkerTypes("QUEST_ITEMS", 5);
    public static final /* enum */ SFMinimapMarker$MarkerTypes PORTALS = new SFMinimapMarker$MarkerTypes("PORTALS", 6);
    public static final /* enum */ SFMinimapMarker$MarkerTypes FREE = new SFMinimapMarker$MarkerTypes("FREE", 7);
    private static final /* synthetic */ SFMinimapMarker$MarkerTypes[] byia;

    public static SFMinimapMarker$MarkerTypes[] values() {
        return (SFMinimapMarker$MarkerTypes[])byia.clone();
    }

    public static SFMinimapMarker$MarkerTypes valueOf(String string) {
        return Enum.valueOf(SFMinimapMarker$MarkerTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMinimapMarker$MarkerTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFMinimapMarker$MarkerTypes getValueByOrdinal(int n) {
        if (n == VENDOR.ordinal()) {
            return VENDOR;
        }
        if (n == SPAWN_POINT.ordinal()) {
            return SPAWN_POINT;
        }
        if (n == QUEST_ITEMS.ordinal()) {
            return QUEST_ITEMS;
        }
        if (n == PORTALS.ordinal()) {
            return PORTALS;
        }
        if (n == FREE.ordinal()) {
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

    private static /* synthetic */ SFMinimapMarker$MarkerTypes[] tqc() {
        return new SFMinimapMarker$MarkerTypes[]{VENDOR, SPAWN_POINT, CITY, BINDSTONE, GUARDTOWERS, QUEST_ITEMS, PORTALS, FREE};
    }

    static {
        byia = SFMinimapMarker$MarkerTypes.tqc();
    }
}

