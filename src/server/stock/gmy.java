// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gmy {
    private final dll iL;

    public gmy(dll dll2) {
        this.iL = dll2;
    }

    public void a(dfi dfi2) {
        switch (dfi2.caC()) {
            case 16648: {
                this.a((fff)dfi2);
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerClient", "handleCommandMessage() Invalid commandmessage provided: " + dfi2);
                return;
            }
        }
    }

    private void a(fff fff2) {
        if (fff2.ConfigType <= 0) {
            dkh.c(5, "SFCommandManagerPlayerClient", "handleCommandSetConfigMessage() ConfigType is invalid.");
            return;
        }
        String string = null;
        switch (fff2.ConfigType) {
            case 1: {
                string = "AUTO_PARRY";
                knm.kBG = fff2.aS;
                break;
            }
            case 2: {
                string = "AUTOSTACK_NEW_ITEMS";
                knm.kBH = fff2.aS;
                break;
            }
            case 3: {
                string = "DO_DECAPITATE";
                knm.kBI = fff2.aS;
                break;
            }
            case 4: {
                string = "DO_HEADBASH";
                knm.kBJ = fff2.aS;
                break;
            }
            case 5: {
                string = "ENABLE_ADMIN_COMMANDS_IN_STANDALONE";
                knm.kBK = fff2.aS;
                break;
            }
            case 6: {
                string = "ENABLE_ANY_REGENERATION";
                break;
            }
            case 7: {
                string = "ENABLE_GLOBAL_REGENERATION";
                knm.kBL = fff2.aS;
                break;
            }
            case 8: {
                string = "ENABLE_HEALTH_REGENERATION";
                break;
            }
            case 9: {
                string = "ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS";
                knm.kBN = fff2.aS;
                break;
            }
            case 10: {
                string = "ENTER_DEATH";
                knm.kBP = fff2.aS;
                break;
            }
            case 11: {
                string = "ENTER_GANKMODE";
                knm.kBQ = fff2.aS;
                break;
            }
            case 12: {
                string = "OVERRIDE_CHARGING_TIMERS";
                knm.kBR = fff2.aS;
                break;
            }
            case 13: {
                string = "OVERRIDE_ENCHANTMENT_TIMER";
                knm.kBT = fff2.aS;
                break;
            }
            case 14: {
                string = "OVERRIDE_RECALL_TIMERS";
                knm.kBU = fff2.aS;
                break;
            }
            case 15: {
                string = "OVERRIDE_RESTART_BLOCKING_TIMERS";
                knm.kBV = fff2.aS;
                break;
            }
            case 16: {
                string = "OVERRIDE_TELEPORT_TIMERS";
                knm.kBW = fff2.aS;
                break;
            }
            case 17: {
                string = "PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION";
                knm.kBX = fff2.aS;
                break;
            }
            case 18: {
                string = "PERFORM_EFFECT_TICK_TO_CHANGE_VALUE";
                knm.kBY = fff2.aS;
                break;
            }
            case 19: {
                string = "PERFORM_EFFECT_USE_LAYER_STACKABLE";
                knm.kBZ = fff2.aS;
                break;
            }
            case 20: {
                string = "SKIP_INVULNERABILITY_AFTER_SPAWNING";
                knm.kCg = fff2.aS;
                break;
            }
            case 21: {
                string = "TARGET_SELF";
                knm.kCh = fff2.aS;
                break;
            }
            case 22: {
                string = "USE_COMMON_WEAPON_PROPERTY_VALUES";
                knm.kCi = fff2.aS;
                break;
            }
            case 23: {
                string = "USE_SHORT_CORPSE_TIMER";
                knm.kCj = fff2.aS;
                break;
            }
            case 24: {
                string = "USE_SHORT_GANKMODE_TIMER";
                knm.kCk = fff2.aS;
                break;
            }
            case 25: {
                string = "VISUALIZE_TARGET_HARVESTING";
                break;
            }
            case 33: {
                string = "ENABLE_IDLE";
                hpf.iuf = fff2.aS;
                break;
            }
            case 30: {
                string = "ENABLE_BATTLE_ROYAL";
                hpf.iuc = fff2.aS;
                break;
            }
            case 31: {
                string = "ENABLE_GLOBAL_DESPAWNING";
                hpf.iud = fff2.aS;
                if (!hpf.iud) break;
                hpf.iue = false;
                break;
            }
            case 32: {
                string = "ENABLE_GLOBAL_SPAWNING";
                hpf.iue = fff2.aS;
                if (!hpf.iue) break;
                hpf.iud = false;
                break;
            }
            case 34: {
                string = "ENABLE_MONSTERS_CHATTER";
                hpf.iug = fff2.aS;
                break;
            }
            case 35: {
                string = "ENABLE_MONSTERS_ENTER_GANKMODE";
                hpf.iuh = fff2.aS;
                break;
            }
            default: {
                dkh.c(5, "SFCommandManagerPlayerClient", "handleCommandSetConfigMessage() Invalid configtype provided: " + fff2.ConfigType);
                return;
            }
        }
    }
}

