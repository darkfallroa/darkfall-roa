// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.meshobject;

public enum SFMeshObjectConstants$MeshTypes {
    FIRST_PERSON_HANDS,
    GENERIC_ANIMATED_MESH,
    GENERIC_MESH,
    MESH_FOR_BOAT,
    MESH_FOR_CORPSE,
    MESH_FOR_AQUATIC_MONSTER,
    MESH_FOR_FLYING_MONSTER,
    MESH_FOR_GROUNDED_MONSTER,
    MESH_FOR_GUN,
    MESH_FOR_GUNBASE,
    MESH_FOR_ITEM,
    MESH_FOR_MOUNT,
    MESH_FOR_PLAYER,
    MESH_FOR_LOCAL_CREATURE,
    MESH_FOR_STRUCTURE,
    MESH_FOR_VENDOR,
    MESH_FOR_WARHULK,
    MESH_FOR_WILDLIFE;


    public static SFMeshObjectConstants$MeshTypes getMeshType(int n2) {
        SFMeshObjectConstants$MeshTypes[] sFMeshObjectConstants$MeshTypesArray = SFMeshObjectConstants$MeshTypes.values();
        if (n2 < 0 || n2 >= sFMeshObjectConstants$MeshTypesArray.length) {
            dkh.c(5, "MeshTypes", "getMeshType() Ordinal is invalid.");
            return null;
        }
        return sFMeshObjectConstants$MeshTypesArray[n2];
    }

    public static SFMeshObjectConstants$MeshTypes getMeshType(String string) {
        if (string == null) {
            dkh.c(5, "MeshTypes", "getMeshType() MeshName is null.");
            return null;
        }
        SFMeshObjectConstants$MeshTypes[] sFMeshObjectConstants$MeshTypesArray = SFMeshObjectConstants$MeshTypes.values();
        int n2 = sFMeshObjectConstants$MeshTypesArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            if (!sFMeshObjectConstants$MeshTypesArray[i2].name().equals(string)) continue;
            return sFMeshObjectConstants$MeshTypesArray[i2];
        }
        dkh.c(5, "MeshTypes", "getMeshType() MeshName '" + string + "' is invalid.");
        return null;
    }

    public static boolean isMeshObjectForCreature(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        switch (sFMeshObjectConstants$MeshTypes) {
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: 
            case MESH_FOR_PLAYER: 
            case MESH_FOR_WILDLIFE: {
                return true;
            }
        }
        return false;
    }
}

