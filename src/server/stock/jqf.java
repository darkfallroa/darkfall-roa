// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class jqf {
    private jqf() {
    }

    public static final bdf a(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        switch (sFMeshObjectConstants$MeshTypes) {
            case GENERIC_ANIMATED_MESH: {
                return new biw(sFMeshObjectConstants$MeshTypes);
            }
            case GENERIC_MESH: {
                return new any(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_BOAT: 
            case MESH_FOR_CORPSE: {
                return new kbz(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: {
                return new ewe(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_GUN: 
            case MESH_FOR_GUNBASE: {
                return new kbz(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_MOUNT: {
                return new biw(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_PLAYER: {
                return new ewe(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_STRUCTURE: {
                return new gys(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_VENDOR: {
                return new biw(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WARHULK: {
                return new kbz(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WILDLIFE: {
                return new bud(sFMeshObjectConstants$MeshTypes);
            }
        }
        return null;
    }
}

