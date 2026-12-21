// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.meshobject;

public final class SFMeshObjectConstants$MeshTypes
extends Enum {
    public static final /* enum */ SFMeshObjectConstants$MeshTypes FIRST_PERSON_HANDS = new SFMeshObjectConstants$MeshTypes("FIRST_PERSON_HANDS", 0);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes GENERIC_ANIMATED_MESH = new SFMeshObjectConstants$MeshTypes("GENERIC_ANIMATED_MESH", 1);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes GENERIC_MESH = new SFMeshObjectConstants$MeshTypes("GENERIC_MESH", 2);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_BOAT = new SFMeshObjectConstants$MeshTypes("MESH_FOR_BOAT", 3);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_CORPSE = new SFMeshObjectConstants$MeshTypes("MESH_FOR_CORPSE", 4);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_AQUATIC_MONSTER = new SFMeshObjectConstants$MeshTypes("MESH_FOR_AQUATIC_MONSTER", 5);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_FLYING_MONSTER = new SFMeshObjectConstants$MeshTypes("MESH_FOR_FLYING_MONSTER", 6);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_GROUNDED_MONSTER = new SFMeshObjectConstants$MeshTypes("MESH_FOR_GROUNDED_MONSTER", 7);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_GUN = new SFMeshObjectConstants$MeshTypes("MESH_FOR_GUN", 8);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_GUNBASE = new SFMeshObjectConstants$MeshTypes("MESH_FOR_GUNBASE", 9);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_ITEM = new SFMeshObjectConstants$MeshTypes("MESH_FOR_ITEM", 10);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_MOUNT = new SFMeshObjectConstants$MeshTypes("MESH_FOR_MOUNT", 11);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_PLAYER = new SFMeshObjectConstants$MeshTypes("MESH_FOR_PLAYER", 12);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_LOCAL_CREATURE = new SFMeshObjectConstants$MeshTypes("MESH_FOR_LOCAL_CREATURE", 13);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_STRUCTURE = new SFMeshObjectConstants$MeshTypes("MESH_FOR_STRUCTURE", 14);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_VENDOR = new SFMeshObjectConstants$MeshTypes("MESH_FOR_VENDOR", 15);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_WARHULK = new SFMeshObjectConstants$MeshTypes("MESH_FOR_WARHULK", 16);
    public static final /* enum */ SFMeshObjectConstants$MeshTypes MESH_FOR_WILDLIFE = new SFMeshObjectConstants$MeshTypes("MESH_FOR_WILDLIFE", 17);
    private static final /* synthetic */ SFMeshObjectConstants$MeshTypes[] plk;

    public static SFMeshObjectConstants$MeshTypes[] values() {
        return (SFMeshObjectConstants$MeshTypes[])plk.clone();
    }

    public static SFMeshObjectConstants$MeshTypes valueOf(String string) {
        return Enum.valueOf(SFMeshObjectConstants$MeshTypes.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFMeshObjectConstants$MeshTypes() {
        void var2_-1;
        void var1_-1;
    }

    public static SFMeshObjectConstants$MeshTypes getMeshType(int n) {
        SFMeshObjectConstants$MeshTypes[] sFMeshObjectConstants$MeshTypesArray = SFMeshObjectConstants$MeshTypes.values();
        if (n < 0 || n >= sFMeshObjectConstants$MeshTypesArray.length) {
            nhv.aav(5, "MeshTypes", "getMeshType() Ordinal is invalid.");
            return null;
        }
        return sFMeshObjectConstants$MeshTypesArray[n];
    }

    public static SFMeshObjectConstants$MeshTypes getMeshType(String string) {
        if (string == null) {
            nhv.aav(5, "MeshTypes", "getMeshType() MeshName is null.");
            return null;
        }
        SFMeshObjectConstants$MeshTypes[] sFMeshObjectConstants$MeshTypesArray = SFMeshObjectConstants$MeshTypes.values();
        int n = sFMeshObjectConstants$MeshTypesArray.length;
        for (int i = 0; i < n; ++i) {
            if (!sFMeshObjectConstants$MeshTypesArray[i].name().equals(string)) continue;
            return sFMeshObjectConstants$MeshTypesArray[i];
        }
        nhv.aav(5, "MeshTypes", "getMeshType() MeshName '" + string + "' is invalid.");
        return null;
    }

    public static boolean isMeshObjectForCreature(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        switch (sFMeshObjectConstants$MeshTypes.ordinal()) {
            case 5: 
            case 6: 
            case 7: 
            case 12: 
            case 17: {
                return true;
            }
        }
        return false;
    }

    private static /* synthetic */ SFMeshObjectConstants$MeshTypes[] gbo() {
        return new SFMeshObjectConstants$MeshTypes[]{FIRST_PERSON_HANDS, GENERIC_ANIMATED_MESH, GENERIC_MESH, MESH_FOR_BOAT, MESH_FOR_CORPSE, MESH_FOR_AQUATIC_MONSTER, MESH_FOR_FLYING_MONSTER, MESH_FOR_GROUNDED_MONSTER, MESH_FOR_GUN, MESH_FOR_GUNBASE, MESH_FOR_ITEM, MESH_FOR_MOUNT, MESH_FOR_PLAYER, MESH_FOR_LOCAL_CREATURE, MESH_FOR_STRUCTURE, MESH_FOR_VENDOR, MESH_FOR_WARHULK, MESH_FOR_WILDLIFE};
    }

    static {
        plk = SFMeshObjectConstants$MeshTypes.gbo();
    }
}

