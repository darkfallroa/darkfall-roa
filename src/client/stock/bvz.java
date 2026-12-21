// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;
import spenefett.gamelogic.framework.object.functionobject.combat.SFAreaPickupSpawnerFO;

public class bvz {
    public bvy aaa(SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes) {
        bvy bvy2 = null;
        switch (sFFunctionConstants$FunctionObjectTypes) {
            case APPLY_BOOLEAN_MODIFIER: {
                bvy2 = new bwz();
                break;
            }
            case AREA_DURATION_EFFECT: {
                bvy2 = new bwb();
                break;
            }
            case AREA_INFINITE_EFFECT: {
                bvy2 = new bwd();
                break;
            }
            case AREA_INSTANT_EFFECT: {
                bvy2 = new bwe();
                break;
            }
            case AREA_PICKUP_SPAWNER: {
                bvy2 = new SFAreaPickupSpawnerFO();
                break;
            }
            case AREA_TIMED_EFFECT: {
                bvy2 = new bwk();
                break;
            }
            case CHANGE_VISUAL_FEATURE: {
                bvy2 = new bxv();
                break;
            }
            case CONSTRUCT_SPAWNER: {
                bvy2 = new bxw();
                break;
            }
            case CONSUME_DRINK: {
                bvy2 = new bxn();
                break;
            }
            case CONSUME_FOOD: {
                bvy2 = new bxo();
                break;
            }
            case CORPSE_SPAWNER: {
                bvy2 = new bxx();
                break;
            }
            case CRAFTING: {
                bvy2 = new bwv();
                break;
            }
            case OPEN_PACKAGE: {
                bvy2 = new bxp();
                break;
            }
            case CREATE_RESOURCE: {
                bvy2 = new bxy();
                break;
            }
            case CREATURE_SPAWNER: {
                bvy2 = new bxz();
                break;
            }
            case ENCHANTING: {
                bvy2 = new bww();
                break;
            }
            case SLOT_GEM: {
                bvy2 = new bwy();
                break;
            }
            case EQUIPMENT_CREATOR: {
                bvy2 = new bya();
                break;
            }
            case FLAME_THROWER: {
                bvy2 = new bwl();
                break;
            }
            case GANK_CREATURE: {
                bvy2 = new bwn();
                break;
            }
            case GUARD_TOWER: {
                bvy2 = new bwo();
                break;
            }
            case LINE_INSTANT_EFFECT: {
                bvy2 = new bwp();
                break;
            }
            case PERFORM_ADVANCED_EFFECT: {
                bvy2 = new bxa();
                break;
            }
            case PERFORM_LEECH_EFFECT: {
                bvy2 = new bxf();
                break;
            }
            case PERFORM_MARKING_EFFECT: {
                bvy2 = new bxg();
                break;
            }
            case PERFORM_REFLECT_EFFECT: {
                bvy2 = new bxh();
                break;
            }
            case PERFORM_FEATHER_FALL_EFFECT: {
                bvy2 = new bxe();
                break;
            }
            case PERFORM_RESTING_EFFECT: {
                bvy2 = new bxi();
                break;
            }
            case PERFORM_CAMPING_EFFECT: {
                bvy2 = new bxc();
                break;
            }
            case PERFORM_SIMPLE_EFFECT: {
                bvy2 = new bxj();
                break;
            }
            case PLAY_MONSTER: {
                bvy2 = new byj();
                break;
            }
            case READ_MANUAL: {
                bvy2 = new byb();
                break;
            }
            case RESEARCH: {
                bvy2 = new byc();
                break;
            }
            case SCHEMATIC: {
                bvy2 = new byg();
                break;
            }
            case RECALL_OF_PLAYER: {
                bvy2 = new byk();
                break;
            }
            case REMOVE_INVENTORY_ITEM: {
                bvy2 = new bxk();
                break;
            }
            case RESOURCE_MESH_SPAWNER: {
                bvy2 = new byd();
                break;
            }
            case RESOURCE_SPAWNER: {
                bvy2 = new bye();
                break;
            }
            case RESOURCE_UNSPAWNER: {
                bvy2 = new byf();
                break;
            }
            case REVIVE_CREATURE: {
                bvy2 = new bwr();
                break;
            }
            case MUG_CREATURE: {
                bvy2 = new bwq();
                break;
            }
            case SET_GODMODE_OF_PLAYER: {
                bvy2 = new bym();
                break;
            }
            case SET_PLAYER_ACCESS_LEVEL: {
                bvy2 = new byn();
                break;
            }
            case SHEATHE_INVENTORY_ITEM: {
                bvy2 = new bxl();
                break;
            }
            case SKILL_CREATOR: {
                bvy2 = new byh();
                break;
            }
            case SKINNING: {
                bvy2 = new bwx();
                break;
            }
            case SUMMON_OBJECT: {
                bvy2 = new byi();
                break;
            }
            case SUMMON_PLAYER: {
                bvy2 = new byo();
                break;
            }
            case TELEPORT_TO_PLAYER: {
                bvy2 = new byq();
                break;
            }
            case TELEPORT_TO_POSITION: {
                bvy2 = new byr();
                break;
            }
            case UNSHEATHE_INVENTORY_ITEM: {
                bvy2 = new bxm();
                break;
            }
            case USE_ITEM: {
                bvy2 = new bxs();
                break;
            }
            case USE_OBJECT: {
                bvy2 = new bxt();
                break;
            }
            case PING_WAYPOINT: {
                bvy2 = new bxr();
                break;
            }
            case PING_CLAN_WAYPOINT: {
                bvy2 = new bxq();
                break;
            }
            default: {
                nhv.aav(5, "SFFunctionObjectFactory", "createFunctionObject() Invalid FunctionObjectType provided: '" + sFFunctionConstants$FunctionObjectTypes.name() + "'");
                return null;
            }
        }
        return bvy2;
    }
}

