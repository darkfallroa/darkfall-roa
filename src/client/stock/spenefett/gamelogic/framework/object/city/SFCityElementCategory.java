// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.city;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public final class SFCityElementCategory
extends Enum {
    public static final /* enum */ SFCityElementCategory CATEGORY_NONE = new SFCityElementCategory("CATEGORY_NONE", 0);
    public static final /* enum */ SFCityElementCategory CATEGORY_WALLS = new SFCityElementCategory("CATEGORY_WALLS", 1);
    public static final /* enum */ SFCityElementCategory CATEGORY_EXTRAS = new SFCityElementCategory("CATEGORY_EXTRAS", 2);
    public static final /* enum */ SFCityElementCategory CATEGORY_GUARD_TOWERS = new SFCityElementCategory("CATEGORY_GUARD_TOWERS", 3);
    public static final /* enum */ SFCityElementCategory CATEGORY_CANNONS = new SFCityElementCategory("CATEGORY_CANNONS", 4);
    public static final /* enum */ SFCityElementCategory CATEGORY_RESOURCES = new SFCityElementCategory("CATEGORY_RESOURCES", 5);
    public static final /* enum */ SFCityElementCategory CATEGORY_HOUSING = new SFCityElementCategory("CATEGORY_HOUSING", 6);
    public static final /* enum */ SFCityElementCategory CATEGORY_CRAFTING = new SFCityElementCategory("CATEGORY_CRAFTING", 7);
    public static final /* enum */ SFCityElementCategory CATEGORY_TRADE = new SFCityElementCategory("CATEGORY_TRADE", 8);
    public static final /* enum */ SFCityElementCategory CATEGORY_WONDERS = new SFCityElementCategory("CATEGORY_WONDERS", 9);
    public static final /* enum */ SFCityElementCategory CATEGORY_TOWERS = new SFCityElementCategory("CATEGORY_TOWERS", 10);
    public static final /* enum */ SFCityElementCategory CATEGORY_HARBOUR = new SFCityElementCategory("CATEGORY_HARBOUR", 11);
    public static final /* enum */ SFCityElementCategory CATEGORY_GUILDS = new SFCityElementCategory("CATEGORY_GUILDS", 12);
    public static final /* enum */ SFCityElementCategory CATEGORY_KEEPS = new SFCityElementCategory("CATEGORY_KEEPS", 13);
    public static final /* enum */ SFCityElementCategory CATEGORY_RELIGION = new SFCityElementCategory("CATEGORY_RELIGION", 14);
    public static final /* enum */ SFCityElementCategory CATEGORY_PALISADES = new SFCityElementCategory("CATEGORY_PALISADES", 15);
    public static final /* enum */ SFCityElementCategory CATEGORY_TRANSPORTATION = new SFCityElementCategory("CATEGORY_TRANSPORTATION", 16);
    public static List Values;
    private static final /* synthetic */ SFCityElementCategory[] kwm;

    public static SFCityElementCategory[] values() {
        return (SFCityElementCategory[])kwm.clone();
    }

    public static SFCityElementCategory valueOf(String string) {
        return Enum.valueOf(SFCityElementCategory.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFCityElementCategory() {
        void var2_-1;
        void var1_-1;
    }

    public SFCityElementCategory getEnumFromString(String string) {
        return null;
    }

    public static SFCityElementCategory getCategoryByOrdinal(int n) {
        return (SFCityElementCategory)((Object)Values.get(n));
    }

    public String getCategoryName() {
        switch (this.ordinal()) {
            case 4: {
                return "Cannons";
            }
            case 7: {
                return "Crafting";
            }
            case 2: {
                return "Extras";
            }
            case 3: {
                return "Guard Towers";
            }
            case 12: {
                return "Guilds";
            }
            case 11: {
                return "Harbours";
            }
            case 6: {
                return "Houses";
            }
            case 13: {
                return "Keeps";
            }
            case 15: {
                return "Palisades";
            }
            case 14: {
                return "Religion";
            }
            case 5: {
                return "Resources";
            }
            case 10: {
                return "Towers";
            }
            case 8: {
                return "Trade";
            }
            case 1: {
                return "Walls";
            }
            case 9: {
                return "Wonders";
            }
            case 16: {
                return "Transportation";
            }
        }
        return "None";
    }

    private static /* synthetic */ SFCityElementCategory[] dys() {
        return new SFCityElementCategory[]{CATEGORY_NONE, CATEGORY_WALLS, CATEGORY_EXTRAS, CATEGORY_GUARD_TOWERS, CATEGORY_CANNONS, CATEGORY_RESOURCES, CATEGORY_HOUSING, CATEGORY_CRAFTING, CATEGORY_TRADE, CATEGORY_WONDERS, CATEGORY_TOWERS, CATEGORY_HARBOUR, CATEGORY_GUILDS, CATEGORY_KEEPS, CATEGORY_RELIGION, CATEGORY_PALISADES, CATEGORY_TRANSPORTATION};
    }

    static {
        kwm = SFCityElementCategory.dys();
        Values = Collections.unmodifiableList(Arrays.asList((SFCityElementCategory[])SFCityElementCategory.class.getEnumConstants()));
    }
}

