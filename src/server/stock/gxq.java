// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class gxq {
    public static final boolean b(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes == null) {
            dkh.c(5, "SFMeshObjectConstants", "isAnimatedMeshObject() MeshType is null.");
            return false;
        }
        switch (sFMeshObjectConstants$MeshTypes) {
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: 
            case MESH_FOR_PLAYER: 
            case MESH_FOR_WILDLIFE: 
            case GENERIC_ANIMATED_MESH: 
            case MESH_FOR_LOCAL_CREATURE: 
            case MESH_FOR_MOUNT: 
            case MESH_FOR_VENDOR: {
                return true;
            }
        }
        return false;
    }

    public static final boolean c(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        if (sFMeshObjectConstants$MeshTypes == null) {
            dkh.c(5, "SFMeshObjectConstants", "usesStreamControllerManager() MeshType is null.");
            return false;
        }
        switch (sFMeshObjectConstants$MeshTypes) {
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: 
            case MESH_FOR_PLAYER: 
            case MESH_FOR_WILDLIFE: 
            case MESH_FOR_MOUNT: 
            case MESH_FOR_BOAT: 
            case MESH_FOR_WARHULK: {
                return true;
            }
        }
        return false;
    }

    private gxq() {
    }
}

