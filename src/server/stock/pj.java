// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;

public class pj {
    private pj() {
    }

    public static final bdf a(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        switch (sFMeshObjectConstants$MeshTypes) {
            case FIRST_PERSON_HANDS: 
            case GENERIC_ANIMATED_MESH: {
                return new igg(sFMeshObjectConstants$MeshTypes);
            }
            case GENERIC_MESH: {
                return new fyi(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_BOAT: 
            case MESH_FOR_CORPSE: {
                return new um(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: {
                return new kzu(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_GUN: 
            case MESH_FOR_GUNBASE: {
                return new um(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_ITEM: {
                return new fyi(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_LOCAL_CREATURE: 
            case MESH_FOR_PLAYER: {
                return new kzu(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_MOUNT: {
                return new ios(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_STRUCTURE: {
                return new ico(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_VENDOR: {
                if (hip.iep) {
                    return new hnl(sFMeshObjectConstants$MeshTypes);
                }
                return new igg(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WARHULK: {
                return new um(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WILDLIFE: {
                return new kzu(sFMeshObjectConstants$MeshTypes);
            }
        }
        dkh.c(5, "SFMeshObjectFactoryClient", "createMeshObject() Invalid meshtype provided: " + (Object)((Object)sFMeshObjectConstants$MeshTypes));
        assert (false);
        return null;
    }
}

