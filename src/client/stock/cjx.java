// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class cjx {
    private cjx() {
    }

    public static final cjc aad(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        switch (sFMeshObjectConstants$MeshTypes) {
            case GENERIC_ANIMATED_MESH: {
                return new cjt(sFMeshObjectConstants$MeshTypes);
            }
            case GENERIC_MESH: {
                return new ckb(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_BOAT: 
            case MESH_FOR_CORPSE: {
                return new cjz(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: {
                return new cjs(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_GUN: 
            case MESH_FOR_GUNBASE: {
                return new cjz(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_MOUNT: {
                return new cjt(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_PLAYER: {
                return new cjs(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_STRUCTURE: {
                return new ckc(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_VENDOR: {
                return new cjt(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WARHULK: {
                return new cjz(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WILDLIFE: {
                return new cjw(sFMeshObjectConstants$MeshTypes);
            }
        }
        return null;
    }
}

