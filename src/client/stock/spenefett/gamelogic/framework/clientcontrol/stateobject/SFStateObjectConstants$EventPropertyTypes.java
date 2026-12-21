// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.stateobject;

public final class SFStateObjectConstants$EventPropertyTypes
extends Enum {
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes ANNOTATION = new SFStateObjectConstants$EventPropertyTypes("ANNOTATION", 0);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes APPAREL_ITEM = new SFStateObjectConstants$EventPropertyTypes("APPAREL_ITEM", 1);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes ATTRIBUTE = new SFStateObjectConstants$EventPropertyTypes("ATTRIBUTE", 2);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes BLOCKING_ITEM_GROUP = new SFStateObjectConstants$EventPropertyTypes("BLOCKING_ITEM_GROUP", 3);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes BLOCKING_ITEM_SINGLE = new SFStateObjectConstants$EventPropertyTypes("BLOCKING_ITEM_SINGLE", 4);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes CONTAINER_ITEM = new SFStateObjectConstants$EventPropertyTypes("CONTAINER_ITEM", 5);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes FEATURE_ITEM = new SFStateObjectConstants$EventPropertyTypes("FEATURE_ITEM", 6);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes INVENTORY_ITEM = new SFStateObjectConstants$EventPropertyTypes("INVENTORY_ITEM", 7);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes ITEM_REPRESENTATION = new SFStateObjectConstants$EventPropertyTypes("ITEM_REPRESENTATION", 8);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes MODIFIER_INFO = new SFStateObjectConstants$EventPropertyTypes("MODIFIER_INFO", 9);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes PARTY_MEMBER = new SFStateObjectConstants$EventPropertyTypes("PARTY_MEMBER", 10);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes SKILL_EXTENSION = new SFStateObjectConstants$EventPropertyTypes("SKILL_EXTENSION", 11);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes SKILL_RELATION = new SFStateObjectConstants$EventPropertyTypes("SKILL_RELATION", 12);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes SKILL_REPRESENTATION = new SFStateObjectConstants$EventPropertyTypes("SKILL_REPRESENTATION", 13);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes WEAPON_ITEM = new SFStateObjectConstants$EventPropertyTypes("WEAPON_ITEM", 14);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes DUEL_MEMBER = new SFStateObjectConstants$EventPropertyTypes("DUEL_MEMBER", 15);
    public static final /* enum */ SFStateObjectConstants$EventPropertyTypes DUEL_TEAM = new SFStateObjectConstants$EventPropertyTypes("DUEL_TEAM", 16);
    private static final /* synthetic */ SFStateObjectConstants$EventPropertyTypes[] gzn;

    public static SFStateObjectConstants$EventPropertyTypes[] values() {
        return (SFStateObjectConstants$EventPropertyTypes[])gzn.clone();
    }

    public static SFStateObjectConstants$EventPropertyTypes valueOf(String string) {
        return Enum.valueOf(SFStateObjectConstants$EventPropertyTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStateObjectConstants$EventPropertyTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFStateObjectConstants$EventPropertyTypes getEventPropertyType(String string) {
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "EventPropertyTypes", "getEventPropertyType() EventPropertyName is invalid.");
            return null;
        }
        SFStateObjectConstants$EventPropertyTypes[] sFStateObjectConstants$EventPropertyTypesArray = SFStateObjectConstants$EventPropertyTypes.values();
        int n = sFStateObjectConstants$EventPropertyTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFStateObjectConstants$EventPropertyTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFStateObjectConstants$EventPropertyTypesArray[i];
        }
        nhv.aav(5, "EventPropertyTypes", "getEventPropertyType() EventPropertyName '" + string + "' is invalid.");
        return null;
    }

    private static /* synthetic */ SFStateObjectConstants$EventPropertyTypes[] ccv() {
        return new SFStateObjectConstants$EventPropertyTypes[]{ANNOTATION, APPAREL_ITEM, ATTRIBUTE, BLOCKING_ITEM_GROUP, BLOCKING_ITEM_SINGLE, CONTAINER_ITEM, FEATURE_ITEM, INVENTORY_ITEM, ITEM_REPRESENTATION, MODIFIER_INFO, PARTY_MEMBER, SKILL_EXTENSION, SKILL_RELATION, SKILL_REPRESENTATION, WEAPON_ITEM, DUEL_MEMBER, DUEL_TEAM};
    }

    static {
        gzn = SFStateObjectConstants$EventPropertyTypes.ccv();
    }
}

