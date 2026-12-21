// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForGamelogic$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.SFVector3;

public class hba
extends frd {
    private boolean Initialized = false;
    private SFGUID Ix = null;

    public hba() {
        super(new ahr(hba.class, hwv.iDE, "ChatProxyForGamelogic", new ezp[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.azW()) {
            case 4869: {
                this.a((dap)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    protected final void a(int n2, Object[] objectArray, String string) {
        if (this.Ix == null) {
            return;
        }
        SFChatProxyForGamelogic$CommandTypes[] sFChatProxyForGamelogic$CommandTypesArray = (SFChatProxyForGamelogic$CommandTypes[])SFChatProxyForGamelogic$CommandTypes.class.getEnumConstants();
        SFChatProxyForGamelogic$CommandTypes sFChatProxyForGamelogic$CommandTypes = sFChatProxyForGamelogic$CommandTypesArray[n2];
        switch (sFChatProxyForGamelogic$CommandTypes) {
            case ACTION_COMMIT_SUICIDE: {
                this.b(1, objectArray);
                break;
            }
            case ACTION_CREATE_PICKUP_SPAWNER: {
                this.b(3, objectArray);
                break;
            }
            case ACTION_DUMP_ENGINE_DATA: {
                this.bnw();
                break;
            }
            case ACTION_DUMP_PLAYER_SESSION_MANAGER: {
                this.b(2, objectArray);
                break;
            }
            case ACTION_GANK: {
                this.b(4, objectArray);
                break;
            }
            case ACTION_KILL_EXTERNAL_OBJECT: {
                this.b(5, objectArray);
                break;
            }
            case ACTION_PERFORM_EFFECT: {
                this.ah(objectArray);
                break;
            }
            case ACTION_PERFORM_INVULNERABILITY_EFFECT: {
                this.b(7, objectArray);
                break;
            }
            case ACTION_PERFORM_SLASHING_DAMAGE: {
                this.b(8, objectArray);
                break;
            }
            case ACTION_PERFORM_SLASHING_EFFECT: {
                this.b(9, objectArray);
                break;
            }
            case ACTION_REVIVE: {
                this.b(10, objectArray);
                break;
            }
            case ACTION_SET_BINDPOSITION: {
                this.ak(objectArray);
                break;
            }
            case ADM_MAKE_GAME_MASTER: {
                this.ag(objectArray);
                break;
            }
            case ADM_SET_PLAYER_ACCESS_LEVEL: {
                this.av(objectArray);
                break;
            }
            case CAMERA_POSITION_RESTORE: {
                this.bnA();
                break;
            }
            case CAMERA_POSITION_SAVE: {
                this.bnB();
                break;
            }
            case CAMERA_TOGGLE_UNARMED_VIEW: {
                this.bnE();
                break;
            }
            case CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE: {
                this.ar(objectArray);
                break;
            }
            case CAMERA_SPEED_SET_FAST: {
                this.al(objectArray);
                break;
            }
            case CAMERA_SPEED_SET_MAX: {
                this.am(objectArray);
                break;
            }
            case CAMERA_SPEED_SET_NORMAL: {
                this.an(objectArray);
                break;
            }
            case CAMERA_SPEED_SET_SLOW: {
                this.ao(objectArray);
                break;
            }
            case CAMERA_SPEED_SET_UPDATE_DELTA: {
                this.ap(objectArray);
                break;
            }
            case CONFIG_AUTO_PARRY: {
                this.a(1, objectArray);
                break;
            }
            case CONFIG_AUTOSTACK_NEW_ITEMS: {
                this.a(2, objectArray);
                break;
            }
            case CONFIG_DO_DECAPITATE: {
                this.a(3, objectArray);
                break;
            }
            case CONFIG_DO_HEADBASH: {
                this.a(4, objectArray);
                break;
            }
            case CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE: {
                this.a(5, objectArray);
                break;
            }
            case CONFIG_ENABLE_ANY_REGENERATION: {
                this.a(6, objectArray);
                break;
            }
            case CONFIG_ENABLE_GLOBAL_REGENERATION: {
                this.a(7, objectArray);
                break;
            }
            case CONFIG_ENABLE_HEALTH_REGENERATION: {
                this.a(8, objectArray);
                break;
            }
            case CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE: {
                this.a(35, objectArray);
                break;
            }
            case CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS: {
                this.a(9, objectArray);
                break;
            }
            case CONFIG_ENTER_DEATH: {
                this.a(10, objectArray);
                break;
            }
            case CONFIG_ENTER_GANKMODE: {
                this.a(11, objectArray);
                break;
            }
            case CONFIG_OVERRIDE_CHARGING_TIMERS: {
                this.a(12, objectArray);
                break;
            }
            case CONFIG_OVERRIDE_ENCHANTMENT_TIMER: {
                this.a(13, objectArray);
                break;
            }
            case CONFIG_OVERRIDE_RECALL_TIMERS: {
                this.a(14, objectArray);
                break;
            }
            case CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS: {
                this.a(15, objectArray);
                break;
            }
            case CONFIG_OVERRIDE_TELEPORT_TIMERS: {
                this.a(16, objectArray);
                break;
            }
            case CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION: {
                this.a(17, objectArray);
                break;
            }
            case CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE: {
                this.a(18, objectArray);
                break;
            }
            case CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE: {
                this.a(19, objectArray);
                break;
            }
            case CONFIG_PRINT_VALUES: {
                this.bny();
                break;
            }
            case CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING: {
                this.a(20, objectArray);
                break;
            }
            case CONFIG_TARGET_SELF: {
                this.a(21, objectArray);
                break;
            }
            case CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES: {
                this.a(22, objectArray);
                break;
            }
            case CONFIG_USE_SHORT_CORPSE_TIMER: {
                this.a(23, objectArray);
                break;
            }
            case CONFIG_USE_SHORT_GANKMODE_TIMER: {
                this.a(24, objectArray);
                break;
            }
            case CONFIG_VISUALIZE_TARGET_HARVESTING: {
                this.a(25, objectArray);
                break;
            }
            case CHANGE_GLOBAL_LOOT_TIME_INTERVAL: {
                this.ad(objectArray);
                break;
            }
            case GM_BAN: {
                this.af(objectArray);
                break;
            }
            case GM_FORCE_RECALL_OF_PLAYER: {
                this.c(objectArray, true);
                break;
            }
            case GM_PLAYER_CHANGE_NAME: {
                this.au(objectArray);
                break;
            }
            case GM_GODMODE: {
                this.as(objectArray);
                break;
            }
            case GM_INVISIBILITY: {
                if (hip.acL.ordinal() < SFPlayerAccessLevelType.GAME_MASTER_02.ordinal()) break;
                this.at(objectArray);
                break;
            }
            case GM_TRIAL_ACCOUNT: {
                this.bE(objectArray);
                break;
            }
            case GM_KICK: {
                this.ae(objectArray);
                break;
            }
            case GM_RECALL_OF_PLAYER: {
                this.c(objectArray, false);
                break;
            }
            case GM_RESET_CAMP_FLAG: {
                this.aj(objectArray);
                break;
            }
            case GM_AREA_MESSAGE: {
                this.aH(objectArray);
                break;
            }
            case GM_TELEPORT_TO_PLAYER: 
            case GM_QUICK_TELEPORT_TO_PLAYER: {
                this.d(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_PLAYER);
                break;
            }
            case GM_TELEPORT_TO_POSITION: 
            case GM_QUICK_TELEPORT_TO_POSITION: {
                this.e(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_POSITION);
                break;
            }
            case GM_TELEPORT_TO_COORD: 
            case GM_QUICK_TELEPORT_TO_COORD: {
                this.f(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_COORD);
                break;
            }
            case GM_TELEPORT_TO_TILE: 
            case GM_QUICK_TELEPORT_TO_TILE: {
                this.g(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_TILE);
                break;
            }
            case GM_TELEPORT_TO_CITY: 
            case GM_QUICK_TELEPORT_TO_CITY: {
                this.h(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_CITY);
                break;
            }
            case GM_MONITOR_ENABLE: 
            case GM_MONITOR_DISABLE: {
                this.i(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_ENABLE);
                break;
            }
            case GM_MONITOR_LIST: {
                this.aJ(objectArray);
                break;
            }
            case GM_PLAYER_MONITOR: {
                this.aK(objectArray);
                break;
            }
            case GM_PLAYER_ITEM_LIST: {
                this.aL(objectArray);
                break;
            }
            case GM_ATTACH: {
                this.aM(objectArray);
                break;
            }
            case GM_DETACH: {
                this.bnD();
                break;
            }
            case GM_CLEARITEMS: {
                this.aN(objectArray);
                break;
            }
            case GM_POPUP_TELL: {
                this.aO(objectArray);
                break;
            }
            case GM_SET_NEWBIE_PROTECTION: {
                this.aP(objectArray);
                break;
            }
            case GM_ENABLE_NEWBIE_PROTECTION: {
                this.j(objectArray, true);
                break;
            }
            case GM_DISABLE_NEWBIE_PROTECTION: {
                this.j(objectArray, false);
                break;
            }
            case GM_LIST_PLAYERS: {
                this.aQ(objectArray);
                break;
            }
            case GM_PLAY_MONSTER: {
                this.ai(objectArray);
                break;
            }
            case GM_PLAY_MONSTER_NO_MORE: {
                this.bnx();
                break;
            }
            case GM_JUMP: {
                this.aI(objectArray);
                break;
            }
            case GM_NOTIFY_ENABLE: {
                this.k(objectArray, true);
                break;
            }
            case GM_NOTIFY_DISABLE: {
                this.k(objectArray, false);
                break;
            }
            case GM_CLAN_INFO: {
                this.aV(objectArray);
                break;
            }
            case GM_CLAN_MEMBERS: {
                this.aW(objectArray);
                break;
            }
            case GM_CLAN_RELATIONS: {
                this.aX(objectArray);
                break;
            }
            case GM_CLAN_HOLDINGS: {
                this.aY(objectArray);
                break;
            }
            case GM_CLANCITY_OWNER: {
                this.aZ(objectArray);
                break;
            }
            case GM_CLANCITY_HISTORY: {
                this.ba(objectArray);
                break;
            }
            case GM_CLANCITY_BINDSTONE: {
                this.bb(objectArray);
                break;
            }
            case GM_PLAYER_BINDSTONE: {
                this.bc(objectArray);
                break;
            }
            case GM_INVENTORY_QUERY_PLAYER: {
                this.bd(objectArray);
                break;
            }
            case GM_INVENTORY_LIST_PLAYER: {
                this.be(objectArray);
                break;
            }
            case GM_INVENTORY_QUERY_CLAN: {
                this.bf(objectArray);
                break;
            }
            case GM_INVENTORY_LIST_CLAN: {
                this.bg(objectArray);
                break;
            }
            case GM_SEAFORTRESS_INFO: {
                this.bnF();
                break;
            }
            case SET_CAMP: {
                this.bnC();
                break;
            }
            case SET_PLAYER_NAME: {
                this.aw(objectArray);
                break;
            }
            case SPAWN_CORPSE: {
                this.ax(objectArray);
                break;
            }
            case SPAWN_MONSTER: {
                this.ay(objectArray);
                break;
            }
            case SPAWN_MONSTERS: {
                this.az(objectArray);
                break;
            }
            case SPAWN_RESOURCE: {
                this.aA(objectArray);
                break;
            }
            case SPAWN_RESOURCE_MESH: {
                this.aB(objectArray);
                break;
            }
            case SPAWN_WILDLIFE: {
                this.aC(objectArray);
                break;
            }
            case SPECIALEFFECT_DUMP_ALL: {
                this.bnv();
                break;
            }
            case SPECIALEFFECT_SET_ENABLE_CREATION: {
                this.aq(objectArray);
                break;
            }
            case SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL: {
                this.aR(objectArray);
                break;
            }
            case SPECIALEFFECT_START: {
                this.aF(objectArray);
                break;
            }
            case SPECIALEFFECT_START_MAIN: {
                this.aE(objectArray);
                break;
            }
            case SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX: {
                this.aqQ();
                break;
            }
            case BINDSTONE_RECALL: {
                this.yB(arc.aQB);
                break;
            }
            case HOUSE_RECALL: {
                this.yB(arc.aQE);
                break;
            }
            case STUCK: {
                this.yB(arc.aQI);
                break;
            }
            case SUMMON_PLAYER: {
                this.aG(objectArray);
                break;
            }
            case TRANSACTION_TRIGGER_DEFAULT_FAILURE: {
                this.aS(objectArray);
                break;
            }
            case TRANSACTION_TRIGGER_FAILURE: {
                this.aT(objectArray);
                break;
            }
            case XML_ATTRIBUTE_INFO_HARVESTER: {
                this.aD(objectArray);
                break;
            }
            case XML_RELOAD_MISSILE_INFO_LIST: {
                this.bnz();
                break;
            }
            case XML_VERIFY_RESOURCE: {
                this.aU(objectArray);
                break;
            }
            default: {
                super.a(n2, objectArray, string);
            }
        }
    }

    @Override
    protected final void B() {
        assert (this.Initialized);
        this.byv();
        super.B();
        this.Initialized = false;
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.BINDSTONE_RECALL, (hbe)new fsj("teleports to the bindstone position"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.HOUSE_RECALL, (hbe)new fsj("teleports to the house position"), new aan[0]);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.STUCK, (hbe)new fsj("makes the player unstuck"), new aan[0]);
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.CAMERA_TOGGLE_UNARMED_VIEW, (hbe)new fsj("saves the current camera position and rotation"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_COMMIT_SUICIDE, (hbe)new fsj("makes either your player or the targeted object commit suicide"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_CREATE_PICKUP_SPAWNER, (hbe)new fsj("creates a pickup spawner"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_DUMP_ENGINE_DATA, (hbe)new fsj("prints the content of the engine"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_DUMP_PLAYER_SESSION_MANAGER, (hbe)new fsj("prints the content of a playersessionmanager on the server"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_GANK, (hbe)new fsj("ganks either your player or the targeted object"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_KILL_EXTERNAL_OBJECT, (hbe)new fsj("kills either your mount or the targeted object's mount"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_EFFECT, (hbe)new fsj("performs a specified effect with a specified duration on either your player or the targeted object"), new aan[]{new aan("effect_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the effect to perform")), new aan("duration", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the duration of the effect")), new aan("magnitude", SFChatCommandParameter$TYPE.FLOAT, true, new fsj("the magnitude of the effect")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_INVULNERABILITY_EFFECT, (hbe)new fsj("makes either your player or the targeted object invulnerable for period of time"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_SLASHING_DAMAGE, (hbe)new fsj("performs a slashing effect on either your player or the targeted object"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_SLASHING_EFFECT, (hbe)new fsj("make either your player or the targeted object receive a slashing effect"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_REVIVE, (hbe)new fsj("revives either your player or the targeted object"), new aan[]{new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ADM_MAKE_GAME_MASTER, (hbe)new fsj("sets the access level of a specified player to game master"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player to change access level for"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ADM_SET_PLAYER_ACCESS_LEVEL, (hbe)new fsj("sets the access level of a specified player to a specified level"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player to change access level for")), new aan("access_level_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name access level"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CAMERA_POSITION_RESTORE, (hbe)new fsj("sets the current camera position and rotation to the stored position and rotation"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CAMERA_POSITION_SAVE, (hbe)new fsj("toggles whether or not unarmed weapon mode should use the first or third person camera view."), new aan[0]);
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE, (hbe)new fsj("sets whether or not progressive update of the camera speed is enabled"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_FAST, (hbe)new fsj("sets the new fast camera speed"), new aan[]{new aan("fast_speed", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new fast camera speed"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_MAX, (hbe)new fsj("sets the new maximum camera speed"), new aan[]{new aan("max_speed", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new maximum camera speed"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_NORMAL, (hbe)new fsj("sets the new normal camera speed"), new aan[]{new aan("normal_speed", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new normal camera speed"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_SLOW, (hbe)new fsj("sets the new slow camera speed"), new aan[]{new aan("slow_speed", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new slow camera speed"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_UPDATE_DELTA, (hbe)new fsj("sets the new update delta value to use when either increasing or decreasing the camera speed"), new aan[]{new aan("update_delta", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the new update delta"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AUTO_PARRY, (hbe)new fsj("sets whether or not to automatically parry all effects that can be parried"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AUTOSTACK_NEW_ITEMS, (hbe)new fsj("sets whether or not to autostack new items created by the equip chatcommands"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_DO_DECAPITATE, (hbe)new fsj("sets whether or not you will be decapitated the next time you are killed"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_DO_HEADBASH, (hbe)new fsj("sets whether or not you will be headbashed the next time you are killed"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE, (hbe)new fsj("sets whether or not admin commands can be used in standalone"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_ANY_REGENERATION, (hbe)new fsj("sets whether or not regeneration of any attribute is enabled for an object"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_GLOBAL_REGENERATION, (hbe)new fsj("sets whether or not global regeneration is enabled"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_HEALTH_REGENERATION, (hbe)new fsj("sets whether or not regeneration of health is enabled for an object"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option")), new aan("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("send message to myself or to targeted object"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE, (hbe)new fsj("sets whether or not monsters can enter gankmode when they die"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS, (hbe)new fsj("sets whether or not self damage will affect your alignment_suspicious"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENTER_DEATH, (hbe)new fsj("sets whether or not you will always die and never enter gankmode when you are killed"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENTER_GANKMODE, (hbe)new fsj("sets whether or not you will always enter gankmode when you are killed"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_CHARGING_TIMERS, (hbe)new fsj("sets whether or not the performing timer for the enchantment skill should be overrided in order to reduce its length"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_ENCHANTMENT_TIMER, (hbe)new fsj("sets whether or not the performing timer for the enchantment skill should be overrided in order to reduce its length"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_RECALL_TIMERS, (hbe)new fsj("sets whether or not all recall timers for skills should be overrided in order to reduce their length"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS, (hbe)new fsj("sets whether or not all restart blocking timers for skills should be overrided in order to reduce their length"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_TELEPORT_TIMERS, (hbe)new fsj("sets whether or not the performing timers for the teleport skills should be overrided in order to reduce their length"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION, (hbe)new fsj("sets whether or not the value of modifiers created by the action_perform_effect chatcommand should be permanently added to the attribute when the modifiers are removed"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE, (hbe)new fsj("sets whether or not to tick modifiers created by the action_perform_effect chatcommand"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE, (hbe)new fsj("sets whether to put modifiers created by the action_perform_effect chatcommand in layer_stackable or layer_magical_negative/layer_magical_positive"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING, (hbe)new fsj("sets whether or not we should skip making a player invulnerable after spawning"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PRINT_VALUES, (hbe)new fsj("prints the values of all the gamelogic config options"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_TARGET_SELF, (hbe)new fsj("sets whether or not you will be the predefined target of skills"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES, (hbe)new fsj("sets whether or not common weapon property values should be used for all melee weapons"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_SHORT_CORPSE_TIMER, (hbe)new fsj("sets whether or not a corpse should use the short and not the long timer"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_SHORT_GANKMODE_TIMER, (hbe)new fsj("sets whether or not a creature should use the short and not the long gankmode timer"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_VISUALIZE_TARGET_HARVESTING, (hbe)new fsj("sets whether or not target harvesting should be visualized"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CHANGE_GLOBAL_LOOT_TIME_INTERVAL, (hbe)new fsj("sets the interval time for dropping phat l00t"), new aan[]{new aan("interval", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the interval (in minutes) between drops. Set to -1 for defaults"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_BAN, (hbe)new fsj("kicks and bans a specified player"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player to ban")), new aan("duration", SFChatCommandParameter$TYPE.STRING, false, new fsj("the duration of the ban, e.g. 10m / 3h / 7d / 2w")), new aan("message", SFChatCommandParameter$TYPE.STRING, false, new fsj("the message shown to the banned player"))});
        this.a(SFPlayerAccessLevelType.SHIFTLEAD, SFChatProxyForGamelogic$CommandTypes.GM_FORCE_RECALL_OF_PLAYER, (hbe)new fsj("forces a recall of a specified player to the current position of the game master"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player to recall"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_GODMODE, (hbe)new fsj("sets the godmode of either the game master or another specified player"), new aan[]{new aan("godmode", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of godmode")), new aan("player_name", SFChatCommandParameter$TYPE.STRING, true, new fsj("the name of the player to change the godmode of"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_INVISIBILITY, (hbe)new fsj("sets the invisibility of the game master"), new aan[]{new aan("invisible", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new invisibility state"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_TRIAL_ACCOUNT, (hbe)new fsj("queries or sets the trial-account status of a specific player"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player to query or set the trial-account status of")), new aan("trial", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("the new trial account state to set"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_KICK, (hbe)new fsj("kicks a specified player"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player to kick")), new aan("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the message shown to the kicked player"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_RECALL_OF_PLAYER, (hbe)new fsj("requests a recall of a specified player to the current position of the game master"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the player to recall"))});
        this.a(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_RESET_CAMP_FLAG, (hbe)new fsj("resets the camp flag for a player so that he respawns at his bindstone"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the player to kick"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_PLAYER, (hbe)new fsj("teleports the game master to the current position of a specified player"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the player to teleport to"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_POSITION, (hbe)new fsj("teleports the game master to a specified position"), new aan[]{new aan("position", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the position to teleport to"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_COORD, (hbe)new fsj("teleports the game master to a specified coordinate"), new aan[]{new aan("coordinate", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the coordinate to teleport to, format: 1'2W 3'4S"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_TILE, (hbe)new fsj("teleports the game master to a specified tile"), new aan[]{new aan("tile_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the tile to teleport to"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_CITY, (hbe)new fsj("teleports the game master to a specified player city"), new aan[]{new aan("city_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the city to teleport to"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_PLAYER, (hbe)new fsj("teleports the game master to the current position of a specified player"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the player to teleport to"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_AREA_MESSAGE, (hbe)new fsj("Sends a system message to all players in an area"), new aan[]{new aan("position", SFChatCommandParameter$TYPE.STRING, false, new fsj("coordinates")), new aan("radius", SFChatCommandParameter$TYPE.STRING, false, new fsj("sphere radius")), new aan("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("message"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_POSITION, (hbe)new fsj("teleports the game master to a specified position"), new aan[]{new aan("position", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the position to teleport to"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_COORD, (hbe)new fsj("teleports the game master to a specified coordinate"), new aan[]{new aan("coordinate", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the coordinate to teleport to, format: 1'2W 3'4S"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_TILE, (hbe)new fsj("teleports the game master to a specified tile"), new aan[]{new aan("tile_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the tile to teleport to"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_CITY, (hbe)new fsj("teleports the game master to a specified player city"), new aan[]{new aan("city_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the city to teleport to"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_JUMP, (hbe)new fsj("jumps the game master a specified distance in the looked at direction (Max 1000)"), new aan[]{new aan("jump_distance", SFChatCommandParameter$TYPE.FLOAT, false, new fsj("the distance to jump the player (Max 1000)"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_ENABLE, (hbe)new fsj("enables anticheat monitoring of a player"), new aan[]{new aan("monitor_types", SFChatCommandParameter$TYPE.STRING, false, new fsj("comma-separated list of monitor types: all,cfunc,plog")), new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character to monitor"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_DISABLE, (hbe)new fsj("disables anticheat monitoring of a player"), new aan[]{new aan("monitor_types", SFChatCommandParameter$TYPE.STRING, false, new fsj("comma-separated list of monitor types: all,cfunc,plog")), new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character to stop monitoring"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_LIST, (hbe)new fsj("list anticheat monitors"), new aan[]{new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, true, new fsj("the name of the character to check for monitors"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_MONITOR, (hbe)new fsj("toggle manual monitoring of a player"), new aan[]{new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character to monitor"))});
        this.a(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_ITEM_LIST, (hbe)new fsj("show all items belonging to a character"), new aan[]{new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_POPUP_TELL, (hbe)new fsj("send a popup tell to a player"), new aan[]{new aan("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the first name of the character")), new aan("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the last name of the character")), new aan("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the message"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_ATTACH, (hbe)new fsj("attach to a player"), new aan[]{new aan("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the first name of the character")), new aan("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the last name of the character"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_CHANGE_NAME, (hbe)new fsj("change the name of a player"), new aan[]{new aan("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the first name of the character")), new aan("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the last name of the character"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_DETACH, (hbe)new fsj("detach from player"), new aan[0]);
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_CLEARITEMS, (hbe)new fsj("delete all items from a player"), new aan[]{new aan("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the first name of the character")), new aan("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the last name of the character"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_SET_NEWBIE_PROTECTION, (hbe)new fsj("set the remaining newbie protection time for a character"), new aan[]{new aan("time", SFChatCommandParameter$TYPE.INTEGER, false, new fsj("number of seconds")), new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_ENABLE_NEWBIE_PROTECTION, (hbe)new fsj("enable newbie protection for a character"), new aan[]{new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character"))});
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_DISABLE_NEWBIE_PROTECTION, (hbe)new fsj("disable newbie protection for a character"), new aan[]{new aan("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the character"))});
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_LIST_PLAYERS, (hbe)new fsj("list the 10 first player names containing a string"), new aan[]{new aan("character_name_substring", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the string to search for"))});
        this.a(SFPlayerAccessLevelType.GAME_MASTER_01, SFChatProxyForGamelogic$CommandTypes.GM_PLAY_MONSTER, (hbe)new fsj("lets the player control a specified monster"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resourcename of the monster"))});
        this.a(SFPlayerAccessLevelType.GAME_MASTER_01, SFChatProxyForGamelogic$CommandTypes.GM_PLAY_MONSTER_NO_MORE, (hbe)new fsj("stops the playing of the current monster"), new aan[0]);
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_NOTIFY_ENABLE, (hbe)new fsj("enables notification of on/off-line status for an account/character"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the account/character to enable notification of on/off-line state changes for"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_NOTIFY_DISABLE, (hbe)new fsj("enables notification of on/off-line status for an account/character"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the account/character to disable notification of on/off-line state changes for"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_INFO, (hbe)new fsj("retrieves an overview of a specific clan"), new aan[]{new aan("clan_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the clan to recieve overview information about"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_MEMBERS, (hbe)new fsj("retrieves information about memebers of a specific clan"), new aan[]{new aan("clan_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the clan to receive member information about")), new aan("list_size", SFChatCommandParameter$TYPE.INTEGER, true, new fsj("the maximum number of clan members to list (default: 10, max: 500)")), new aan("start_index", SFChatCommandParameter$TYPE.FLOAT, true, new fsj("the one-based integral start index to begin listing members from"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_RELATIONS, (hbe)new fsj("retrieves information about the relationships of a specific clan"), new aan[]{new aan("clan_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the clan to receive relationship information about"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_HOLDINGS, (hbe)new fsj("retrieves information about the holdings of a specific clan"), new aan[]{new aan("clan_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the clan to receive holdings information about"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_OWNER, (hbe)new fsj("displays the current owner of a specified clan city/cities"), new aan[]{new aan("city_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name, or partial name, of the city to display the owner of (city name can be partial - to use a regex search pattern, start parameter with 'regex:', without the 's)"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_HISTORY, (hbe)new fsj("displays a list of all ownership changes for a specified city"), new aan[]{new aan("city_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the city to display the ownership history of"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_BINDSTONE, (hbe)new fsj("displays a list of all players currently bound to a clan city's bindstone"), new aan[]{new aan("city_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the city to list the players that are currently bound to its bindstone")), new aan("list_size", SFChatCommandParameter$TYPE.INTEGER, true, new fsj("the maximum number of bound players to list (default: 10, max: 500)")), new aan("start_index", SFChatCommandParameter$TYPE.FLOAT, true, new fsj("the one-based integral start index to begin listing bound players from"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_BINDSTONE, (hbe)new fsj("displays the name of the bindstone that a specified player is currently bound to"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("the name of the player whose currently binded bindstone's name should be displayed"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_QUERY_PLAYER, (hbe)new fsj("determines if a specified resource is currently in a specified player's inventory"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player whose inventory should be searched for the resource item")), new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the resource to search the players inventory for the presence of"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_LIST_PLAYER, (hbe)new fsj("lists the entire contents of a specified player's inventory"), new aan[]{new aan("player_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the player whose inventory contents should be listed")), new aan("inventory_source", SFChatCommandParameter$TYPE.STRING, true, new fsj("indicates which inventory source should be listed, either 'all', 'backpack', 'bank', 'clanvault', 'housevault' or 'housevendor' (default 'all')"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_QUERY_CLAN, (hbe)new fsj("determines if a specified resource is currently in a specified clan's vault"), new aan[]{new aan("clan_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the clan whose vault should be searched for the resource item")), new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the resource to search the clan's vault for the presence of"))});
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_LIST_CLAN, (hbe)new fsj("lists the entire contents of a specified clan's vault"), new aan[]{new aan("clan_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the name of the clan whose vault contents should be listed"))});
        this.a(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_SEAFORTRESS_INFO, (hbe)new fsj("lists the current clan owners and remaining invulnerability times of all sea-fortresses"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SET_CAMP, (hbe)new fsj("sets camp for the player"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SET_PLAYER_NAME, (hbe)new fsj("sets the player's first and last name"), new aan[]{new aan("first_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the new first name")), new aan("last_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the new last name"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_CORPSE, (hbe)new fsj("spawns a corpse for a specified creature"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resource to spawn a corpse for")), new aan("equipment_list", SFChatCommandParameter$TYPE.STRING, true, new fsj("set of items to spawn in the corpse"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_MONSTER, (hbe)new fsj("spawns a specified monster"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the monster to spawn"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_MONSTERS, (hbe)new fsj("spawns all monsters under the specified node in the resourcetree"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the monster to spawn"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_RESOURCE, (hbe)new fsj("spawns a specified resource"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resource to spawn"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_RESOURCE_MESH, (hbe)new fsj("spawns the meshobject for a specified resource"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the resource to spawn a meshobject for"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_WILDLIFE, (hbe)new fsj("spawns a specified wildlife"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("the wildlife to spawn"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_DUMP_ALL, (hbe)new fsj("logs all active specialeffects"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_SET_ENABLE_CREATION, (hbe)new fsj("sets whether or not specialeffects should be started on a node"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL, (hbe)new fsj("sets whether or not to show the access level specialeffect for all players"), new aan[]{new aan("boolean_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_START, (hbe)new fsj("starts a specified specialeffect"), new aan[]{new aan("specialeffectname", SFChatCommandParameter$TYPE.STRING, false, new fsj("the specialeffect to start"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_START_MAIN, (hbe)new fsj("starts a specified main specialeffect"), new aan[]{new aan("specialeffectname", SFChatCommandParameter$TYPE.STRING, false, new fsj("the specialeffect to start"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX, (hbe)new fsj("toggles the access level specialeffect"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TRANSACTION_TRIGGER_DEFAULT_FAILURE, (hbe)new fsj("sets in what way transactions should be triggered to fail."), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TRANSACTION_TRIGGER_FAILURE, (hbe)new fsj("sets whether or not to trigger transactions to fail"), new aan[]{new aan("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new fsj("the new value of the config option"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.XML_ATTRIBUTE_INFO_HARVESTER, (hbe)new fsj("starts the attributeinfoharvester tool"), new aan[]{new aan("write_to_file", SFChatCommandParameter$TYPE.BOOLEAN, true, new fsj("specifies whether or not the harvested info should be written to a file"))});
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.XML_RELOAD_MISSILE_INFO_LIST, (hbe)new fsj("reloads the missileinfolist.xml"), new aan[0]);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.XML_VERIFY_RESOURCE, (hbe)new fsj("verifies the resourcefiles of all descendants of a specified resource"), new aan[]{new aan("resource_name", SFChatCommandParameter$TYPE.STRING, false, new fsj("name of the resource to verify"))});
    }

    private SFGUID eE(boolean bl2) {
        if (bl2) {
            return this.Ix;
        }
        hiv hiv2 = (hiv)this.MessageDelegator.aKm().bkz().br(bvd.cWV);
        SFGUID sFGUID = hiv2.bqR();
        if (sFGUID == null) {
            return null;
        }
        return bvd.i(sFGUID, this.Ix.getNodeID());
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            return;
        }
        this.Ix = lzl2.Ix;
    }

    private void a(dap dap2) {
        if (dap2.cKp == null) {
            return;
        }
        if (dap2.cKq == null) {
            return;
        }
        if (dap2.ResourceTypes == null) {
            return;
        }
        if (dap2.ekL == null) {
            return;
        }
        SFGUID[] sFGUIDArray = dap2.cKp;
        SFGUID[] sFGUIDArray2 = dap2.cKq;
        int[] nArray = dap2.ResourceTypes;
        String[] stringArray = dap2.ekL;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray2.length == nArray.length);
        assert (nArray.length == stringArray.length);
        dux dux2 = hsj.bvJ();
        StringBuilder stringBuilder = new StringBuilder();
        int n2 = sFGUIDArray.length;
        for (int i2 = 0; i2 < n2; ++i2) {
            stringBuilder.append("[");
            stringBuilder.append(i2);
            stringBuilder.append("] ObjectGUID=");
            stringBuilder.append(sFGUIDArray[i2]);
            stringBuilder.append(" OwnerObjectGUID=");
            stringBuilder.append(sFGUIDArray2[i2]);
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(dux2.getName(nArray[i2]));
            stringBuilder.append("' XMLFile='");
            stringBuilder.append(stringArray[i2]);
            stringBuilder.append("'\n");
            stringBuilder.delete(0, stringBuilder.length());
        }
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForGamelogic$CommandTypes sFChatProxyForGamelogic$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForGamelogic$CommandTypes.ordinal(), sFChatProxyForGamelogic$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void ad(Object[] objectArray) {
        float f2 = ((koz)objectArray[0]).floatValue();
        akh akh2 = (akh)this.MessageDelegator.a(6162, this.GUID, bvd.cWq);
        akh2.aEB = f2;
        this.a(this.Ix, akh2);
    }

    private void bnv() {
        kof kof2 = this.MessageDelegator.aKm().bkz().br(bvd.cZb);
        if (kof2 instanceof dpb) {
            ((dpb)kof2).bym();
        }
    }

    private void bnw() {
        ibq ibq2 = (ibq)this.MessageDelegator.ef(2822);
        ibq2.i(this.GUID);
        ibq2.ey(true);
        ibq2.iIP = 3;
        ibq2.iIQ = false;
        ibq2.UG = null;
        this.MessageDelegator.a(ibq2);
    }

    private void ae(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        if (string.equals("")) {
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 7;
        gnw2.cV = string;
        gnw2.hwi = string2;
        gnw2.hwl = false;
        this.MessageDelegator.w(gnw2);
    }

    private void af(Object[] objectArray) {
        int n2;
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        String string3 = ((String)objectArray[2]).trim();
        if (string.equals("")) {
            return;
        }
        int n3 = 0;
        if (string2.length() >= 2) {
            n2 = 0;
            switch (string2.charAt(string2.length() - 1)) {
                case 'm': {
                    n2 = 1;
                    break;
                }
                case 'h': {
                    n2 = 60;
                    break;
                }
                case 'd': {
                    n2 = 1440;
                    break;
                }
                case 'w': {
                    n2 = 10080;
                    break;
                }
            }
            try {
                n3 = Integer.parseInt(string2.substring(0, string2.length() - 1));
                n3 *= n2;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        if (n3 <= 0) {
            this.m(new fsj("Invalid duration. Use <N>m|h|d|w e.g. 10m, 3h, 1d, 2w"));
            return;
        }
        n2 = 0;
        n2 = hip.acL.ordinal() >= SFPlayerAccessLevelType.MASTER.ordinal() ? Integer.MAX_VALUE : (hip.acL.ordinal() >= SFPlayerAccessLevelType.LEAD.ordinal() ? 10080 : (hip.acL.ordinal() >= SFPlayerAccessLevelType.SHIFTLEAD.ordinal() ? 4320 : (hip.acL.ordinal() >= SFPlayerAccessLevelType.EXPERIENCED.ordinal() ? 1440 : 0)));
        if (n3 > n2) {
            this.m(new fsj("Invalid duration. You can place at most " + n2 + " minute bans"));
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 7;
        gnw2.cV = string;
        gnw2.hwi = string3;
        gnw2.hwl = true;
        gnw2.hwj = n3;
        this.MessageDelegator.w(gnw2);
    }

    private void ag(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        djm djm2 = (djm)this.MessageDelegator.a(16642, this.GUID, this.Ix);
        djm2.FO = 1;
        djm2.cV = string;
        djm2.O = SFPlayerAccessLevelType.GAME_MASTER_01.ordinal();
        this.MessageDelegator.w(djm2);
    }

    private void ah(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = hsj.bvG().getType(string);
        if (n2 <= 0) {
            return;
        }
        float f2 = ((koz)objectArray[1]).floatValue();
        if (f2 <= 0.0f) {
            return;
        }
        float f3 = 0.0f;
        Object object = null;
        if (objectArray.length == 3) {
            if (objectArray[2] instanceof koz) {
                f3 = ((koz)objectArray[2]).floatValue();
                if (f3 <= 0.0f) {
                    return;
                }
            } else {
                object = objectArray[2];
            }
        } else if (objectArray.length == 4) {
            f3 = ((koz)objectArray[2]).floatValue();
            if (f3 <= 0.0f) {
                return;
            }
            object = objectArray[3];
        }
        this.a(6, n2, f2, f3, object);
    }

    private void ai(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "playMonster() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.isDescendant(n2, lft.kYa)) {
            dkh.c(5, "SFChatProxyForGamelogic", "playMonster() ResourceName '" + string + "' is not a monster.");
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 25;
        gnw2.hwj = n2;
        this.MessageDelegator.w(gnw2);
    }

    private void bnx() {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 26;
        this.MessageDelegator.w(gnw2);
    }

    private void bny() {
        fq fq2 = (fq)this.MessageDelegator.a(16647, this.GUID, this.Ix);
        this.MessageDelegator.w(fq2);
    }

    private void c(Object[] objectArray, boolean bl2) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 1;
        gnw2.cV = string;
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void bnz() {
        if (!hip.bqA()) {
            return;
        }
        try {
            hsj.bvT().clear();
            hsj.bvU().clear();
            String string = "xml-files/gamelogicinfo/missileinfolist.xml";
            dpl dpl2 = new dpl();
            dpl2.gL(string);
        }
        catch (iyg iyg2) {
            // empty catch block
        }
    }

    private void aj(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 8;
        gnw2.cV = string;
        this.MessageDelegator.w(gnw2);
    }

    private void bnA() {
        lit lit2 = (lit)this.MessageDelegator.aKm().bkz().br(bvd.cWX);
        if (lit2 != null) {
            lit2.bnA();
        }
    }

    private void bnB() {
        lit lit2 = (lit)this.MessageDelegator.aKm().bkz().br(bvd.cWX);
        if (lit2 != null) {
            lit2.bnB();
        }
    }

    private void ak(Object[] objectArray) {
        SFVector3 sFVector3 = SFVector3.fromString("[" + objectArray[0] + "]");
        if (sFVector3 == null) {
            return;
        }
        djh djh2 = (djh)this.MessageDelegator.a(1028, this.GUID, bvd.cUM);
        djh2.Position = sFVector3;
        djh2.Rotation = new jei();
        this.MessageDelegator.w(djh2);
    }

    private void al(Object[] objectArray) {
        float f2 = ((koz)objectArray[0]).floatValue();
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        ajr.aDv = f2;
    }

    private void am(Object[] objectArray) {
        float f2 = ((koz)objectArray[0]).floatValue();
        if (f2 <= 0.0f) {
            f2 = 0.0f + ajr.aDq;
        }
        if (ajr.aDu > (ajr.aDo = f2)) {
            ajr.aDu = ajr.aDo;
        }
    }

    private void an(Object[] objectArray) {
        float f2 = ((koz)objectArray[0]).floatValue();
        if (f2 > ajr.aDo) {
            f2 = ajr.aDo;
        } else if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        ajr.aDu = f2;
    }

    private void ao(Object[] objectArray) {
        float f2 = ((koz)objectArray[0]).floatValue();
        if (f2 < 0.0f) {
            f2 = 0.0f;
        }
        ajr.aDt = f2;
    }

    private void ap(Object[] objectArray) {
        float f2 = ((koz)objectArray[0]).floatValue();
        if (f2 < 1.0f) {
            f2 = 1.0f;
        }
        ajr.aDq = f2;
    }

    private void bnC() {
        hce hce2 = (hce)this.MessageDelegator.a(11062, this.GUID, this.Ix);
        this.MessageDelegator.w(hce2);
    }

    private void a(int n2, Object[] objectArray) {
        SFGUID sFGUID;
        assert (n2 > 0);
        assert (objectArray != null);
        boolean bl2 = true;
        if (objectArray.length == 2) {
            bl2 = ((hnz)objectArray[1]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        fff fff2 = (fff)this.MessageDelegator.a(16648, this.GUID, sFGUID);
        fff2.ConfigType = n2;
        fff2.aS = ((hnz)objectArray[0]).booleanValue();
        this.MessageDelegator.w(fff2);
    }

    private void aq(Object[] objectArray) {
        lut.lxC = ((hnz)objectArray[0]).booleanValue();
    }

    private void ar(Object[] objectArray) {
        boolean bl2;
        ajr.aDs = bl2 = ((hnz)objectArray[0]).booleanValue();
    }

    private void as(Object[] objectArray) {
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        String string = null;
        if (objectArray.length == 2 && (string = ((String)objectArray[1]).trim()).equals("")) {
            dkh.c(5, "SFChatProxyForGamelogic", "setGodMode() PlayerName is invalid.");
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        if (objectArray.length == 1) {
            gnw2.FO = 2;
            gnw2.hwl = bl2;
            gnw2.cV = null;
        } else {
            gnw2.FO = 3;
            gnw2.hwl = bl2;
            gnw2.cV = string;
        }
        this.MessageDelegator.w(gnw2);
    }

    private void at(Object[] objectArray) {
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 9;
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void bE(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        if (objectArray.length > 1) {
            gnw2.FO = 47;
            gnw2.hwl = ((hnz)objectArray[1]).booleanValue();
        } else {
            gnw2.FO = 48;
        }
        gnw2.cV = objectArray[0].toString();
        this.MessageDelegator.w(gnw2);
    }

    private void au(Object[] objectArray) {
        if (objectArray == null || objectArray.length != 2 || objectArray[0] == null || objectArray[1] == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "changePlayerName Invalid Params.");
            this.l(new lns("Invalid Params."));
            return;
        }
        String string = objectArray[0].toString().trim();
        String string2 = objectArray[1].toString().trim();
        if (string.equals("") || string2.equals("")) {
            dkh.c(5, "SFChatProxyForGamelogic", "changePlayerName New name " + string2 + " old name " + string);
            this.l(new lns("Invalid Params."));
            return;
        }
        String[] stringArray = string.split(" ");
        String[] stringArray2 = string2.split(" ");
        if (stringArray.length != 2 || stringArray2.length != 2) {
            dkh.c(5, "SFChatProxyForGamelogic", "changePlayerName Invalid Params.");
            this.l(new lns("Invalid Params."));
            return;
        }
        if (string.equalsIgnoreCase(string2)) {
            dkh.c(5, "SFChatProxyForGamelogic", "changePlayerName New name is the same with the old one.");
            this.l(new lns("New name is the same with the old one."));
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 27;
        gnw2.cV = string;
        gnw2.hwi = string2;
        this.MessageDelegator.w(gnw2);
    }

    private void av(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            dkh.c(5, "SFChatProxyForGamelogic", "setPlayerAccessLevel() PlayerName is invalid.");
            return;
        }
        String string2 = ((String)objectArray[1]).trim();
        if (string2.equals("")) {
            dkh.c(5, "SFChatProxyForGamelogic", "setPlayerAccessLevel() AccessLevelName is invalid.");
            return;
        }
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(string2);
        if (sFPlayerAccessLevelType == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "setPlayerAccessLevel() AccessLevelName '" + string2 + "' is invalid.");
            return;
        }
        djm djm2 = (djm)this.MessageDelegator.a(16642, this.GUID, this.Ix);
        djm2.FO = 1;
        djm2.cV = string;
        djm2.O = sFPlayerAccessLevelType.ordinal();
        this.MessageDelegator.w(djm2);
    }

    private void aw(Object[] objectArray) {
        assert (objectArray != null);
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        jro jro2 = (jro)this.MessageDelegator.a(16649, this.GUID, this.Ix);
        jro2.jOC = 1;
        jro2.Name = string;
        this.MessageDelegator.w(jro2);
        jro2 = (jro)this.MessageDelegator.a(16649, this.GUID, this.Ix);
        jro2.jOC = 2;
        jro2.Name = string2;
        this.MessageDelegator.w(jro2);
    }

    private void ax(Object[] objectArray) {
        List list;
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnCorpse() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.isDescendant(n2, lft.kYg) && !this.ResourceTree.isDescendant(n2, lft.kYd)) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnCorpse() ResourceName='" + string + "' is not a player or a monster.");
            return;
        }
        jrk jrk2 = (jrk)this.MessageDelegator.a(9237, this.GUID, this.Ix.getOSGUID());
        jrk2.bt = lmr.lnR;
        jrk2.SourceObjectGUID = this.Ix;
        jrk2.TargetObjectGUID = this.Ix;
        jrk2.ResourceType = n2;
        jrk2.DisplayName = string;
        if (objectArray.length > 1 && !(list = this.jv((String)objectArray[1])).isEmpty()) {
            jrk2.ctM = list.toArray(new ft[list.size()]);
        }
        this.a(this.Ix, jrk2);
    }

    private void ay(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnMonster() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.isDescendant(n2, lft.kYd)) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnMonster() ResourceName='" + string + "' is not a monster.");
            return;
        }
        jrk jrk2 = (jrk)this.MessageDelegator.a(9237, this.GUID, this.Ix.getOSGUID());
        jrk2.bt = lmr.lnY;
        jrk2.SourceObjectGUID = this.Ix;
        jrk2.TargetObjectGUID = this.Ix;
        jrk2.ResourceType = n2;
        jrk2.DisplayName = string;
        this.a(this.Ix, jrk2);
    }

    private void az(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnMonsters() MonsterResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.isDescendant(n2, lft.kYd)) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnMonsters() MonsterResourceName='" + string + "' is not a monster.");
            return;
        }
        jtz jtz2 = new jtz(hip.igT + "xml-files/server/resource/");
        if (!jtz2.exists()) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnMonsters() Directory 'xml-files/server/resource/' does not exist.");
            return;
        }
        jtz[] jtzArray = jtz2.bUB();
        boolean bl2 = true;
        for (int i2 = 0; i2 < jtzArray.length; ++i2) {
            String string2 = jtzArray[i2].getName();
            if (!string2.startsWith("r_") || !string2.endsWith(".xml")) continue;
            if ((string2 = string2.substring(0, string2.length() - 4)) == null || string2.trim().equals("")) {
                dkh.c(5, "SFChatProxyForGamelogic", "spawnMonsters() FileName is invalid.");
                continue;
            }
            int n3 = this.ResourceTree.getType(string2);
            if (n3 <= 0) {
                dkh.c(5, "SFChatProxyForGamelogic", "spawnMonsters() ResourceName '" + string2 + "' is invalid.");
                continue;
            }
            if (!this.ResourceTree.isDescendant(n3, n2)) continue;
            jrk jrk2 = (jrk)this.MessageDelegator.a(9237, this.GUID, this.Ix.getOSGUID());
            jrk2.bt = lmr.lnZ;
            jrk2.SourceObjectGUID = this.Ix;
            jrk2.TargetObjectGUID = this.Ix;
            jrk2.ResourceType = n3;
            jrk2.DisplayName = string2;
            this.a(this.Ix, jrk2);
        }
    }

    private void aA(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResource() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.isDescendant(n2, lft.kXY) && !this.ResourceTree.isDescendant(n2, lft.laB)) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResource() ResourceName='" + string + "' is not a gankable player or a prop.");
            return;
        }
        kjn kjn2 = (kjn)this.MessageDelegator.aKm().bkz().bu(bvd.cUM);
        SFGUID sFGUID = kjn2.cca().lif;
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResource() Could not find object " + sFGUID);
            return;
        }
        SFVector3 sFVector3 = ((drx)kof2).bu().getPosition();
        if (sFVector3 == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResource() Position is null.");
            return;
        }
        jei jei2 = len.mB(kjn2.cca().lif);
        if (jei2 == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResource() Rotation is null.");
            return;
        }
        cbr cbr2 = (cbr)this.MessageDelegator.a(9234, this.GUID, this.Ix.getOSGUID());
        cbr2.bt = lmr.lnQ;
        cbr2.SourceObjectGUID = this.Ix;
        cbr2.TargetObjectGUID = this.Ix;
        cbr2.ResourceType = n2;
        cbr2.Position = sFVector3;
        cbr2.Rotation = jei2;
        this.a(this.Ix, cbr2);
    }

    private void aB(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResourceMesh() ResourceName='" + string + "' is invalid.");
            return;
        }
        kjn kjn2 = (kjn)this.MessageDelegator.aKm().bkz().bu(bvd.cUM);
        SFGUID sFGUID = kjn2.cca().lif;
        kof kof2 = this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (kof2 == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResourceMesh() Could not find object " + sFGUID);
            return;
        }
        SFVector3 sFVector3 = ((drx)kof2).bu().getPosition();
        if (sFVector3 == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResourceMesh() Position is null.");
            return;
        }
        jei jei2 = len.mB(kjn2.cca().lif);
        if (jei2 == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnResourceMesh() Rotation is null.");
            return;
        }
        cbr cbr2 = (cbr)this.MessageDelegator.a(9234, this.GUID, sFGUID.getOSGUID());
        cbr2.bt = lmr.lnW;
        cbr2.SourceObjectGUID = kjn2.cca().lie;
        cbr2.TargetObjectGUID = kjn2.cca().lie;
        cbr2.ResourceType = n2;
        cbr2.Position = sFVector3;
        cbr2.Rotation = jei2;
        this.a(this.Ix, cbr2);
    }

    private void aC(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = this.ResourceTree.getType(string);
        if (n2 <= 0) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnWildlife() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.isDescendant(n2, lft.kYk)) {
            dkh.c(5, "SFChatProxyForGamelogic", "spawnWildlife() ResourceName='" + string + "' is not a wildlife.");
            return;
        }
        jrk jrk2 = (jrk)this.MessageDelegator.a(9237, this.GUID, this.Ix.getOSGUID());
        jrk2.bt = lmr.loa;
        jrk2.SourceObjectGUID = this.Ix;
        jrk2.TargetObjectGUID = this.Ix;
        jrk2.ResourceType = n2;
        jrk2.DisplayName = string;
        this.a(this.Ix, jrk2);
    }

    private void aD(Object[] objectArray) {
        if (!hip.bqA()) {
            return;
        }
        boolean bl2 = false;
        if (objectArray.length == 1) {
            bl2 = ((hnz)objectArray[0]).booleanValue();
        }
        dkh.aqz().a(SFOutSocket$OutSocketTypes.ATTRIBUTEINFOHARVESTER);
        try {
            kqo.kHw = false;
            String string = hip.igT + "xml-files/server/resource/";
            gwc gwc2 = new gwc(false);
            gwc2.a(string, bl2, false);
            kqo.kHw = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.l(new lns("Started harvester."));
        dkh.aqz().aqy();
    }

    private void aE(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return;
        }
        lyf lyf2 = (lyf)this.MessageDelegator.a(16651, this.GUID, this.Ix);
        lyf2.fiK = 1;
        lyf2.SpecialEffectType = n2;
        this.MessageDelegator.w(lyf2);
    }

    private void yB(int n2) {
        SFGUID sFGUID = bvd.i(this.Ix, this.GUID.getNodeID());
        cgs cgs2 = (cgs)this.MessageDelegator.a(4617, this.GUID, sFGUID);
        cgs2.SkillType = n2;
        this.MessageDelegator.w(cgs2);
    }

    private void aF(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n2 = lut.Q(string);
        if (n2 <= 0) {
            return;
        }
        lyf lyf2 = (lyf)this.MessageDelegator.a(16651, this.GUID, this.Ix);
        lyf2.fiK = 2;
        lyf2.SpecialEffectType = n2;
        this.MessageDelegator.w(lyf2);
    }

    private void aG(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            dkh.c(5, "SFChatProxyForGamelogic", "summonPlayer() PlayerName is invalid.");
            return;
        }
        jwx jwx2 = (jwx)this.MessageDelegator.a(16646, this.GUID, this.Ix);
        jwx2.FO = 1;
        jwx2.cV = string;
        this.MessageDelegator.w(jwx2);
    }

    private void d(Object[] objectArray, boolean bl2) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 4;
        gnw2.cV = string;
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void aH(Object[] objectArray) {
        float f2;
        String string = (String)objectArray[0];
        o o2 = this.lm(string);
        if (o2 == null) {
            this.m(new lns("Invalid coordinates: '" + string + "'"));
            return;
        }
        SFVector3 sFVector3 = hip.h(o2);
        if (sFVector3 == null) {
            this.m(new lns("Invalid coordinates: '" + string + "'"));
            return;
        }
        try {
            f2 = Float.parseFloat((String)objectArray[1]);
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 30;
        gnw2.Position = sFVector3;
        gnw2.hwk = f2;
        gnw2.hwi = (String)objectArray[2];
        this.MessageDelegator.d(gnw2);
    }

    private void e(Object[] objectArray, boolean bl2) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = SFVector3.fromString(string);
        if (sFVector3 == null) {
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 6;
        gnw2.hwl = bl2;
        gnw2.Position = sFVector3;
        this.MessageDelegator.w(gnw2);
    }

    private void aI(Object[] objectArray) {
        lit lit2;
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        float f2 = ((koz)objectArray[0]).floatValue();
        if (f2 <= 0.0f) {
            assert (false);
            return;
        }
        if (f2 > 1000.0f) {
            f2 = 1000.0f;
        }
        if ((lit2 = (lit)this.MessageDelegator.aKm().bkz().br(bvd.cWX)) == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 28;
        gnw2.Position = lit2.getCameraPosition();
        gnw2.hwi = lit2.bgT().toString();
        gnw2.hwk = f2;
        this.MessageDelegator.w(gnw2);
    }

    private o lm(String string) {
        int n2;
        int n3;
        int n4;
        int n5;
        StringTokenizer stringTokenizer = new StringTokenizer(string = string.trim().toLowerCase(), "'\"nsew ", true);
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        try {
            n5 = Integer.parseInt(stringTokenizer.nextToken());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        stringTokenizer.nextToken();
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        try {
            n4 = Integer.parseInt(stringTokenizer.nextToken());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        String string2 = stringTokenizer.nextToken();
        if (string2.equalsIgnoreCase("\"")) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            string2 = stringTokenizer.nextToken();
        }
        if (!string2.equalsIgnoreCase("e")) {
            if (string2.equalsIgnoreCase("w")) {
                n4 *= -1;
                n5 *= -1;
            } else {
                return null;
            }
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        stringTokenizer.nextToken();
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        try {
            n3 = Integer.parseInt(stringTokenizer.nextToken());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        stringTokenizer.nextToken();
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        try {
            n2 = Integer.parseInt(stringTokenizer.nextToken());
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        if (!stringTokenizer.hasMoreTokens()) {
            return null;
        }
        string2 = stringTokenizer.nextToken();
        if (string2.equalsIgnoreCase("\"")) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            string2 = stringTokenizer.nextToken();
        }
        if (!string2.equalsIgnoreCase("s")) {
            if (string2.equalsIgnoreCase("n")) {
                n2 *= -1;
                n3 *= -1;
            } else {
                return null;
            }
        }
        return new o(n5 * 60 + n4, n3 * 60 + n2);
    }

    private void f(Object[] objectArray, boolean bl2) {
        String string = (String)objectArray[0];
        o o2 = this.lm(string);
        if (o2 == null) {
            this.m(new lns("Invalid coordinates: '" + string + "'"));
            return;
        }
        SFVector3 sFVector3 = hip.h(o2);
        if (sFVector3 == null) {
            this.m(new lns("Invalid coordinates: '" + string + "'"));
            return;
        }
        sFVector3.y += 500.0f;
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 6;
        gnw2.hwl = bl2;
        gnw2.Position = sFVector3;
        this.MessageDelegator.w(gnw2);
    }

    private void g(Object[] objectArray, boolean bl2) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = hip.lI(string);
        if (sFVector3 == null) {
            return;
        }
        sFVector3.x += 480.0f;
        sFVector3.y += 500.0f;
        sFVector3.z += 480.0f;
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 6;
        gnw2.hwl = bl2;
        gnw2.Position = sFVector3;
        this.MessageDelegator.w(gnw2);
    }

    private void h(Object[] objectArray, boolean bl2) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 5;
        gnw2.hwi = ((String)objectArray[0]).trim();
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void i(Object[] objectArray, boolean bl2) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = bl2 ? 10 : 11;
        gnw2.cV = (String)objectArray[1];
        gnw2.hwi = (String)objectArray[0];
        this.MessageDelegator.w(gnw2);
    }

    private void aJ(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 12;
        if (objectArray.length > 0 && objectArray[0] != null) {
            gnw2.cV = (String)objectArray[0];
        }
        this.MessageDelegator.w(gnw2);
    }

    private void aK(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, bvd.cXr);
        gnw2.FO = 13;
        gnw2.cV = (String)objectArray[0];
        this.MessageDelegator.w(gnw2);
    }

    private void aL(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, bvd.cXr);
        gnw2.FO = 20;
        gnw2.cV = (String)objectArray[0];
        this.MessageDelegator.w(gnw2);
    }

    private void aM(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 22;
        gnw2.cV = (String)objectArray[0] + " " + (String)objectArray[1];
        this.MessageDelegator.w(gnw2);
    }

    private void bnD() {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 23;
        this.MessageDelegator.w(gnw2);
    }

    private void aN(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 24;
        gnw2.cV = (String)objectArray[0] + " " + (String)objectArray[1];
        this.MessageDelegator.w(gnw2);
    }

    private void aO(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 21;
        gnw2.cV = (String)objectArray[0] + " " + (String)objectArray[1];
        gnw2.hwi = (String)objectArray[2];
        this.MessageDelegator.w(gnw2);
    }

    private void aP(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 17;
        gnw2.cV = (String)objectArray[1];
        gnw2.hwj = ((lth)objectArray[0]).intValue();
        this.MessageDelegator.w(gnw2);
    }

    private void j(Object[] objectArray, boolean bl2) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 18;
        gnw2.cV = (String)objectArray[0];
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void aQ(Object[] objectArray) {
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 19;
        gnw2.cV = (String)objectArray[0];
        this.MessageDelegator.w(gnw2);
    }

    private void k(Object[] objectArray, boolean bl2) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 29;
        gnw2.cV = ((String)objectArray[0]).trim();
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void aR(Object[] objectArray) {
        assert (objectArray != null);
        boolean bl2 = ((hnz)objectArray[0]).booleanValue();
        for (guv guv2 : this.MessageDelegator.aKm().bkz().yw().values()) {
            if (guv2.bkB() != 0) continue;
            for (kof kof2 : guv2.bky()) {
                if (!(kof2 instanceof dll)) continue;
                dll dll2 = (dll)kof2;
                dll2.fq(bl2);
            }
        }
    }

    private void aqQ() {
        SFGUID sFGUID = bvd.i(this.Ix, this.GUID.getNodeID());
        dll dll2 = (dll)this.MessageDelegator.aKm().bkz().br(sFGUID);
        if (dll2 == null) {
            return;
        }
        dll2.aqQ();
    }

    private void bnE() {
        ldd ldd2 = (ldd)this.MessageDelegator.a(2052, this.GUID, bvd.cWX);
        ldd2.ConfigType = 3;
        this.MessageDelegator.w(ldd2);
    }

    private void b(int n2, Object[] objectArray) {
        SFGUID sFGUID;
        assert (n2 > 0);
        assert (objectArray != null);
        boolean bl2 = true;
        if (objectArray.length == 1) {
            bl2 = ((hnz)objectArray[0]).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        lgn lgn2 = (lgn)this.MessageDelegator.a(16641, this.GUID, sFGUID);
        lgn2.mL = n2;
        this.MessageDelegator.w(lgn2);
    }

    private void a(int n2, int n3, float f2, float f3, Object object) {
        SFGUID sFGUID;
        assert (n2 > 0);
        assert (n3 > 0);
        assert (f2 > 0.0f);
        boolean bl2 = true;
        if (object != null) {
            bl2 = ((hnz)object).booleanValue();
        }
        if ((sFGUID = this.eE(bl2)) == null) {
            return;
        }
        lgn lgn2 = (lgn)this.MessageDelegator.a(16641, this.GUID, sFGUID);
        lgn2.mL = n2;
        lgn2.EffectType = n3;
        lgn2.Duration = f2;
        lgn2.Magnitude = f3;
        if (!bl2) {
            lgn2.IW = this.Ix;
        }
        this.MessageDelegator.w(lgn2);
    }

    private void aS(Object[] objectArray) {
        boolean bl2;
        if (!hip.bqA()) {
            return;
        }
        hyk.iFW = bl2 = ((hnz)objectArray[0]).booleanValue();
    }

    private void aT(Object[] objectArray) {
        boolean bl2;
        if (!hip.bqA()) {
            return;
        }
        hyk.iFV = bl2 = ((hnz)objectArray[0]).booleanValue();
    }

    private void aU(Object[] objectArray) {
        if (!hip.bqA()) {
            return;
        }
        String string = (String)objectArray[0];
        int n2 = hsj.bvJ().getType(string);
        if (n2 <= 0) {
            return;
        }
        dkh.aqz().a(SFOutSocket$OutSocketTypes.XMLEDITOR);
        String string2 = hip.igT + "xml-files/server/resource/";
        hcy hcy2 = new hcy(false);
        boolean bl2 = hcy2.z(string2, n2);
        if (bl2) {
            this.l(new lns("One or more resourcefiles were successfully verified."));
        } else {
            this.l(new lns("One or more resourcefiles failed to be verified."));
        }
        dkh.aqz().aqy();
    }

    private void aV(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 31;
        gnw2.cV = ((String)objectArray[0]).trim();
        gnw2.hwi = "Clan Info";
        this.MessageDelegator.w(gnw2);
    }

    private void aW(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        String string = null;
        int n2 = 10;
        float f2 = 0.0f;
        for (Object object : objectArray) {
            if (object instanceof String) {
                string = ((String)object).trim();
                continue;
            }
            if (object instanceof lth) {
                n2 = ((lth)object).intValue();
                continue;
            }
            if (!(object instanceof koz)) continue;
            f2 = (int)((koz)object).floatValue() - 1;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 32;
        gnw2.cV = string;
        gnw2.hwj = n2;
        gnw2.hwk = f2;
        gnw2.hwi = "Clan Members";
        this.MessageDelegator.w(gnw2);
    }

    private void aX(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 33;
        gnw2.cV = ((String)objectArray[0]).trim();
        gnw2.hwi = "Clan Relations";
        this.MessageDelegator.w(gnw2);
    }

    private void aY(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 34;
        gnw2.cV = ((String)objectArray[0]).trim();
        gnw2.hwi = "Clan Holdings";
        this.MessageDelegator.w(gnw2);
    }

    private void aZ(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "showClanCityOwner() : MessageDelegator is null!");
            assert (false);
            return;
        }
        String string = ((String)objectArray[0]).trim();
        boolean bl2 = string.toLowerCase().startsWith("regex:");
        if (bl2 && (string = string.substring(6).trim()).isEmpty()) {
            this.m(new lns("City name parameter invalid! Must contain more than just 'regex:'! Command aborted!"));
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 35;
        gnw2.cV = string;
        gnw2.hwl = bl2;
        this.MessageDelegator.w(gnw2);
    }

    private void ba(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            dkh.c(5, "SFChatProxyForGamelogic", "showClanCityHistory() : MessageDelegator is null!");
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 36;
        gnw2.cV = ((String)objectArray[0]).trim();
        this.MessageDelegator.w(gnw2);
    }

    private void bb(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        String string = null;
        int n2 = 10;
        float f2 = 0.0f;
        for (Object object : objectArray) {
            if (object instanceof String) {
                string = ((String)object).trim();
                continue;
            }
            if (object instanceof lth) {
                n2 = ((lth)object).intValue();
                continue;
            }
            if (!(object instanceof koz)) continue;
            f2 = (int)((koz)object).floatValue() - 1;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 37;
        gnw2.cV = string;
        gnw2.hwj = n2;
        gnw2.hwk = f2;
        this.MessageDelegator.w(gnw2);
    }

    private void bc(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 38;
        gnw2.cV = ((String)objectArray[0]).trim();
        this.MessageDelegator.w(gnw2);
    }

    private void bd(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 41;
        gnw2.cV = ((String)objectArray[0]).trim();
        gnw2.hwi = ((String)objectArray[1]).trim();
        this.MessageDelegator.w(gnw2);
    }

    private void be(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 42;
        gnw2.cV = ((String)objectArray[0]).trim();
        if (objectArray.length > 1) {
            gnw2.hwi = ((String)objectArray[1]).trim();
        }
        this.MessageDelegator.w(gnw2);
    }

    private void bf(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 43;
        gnw2.cV = ((String)objectArray[0]).trim();
        gnw2.hwi = ((String)objectArray[1]).trim();
        this.MessageDelegator.w(gnw2);
    }

    private void bg(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 44;
        gnw2.cV = ((String)objectArray[0]).trim();
        this.MessageDelegator.w(gnw2);
    }

    private void bnF() {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        gnw gnw2 = (gnw)this.MessageDelegator.a(16645, this.GUID, this.Ix);
        gnw2.FO = 45;
        this.MessageDelegator.w(gnw2);
    }
}

