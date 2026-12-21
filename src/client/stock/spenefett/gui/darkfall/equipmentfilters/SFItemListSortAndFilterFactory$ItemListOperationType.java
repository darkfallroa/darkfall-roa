// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.equipmentfilters;

public final class SFItemListSortAndFilterFactory$ItemListOperationType
extends Enum
implements ndw {
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType ABSTRACT = new SFItemListSortAndFilterFactory$ItemListOperationType("ABSTRACT", 0, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_AND_FILTER_BY_WEAPON_TYPES = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_AND_FILTER_BY_WEAPON_TYPES", 1, nfb.bruq);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_AND_FILTER_BY_WEAPON_DAMAGE = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_AND_FILTER_BY_WEAPON_DAMAGE", 2, nfb.brur);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_AND_FILTER_BY_WEAPON_SPEED = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_AND_FILTER_BY_WEAPON_SPEED", 3, nfb.brus);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType FILTER_BY_RESOURCE_TYPE = new SFItemListSortAndFilterFactory$ItemListOperationType("FILTER_BY_RESOURCE_TYPE", 4, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType FILTER_BY_WEAPON_TYPES = new SFItemListSortAndFilterFactory$ItemListOperationType("FILTER_BY_WEAPON_TYPES", 5, nfb.brut);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType FILTER_BY_WEAPON_DAMAGE = new SFItemListSortAndFilterFactory$ItemListOperationType("FILTER_BY_WEAPON_DAMAGE", 6, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType FILTER_BY_WEAPON_SPEED = new SFItemListSortAndFilterFactory$ItemListOperationType("FILTER_BY_WEAPON_SPEED", 7, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_BY_WEAPON_TYPES = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_BY_WEAPON_TYPES", 8, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_BY_WEAPON_DAMAGE = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_BY_WEAPON_DAMAGE", 9, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_BY_WEAPON_SPEED = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_BY_WEAPON_SPEED", 10, nfb.brup);
    public static final /* enum */ SFItemListSortAndFilterFactory$ItemListOperationType SORT_BY_ITEM_RANK = new SFItemListSortAndFilterFactory$ItemListOperationType("SORT_BY_ITEM_RANK", 11, nfb.brup);
    private nlg tud;
    private static final /* synthetic */ SFItemListSortAndFilterFactory$ItemListOperationType[] atke;

    public static SFItemListSortAndFilterFactory$ItemListOperationType[] values() {
        return (SFItemListSortAndFilterFactory$ItemListOperationType[])atke.clone();
    }

    public static SFItemListSortAndFilterFactory$ItemListOperationType valueOf(String string) {
        return Enum.valueOf(SFItemListSortAndFilterFactory$ItemListOperationType.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFItemListSortAndFilterFactory$ItemListOperationType() {
        void var3_1;
        void var2_-1;
        void var1_-1;
        this.tud = var3_1;
    }

    @Override
    public String utterDisplayName() {
        return this.tud.fjh();
    }

    @Override
    public Class getEnumClass() {
        return SFItemListSortAndFilterFactory$ItemListOperationType.class;
    }

    public static SFItemListSortAndFilterFactory$ItemListOperationType fromLabel(String string) {
        for (SFItemListSortAndFilterFactory$ItemListOperationType sFItemListSortAndFilterFactory$ItemListOperationType : SFItemListSortAndFilterFactory$ItemListOperationType.values()) {
            if (!sFItemListSortAndFilterFactory$ItemListOperationType.utterDisplayName().equalsIgnoreCase(string)) continue;
            return sFItemListSortAndFilterFactory$ItemListOperationType;
        }
        return null;
    }

    private static /* synthetic */ SFItemListSortAndFilterFactory$ItemListOperationType[] ntm() {
        return new SFItemListSortAndFilterFactory$ItemListOperationType[]{ABSTRACT, SORT_AND_FILTER_BY_WEAPON_TYPES, SORT_AND_FILTER_BY_WEAPON_DAMAGE, SORT_AND_FILTER_BY_WEAPON_SPEED, FILTER_BY_RESOURCE_TYPE, FILTER_BY_WEAPON_TYPES, FILTER_BY_WEAPON_DAMAGE, FILTER_BY_WEAPON_SPEED, SORT_BY_WEAPON_TYPES, SORT_BY_WEAPON_DAMAGE, SORT_BY_WEAPON_SPEED, SORT_BY_ITEM_RANK};
    }

    static {
        atke = SFItemListSortAndFilterFactory$ItemListOperationType.ntm();
    }
}

