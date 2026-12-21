// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;

public class ctz {
    private final cuv rkh;

    public ctz(cuv cuv2) {
        this.rkh = cuv2;
    }

    public void aaa(fei fei2) {
        switch (fei2.kor()) {
            case 16648: {
                this.aaa((fem)fei2);
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerClient", "handleCommandMessage() Invalid commandmessage provided: " + String.valueOf(fei2));
                return;
            }
        }
    }

    private void aaa(fem fem2) {
        if (fem2.ConfigType <= 0) {
            nhv.aav(5, "SFCommandManagerPlayerClient", "handleCommandSetConfigMessage() ConfigType is invalid.");
            return;
        }
        String string = null;
        switch (fem2.ConfigType) {
            case 1: {
                string = "AUTO_PARRY";
                ddt.tww = fem2.afmx;
                break;
            }
            case 2: {
                string = "AUTOSTACK_NEW_ITEMS";
                ddt.twx = fem2.afmx;
                break;
            }
            case 3: {
                string = "DO_DECAPITATE";
                ddt.twy = fem2.afmx;
                break;
            }
            case 4: {
                string = "DO_HEADBASH";
                ddt.twz = fem2.afmx;
                break;
            }
            case 5: {
                string = "ENABLE_ADMIN_COMMANDS_IN_STANDALONE";
                ddt.txa = fem2.afmx;
                break;
            }
            case 6: {
                string = "ENABLE_ANY_REGENERATION";
                break;
            }
            case 7: {
                string = "ENABLE_GLOBAL_REGENERATION";
                ddt.txb = fem2.afmx;
                break;
            }
            case 8: {
                string = "ENABLE_HEALTH_REGENERATION";
                break;
            }
            case 9: {
                string = "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS";
                ddt.txd = fem2.afmx;
                break;
            }
            case 10: {
                string = "ENTER_DEATH";
                ddt.txf = fem2.afmx;
                break;
            }
            case 11: {
                string = "ENTER_GANKMODE";
                ddt.txg = fem2.afmx;
                break;
            }
            case 12: {
                string = "OVERRIDE_CHARGING_TIMERS";
                ddt.txh = fem2.afmx;
                break;
            }
            case 13: {
                string = "OVERRIDE_ENCHANTMENT_TIMER";
                ddt.txj = fem2.afmx;
                break;
            }
            case 14: {
                string = "OVERRIDE_RECALL_TIMERS";
                ddt.txk = fem2.afmx;
                break;
            }
            case 15: {
                string = "OVERRIDE_RESTART_BLOCKING_TIMERS";
                ddt.txl = fem2.afmx;
                break;
            }
            case 16: {
                string = "OVERRIDE_TELEPORT_TIMERS";
                ddt.txm = fem2.afmx;
                break;
            }
            case 17: {
                string = "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION";
                ddt.txn = fem2.afmx;
                break;
            }
            case 18: {
                string = "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE";
                ddt.txo = fem2.afmx;
                break;
            }
            case 19: {
                string = "PERFORM_EFFECT_USE_LAYER_STACKABLE";
                ddt.txp = fem2.afmx;
                break;
            }
            case 20: {
                string = "SKIP_INVULNERABILITY_AFTER_SPAWNING";
                ddt.txw = fem2.afmx;
                break;
            }
            case 21: {
                string = "TARGET_SELF";
                ddt.txx = fem2.afmx;
                break;
            }
            case 41: {
                string = "RESEARCH_CRAFTED";
                ddt.txy = fem2.afmx;
                break;
            }
            case 22: {
                string = "USE_COMMON_WEAPON_PROPERTY_VALUES";
                ddt.txz = fem2.afmx;
                break;
            }
            case 23: {
                string = "USE_SHORT_CORPSE_TIMER";
                ddt.tya = fem2.afmx;
                break;
            }
            case 24: {
                string = "USE_SHORT_GANKMODE_TIMER";
                ddt.tyb = fem2.afmx;
                break;
            }
            case 25: {
                string = "VISUALIZE_TARGET_HARVESTING";
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                SFAIConstants.jac = fem2.afmx;
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                SFAIConstants.izz = fem2.afmx;
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                SFAIConstants.jaa = fem2.afmx;
                if (!SFAIConstants.jaa) break;
                SFAIConstants.jab = false;
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                SFAIConstants.jab = fem2.afmx;
                if (!SFAIConstants.jab) break;
                SFAIConstants.jaa = false;
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                SFAIConstants.jad = fem2.afmx;
                break;
            }
            case 35: {
                string = "ENABLE_MONSTERS_ENTER_GANKMODE";
                SFAIConstants.jae = fem2.afmx;
                break;
            }
            default: {
                nhv.aav(5, "SFCommandManagerPlayerClient", "handleCommandSetConfigMessage() Invalid configtype provided: " + fem2.ConfigType);
                return;
            }
        }
    }
}

