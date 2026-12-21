// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.stateobject;

public enum SFStateObjectConstants$EventPropertyTypes {
    ANNOTATION,
    APPAREL_ITEM,
    ATTRIBUTE,
    BLOCKING_ITEM_GROUP,
    BLOCKING_ITEM_SINGLE,
    CONTAINER_ITEM,
    FEATURE_ITEM,
    INVENTORY_ITEM,
    ITEM_REPRESENTATION,
    MODIFIER_INFO,
    PARTY_MEMBER,
    SKILL_EXTENSION,
    SKILL_RELATION,
    SKILL_REPRESENTATION,
    WEAPON_ITEM;


    public static SFStateObjectConstants$EventPropertyTypes getEventPropertyType(String string) {
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "EventPropertyTypes", "getEventPropertyType() EventPropertyName is invalid.");
            return null;
        }
        SFStateObjectConstants$EventPropertyTypes[] sFStateObjectConstants$EventPropertyTypesArray = SFStateObjectConstants$EventPropertyTypes.values();
        int n2 = sFStateObjectConstants$EventPropertyTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFStateObjectConstants$EventPropertyTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFStateObjectConstants$EventPropertyTypesArray[i2];
        }
        dkh.c(5, "EventPropertyTypes", "getEventPropertyType() EventPropertyName '" + string + "' is invalid.");
        return null;
    }
}

