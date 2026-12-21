// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants$FunctionObjectTypes;

public class awc {
    public epa a(SFFunctionConstants$FunctionObjectTypes sFFunctionConstants$FunctionObjectTypes) {
        epa epa2 = null;
        switch (sFFunctionConstants$FunctionObjectTypes) {
            case APPLY_BOOLEAN_MODIFIER: {
                epa2 = new ue();
                break;
            }
            case AREA_DURATION_EFFECT: {
                epa2 = new koq();
                break;
            }
            case AREA_INFINITE_EFFECT: {
                epa2 = new cha();
                break;
            }
            case AREA_INSTANT_EFFECT: {
                epa2 = new bap();
                break;
            }
            case AREA_PICKUP_SPAWNER: {
                epa2 = new izt();
                break;
            }
            case AREA_TIMED_EFFECT: {
                epa2 = new fck();
                break;
            }
            case CHANGE_VISUAL_FEATURE: {
                epa2 = new gxc();
                break;
            }
            case CONSTRUCT_SPAWNER: {
                epa2 = new dvd();
                break;
            }
            case CONSUME_DRINK: {
                epa2 = new ixt();
                break;
            }
            case CONSUME_FOOD: {
                epa2 = new bqf();
                break;
            }
            case CORPSE_SPAWNER: {
                epa2 = new iwy();
                break;
            }
            case CRAFTING: {
                epa2 = new ajm();
                break;
            }
            case CREATE_RESOURCE: {
                epa2 = new dzd();
                break;
            }
            case CREATURE_SPAWNER: {
                epa2 = new dcg();
                break;
            }
            case ENCHANTING: {
                epa2 = new gss();
                break;
            }
            case EQUIPMENT_CREATOR: {
                epa2 = new hzx();
                break;
            }
            case FLAME_THROWER: {
                epa2 = new jbq();
                break;
            }
            case GANK_CREATURE: {
                epa2 = new dbj();
                break;
            }
            case GUARD_TOWER: {
                epa2 = new him();
                break;
            }
            case LINE_INSTANT_EFFECT: {
                epa2 = new iko();
                break;
            }
            case PERFORM_ADVANCED_EFFECT: {
                epa2 = new jzj();
                break;
            }
            case PERFORM_LEECH_EFFECT: {
                epa2 = new dva();
                break;
            }
            case PERFORM_MARKING_EFFECT: {
                epa2 = new imj();
                break;
            }
            case PERFORM_REFLECT_EFFECT: {
                epa2 = new grf();
                break;
            }
            case PERFORM_RESTING_EFFECT: {
                epa2 = new jsl();
                break;
            }
            case PERFORM_SIMPLE_EFFECT: {
                epa2 = new hhs();
                break;
            }
            case PLAY_MONSTER: {
                epa2 = new alb();
                break;
            }
            case READ_MANUAL: {
                epa2 = new ckq();
                break;
            }
            case RECALL_OF_PLAYER: {
                epa2 = new kuj();
                break;
            }
            case REMOVE_INVENTORY_ITEM: {
                epa2 = new fzx();
                break;
            }
            case RESOURCE_MESH_SPAWNER: {
                epa2 = new dgf();
                break;
            }
            case RESOURCE_SPAWNER: {
                epa2 = new lgm();
                break;
            }
            case RESOURCE_UNSPAWNER: {
                epa2 = new ux();
                break;
            }
            case REVIVE_CREATURE: {
                epa2 = new ewt();
                break;
            }
            case SET_GODMODE_OF_PLAYER: {
                epa2 = new fwu();
                break;
            }
            case SET_PLAYER_ACCESS_LEVEL: {
                epa2 = new bvb();
                break;
            }
            case SHEATHE_INVENTORY_ITEM: {
                epa2 = new ffi();
                break;
            }
            case SKILL_CREATOR: {
                epa2 = new gek();
                break;
            }
            case SKINNING: {
                epa2 = new buv();
                break;
            }
            case SUMMON_OBJECT: {
                epa2 = new kux();
                break;
            }
            case SUMMON_PLAYER: {
                epa2 = new baq();
                break;
            }
            case TELEPORT_TO_PLAYER: {
                epa2 = new exr();
                break;
            }
            case TELEPORT_TO_POSITION: {
                epa2 = new ffe();
                break;
            }
            case UNSHEATHE_INVENTORY_ITEM: {
                epa2 = new lrh();
                break;
            }
            case USE_ITEM: {
                epa2 = new yr();
                break;
            }
            case USE_OBJECT: {
                epa2 = new dgy();
                break;
            }
            default: {
                dkh.c(5, "SFFunctionObjectFactory", "createFunctionObject() Invalid FunctionObjectType provided: '" + sFFunctionConstants$FunctionObjectTypes.name() + "'");
                return null;
            }
        }
        return epa2;
    }
}

