// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol.stateobject;

public final class SFStateObjectConstants$StateObjectTypes
extends Enum {
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes ANIMATED_FRAME_RELATION = new SFStateObjectConstants$StateObjectTypes("ANIMATED_FRAME_RELATION", 0);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes ANIMATED_MESH = new SFStateObjectConstants$StateObjectTypes("ANIMATED_MESH", 1);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes ANNOTATION_MANAGER = new SFStateObjectConstants$StateObjectTypes("ANNOTATION_MANAGER", 2);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes BIND_STONE = new SFStateObjectConstants$StateObjectTypes("BIND_STONE", 3);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes CITY = new SFStateObjectConstants$StateObjectTypes("CITY", 4);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes CLAN = new SFStateObjectConstants$StateObjectTypes("CLAN", 5);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes CLAN_STONE = new SFStateObjectConstants$StateObjectTypes("CLAN_STONE", 6);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes CREATURE_OBJECT = new SFStateObjectConstants$StateObjectTypes("CREATURE_OBJECT", 7);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes EMPTY_STATEOBJECT = new SFStateObjectConstants$StateObjectTypes("EMPTY_STATEOBJECT", 8);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes GROUNDED_MONSTER = new SFStateObjectConstants$StateObjectTypes("GROUNDED_MONSTER", 9);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes INTERACTION_LOGIC = new SFStateObjectConstants$StateObjectTypes("INTERACTION_LOGIC", 10);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes INTERACTION_MANAGER = new SFStateObjectConstants$StateObjectTypes("INTERACTION_MANAGER", 11);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes INVENTORY_MANAGER = new SFStateObjectConstants$StateObjectTypes("INVENTORY_MANAGER", 12);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes INVENTORY_SERVER = new SFStateObjectConstants$StateObjectTypes("INVENTORY_SERVER", 13);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes INVENTORY_VENDOR = new SFStateObjectConstants$StateObjectTypes("INVENTORY_VENDOR", 14);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes MESH = new SFStateObjectConstants$StateObjectTypes("MESH", 15);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes MISSILE_OBJECT = new SFStateObjectConstants$StateObjectTypes("MISSILE_OBJECT", 16);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes MOUNT_OBJECT = new SFStateObjectConstants$StateObjectTypes("MOUNT_OBJECT", 17);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes OBJECT_TO_OBJECT_RELATION = new SFStateObjectConstants$StateObjectTypes("OBJECT_TO_OBJECT_RELATION", 18);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes OWNED_PHYSICAL_OBJECT = new SFStateObjectConstants$StateObjectTypes("OWNED_PHYSICAL_OBJECT", 19);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes PAPERDOLL_MANAGER = new SFStateObjectConstants$StateObjectTypes("PAPERDOLL_MANAGER", 20);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes PARTY = new SFStateObjectConstants$StateObjectTypes("PARTY", 21);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes PHYSICAL_OBJECT = new SFStateObjectConstants$StateObjectTypes("PHYSICAL_OBJECT", 22);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes PLAYER_OBJECT = new SFStateObjectConstants$StateObjectTypes("PLAYER_OBJECT", 23);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes PORTAL = new SFStateObjectConstants$StateObjectTypes("PORTAL", 24);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes RELATION = new SFStateObjectConstants$StateObjectTypes("RELATION", 25);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes SIEGE_STONE = new SFStateObjectConstants$StateObjectTypes("SIEGE_STONE", 26);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes SKILL = new SFStateObjectConstants$StateObjectTypes("SKILL", 27);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes SKILL_RELATION_MANAGER = new SFStateObjectConstants$StateObjectTypes("SKILL_RELATION_MANAGER", 28);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes SPECIAL_EFFECT = new SFStateObjectConstants$StateObjectTypes("SPECIAL_EFFECT", 29);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes STORAGE_OBJECT = new SFStateObjectConstants$StateObjectTypes("STORAGE_OBJECT", 30);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes STREAMING_ANIMATED_MESH = new SFStateObjectConstants$StateObjectTypes("STREAMING_ANIMATED_MESH", 31);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes STREAMING_MESH = new SFStateObjectConstants$StateObjectTypes("STREAMING_MESH", 32);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes TITLE_COLLECTION = new SFStateObjectConstants$StateObjectTypes("TITLE_COLLECTION", 33);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes VENDOR_OBJECT = new SFStateObjectConstants$StateObjectTypes("VENDOR_OBJECT", 34);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes WILDLIFE_OBJECT = new SFStateObjectConstants$StateObjectTypes("WILDLIFE_OBJECT", 35);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes PLAYER_VENDOR = new SFStateObjectConstants$StateObjectTypes("PLAYER_VENDOR", 36);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes FACTION_STONE = new SFStateObjectConstants$StateObjectTypes("FACTION_STONE", 37);
    public static final /* enum */ SFStateObjectConstants$StateObjectTypes DUEL = new SFStateObjectConstants$StateObjectTypes("DUEL", 38);
    private static final /* synthetic */ SFStateObjectConstants$StateObjectTypes[] gzo;

    public static SFStateObjectConstants$StateObjectTypes[] values() {
        return (SFStateObjectConstants$StateObjectTypes[])gzo.clone();
    }

    public static SFStateObjectConstants$StateObjectTypes valueOf(String string) {
        return Enum.valueOf(SFStateObjectConstants$StateObjectTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFStateObjectConstants$StateObjectTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static boolean containsNoFixedProperties(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes.ordinal()) {
            case 2: 
            case 28: {
                return true;
            }
        }
        return false;
    }

    public static boolean containsNoProperties(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes.ordinal()) {
            case 3: 
            case 8: 
            case 10: 
            case 12: {
                return true;
            }
        }
        return false;
    }

    public static boolean containsRelatedObjects(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes.ordinal()) {
            case 1: 
            case 15: 
            case 21: 
            case 29: 
            case 31: 
            case 32: {
                return true;
            }
        }
        return false;
    }

    public static SFStateObjectConstants$StateObjectTypes getStateObjectType(String string) {
        if (string == null || string.trim().equals("")) {
            nhv.aav(5, "StateObjectTypes", "getStateObjectType() StateObjectName is invalid.");
            return null;
        }
        SFStateObjectConstants$StateObjectTypes[] sFStateObjectConstants$StateObjectTypesArray = SFStateObjectConstants$StateObjectTypes.values();
        int n = sFStateObjectConstants$StateObjectTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFStateObjectConstants$StateObjectTypesArray[i].name().equalsIgnoreCase(string)) continue;
            return sFStateObjectConstants$StateObjectTypesArray[i];
        }
        nhv.aav(5, "StateObjectTypes", "getStateObjectType() StateObjectName '" + string + "' is invalid.");
        return null;
    }

    public static boolean skipRemoveWhenRemovingAOI(SFStateObjectConstants$StateObjectTypes sFStateObjectConstants$StateObjectTypes) {
        switch (sFStateObjectConstants$StateObjectTypes.ordinal()) {
            case 5: 
            case 21: 
            case 38: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFStateObjectConstants$StateObjectTypes[] ccw() {
        return new SFStateObjectConstants$StateObjectTypes[]{ANIMATED_FRAME_RELATION, ANIMATED_MESH, ANNOTATION_MANAGER, BIND_STONE, CITY, CLAN, CLAN_STONE, CREATURE_OBJECT, EMPTY_STATEOBJECT, GROUNDED_MONSTER, INTERACTION_LOGIC, INTERACTION_MANAGER, INVENTORY_MANAGER, INVENTORY_SERVER, INVENTORY_VENDOR, MESH, MISSILE_OBJECT, MOUNT_OBJECT, OBJECT_TO_OBJECT_RELATION, OWNED_PHYSICAL_OBJECT, PAPERDOLL_MANAGER, PARTY, PHYSICAL_OBJECT, PLAYER_OBJECT, PORTAL, RELATION, SIEGE_STONE, SKILL, SKILL_RELATION_MANAGER, SPECIAL_EFFECT, STORAGE_OBJECT, STREAMING_ANIMATED_MESH, STREAMING_MESH, TITLE_COLLECTION, VENDOR_OBJECT, WILDLIFE_OBJECT, PLAYER_VENDOR, FACTION_STONE, DUEL};
    }

    static {
        gzo = SFStateObjectConstants$StateObjectTypes.ccw();
    }
}

