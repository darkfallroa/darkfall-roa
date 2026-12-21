// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.meshobject.SFMeshObjectConstants$MeshTypes;
import spenefett.gamelogic.framework.object.meshobject.client.SFAnimatedMeshObjectClient;
import spenefett.util.SFDarkfallConfig;

public class cjo {
    private cjo() {
    }

    public static final cjc aac(SFMeshObjectConstants$MeshTypes sFMeshObjectConstants$MeshTypes) {
        switch (sFMeshObjectConstants$MeshTypes) {
            case FIRST_PERSON_HANDS: 
            case GENERIC_ANIMATED_MESH: {
                return new SFAnimatedMeshObjectClient(sFMeshObjectConstants$MeshTypes);
            }
            case GENERIC_MESH: {
                return new cjq(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_BOAT: 
            case MESH_FOR_CORPSE: {
                return new cjm(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_AQUATIC_MONSTER: 
            case MESH_FOR_FLYING_MONSTER: 
            case MESH_FOR_GROUNDED_MONSTER: {
                return new cjg(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_GUN: 
            case MESH_FOR_GUNBASE: {
                return new cjm(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_ITEM: {
                return new cjq(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_LOCAL_CREATURE: 
            case MESH_FOR_PLAYER: {
                return new cjg(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_MOUNT: {
                return new cji(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_STRUCTURE: {
                return new cjr(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_VENDOR: {
                if (SFDarkfallConfig.bpli) {
                    return new dwx(sFMeshObjectConstants$MeshTypes);
                }
                return new SFAnimatedMeshObjectClient(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WARHULK: {
                return new cjm(sFMeshObjectConstants$MeshTypes);
            }
            case MESH_FOR_WILDLIFE: {
                return new cjg(sFMeshObjectConstants$MeshTypes);
            }
        }
        nhv.aav(5, "SFMeshObjectFactoryClient", "createMeshObject() Invalid meshtype provided: " + String.valueOf((Object)sFMeshObjectConstants$MeshTypes));
        assert (false);
        return null;
    }
}

