// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.stateobject;

public enum SFStateObjectConstants$StateObjectTypes {
    ANIMATED_FRAME_RELATION,
    ANIMATED_MESH,
    ANNOTATION_MANAGER,
    BIND_STONE,
    CITY,
    CLAN,
    CLAN_STONE,
    CREATURE_OBJECT,
    EMPTY_STATEOBJECT,
    GROUNDED_MONSTER,
    INTERACTION_LOGIC,
    INTERACTION_MANAGER,
    INVENTORY_MANAGER,
    INVENTORY_SERVER,
    INVENTORY_VENDOR,
    MESH,
    MISSILE_OBJECT,
    MOUNT_OBJECT,
    OBJECT_TO_OBJECT_RELATION,
    OWNED_PHYSICAL_OBJECT,
    PAPERDOLL_MANAGER,
    PARTY,
    PHYSICAL_OBJECT,
    PLAYER_OBJECT,
    PORTAL,
    RELATION,
    SIEGE_STONE,
    SKILL,
    SKILL_RELATION_MANAGER,
    SPECIAL_EFFECT,
    STORAGE_OBJECT,
    STREAMING_ANIMATED_MESH,
    STREAMING_MESH,
    TITLE_COLLECTION,
    VENDOR_OBJECT,
    WILDLIFE_OBJECT;


    public static boolean containsNoFixedProperties(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes) {
            case ANNOTATION_MANAGER: 
            case SKILL_RELATION_MANAGER: {
                return true;
            }
        }
        return false;
    }

    public static boolean containsNoProperties(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes) {
            case BIND_STONE: 
            case EMPTY_STATEOBJECT: 
            case INTERACTION_LOGIC: 
            case INVENTORY_MANAGER: {
                return true;
            }
        }
        return false;
    }

    public static boolean containsRelatedObjects(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes) {
            case ANIMATED_MESH: 
            case MESH: 
            case PARTY: 
            case SPECIAL_EFFECT: 
            case STREAMING_ANIMATED_MESH: 
            case STREAMING_MESH: {
                return true;
            }
        }
        return false;
    }

    public static SFStateObjectConstants$StateObjectTypes getStateObjectType(String string) {
        if (string == null || string.trim().equals("")) {
            dkh.c(5, "StateObjectTypes", "getStateObjectType() StateObjectName is invalid.");
            return null;
        }
        SFStateObjectConstants$StateObjectTypes[] sFStateObjectConstants$StateObjectTypesArray = SFStateObjectConstants$StateObjectTypes.values();
        int n2 = sFStateObjectConstants$StateObjectTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFStateObjectConstants$StateObjectTypesArray[i2].name().equalsIgnoreCase(string)) continue;
            return sFStateObjectConstants$StateObjectTypesArray[i2];
        }
        dkh.c(5, "StateObjectTypes", "getStateObjectType() StateObjectName '" + string + "' is invalid.");
        return null;
    }

    public static boolean skipRemoveWhenRemovingAOI(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes) {
            case PARTY: 
            case CLAN: {
                return true;
            }
        }
        return false;
    }
}

