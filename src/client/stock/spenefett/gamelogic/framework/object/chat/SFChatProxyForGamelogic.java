// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.ArrayList;
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.darkfall.alignment.SFRaceAlliance;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForGamelogic$CommandTypes;
import spenefett.gamelogic.framework.object.environment.SFEnvironment;
import spenefett.gamelogic.framework.object.functionobject.SFFunctionConstants;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.object.specialeffect.SFSpecialEffectConstants;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.input.gamelogic.SFCameraManager;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFOutSocket$OutSocketTypes;
import spenefett.util.SFVector3;

public class SFChatProxyForGamelogic
extends bkm {
    private static final int chum = 50;
    private boolean Initialized = false;
    private SFGUID jva = null;

    public SFChatProxyForGamelogic() {
        super(new bbf(SFChatProxyForGamelogic.class, bja.jtu, "ChatProxyForGamelogic", new dao[0], null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4869: {
                this.aaa((mrl)sFResponseBase);
                break;
            }
            default: {
                super.receiveResponse(sFResponseBase);
            }
        }
    }

    @Override
    public final void aab(int n, Object[] objectArray, String string) {
        if (this.jva == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "onChatCommand() Dropping command " + n + " - PlayerObjectServerGUID not set yet.");
            return;
        }
        SFChatProxyForGamelogic$CommandTypes[] sFChatProxyForGamelogic$CommandTypesArray = (SFChatProxyForGamelogic$CommandTypes[])SFChatProxyForGamelogic$CommandTypes.class.getEnumConstants();
        SFChatProxyForGamelogic$CommandTypes sFChatProxyForGamelogic$CommandTypes = sFChatProxyForGamelogic$CommandTypesArray[n];
        switch (sFChatProxyForGamelogic$CommandTypes.ordinal()) {
            case 0: {
                this.aac(1, objectArray);
                break;
            }
            case 1: {
                this.aac(3, objectArray);
                break;
            }
            case 2: {
                this.dtu();
                break;
            }
            case 3: {
                this.aac(2, objectArray);
                break;
            }
            case 4: {
                this.aac(4, objectArray);
                break;
            }
            case 5: {
                this.aac(5, objectArray);
                break;
            }
            case 6: {
                this.adb(objectArray);
                break;
            }
            case 7: {
                this.aac(7, objectArray);
                break;
            }
            case 8: {
                this.aac(8, objectArray);
                break;
            }
            case 9: {
                this.aac(9, objectArray);
                break;
            }
            case 10: {
                this.aac(10, objectArray);
                break;
            }
            case 11: {
                this.ade(objectArray);
                break;
            }
            case 12: {
                this.ada(objectArray);
                break;
            }
            case 13: {
                this.adr(objectArray);
                break;
            }
            case 14: {
                this.aik(objectArray);
                break;
            }
            case 15: {
                this.dtz();
                break;
            }
            case 16: {
                this.dua();
                break;
            }
            case 17: {
                this.duf();
                break;
            }
            case 18: {
                this.adl(objectArray);
                break;
            }
            case 19: {
                this.adf(objectArray);
                break;
            }
            case 20: {
                this.adg(objectArray);
                break;
            }
            case 21: {
                this.adh(objectArray);
                break;
            }
            case 22: {
                this.adi(objectArray);
                break;
            }
            case 23: {
                this.adj(objectArray);
                break;
            }
            case 24: {
                this.aab(1, objectArray);
                break;
            }
            case 25: {
                this.aab(42, objectArray);
                break;
            }
            case 26: {
                this.aab(43, objectArray);
                break;
            }
            case 27: {
                this.aab(44, objectArray);
                break;
            }
            case 28: {
                this.aab(45, objectArray);
                break;
            }
            case 29: {
                this.aab(2, objectArray);
                break;
            }
            case 30: {
                this.aab(3, objectArray);
                break;
            }
            case 31: {
                this.aab(4, objectArray);
                break;
            }
            case 32: {
                this.aab(5, objectArray);
                break;
            }
            case 33: {
                this.aab(6, objectArray);
                break;
            }
            case 34: {
                this.aab(7, objectArray);
                break;
            }
            case 35: {
                this.aab(8, objectArray);
                break;
            }
            case 36: {
                this.aab(35, objectArray);
                break;
            }
            case 37: {
                this.aab(9, objectArray);
                break;
            }
            case 38: {
                this.aab(10, objectArray);
                break;
            }
            case 39: {
                this.aab(11, objectArray);
                break;
            }
            case 40: {
                this.aab(12, objectArray);
                break;
            }
            case 41: {
                this.aab(13, objectArray);
                break;
            }
            case 42: {
                this.aab(14, objectArray);
                break;
            }
            case 43: {
                this.aab(15, objectArray);
                break;
            }
            case 44: {
                this.aab(16, objectArray);
                break;
            }
            case 45: {
                this.aab(17, objectArray);
                break;
            }
            case 46: {
                this.aab(18, objectArray);
                break;
            }
            case 47: {
                this.aab(19, objectArray);
                break;
            }
            case 49: {
                this.dtx();
                break;
            }
            case 48: {
                this.aab(20, objectArray);
                break;
            }
            case 50: {
                this.aab(21, objectArray);
                break;
            }
            case 51: {
                this.aab(41, objectArray);
                break;
            }
            case 52: {
                this.aab(22, objectArray);
                break;
            }
            case 53: {
                this.aab(23, objectArray);
                break;
            }
            case 54: {
                this.aab(24, objectArray);
                break;
            }
            case 55: {
                this.aab(25, objectArray);
                break;
            }
            case 56: {
                this.acn(objectArray);
                break;
            }
            case 57: {
                this.acq(objectArray);
                break;
            }
            case 58: {
                this.act(objectArray);
                break;
            }
            case 59: {
                this.acu(objectArray);
                break;
            }
            case 60: {
                this.acv(objectArray);
                break;
            }
            case 61: {
                this.acw(objectArray);
                break;
            }
            case 158: {
                this.acx(objectArray);
                break;
            }
            case 159: {
                this.acy(objectArray);
                break;
            }
            case 62: {
                this.acz(objectArray);
                break;
            }
            case 63: {
                this.aac(objectArray, true);
                break;
            }
            case 91: {
                this.adq(objectArray);
                break;
            }
            case 64: {
                this.adm(objectArray);
                break;
            }
            case 65: {
                if (SFDarkfallConfig.dep.ordinal() < SFPlayerAccessLevelType.GAME_MASTER_02.ordinal()) break;
                this.adn(objectArray);
                break;
            }
            case 66: {
                this.ado(objectArray);
                break;
            }
            case 174: {
                this.aib(objectArray);
                break;
            }
            case 67: {
                this.aad(objectArray, true);
                break;
            }
            case 68: {
                this.aad(objectArray, false);
                break;
            }
            case 116: {
                this.adp(objectArray);
                break;
            }
            case 69: {
                this.acp(objectArray);
                break;
            }
            case 70: {
                this.aac(objectArray, false);
                break;
            }
            case 71: {
                this.add(objectArray);
                break;
            }
            case 72: {
                this.aef(objectArray);
                break;
            }
            case 73: 
            case 78: {
                this.aae(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_PLAYER);
                break;
            }
            case 74: 
            case 79: {
                this.aaf(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_POSITION);
                break;
            }
            case 77: 
            case 82: {
                this.aag(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_COORD);
                break;
            }
            case 75: 
            case 80: {
                this.aah(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_TILE);
                break;
            }
            case 76: 
            case 81: {
                this.aai(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_CITY);
                break;
            }
            case 83: 
            case 84: {
                this.aaj(objectArray, sFChatProxyForGamelogic$CommandTypes == SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_ENABLE);
                break;
            }
            case 85: {
                this.aeh(objectArray);
                break;
            }
            case 86: {
                this.aei(objectArray);
                break;
            }
            case 92: {
                this.aej(objectArray);
                break;
            }
            case 94: {
                this.aek(objectArray);
                break;
            }
            case 95: {
                this.dud();
                break;
            }
            case 96: {
                this.ael(objectArray);
                break;
            }
            case 93: {
                this.aem(objectArray);
                break;
            }
            case 89: {
                this.aen(objectArray);
                break;
            }
            case 87: {
                this.aak(objectArray, true);
                break;
            }
            case 88: {
                this.aak(objectArray, false);
                break;
            }
            case 90: {
                this.aeo(objectArray);
                break;
            }
            case 175: {
                this.aic(objectArray);
                break;
            }
            case 215: {
                this.bwd(true);
                break;
            }
            case 216: {
                this.bwd(false);
                break;
            }
            case 217: {
                this.ajk(objectArray);
                break;
            }
            case 218: {
                this.ajl(objectArray);
                break;
            }
            case 97: {
                this.adc(objectArray);
                break;
            }
            case 98: {
                this.dtw();
                break;
            }
            case 99: {
                this.aeg(objectArray);
                break;
            }
            case 100: {
                this.aal(objectArray, true);
                break;
            }
            case 101: {
                this.aal(objectArray, false);
                break;
            }
            case 102: {
                this.aev(objectArray);
                break;
            }
            case 103: {
                this.aew(objectArray);
                break;
            }
            case 104: {
                this.aex(objectArray);
                break;
            }
            case 105: {
                this.aey(objectArray);
                break;
            }
            case 106: {
                this.aez(objectArray);
                break;
            }
            case 107: {
                this.afa(objectArray);
                break;
            }
            case 108: {
                this.afb(objectArray);
                break;
            }
            case 109: {
                this.afc(objectArray);
                break;
            }
            case 110: {
                this.afd(objectArray);
                break;
            }
            case 111: {
                this.afe(objectArray);
                break;
            }
            case 112: {
                this.aff(objectArray);
                break;
            }
            case 113: {
                this.afg(objectArray);
                break;
            }
            case 114: {
                this.afh(objectArray);
                break;
            }
            case 115: {
                this.duh();
                break;
            }
            case 117: {
                this.afi(objectArray);
                break;
            }
            case 118: {
                this.afj(objectArray);
                break;
            }
            case 119: {
                this.afk(objectArray);
                break;
            }
            case 120: {
                this.ahu(objectArray);
                break;
            }
            case 121: {
                this.ahv(objectArray);
                break;
            }
            case 122: {
                this.ahw(objectArray);
                break;
            }
            case 123: {
                this.dub();
                break;
            }
            case 124: {
                this.ads(objectArray);
                break;
            }
            case 125: {
                this.adt(objectArray);
                break;
            }
            case 126: {
                this.adu(objectArray);
                break;
            }
            case 128: {
                this.aii(objectArray);
                break;
            }
            case 162: {
                this.aie(objectArray);
                break;
            }
            case 180: {
                this.aid(objectArray);
                break;
            }
            case 188: {
                this.amt(5, 0);
                break;
            }
            case 189: {
                this.aip(objectArray);
                break;
            }
            case 190: {
                this.amt(4, 0);
                break;
            }
            case 192: {
                this.aih(objectArray);
                break;
            }
            case 193: {
                this.aaa(119, 0, 0.0f, null);
                break;
            }
            case 191: {
                this.aiu(objectArray);
                break;
            }
            case 220: {
                this.amt(10, this.aad(objectArray, 0));
                break;
            }
            case 224: {
                this.aiw(objectArray);
                break;
            }
            case 225: {
                this.aiy(objectArray);
                break;
            }
            case 237: {
                this.aix(objectArray);
                break;
            }
            case 238: {
                this.wqo();
                break;
            }
            case 221: {
                this.amt(11, 0);
                break;
            }
            case 194: {
                this.aaa(120, 0, 0.0f, null);
                break;
            }
            case 204: {
                this.aaa(objectArray, 1, "slayer_points_grant");
                break;
            }
            case 222: {
                this.aaa(137, 0, 0.0f, null);
                break;
            }
            case 219: {
                this.air(objectArray);
                break;
            }
            case 205: {
                this.aaa(objectArray, -1, "slayer_points_remove");
                break;
            }
            case 206: {
                this.aiz(objectArray);
                break;
            }
            case 207: {
                this.aaa(objectArray, 1, 79, "set_essence_for_player <amount> <player>");
                break;
            }
            case 208: {
                this.aja(objectArray);
                break;
            }
            case 209: {
                this.aaa(objectArray, 0, 90, "mastery_cd_for_player <player>");
                break;
            }
            case 210: {
                this.aab(objectArray, 1, "slayer_points_grant_for_player");
                break;
            }
            case 211: {
                this.aab(objectArray, -1, "slayer_points_remove_for_player");
                break;
            }
            case 212: {
                this.aaa(objectArray, 1, 123, "slayer_give_talisman_for_player <tier 1-5> <player>");
                break;
            }
            case 213: {
                this.aaa(objectArray, 0, 131, "slayer_complete_for_player <player>");
                break;
            }
            case 214: {
                this.aaa(objectArray, 0, 129, "slayer_talisman_purge_for_player <player>");
                break;
            }
            case 223: {
                this.ajb(objectArray);
                break;
            }
            case 229: {
                this.ajc(objectArray);
                break;
            }
            case 230: {
                this.ajd(objectArray);
                break;
            }
            case 231: {
                this.aje(objectArray);
                break;
            }
            case 232: {
                this.ajf(objectArray);
                break;
            }
            case 233: {
                this.ajg(objectArray);
                break;
            }
            case 234: {
                this.ajh(objectArray);
                break;
            }
            case 235: {
                this.aji(objectArray);
                break;
            }
            case 236: {
                this.ajj(objectArray);
                break;
            }
            case 195: {
                this.ais(objectArray);
                break;
            }
            case 196: {
                this.amt(6, 0);
                break;
            }
            case 202: {
                this.aaa(130, 0, 0.0f, null);
                break;
            }
            case 203: {
                this.aaa(131, 0, 0.0f, null);
                break;
            }
            case 201: {
                this.aaa(129, 0, 0.0f, null);
                break;
            }
            case 200: {
                this.aaa(128, 0, 0.0f, null);
                break;
            }
            case 197: {
                this.aiq(objectArray);
                break;
            }
            case 198: {
                this.ait(objectArray);
                break;
            }
            case 199: {
                this.aaa(127, 0, 0.0f, null);
                break;
            }
            case 187: {
                this.aiv(objectArray);
                break;
            }
            case 181: {
                this.aaa(92, 0, 0.0f, null);
                break;
            }
            case 163: {
                this.aif(objectArray);
                break;
            }
            case 168: {
                this.aaa(90, 0, 0.0f, null);
                break;
            }
            case 169: {
                this.aaa(93, 0, 0.0f, null);
                break;
            }
            case 170: {
                this.aaa(94, 0, 0.0f, null);
                break;
            }
            case 171: {
                this.aaa(97, 0, 0.0f, null);
                break;
            }
            case 182: {
                this.aio(objectArray);
                break;
            }
            case 183: {
                this.aaa(108, 0, 0.0f, null);
                break;
            }
            case 184: {
                this.ain(objectArray);
                break;
            }
            case 185: {
                this.aaa(111, 0, 0.0f, null);
                break;
            }
            case 186: {
                this.aaa(112, 0, 0.0f, null);
                break;
            }
            case 226: {
                this.aaa(139, 0, 0.0f, null);
                break;
            }
            case 227: {
                String string2 = objectArray != null && objectArray.length > 0 && objectArray[0] != null ? String.valueOf(objectArray[0]).trim() : "";
                this.aaa(141, 0, 0.0f, string2);
                break;
            }
            case 228: {
                this.aaa(142, 0, 0.0f, null);
                break;
            }
            case 178: {
                this.aaa(100, 0, 0.0f, null);
                break;
            }
            case 172: {
                this.ahy(objectArray);
                break;
            }
            case 173: {
                this.unn();
                break;
            }
            case 176: {
                this.aij(objectArray);
                break;
            }
            case 179: {
                this.vir();
                break;
            }
            case 177: {
                this.vis();
                break;
            }
            case 127: {
                this.adv(objectArray);
                break;
            }
            case 129: {
                this.adw(objectArray);
                break;
            }
            case 130: {
                this.adx(objectArray);
                break;
            }
            case 131: {
                this.ady(objectArray);
                break;
            }
            case 132: {
                this.dtt();
                break;
            }
            case 133: {
                this.adk(objectArray);
                break;
            }
            case 134: {
                this.aep(objectArray);
                break;
            }
            case 135: {
                this.aeb(objectArray);
                break;
            }
            case 136: {
                this.aea(objectArray);
                break;
            }
            case 137: {
                this.due();
                break;
            }
            case 138: {
                this.atq(SFSkillConstants.vxt);
                break;
            }
            case 139: {
                this.atq(SFSkillConstants.vxu);
                break;
            }
            case 140: {
                this.atq(SFSkillConstants.vxy);
                break;
            }
            case 141: {
                this.atq(SFSkillConstants.vyc);
                break;
            }
            case 142: {
                this.aec(objectArray);
                break;
            }
            case 143: {
                this.aee(objectArray);
                break;
            }
            case 155: {
                this.duc();
                break;
            }
            case 144: {
                this.aed(objectArray);
                break;
            }
            case 145: {
                this.aeq(objectArray);
                break;
            }
            case 146: {
                this.aer(objectArray);
                break;
            }
            case 147: {
                this.adz(objectArray);
                break;
            }
            case 148: {
                this.dty();
                break;
            }
            case 149: {
                this.aes(objectArray);
                break;
            }
            case 150: {
                this.dug();
                break;
            }
            case 151: {
                this.aeu(objectArray);
                break;
            }
            case 152: {
                this.aet(objectArray);
                break;
            }
            case 153: {
                this.aco(objectArray);
                break;
            }
            case 154: {
                this.dts();
                break;
            }
            case 156: {
                this.acr(objectArray);
                break;
            }
            case 157: {
                this.acs(objectArray);
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public final void cne() {
        assert (this.Initialized);
        this.dta();
        super.cne();
        this.Initialized = false;
    }

    @Override
    public final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.BINDSTONE_RECALL, new nmc("teleports to the bindstone position"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.CAPITAL_RECALL, new nmc("teleports to the capital city bindstone position"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.HOUSE_RECALL, new nmc("teleports to the house position"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.STUCK, new nmc("makes the player unstuck"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.PLAYER_ALIASES, new nmc("Get character's previous aliases"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the character name to get old aliases for"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.PLAYTIME_QUERY.ordinal(), "playtime", new nmc("shows your total account playtime"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.NEWPLAYER_HELPER, new nmc("joins or rejoins the New Player chat channel for this session"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.NEWPLAYER_LEAVE, new nmc("leaves the New Player chat channel for this session"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.PVP_ATTRIBUTE_SET, new nmc("Sets the value of the player pvp flag"), new SFChatCommandParameter[]{new SFChatCommandParameter("pvp_option_value", SFChatCommandParameter$TYPE.STRING, false, new nmc("the value of the pvp flag."))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.CAMERA_TOGGLE_UNARMED_VIEW, new nmc("saves the current camera position and rotation"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_COMMIT_SUICIDE, new nmc("makes either your player or the targeted object commit suicide"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_CREATE_PICKUP_SPAWNER, new nmc("creates a pickup spawner"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_DUMP_ENGINE_DATA, new nmc("prints the content of the engine"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_DUMP_PLAYER_SESSION_MANAGER, new nmc("prints the content of a playersessionmanager on the server"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_GANK, new nmc("ganks either your player or the targeted object"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_KILL_EXTERNAL_OBJECT, new nmc("kills either your mount or the targeted object's mount"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_EFFECT, new nmc("performs a specified effect with a specified duration on either your player or the targeted object"), new SFChatCommandParameter[]{new SFChatCommandParameter("effect_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the effect to perform")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the duration of the effect")), new SFChatCommandParameter("magnitude", SFChatCommandParameter$TYPE.FLOAT, true, new nmc("the magnitude of the effect")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_INVULNERABILITY_EFFECT, new nmc("makes either your player or the targeted object invulnerable for period of time"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_SLASHING_DAMAGE, new nmc("performs a slashing effect on either your player or the targeted object"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ACTION_PERFORM_SLASHING_EFFECT, new nmc("make either your player or the targeted object receive a slashing effect"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.ACTION_REVIVE, new nmc("revives either your player or the targeted object"), new SFChatCommandParameter[]{new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ADM_MAKE_GAME_MASTER, new nmc("sets the access level of a specified player to game master"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to change access level for"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.ADM_SET_PLAYER_ACCESS_LEVEL, new nmc("sets the access level of a specified player to a specified level"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to change access level for")), new SFChatCommandParameter("access_level_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name access level"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAM, nfb.clad, new SFChatCommandParameter[]{new SFChatCommandParameter("sub", SFChatCommandParameter$TYPE.STRING, false, nfb.clae), new SFChatCommandParameter("arg1", SFChatCommandParameter$TYPE.STRING, true, nfb.claf), new SFChatCommandParameter("arg2", SFChatCommandParameter$TYPE.STRING, true, nfb.claf), new SFChatCommandParameter("arg3", SFChatCommandParameter$TYPE.STRING, true, nfb.claf)});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CAMERA_POSITION_RESTORE, new nmc("sets the current camera position and rotation to the stored position and rotation"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CAMERA_POSITION_SAVE, new nmc("toggles whether or not unarmed weapon mode should use the first or third person camera view."), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_ENABLE_PROGRESSIVE_UPDATE, new nmc("sets whether or not progressive update of the camera speed is enabled"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_FAST, new nmc("sets the new fast camera speed"), new SFChatCommandParameter[]{new SFChatCommandParameter("fast_speed", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new fast camera speed"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_MAX, new nmc("sets the new maximum camera speed"), new SFChatCommandParameter[]{new SFChatCommandParameter("max_speed", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new maximum camera speed"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_NORMAL, new nmc("sets the new normal camera speed"), new SFChatCommandParameter[]{new SFChatCommandParameter("normal_speed", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new normal camera speed"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_SLOW, new nmc("sets the new slow camera speed"), new SFChatCommandParameter[]{new SFChatCommandParameter("slow_speed", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new slow camera speed"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.CAMERA_SPEED_SET_UPDATE_DELTA, new nmc("sets the new update delta value to use when either increasing or decreasing the camera speed"), new SFChatCommandParameter[]{new SFChatCommandParameter("update_delta", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the new update delta"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AUTO_PARRY, new nmc("sets whether or not to automatically parry all effects that can be parried"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AI_THREAT_TABLE, new nmc("sets whether monsters use the accumulating threat/aggro table (issue #293)"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AI_GROUP_STRATEGY, new nmc("sets whether spawnpoints run pack group strategy - focus fire and regroup (issue #293)"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AI_MOB_FEAR, new nmc("sets whether monsters can panic and flee (issue #293)"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AI_ANTI_CIRCLE, new nmc("sets whether monsters keep pace with a circle-strafing target (issue #293)"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_AUTOSTACK_NEW_ITEMS, new nmc("sets whether or not to autostack new items created by the equip chatcommands"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_DO_DECAPITATE, new nmc("sets whether or not you will be decapitated the next time you are killed"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_DO_HEADBASH, new nmc("sets whether or not you will be headbashed the next time you are killed"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_ADMIN_COMMANDS_IN_STANDALONE, new nmc("sets whether or not admin commands can be used in standalone"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_ANY_REGENERATION, new nmc("sets whether or not regeneration of any attribute is enabled for an object"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_GLOBAL_REGENERATION, new nmc("sets whether or not global regeneration is enabled"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_HEALTH_REGENERATION, new nmc("sets whether or not regeneration of health is enabled for an object"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option")), new SFChatCommandParameter("send_to_self", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("send message to myself or to targeted object"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_MONSTERS_ENTER_GANKMODE, new nmc("sets whether or not monsters can enter gankmode when they die"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENABLE_SELF_DAMAGE_AFFECTING_ALIGNMENT_SUSPICIOUS, new nmc("sets whether or not self damage will affect your alignment_suspicious"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENTER_DEATH, new nmc("sets whether or not you will always die and never enter gankmode when you are killed"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_ENTER_GANKMODE, new nmc("sets whether or not you will always enter gankmode when you are killed"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_CHARGING_TIMERS, new nmc("sets whether or not the performing timer for the enchantment skill should be overrided in order to reduce its length"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_ENCHANTMENT_TIMER, new nmc("sets whether or not the performing timer for the enchantment skill should be overrided in order to reduce its length"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_RECALL_TIMERS, new nmc("sets whether or not all recall timers for skills should be overrided in order to reduce their length"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_RESTART_BLOCKING_TIMERS, new nmc("sets whether or not all restart blocking timers for skills should be overrided in order to reduce their length"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_OVERRIDE_TELEPORT_TIMERS, new nmc("sets whether or not the performing timers for the teleport skills should be overrided in order to reduce their length"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_CONVERT_TO_PERMANENT_MODIFICATION, new nmc("sets whether or not the value of modifiers created by the action_perform_effect chatcommand should be permanently added to the attribute when the modifiers are removed"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_TICK_TO_CHANGE_VALUE, new nmc("sets whether or not to tick modifiers created by the action_perform_effect chatcommand"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PERFORM_EFFECT_USE_LAYER_STACKABLE, new nmc("sets whether to put modifiers created by the action_perform_effect chatcommand in layer_stackable or layer_magical_negative/layer_magical_positive"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_SKIP_INVULNERABILITY_AFTER_SPAWNING, new nmc("sets whether or not we should skip making a player invulnerable after spawning"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_PRINT_VALUES, new nmc("prints the values of all the gamelogic config options"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_TARGET_SELF, new nmc("sets whether or not you will be the predefined target of skills"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_RESEARCH_CRAFTED, new nmc("sets whether or not you need crafted items to create research schematics"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config options"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_COMMON_WEAPON_PROPERTY_VALUES, new nmc("sets whether or not common weapon property values should be used for all melee weapons"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_SHORT_CORPSE_TIMER, new nmc("sets whether or not a corpse should use the short and not the long timer"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_USE_SHORT_GANKMODE_TIMER, new nmc("sets whether or not a creature should use the short and not the long gankmode timer"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CONFIG_VISUALIZE_TARGET_HARVESTING, new nmc("sets whether or not target harvesting should be visualized"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.CHANGE_GLOBAL_LOOT_TIME_INTERVAL, new nmc("sets the interval time for dropping phat l00t"), new SFChatCommandParameter[]{new SFChatCommandParameter("interval", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the interval (in minutes) between drops. Set to -1 for defaults"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_WORLD_EVENT_TRIGGER, new nmc("triggers a world event immediately (mine/grove). Optional: tier 0=Lesser, 1=Standard, 2=Colossal"), new SFChatCommandParameter[]{new SFChatCommandParameter("tier", SFChatCommandParameter$TYPE.STRING, true, new nmc("0=Lesser, 1=Standard, 2=Colossal; omit for random"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_WORLD_EVENT_STATUS, new nmc("shows the current state of all world events (position, state, timers)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_SAY, new nly("sends an on-screen message to all players"), new SFChatCommandParameter[]{new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.STRING, false, new nly("the message to show on-screen")), new SFChatCommandParameter("color", SFChatCommandParameter$TYPE.STRING, true, new nly("optional color: palette name (e.g. 'red') or 6/8-char hex (e.g. 'ff8800')"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_SAY_PLAYER, new nly("sends an on-screen message to a specific player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nly("the full character name (First Last) of the target player")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.STRING, false, new nly("the message to show on the target's screen")), new SFChatCommandParameter("color", SFChatCommandParameter$TYPE.STRING, true, new nly("optional color: palette name (e.g. 'red') or 6/8-char hex (e.g. 'ff8800')"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_ANNOUNCEMENT, new nmc("Adds an announcement message"), new SFChatCommandParameter[]{new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.STRING, false, new nmc("the announcement message"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_BAN, new nmc("kicks and bans a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to ban")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.STRING, false, new nmc("the duration of the ban, e.g. 10m / 3h / 7d / 2w")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.STRING, false, new nmc("the message shown to the banned player"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_UNBAN, new nmc("unbans a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to unban")), new SFChatCommandParameter("unban_reason", SFChatCommandParameter$TYPE.STRING, true, new nmc("The reason of the unban"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MUTE, new nmc("globally mute a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to mute")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.STRING, false, new nmc("the duration of the mute, e.g. 10m / 3h / 7d / 2w")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.STRING, false, new nmc("the message shown to the muted player")), new SFChatCommandParameter("silent", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("specify if the player should see the reason"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_UNMUTE, new nmc("unmute a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_NEWPLAYER_MUTE, new nmc("mutes a player in the New Player chat channel: they can still read it but not write in it (online or offline)"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character")), new SFChatCommandParameter("reason", SFChatCommandParameter$TYPE.SINGLE_STRING, true, new nmc("the reason shown to the player and logged with the mute"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_NEWPLAYER_UNMUTE, new nmc("lifts a New Player chat mute so the player can write in it again"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_VOICEMUTE, new nmc("globally mute a specified player's voice chat"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to voice mute")), new SFChatCommandParameter("duration", SFChatCommandParameter$TYPE.STRING, false, new nmc("the duration of the mute, e.g. 10m / 3h / 7d / 2w, or perm for permanent")), new SFChatCommandParameter("reason", SFChatCommandParameter$TYPE.SINGLE_STRING, true, new nmc("the reason shown to the muted player"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_VOICEUNMUTE, new nmc("lift a player's voice chat mute"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to voice unmute"))});
        this.aaa(SFPlayerAccessLevelType.SHIFTLEAD, SFChatProxyForGamelogic$CommandTypes.GM_FORCE_RECALL_OF_PLAYER, new nmc("forces a recall of a specified player to the current position of the game master"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to recall"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_GODMODE, new nmc("sets the godmode of either the game master or another specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("godmode", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of godmode")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the name of the player to change the godmode of"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_INVISIBILITY, new nmc("sets the invisibility of the game master"), new SFChatCommandParameter[]{new SFChatCommandParameter("invisible", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new invisibility state"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_HIDE, new nmc("chat_server_cmd_gm_hide_desc"), new SFChatCommandParameter[]{new SFChatCommandParameter("hide", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("chat_server_cmd_gm_hide_param_hide_desc"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_PERSIST_DROPS, new nmc("toggles whether item bags you drop on the ground persist without a decay timer (on) or decay normally (off)"), new SFChatCommandParameter[]{new SFChatCommandParameter("enabled", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("true to make your dropped bags persist, false to restore normal decay"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_UNLOCK_RECIPE, new nmc("chat_server_cmd_gm_unlock_recipe_desc"), new SFChatCommandParameter[]{new SFChatCommandParameter("recipe_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("chat_server_cmd_gm_unlock_recipe_param_recipe_name_desc"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_LOCK_RECIPE, new nmc("chat_server_cmd_gm_lock_recipe_desc"), new SFChatCommandParameter[]{new SFChatCommandParameter("recipe_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("chat_server_cmd_gm_lock_recipe_param_recipe_name_desc"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_TRIAL_ACCOUNT, new nmc("queries or sets the trial-account status of a specific player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to query or set the trial-account status of")), new SFChatCommandParameter("trial", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("the new trial account state to set"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_KICK, new nmc("kicks a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player to kick")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the message shown to the kicked player"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_RECALL_OF_PLAYER, new nmc("requests a recall of a specified player to the current position of the game master"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the player to recall"))});
        this.aaa(SFPlayerAccessLevelType.SHIFTLEAD, SFChatProxyForGamelogic$CommandTypes.GM_RESET_CAMP_FLAG, new nmc("resets the camp flag for a player so that he respawns at his bindstone"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the player to kick"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_PLAYER, new nmc("teleports the game master to the current position of a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the player to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_POSITION, new nmc("teleports the game master to a specified position"), new SFChatCommandParameter[]{new SFChatCommandParameter("position", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the position to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_COORD, new nmc("teleports the game master to a specified coordinate"), new SFChatCommandParameter[]{new SFChatCommandParameter("coordinate", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the coordinate to teleport to, format: 1'2W 3'4S"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_TILE, new nmc("teleports the game master to a specified tile"), new SFChatCommandParameter[]{new SFChatCommandParameter("tile_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the tile to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_TELEPORT_TO_CITY, new nmc("teleports the game master to a specified player city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the city to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_PLAYER, new nmc("teleports the game master to the current position of a specified player"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the player to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_AREA_MESSAGE, new nmc("Sends a system message to all players in an area"), new SFChatCommandParameter[]{new SFChatCommandParameter("position", SFChatCommandParameter$TYPE.STRING, false, new nmc("coordinates")), new SFChatCommandParameter("radius", SFChatCommandParameter$TYPE.STRING, false, new nmc("sphere radius")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("message"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_POSITION, new nmc("teleports the game master to a specified position"), new SFChatCommandParameter[]{new SFChatCommandParameter("position", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the position to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_COORD, new nmc("teleports the game master to a specified coordinate"), new SFChatCommandParameter[]{new SFChatCommandParameter("coordinate", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the coordinate to teleport to, format: 1'2W 3'4S"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_TILE, new nmc("teleports the game master to a specified tile"), new SFChatCommandParameter[]{new SFChatCommandParameter("tile_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the tile to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_QUICK_TELEPORT_TO_CITY, new nmc("teleports the game master to a specified player city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the city to teleport to"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_JUMP, new nmc("jumps the game master a specified distance in the looked at direction (Max 1000)"), new SFChatCommandParameter[]{new SFChatCommandParameter("jump_distance", SFChatCommandParameter$TYPE.FLOAT, false, new nmc("the distance to jump the player (Max 1000)"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_ENABLE, new nmc("enables anticheat monitoring of a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("monitor_types", SFChatCommandParameter$TYPE.STRING, false, new nmc("comma-separated list of monitor types: all,cfunc,plog")), new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character to monitor"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_DISABLE, new nmc("disables anticheat monitoring of a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("monitor_types", SFChatCommandParameter$TYPE.STRING, false, new nmc("comma-separated list of monitor types: all,cfunc,plog")), new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character to stop monitoring"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_MONITOR_LIST, new nmc("list anticheat monitors"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, true, new nmc("the name of the character to check for monitors"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_MONITOR, new nmc("toggle manual monitoring of a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character to monitor"))});
        this.aaa(SFPlayerAccessLevelType.SHIFTLEAD, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_ITEM_LIST, new nmc("show all items belonging to a character"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_POPUP_TELL, new nmc("send a popup tell to a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the message"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_WARN, new nmc("send a warning popup tell to a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character")), new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the message"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_ATTACH, new nmc("attach to a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character"))});
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_CHANGE_NAME, new nmc("change the name of a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_DETACH, new nmc("detach from player"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_CLEARITEMS, new nmc("delete all items from a player"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the first name of the character")), new SFChatCommandParameter("character_last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the last name of the character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_SET_NEWBIE_PROTECTION, new nmc("set the remaining newbie protection time for a character"), new SFChatCommandParameter[]{new SFChatCommandParameter("time", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("number of seconds")), new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character"))});
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForGamelogic$CommandTypes.GM_ENABLE_NEWBIE_PROTECTION, new nmc("enable newbie protection for a character"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.GM_DISABLE_NEWBIE_PROTECTION, new nmc("disable newbie protection for a character"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the character"))});
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForGamelogic$CommandTypes.GM_LIST_PLAYERS, new nmc("list the 10 first player names containing a string"), new SFChatCommandParameter[]{new SFChatCommandParameter("character_name_substring", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the string to search for"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_LIST_NEARBY, new nmc("lists players near you, ordered by distance"), new SFChatCommandParameter[]{new SFChatCommandParameter("radius", SFChatCommandParameter$TYPE.STRING, true, new nmc("search radius in meters (optional, defaults to 50)"))});
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_15, SFChatProxyForGamelogic$CommandTypes.GM_PLAY_MONSTER, new nmc("lets the player control a specified monster"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resourcename of the monster"))});
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_15, SFChatProxyForGamelogic$CommandTypes.GM_PLAY_MONSTER_NO_MORE, new nmc("stops the playing of the current monster"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_NOTIFY_ENABLE, new nmc("enables notification of on/off-line status for an account/character"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the account/character to enable notification of on/off-line state changes for"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_NOTIFY_DISABLE, new nmc("enables notification of on/off-line status for an account/character"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the account/character to disable notification of on/off-line state changes for"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_INFO, new nmc("retrieves an overview of a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the clan to recieve overview information about"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_MEMBERS, new nmc("retrieves information about memebers of a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan to receive member information about")), new SFChatCommandParameter("list_size", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the maximum number of clan members to list (default: 10, max: 500)")), new SFChatCommandParameter("start_index", SFChatCommandParameter$TYPE.FLOAT, true, new nmc("the one-based integral start index to begin listing members from"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_RELATIONS, new nmc("retrieves information about the relationships of a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan to receive relationship information about"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLAN_HOLDINGS, new nmc("retrieves information about the holdings of a specific clan"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan to receive holdings information about"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_OWNER, new nmc("displays the current owner of a specified clan city/cities"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name, or partial name, of the city to display the owner of (city name can be partial - to use a regex search pattern, start parameter with 'regex:', without the 's)"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_HISTORY, new nmc("displays a list of all ownership changes for a specified city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the city to display the ownership history of"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_CLANCITY_BINDSTONE, new nmc("displays a list of all players currently bound to a clan city's bindstone"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the city to list the players that are currently bound to its bindstone")), new SFChatCommandParameter("list_size", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the maximum number of bound players to list (default: 10, max: 500)")), new SFChatCommandParameter("start_index", SFChatCommandParameter$TYPE.FLOAT, true, new nmc("the one-based integral start index to begin listing bound players from"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_CHANGE_RACE_ALLIANCE_CITY_OWNER, new nmc("change owner of a race alliance city"), new SFChatCommandParameter[]{new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name, or partial name, of the city")), new SFChatCommandParameter("race_alliance", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the new owning race alliance (use Unknown to make city neutral)"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_PLAYER_BINDSTONE, new nmc("displays the name of the bindstone that a specified player is currently bound to"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of the player whose currently binded bindstone's name should be displayed"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_QUERY_PLAYER, new nmc("determines if a specified resource is currently in a specified player's inventory"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player whose inventory should be searched for the resource item")), new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the resource to search the players inventory for the presence of"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_LIST_PLAYER, new nmc("lists the entire contents of a specified player's inventory"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the player whose inventory contents should be listed")), new SFChatCommandParameter("inventory_source", SFChatCommandParameter$TYPE.STRING, true, new nmc("indicates which inventory source should be listed, either 'all', 'backpack', 'bank', 'clanvault', 'housevault' or 'housevendor' (default 'all')"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_QUERY_CLAN, new nmc("determines if a specified resource is currently in a specified clan's vault"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan whose vault should be searched for the resource item")), new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the resource to search the clan's vault for the presence of"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INVENTORY_LIST_CLAN, new nmc("lists the entire contents of a specified clan's vault"), new SFChatCommandParameter[]{new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan whose vault contents should be listed"))});
        this.aaa(SFPlayerAccessLevelType.NOOB, SFChatProxyForGamelogic$CommandTypes.GM_SEAFORTRESS_INFO, new nmc("lists the current clan owners and remaining invulnerability times of all sea-fortresses"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_SEAFORTRESS_TIME_ADJUST, new nmc("alters the vulnerability timer for a specific sea-fortress"), new SFChatCommandParameter[]{new SFChatCommandParameter("fortress_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the sea-fortress to adjust the vulnerability timer for")), new SFChatCommandParameter("timer_adjust", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the number of hours to add, or subtract, from the timer"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_MAINTENANCE, new nmc("adjusts the maintenance timer for a specific clan holding"), new SFChatCommandParameter[]{new SFChatCommandParameter("holding_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan holding to adjust the maintenance timer for")), new SFChatCommandParameter("time_adjust", SFChatCommandParameter$TYPE.STRING, false, new nmc("signed time delta to add or subtract, e.g. -1h, 10m, 1d, 1w"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_MAINTENANCE_PRINT, new nmc("prints the current maintenance time for a specific clan holding"), new SFChatCommandParameter[]{new SFChatCommandParameter("holding_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the name of the clan holding to print the maintenance time for"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_NODEVAULT, new nmc("prints holding node vault status, 'open' triggers the open telegraph (issue #304)"), new SFChatCommandParameter[]{new SFChatCommandParameter("action_or_vault", SFChatCommandParameter$TYPE.STRING, true, new nmc("optional: 'open' to trigger the payout, or a vault name filter for status")), new SFChatCommandParameter("vault_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("optional vault name (with 'open'); omit for the first vault"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_CITYBUFF, new nmc("queries, activates (free) or expires a clan-city holding buff (issue #307)"), new SFChatCommandParameter[]{new SFChatCommandParameter("subcommand", SFChatCommandParameter$TYPE.STRING, false, new nmc("'status', 'activate' or 'expire'")), new SFChatCommandParameter("city_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the clan city name (required for activate/expire)")), new SFChatCommandParameter("buff_key", SFChatCommandParameter$TYPE.STRING, true, new nmc("the buff key, e.g. keep, church, fightersguild, magesguild (required for activate/expire)"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_CLANTASKS, new nmc("queries, rolls, credits or completes clan task board state (issue #308)"), new SFChatCommandParameter[]{new SFChatCommandParameter("subcommand", SFChatCommandParameter$TYPE.STRING, false, new nmc("'status', 'roll', 'credit', 'complete', 'autopay', 'capital', 'capitalpreview' or 'capitalsweep'")), new SFChatCommandParameter("clan_name", SFChatCommandParameter$TYPE.STRING, true, new nmc("the clan name (capitalpreview: a holding name or x,z; quote names with spaces)")), new SFChatCommandParameter("arg", SFChatCommandParameter$TYPE.STRING, true, new nmc("roll: 'daily'/'weekly'; credit: points; complete: slot 0-6; capital: holding, 'clear', 'status' or 'resetcd'"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SET_CAMP, new nmc("sets camp for the player"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SET_PLAYER_NAME, new nmc("sets the player's first and last name"), new SFChatCommandParameter[]{new SFChatCommandParameter("first_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the new first name")), new SFChatCommandParameter("last_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the new last name"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_CORPSE, new nmc("spawns a corpse for a specified creature"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resource to spawn a corpse for")), new SFChatCommandParameter("equipment_list", SFChatCommandParameter$TYPE.STRING, true, new nmc("set of items to spawn in the corpse"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_MONSTER, new nmc("spawns a specified monster"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the monster to spawn"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_MONSTERS, new nmc("spawns all monsters under the specified node in the resourcetree"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the monster to spawn"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_PACK, new nmc("spawns N monsters of a resource node, picking concrete monsters under it (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the monster or category to spawn from")), new SFChatCommandParameter("count", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("how many to spawn (1-50)"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SUMMON_PET, new nmc("summons a personal cosmetic pet that follows you"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the pet resource to summon"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.DISMISS_PET, new nmc("dismisses your personal cosmetic pet"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.COMPANION, new nmc("summons an autonomous test companion (dev tool)"), new SFChatCommandParameter[]{new SFChatCommandParameter("role", SFChatCommandParameter$TYPE.STRING, false, new nmc("tank, healer or dps")), new SFChatCommandParameter("race", SFChatCommandParameter$TYPE.STRING, true, new nmc("alfar, dwarf, human, mahirim, mirdain or ork")), new SFChatCommandParameter("gender", SFChatCommandParameter$TYPE.STRING, true, new nmc("male or female"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.COMPANION_ATTACK, new nmc("orders your companions to attack what you are looking at (no target = stand down)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.COMPANION_DISMISS, new nmc("dismisses your pet and all test companions"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_RESOURCE, new nmc("spawns a specified resource"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resource to spawn"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_RESOURCE_MESH, new nmc("spawns the meshobject for a specified resource"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the resource to spawn a meshobject for"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPAWN_WILDLIFE, new nmc("spawns a specified wildlife"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("the wildlife to spawn"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_DUMP_ALL, new nmc("logs all active specialeffects"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_SET_ENABLE_CREATION, new nmc("sets whether or not specialeffects should be started on a node"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_10, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_SHOW_ACCESS_LEVEL_SFX_FOR_ALL, new nmc("sets whether or not to show the access level specialeffect for all players"), new SFChatCommandParameter[]{new SFChatCommandParameter("boolean_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_START, new nmc("starts a specified specialeffect"), new SFChatCommandParameter[]{new SFChatCommandParameter("specialeffectname", SFChatCommandParameter$TYPE.STRING, false, new nmc("the specialeffect to start"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_START_MAIN, new nmc("starts a specified main specialeffect"), new SFChatCommandParameter[]{new SFChatCommandParameter("specialeffectname", SFChatCommandParameter$TYPE.STRING, false, new nmc("the specialeffect to start"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SPECIALEFFECT_TOGGLE_ACCESS_LEVEL_SFX, new nmc("toggles the access level specialeffect"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SET_MASTERY, new nmc("sets a pve mastery to an exact level and activates it (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7")), new SFChatCommandParameter("level", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the level to set, 0-50"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_ESSENCE, new nmc("fills your ancient essence pool while a mastery is under test"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_LEVEL, new nmc("sets the level of a mastery you are testing"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7")), new SFChatCommandParameter("level", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the level to set, 1-50"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.SLAYER_BOARD, new nmc("lists the slayer contracts you can take"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SLAYER_TAKE, new nmc("takes a slayer contract by its number from the board"), new SFChatCommandParameter[]{new SFChatCommandParameter("number", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the contract number shown by slayer_board")), new SFChatCommandParameter("rarity", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("dev: 0 Common, 1 Uncommon, 2 Rare, 3 Epic (default: as dealt)"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.SLAYER_STATUS, new nmc("shows your slayer level, points and current contract"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SLAYER_BUY, new nmc("spends slayer points on a slayer cache key, a mastery orb or an ancient orb"), new SFChatCommandParameter[]{new SFChatCommandParameter("item", SFChatCommandParameter$TYPE.STRING, true, new nmc("key, orb or ancient - a key when left out"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_COMPLETE, new nmc("finishes your first held slayer contract and pays it out (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TELEGRAPH_ME, new nmc("toggles the attack telegraph on your OWN area casts, for tuning it (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TELEGRAPH_TEST, new nmc("draws the attack marker at an exact radius, no monster needed (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("radius", SFChatCommandParameter$TYPE.STRING, true, new nmc("radius in metres, 2-30; omit for 10")), new SFChatCommandParameter("seconds", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("how long it stays up; omit for 30"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TELEGRAPH_DIST, new nmc("how far you are from the last telegraph_test centre, in metres (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.SLAYER_GUIDE_PATH, new nmc("chooses your Slayer path (sent by the path window)"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the mastery the path follows"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.MASTERY_RANK, new nmc("runs one of your mastery's unlocked abilities at a lower rank, or back at its highest (slots 0-4 the abilities, 4 the capstone, 5 the aura)"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7")), new SFChatCommandParameter("slot", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("0-4 the abilities in track order (4 = capstone), 5 = aura")), new SFChatCommandParameter("rank", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("0-4, at most the rank you have unlocked (for the aura, tier 1-5 is 0-4)"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.GM_SURVEY, new nmc("switches an in-game survey on or off; on also posts the survey's announcement"), new SFChatCommandParameter[]{new SFChatCommandParameter("survey_id", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the SurveyID in darkfall.survey")), new SFChatCommandParameter("on_or_off", SFChatCommandParameter$TYPE.STRING, false, new nmc("true or 1 to switch it on, false or 0 to switch it off"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.AUTO_EAT_TOGGLE, new nmc("switches auto-eat from the paperdoll food slot on or off"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MOUNT_SKIN_EXAMPLES, new nmc("shows or hides the unreleased mount skins in your Mount Skins preview, marked Example (dev tool, preview only)"), new SFChatCommandParameter[]{new SFChatCommandParameter("on_or_off", SFChatCommandParameter$TYPE.STRING, true, new nmc("on or off; without it the preview toggles"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.SLAYER_GUIDE_LESSON, new nmc("confirms you have read the Slayer's rule (sent by the lesson window)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.SLAYER_ABANDON, new nmc("abandons a slayer contract"), new SFChatCommandParameter[]{new SFChatCommandParameter("number", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("which contract, from slayer_status; omit for the first"))});
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.SLAYER_TALISMAN, new nmc("shows what your worn slayer talisman rolled, and what it is worth"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SLAYER_BUY_RECALL, new nmc("buys the Slayer's slow bindstone recall"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SLAYER_TURNIN, new nmc("hands in every contract you have finished (dev: no proximity check yet)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_TALISMAN_PURGE, new nmc("destroys every slayer talisman you are carrying, sealed or not"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_GIVE_TALISMAN, new nmc("rolls a slayer talisman of the given tier into your pack (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("tier", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("1 Fine, 2 Superior, 3 Exceptional, 4 Peerless, 5 Immaculate"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_POINTS_GRANT, new nmc("grants yourself slayer points (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how many points to add"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_XP_GRANT, new nmc("grants yourself Slayer XP, level-ups included (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much Slayer XP to add"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_GUIDE_RESTART, new nmc("starts your Slayer guide again at the next Slayer Master (GM)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_POINTS_REMOVE, new nmc("removes slayer points from yourself, never below 0 (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how many points to take away"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SLAYER_DEV_POINTS, new nmc("grants slayer points (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how many points to add"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.SLAYER_BUY_SLOT, new nmc("spends slayer points on one more contract you can hold at once"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_FORGET, new nmc("unlearns a mastery you are testing, so another can be bought"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SET_ESSENCE, new nmc("sets your ancient essence pool (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the essence amount to set"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SET_MASTERY_FOR_PLAYER, new nmc("sets another player's pve mastery to an exact level and activates it"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("berserker, cutthroat, vanguard, elementalist, oracle, blightcaller, deadeye or 1-7")), new SFChatCommandParameter("level", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the level to set, 0-50")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SET_ESSENCE_FOR_PLAYER, new nmc("sets another player's ancient essence pool"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the essence amount to set")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_FORGET_FOR_PLAYER, new nmc("unlearns one of another player's masteries, or all of them"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("a mastery name, 1-7, or all")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_CD_FOR_PLAYER, new nmc("resets another player's mastery cooldowns"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_POINTS_GRANT_FOR_PLAYER, new nmc("grants another player slayer points"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how many points to add")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_POINTS_REMOVE_FOR_PLAYER, new nmc("removes slayer points from another player, never below 0"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how many points to take away")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_GIVE_TALISMAN_FOR_PLAYER, new nmc("rolls a slayer talisman of the given tier into another player's pack"), new SFChatCommandParameter[]{new SFChatCommandParameter("tier", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("1 Fine, 2 Superior, 3 Exceptional, 4 Peerless, 5 Immaculate")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_COMPLETE_FOR_PLAYER, new nmc("completes another player's first held slayer contract"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_TALISMAN_PURGE_FOR_PLAYER, new nmc("destroys every slayer talisman another player is carrying"), new SFChatCommandParameter[]{new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_XP_GRANT_FOR_PLAYER, new nmc("grants another player Slayer XP, level-ups included"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much Slayer XP to add")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_SET_LEVEL, new nmc("sets your Slayer level, down as well as up (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("level", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the Slayer level, 1 to 100"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_SET_LEVEL_FOR_PLAYER, new nmc("sets another player's Slayer level, down as well as up"), new SFChatCommandParameter[]{new SFChatCommandParameter("level", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("the Slayer level, 1 to 100")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_XP_GRANT, new nmc("grants your active mastery XP, level-ups included, up to its gate (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much mastery XP to add"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_XP_GRANT_FOR_PLAYER, new nmc("grants another player's active mastery XP, level-ups included, up to its gate"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much mastery XP to add")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_XP_REMOVE, new nmc("removes Slayer XP from yourself, never below 0 (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much Slayer XP to take away"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.SLAYER_XP_REMOVE_FOR_PLAYER, new nmc("removes Slayer XP from another player, never below 0"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much Slayer XP to take away")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_XP_REMOVE, new nmc("removes XP from your active mastery, never below 0 (GM)"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much mastery XP to take away"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_XP_REMOVE_FOR_PLAYER, new nmc("removes XP from another player's active mastery, never below 0"), new SFChatCommandParameter[]{new SFChatCommandParameter("amount", SFChatCommandParameter$TYPE.INTEGER, false, new nmc("how much mastery XP to take away")), new SFChatCommandParameter("player_name", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("the name of a character"))});
        this.aaa(SFPlayerAccessLevelType.LEAD, SFChatProxyForGamelogic$CommandTypes.MASTERY_CD, new nmc("resets mastery alteration, capstone and swap cooldowns (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_CAPSTONE, new nmc("activates your mastery capstone ability (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_AURA, new nmc("toggles your mastery party aura (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_TAUNT, new nmc("marks all nearby monsters onto you (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_RAIN, new nmc("checks the Deadeye Rain of Arrows gates (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.PVP_MARK, new nmc("marks you as if a player had just hit you, so PvP rules can be tested alone (dev/testing)"), new SFChatCommandParameter[]{new SFChatCommandParameter("seconds", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("seconds to leave on the window, for watching it expire"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.DEBUFF_ME, new nmc("puts three debuffs from every cleansable family on you (dev/testing)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForGamelogic$CommandTypes.MASTERY_SWAP, new nmc("begin the ten-second switch to another mastery"), new SFChatCommandParameter[]{new SFChatCommandParameter("mastery", SFChatCommandParameter$TYPE.STRING, false, new nmc("which mastery to switch to"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.MASTERY_GATE, new nmc("spend orbs to open your mastery's next ten levels (GM - players use a Mastery Trial at Slayer Master Aero)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.WHERE_AM_I, new nmc("says your exact world position, facing and tile (dev tool)"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INSTANCES, new nmc("lists the instance islands and opens a menu to travel to one"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INSTANCE_GOTO, new nmc("travels from the mainland to an instance island"), new SFChatCommandParameter[]{new SFChatCommandParameter("instance", SFChatCommandParameter$TYPE.STRING, false, new nmc("its number in /gm_instances, or its id"))});
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForGamelogic$CommandTypes.GM_INSTANCE_RETURN, new nmc("returns from an instance island to where you left the mainland"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TRANSACTION_TRIGGER_DEFAULT_FAILURE, new nmc("sets in what way transactions should be triggered to fail."), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.TRANSACTION_TRIGGER_FAILURE, new nmc("sets whether or not to trigger transactions to fail"), new SFChatCommandParameter[]{new SFChatCommandParameter("config_value", SFChatCommandParameter$TYPE.BOOLEAN, false, new nmc("the new value of the config option"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.XML_ATTRIBUTE_INFO_HARVESTER, new nmc("starts the attributeinfoharvester tool"), new SFChatCommandParameter[]{new SFChatCommandParameter("write_to_file", SFChatCommandParameter$TYPE.BOOLEAN, true, new nmc("specifies whether or not the harvested info should be written to a file"))});
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.XML_RELOAD_MISSILE_INFO_LIST, new nmc("reloads the missileinfolist.xml"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForGamelogic$CommandTypes.XML_VERIFY_RESOURCE, new nmc("verifies the resourcefiles of all descendants of a specified resource"), new SFChatCommandParameter[]{new SFChatCommandParameter("resource_name", SFChatCommandParameter$TYPE.STRING, false, new nmc("name of the resource to verify"))});
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_10, SFChatProxyForGamelogic$CommandTypes.ENV_TOGGLE_STATE, new nmc("request current environment info"), new SFChatCommandParameter[0]);
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_10, SFChatProxyForGamelogic$CommandTypes.ENV_SET_TIME, new nmc("force the environment to a certain time in the range: 0 - 100"), new SFChatCommandParameter[]{new SFChatCommandParameter("percent", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the percentage of time used in the current day"))});
        this.aaa(SFPlayerAccessLevelType.GAME_MASTER_10, SFChatProxyForGamelogic$CommandTypes.ENV_SET_REALSEC_GAMETIMESEC, new nmc("configure the amount of real seconds per game time second"), new SFChatCommandParameter[]{new SFChatCommandParameter("integer", SFChatCommandParameter$TYPE.INTEGER, true, new nmc("the number of seconds you want"))});
    }

    private SFGUID ahq(boolean bl) {
        if (bl) {
            return this.jva;
        }
        cho cho2 = (cho)this.MessageDelegator.kbw().kbs().aad(net.bpbf);
        SFGUID sFGUID = cho2.fvw();
        if (sFGUID == null) {
            return null;
        }
        return net.acu(sFGUID, this.jva.getNodeID());
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            return;
        }
        this.jva = ett2.jva;
    }

    private void aaa(mrl mrl2) {
        if (mrl2.ajev == null) {
            return;
        }
        if (mrl2.bncs == null) {
            return;
        }
        if (mrl2.ResourceTypes == null) {
            return;
        }
        if (mrl2.bncu == null) {
            return;
        }
        SFGUID[] sFGUIDArray = mrl2.ajev;
        SFGUID[] sFGUIDArray2 = mrl2.bncs;
        int[] nArray = mrl2.ResourceTypes;
        String[] stringArray = mrl2.bncu;
        assert (sFGUIDArray.length == sFGUIDArray2.length);
        assert (sFGUIDArray2.length == nArray.length);
        assert (nArray.length == stringArray.length);
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        StringBuilder stringBuilder = new StringBuilder();
        int n = sFGUIDArray.length;
        for (int i = 0; i < n; ++i) {
            stringBuilder.append("[");
            stringBuilder.append(i);
            stringBuilder.append("] ObjectGUID=");
            stringBuilder.append(sFGUIDArray[i]);
            stringBuilder.append(" OwnerObjectGUID=");
            stringBuilder.append(sFGUIDArray2[i]);
            stringBuilder.append(" ResourceType='");
            stringBuilder.append(sFListItemTree.dww(nArray[i]));
            stringBuilder.append("' XMLFile='");
            stringBuilder.append(stringArray[i]);
            stringBuilder.append("'\n");
            stringBuilder.delete(0, stringBuilder.length());
        }
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForGamelogic$CommandTypes sFChatProxyForGamelogic$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForGamelogic$CommandTypes.ordinal(), sFChatProxyForGamelogic$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void acn(Object[] objectArray) {
        float f = ((nfu)objectArray[0]).sbe();
        gns gns2 = (gns)this.MessageDelegator.aap(6162, this.GUID, net.bozr);
        gns2.ajmb = f;
        this.aad(this.jva, gns2);
    }

    private void aco(Object[] objectArray) {
        Object object;
        int n = -1;
        if (objectArray != null && objectArray.length > 0 && objectArray[0] != null) {
            object = objectArray[0].toString().trim();
            try {
                int n2 = Integer.parseInt((String)object);
                if (n2 >= 0 && n2 <= 2) {
                    n = n2;
                }
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        object = (got)this.MessageDelegator.aap(6170, this.getGUID(), net.bozo);
        ((got)object).ziw = n;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void dts() {
        got got2 = (got)this.MessageDelegator.aap(6170, this.getGUID(), net.bozo);
        got2.ziw = -2;
        this.MessageDelegator.abd(got2);
    }

    private void dtt() {
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bpfw);
        if (sFObject instanceof doy) {
            ((doy)sFObject).jdf();
        }
    }

    private void dtu() {
        mhn mhn2 = (mhn)this.MessageDelegator.aae(2822);
        mhn2.blu(this.GUID);
        mhn2.bjk(true);
        mhn2.bkrm = 3;
        mhn2.bkrn = false;
        mhn2.dpj = null;
        this.MessageDelegator.aaa(mhn2);
    }

    private void acp(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 7;
        feg2.dqb = string;
        feg2.agzy = string2;
        feg2.ahab = false;
        this.MessageDelegator.abd(feg2);
    }

    private void acq(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 52;
        feg2.agzy = string;
        this.MessageDelegator.abd(feg2);
    }

    private void acr(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        String string2 = objectArray.length >= 2 ? ((String)objectArray[1]).trim() : "";
        String string3 = this.aat(string, string2);
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 62;
        feg2.agzy = string3;
        this.MessageDelegator.abd(feg2);
    }

    private void acs(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        if (string.equals("")) {
            return;
        }
        if (string2.equals("")) {
            return;
        }
        String string3 = objectArray.length >= 3 ? ((String)objectArray[2]).trim() : "";
        String string4 = this.aat(string2, string3);
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 63;
        feg2.dqb = string;
        feg2.agzy = string4;
        this.MessageDelegator.abd(feg2);
    }

    private String aat(String string, String string2) {
        String string3;
        if (string2 == null || string2.equals("")) {
            return string;
        }
        String string4 = string3 = string2.startsWith("#") ? string2.substring(1) : string2;
        if (!this.aid(string3)) {
            this.aac(new nly("Unknown color '" + string2 + "' - using default. Use a palette name (e.g. 'red') or 6/8-char hex (e.g. 'ff8800')."));
            return string;
        }
        return "^C" + string3 + "^" + string + "^N^";
    }

    private boolean aid(String string) {
        if (lsc.bge(string) != null) {
            return true;
        }
        for (hyi hyi2 : SFGamelogicInfo.btdi) {
            if (!hyi2.apcl.equalsIgnoreCase(string)) continue;
            return true;
        }
        return false;
    }

    private void act(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        String string3 = ((String)objectArray[2]).trim();
        if (string.equals("")) {
            return;
        }
        int n = this.aie(string2);
        if (n <= 0) {
            this.aac(new nmc("Invalid duration. Use <N>m|h|d|w e.g. 10m, 3h, 1d, 2w"));
            return;
        }
        int n2 = this.dtv();
        if (n > n2) {
            this.aac(new nmc("Invalid duration. You can place at most " + n2 + " minute bans"));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, net.aagg);
        feg2.rjq = 7;
        feg2.dqb = string;
        feg2.agzy = string3;
        feg2.ahab = true;
        feg2.agzz = n;
        this.MessageDelegator.abd(feg2);
    }

    private void acu(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 51;
        feg2.dqb = string;
        if (objectArray.length == 2) {
            feg2.agzy = ((String)objectArray[1]).trim();
        }
        this.MessageDelegator.abd(feg2);
    }

    private void acv(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        String string3 = ((String)objectArray[2]).trim();
        boolean bl = ((nek)objectArray[3]).rzh();
        if (string.equals("")) {
            return;
        }
        int n = this.aie(string2);
        if (n <= 0) {
            this.aac(new nmc("Invalid duration. Use <N>m|h|d|w e.g. 10m, 3h, 1d, 2w"));
            return;
        }
        int n2 = this.dtv();
        if (n > n2) {
            this.aac(new nmc("Invalid duration. You can place at most " + n2 + " minute bans"));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 50;
        feg2.dqb = string;
        feg2.agzy = string3;
        feg2.ahab = bl;
        feg2.agzz = n;
        this.MessageDelegator.abd(feg2);
    }

    private void acw(Object[] objectArray) {
        String string = (String.valueOf(objectArray[0]) + " " + String.valueOf(objectArray[1])).trim();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 53;
        feg2.dqb = string;
        this.MessageDelegator.abd(feg2);
    }

    private void acx(Object[] objectArray) {
        int n;
        String string;
        String string2 = ((String)objectArray[0]).trim();
        String string3 = ((String)objectArray[1]).trim();
        String string4 = string = objectArray.length > 2 && objectArray[2] != null ? ((String)objectArray[2]).trim() : "";
        if (string2.equals("")) {
            return;
        }
        if (string3.equalsIgnoreCase("perm")) {
            if (this.dtv() != Integer.MAX_VALUE) {
                this.aac(new nmc("You do not have the required access level for permanent voice mutes."));
                return;
            }
            n = -1;
        } else {
            n = this.aie(string3);
            if (n <= 0) {
                this.aac(new nmc("Invalid duration. Use <N>m|h|d|w e.g. 10m, 3h, 1d, 2w, or perm"));
                return;
            }
            int n2 = this.dtv();
            if (n > n2) {
                this.aac(new nmc("Invalid duration. You can place at most " + n2 + " minute voice mutes"));
                return;
            }
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 64;
        feg2.dqb = string2;
        feg2.agzy = string;
        feg2.agzz = n;
        this.MessageDelegator.abd(feg2);
    }

    private void acy(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 65;
        feg2.dqb = string;
        this.MessageDelegator.abd(feg2);
    }

    private void acz(Object[] objectArray) {
        String string = (String.valueOf(objectArray[0]) + " " + String.valueOf(objectArray[1])).trim();
        String string2 = ((String)objectArray[2]).trim();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 54;
        feg2.dqb = string;
        feg2.agzy = string2;
        this.MessageDelegator.abd(feg2);
    }

    private int aie(String string) {
        int n = 0;
        if (string.length() >= 2) {
            int n2 = 0;
            switch (string.charAt(string.length() - 1)) {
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
                n = Integer.parseInt(string.substring(0, string.length() - 1));
                n *= n2;
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        return n;
    }

    private int dtv() {
        int n = 0;
        n = SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.MASTER.ordinal() ? Integer.MAX_VALUE : (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.LEAD.ordinal() ? Integer.MAX_VALUE : (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.SHIFTLEAD.ordinal() ? 4320 : (SFDarkfallConfig.dep.ordinal() >= SFPlayerAccessLevelType.EXPERIENCED.ordinal() ? 1440 : 0)));
        return n;
    }

    private void ada(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        fdw fdw2 = (fdw)this.MessageDelegator.aap(16642, this.GUID, this.jva);
        fdw2.rjq = 1;
        fdw2.dqb = string;
        fdw2.fne = SFPlayerAccessLevelType.GAME_MASTER_01.ordinal();
        this.MessageDelegator.abd(fdw2);
    }

    private void adb(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = SFGamelogicInfo.sbv().arm(string);
        if (n <= 0) {
            return;
        }
        float f = ((nfu)objectArray[1]).sbe();
        if (f <= 0.0f) {
            return;
        }
        float f2 = 0.0f;
        Object object = null;
        if (objectArray.length == 3) {
            if (objectArray[2] instanceof nfu) {
                f2 = ((nfu)objectArray[2]).sbe();
                if (f2 <= 0.0f) {
                    return;
                }
            } else {
                object = objectArray[2];
            }
        } else if (objectArray.length == 4) {
            f2 = ((nfu)objectArray[2]).sbe();
            if (f2 <= 0.0f) {
                return;
            }
            object = objectArray[3];
        }
        this.aaa(6, n, f, f2, object);
    }

    private void adc(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "playMonster() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n, SFResourceConstants.uck)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "playMonster() ResourceName '" + string + "' is not a monster.");
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 25;
        feg2.agzz = n;
        this.MessageDelegator.abd(feg2);
    }

    private void dtw() {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 26;
        this.MessageDelegator.abd(feg2);
    }

    private void dtx() {
        fel fel2 = (fel)this.MessageDelegator.aap(16647, this.GUID, this.jva);
        this.MessageDelegator.abd(fel2);
    }

    private void aac(Object[] objectArray, boolean bl) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 1;
        feg2.dqb = string;
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void dty() {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        try {
            SFGamelogicInfo.sch().clear();
            SFGamelogicInfo.sci().clear();
            String string = "xml-files/gamelogicinfo/missileinfolist.xml";
            lyp lyp2 = new lyp();
            lyp2.bkt(string);
        }
        catch (acf acf2) {
            // empty catch block
        }
    }

    private void add(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 8;
        feg2.dqb = string;
        this.MessageDelegator.abd(feg2);
    }

    private void aik(Object[] objectArray) {
        SFCameraManager sFCameraManager = (SFCameraManager)this.MessageDelegator.kbw().kbs().aad(net.bpbh);
        if (sFCameraManager == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "directorCameraCommand() No camera manager.");
            return;
        }
        String string = objectArray.length > 0 && objectArray[0] != null ? objectArray[0].toString() : "";
        String string2 = objectArray.length > 1 && objectArray[1] != null ? objectArray[1].toString() : null;
        String string3 = objectArray.length > 2 && objectArray[2] != null ? objectArray[2].toString() : null;
        String string4 = objectArray.length > 3 && objectArray[3] != null ? objectArray[3].toString() : null;
        rbs rbs2 = new rbs(sFCameraManager.wck(), rbr.wcz());
        List list = rbs2.aag(string, string2, string3, string4);
        for (nlg nlg2 : list) {
            if (rbs2.wdx()) {
                this.aac(nlg2);
                continue;
            }
            this.aab(nlg2);
        }
    }

    private void dtz() {
        SFCameraManager sFCameraManager = (SFCameraManager)this.MessageDelegator.kbw().kbs().aad(net.bpbh);
        if (sFCameraManager != null) {
            sFCameraManager.dtz();
        }
    }

    private void dua() {
        SFCameraManager sFCameraManager = (SFCameraManager)this.MessageDelegator.kbw().kbs().aad(net.bpbh);
        if (sFCameraManager != null) {
            sFCameraManager.dua();
        }
    }

    private void ade(Object[] objectArray) {
        SFVector3 sFVector3 = SFVector3.fromString("[" + String.valueOf(objectArray[0]) + "]");
        if (sFVector3 == null) {
            return;
        }
        gde gde2 = (gde)this.MessageDelegator.aap(1028, this.GUID, net.bowd);
        gde2.Position = sFVector3;
        gde2.Rotation = new nir();
        this.MessageDelegator.abd(gde2);
    }

    private void adf(Object[] objectArray) {
        float f = ((nfu)objectArray[0]).sbe();
        if (f < 0.0f) {
            f = 0.0f;
        }
        lob.beak = f;
    }

    private void adg(Object[] objectArray) {
        float f = ((nfu)objectArray[0]).sbe();
        if (f <= 0.0f) {
            f = 0.0f + lob.beaf;
        }
        if (lob.beaj > (lob.bead = f)) {
            lob.beaj = lob.bead;
        }
    }

    private void adh(Object[] objectArray) {
        float f = ((nfu)objectArray[0]).sbe();
        if (f > lob.bead) {
            f = lob.bead;
        } else if (f < 0.0f) {
            f = 0.0f;
        }
        lob.beaj = f;
    }

    private void adi(Object[] objectArray) {
        float f = ((nfu)objectArray[0]).sbe();
        if (f < 0.0f) {
            f = 0.0f;
        }
        lob.beai = f;
    }

    private void adj(Object[] objectArray) {
        float f = ((nfu)objectArray[0]).sbe();
        if (f < 1.0f) {
            f = 1.0f;
        }
        lob.beaf = f;
    }

    private void dub() {
        gvk gvk2 = (gvk)this.MessageDelegator.aap(11062, this.GUID, this.jva);
        this.MessageDelegator.abd(gvk2);
    }

    private void aab(int n, Object[] objectArray) {
        SFGUID sFGUID;
        assert (n > 0);
        assert (objectArray != null);
        boolean bl = true;
        if (objectArray.length == 2) {
            bl = ((nek)objectArray[1]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        fem fem2 = (fem)this.MessageDelegator.aap(16648, this.GUID, sFGUID);
        fem2.ConfigType = n;
        fem2.afmx = ((nek)objectArray[0]).rzh();
        this.MessageDelegator.abd(fem2);
    }

    private void adk(Object[] objectArray) {
        SFSpecialEffectConstants.ycx = ((nek)objectArray[0]).rzh();
    }

    private void adl(Object[] objectArray) {
        boolean bl;
        lob.beah = bl = ((nek)objectArray[0]).rzh();
    }

    private void adm(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        String string = null;
        if (objectArray.length == 2 && (string = ((String)objectArray[1]).trim()).equals("")) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setGodMode() PlayerName is invalid.");
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        if (objectArray.length == 1) {
            feg2.rjq = 2;
            feg2.ahab = bl;
            feg2.dqb = null;
        } else {
            feg2.rjq = 3;
            feg2.ahab = bl;
            feg2.dqb = string;
        }
        this.MessageDelegator.abd(feg2);
    }

    private void adn(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 9;
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void ado(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 66;
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void aib(Object[] objectArray) {
        boolean bl = ((nek)objectArray[0]).rzh();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 76;
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void aad(Object[] objectArray, boolean bl) {
        String string = ((String)objectArray[0]).trim();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = bl ? 70 : 71;
        feg2.agzy = string;
        this.MessageDelegator.abd(feg2);
    }

    private void adp(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        if (objectArray.length > 1) {
            feg2.rjq = 47;
            feg2.ahab = ((nek)objectArray[1]).rzh();
        } else {
            feg2.rjq = 48;
        }
        feg2.dqb = objectArray[0].toString();
        this.MessageDelegator.abd(feg2);
    }

    private void adq(Object[] objectArray) {
        if (objectArray == null || objectArray.length != 2 || objectArray[0] == null || objectArray[1] == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "changePlayerName Invalid Params.");
            this.aab(new nly("Invalid Params."));
            return;
        }
        String string = objectArray[0].toString().trim();
        String string2 = objectArray[1].toString().trim();
        if (string.equals("") || string2.equals("")) {
            nhv.aav(5, "SFChatProxyForGamelogic", "changePlayerName New name " + string2 + " old name " + string);
            this.aab(new nly("Invalid Params."));
            return;
        }
        String[] stringArray = string.split(" ");
        String[] stringArray2 = string2.split(" ");
        if (stringArray.length != 2 || stringArray2.length != 2) {
            nhv.aav(5, "SFChatProxyForGamelogic", "changePlayerName Invalid Params.");
            this.aab(new nly("Invalid Params."));
            return;
        }
        if (string.equalsIgnoreCase(string2)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "changePlayerName New name is the same with the old one.");
            this.aab(new nly("New name is the same with the old one."));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 27;
        feg2.dqb = string;
        feg2.agzy = string2;
        this.MessageDelegator.abd(feg2);
    }

    private void adr(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setPlayerAccessLevel() PlayerName is invalid.");
            return;
        }
        String string2 = ((String)objectArray[1]).trim();
        if (string2.equals("")) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setPlayerAccessLevel() AccessLevelName is invalid.");
            return;
        }
        SFPlayerAccessLevelType sFPlayerAccessLevelType = SFPlayerAccessLevelType.getAccessLevelType(string2);
        if (sFPlayerAccessLevelType == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setPlayerAccessLevel() AccessLevelName '" + string2 + "' is invalid.");
            return;
        }
        fdw fdw2 = (fdw)this.MessageDelegator.aap(16642, this.GUID, this.jva);
        fdw2.rjq = 1;
        fdw2.dqb = string;
        fdw2.fne = sFPlayerAccessLevelType.ordinal();
        this.MessageDelegator.abd(fdw2);
    }

    private void ads(Object[] objectArray) {
        assert (objectArray != null);
        String string = (String)objectArray[0];
        if (string == null) {
            return;
        }
        String string2 = (String)objectArray[1];
        if (string2 == null) {
            return;
        }
        fen fen2 = (fen)this.MessageDelegator.aap(16649, this.GUID, this.jva);
        fen2.ahbw = 1;
        fen2.Name = string;
        this.MessageDelegator.abd(fen2);
        fen2 = (fen)this.MessageDelegator.aap(16649, this.GUID, this.jva);
        fen2.ahbw = 2;
        fen2.Name = string2;
        this.MessageDelegator.abd(fen2);
    }

    private void adt(Object[] objectArray) {
        List list;
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnCorpse() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n, SFResourceConstants.ucs) && !this.ResourceTree.adz(n, SFResourceConstants.ucn)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnCorpse() ResourceName='" + string + "' is not a player or a monster.");
            return;
        }
        fon fon2 = (fon)this.MessageDelegator.aap(9237, this.GUID, this.jva.getOSGUID());
        fon2.hig = SFFunctionConstants.nim;
        fon2.SourceObjectGUID = this.jva;
        fon2.TargetObjectGUID = this.jva;
        fon2.ResourceType = n;
        fon2.DisplayName = string;
        if (objectArray.length > 1 && !(list = this.aiz((String)objectArray[1])).isEmpty()) {
            fon2.nra = list.toArray(new ddr[list.size()]);
        }
        this.aad(this.jva, fon2);
    }

    private void adu(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        nhv.aav(3, "SFChatProxyForGamelogic", "spawnMonster() name='" + string + "' resolved=" + n);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonster() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n, SFResourceConstants.ucn)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonster() ResourceName='" + string + "' is not a monster.");
            return;
        }
        fon fon2 = (fon)this.MessageDelegator.aap(9237, this.GUID, this.jva.getOSGUID());
        fon2.hig = SFFunctionConstants.nit;
        fon2.SourceObjectGUID = this.jva;
        fon2.TargetObjectGUID = this.jva;
        fon2.ResourceType = n;
        fon2.DisplayName = string;
        this.aad(this.jva, fon2);
    }

    private int aad(Object[] objectArray, int n) {
        if (objectArray == null || objectArray.length <= n || objectArray[n] == null) {
            return 0;
        }
        Object object = objectArray[n];
        if (object instanceof ngj) {
            return ((ngj)object).sfm();
        }
        if (object instanceof Integer) {
            return (Integer)object;
        }
        try {
            return Integer.parseInt(String.valueOf(object).trim());
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    private float aae(Object[] objectArray, int n) {
        if (objectArray == null || objectArray.length <= n || objectArray[n] == null) {
            return 0.0f;
        }
        Object object = objectArray[n];
        if (object instanceof nfu) {
            return ((nfu)object).sbe();
        }
        if (object instanceof Float) {
            return ((Float)object).floatValue();
        }
        if (object instanceof ngj) {
            return ((ngj)object).sfm();
        }
        try {
            return Float.parseFloat(String.valueOf(object).trim());
        }
        catch (NumberFormatException numberFormatException) {
            return 0.0f;
        }
    }

    private void amt(int n, int n2) {
        fek fek2 = (fek)this.MessageDelegator.aap(16646, this.GUID, this.jva);
        fek2.rjq = n;
        fek2.dfe = n2;
        this.MessageDelegator.abd(fek2);
    }

    private void aaa(int n, int n2, float f, String string) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = n;
        feg2.agzz = n2;
        feg2.ahaa = f;
        feg2.agzy = string;
        feg2.dqb = null;
        this.MessageDelegator.abd(feg2);
    }

    private void aab(int n, int n2, float f, String string) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = n;
        feg2.agzz = n2;
        feg2.ahaa = f;
        feg2.agzy = null;
        feg2.dqb = string;
        this.MessageDelegator.abd(feg2);
    }

    private static String aaf(Object[] objectArray, int n) {
        if (objectArray == null || objectArray.length <= n || objectArray[n] == null) {
            return null;
        }
        String string = String.valueOf(objectArray[n]).trim();
        return string.length() == 0 ? null : string;
    }

    private void aaa(Object[] objectArray, int n, int n2, String string) {
        String string2 = SFChatProxyForGamelogic.aaf(objectArray, n);
        if (string2 == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "forPlayer() Usage: " + string);
            return;
        }
        this.aab(n2, n > 0 ? this.aad(objectArray, 0) : 0, 0.0f, string2);
    }

    private void aid(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 2) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryLevel() Usage: mastery_level <mastery> <level>");
            return;
        }
        this.aaa(91, this.cec(String.valueOf(objectArray[0])), (float)this.aad(objectArray, 1), null);
    }

    private void aih(Object[] objectArray) {
        int n;
        String string;
        String string2 = string = objectArray == null || objectArray.length < 1 || objectArray[0] == null ? "" : String.valueOf(objectArray[0]).trim().toLowerCase();
        if (string.length() == 0 || string.equals("key")) {
            n = 0;
        } else if (string.equals("orb")) {
            n = 1;
        } else if (string.equals("ancient")) {
            n = 2;
        } else {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerBuy() Usage: slayer_buy [key|orb|ancient], got '" + string + "'");
            return;
        }
        this.aaa(118, n, 0.0f, null);
    }

    private void aip(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerTake() Usage: slayer_take <number>");
            return;
        }
        float f = objectArray.length > 1 && objectArray[1] != null ? (float)(Math.max(0, Math.min(3, this.aad(objectArray, 1))) + 1) : 0.0f;
        int n = this.aad(objectArray, 0);
        this.aaa(115, n, f, null);
    }

    private void aiq(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerGiveTalisman() Usage: slayer_give_talisman <tier 1-5>");
            return;
        }
        int n = this.aad(objectArray, 0);
        this.aaa(123, n, 0.0f, null);
    }

    private void aaa(Object[] objectArray, int n, String string) {
        int n2 = this.aad(objectArray, 0);
        if (n2 <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerPointsChange() Usage: " + string + " <amount above 0>");
            return;
        }
        this.aaa(121, n * n2, 0.0f, null);
    }

    private void air(Object[] objectArray) {
        int n = this.aad(objectArray, 0);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerXpGrant() Usage: slayer_xp_grant <amount above 0>");
            return;
        }
        this.aaa(136, n, 0.0f, null);
    }

    private void ais(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerDevPoints() Usage: slayer_points <amount>");
            return;
        }
        int n = this.aad(objectArray, 0);
        this.aaa(121, n, 0.0f, null);
    }

    private void ait(Object[] objectArray) {
        float f = 10.0f;
        int n = 30;
        if (objectArray != null && objectArray.length >= 1) {
            try {
                f = this.aae(objectArray, 0);
            }
            catch (NumberFormatException numberFormatException) {
                f = 10.0f;
            }
        }
        if (objectArray != null && objectArray.length >= 2) {
            try {
                n = this.aad(objectArray, 1);
            }
            catch (NumberFormatException numberFormatException) {
                n = 30;
            }
        }
        this.aaa(126, n, f, null);
    }

    private void aiu(Object[] objectArray) {
        int n = this.aad(objectArray, 0);
        this.amt(7, n);
    }

    private void aiv(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryForget() Usage: mastery_forget <mastery|all>");
            return;
        }
        String string = String.valueOf(objectArray[0]).trim();
        int n = string.equalsIgnoreCase("all") ? -1 : this.cec(string);
        this.aaa(124, n, 0.0f, null);
    }

    private void aiw(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 3) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryRank() Usage: mastery_rank <mastery> <slot> <rank>");
            return;
        }
        this.amt(12, qsz.abx(this.cec(String.valueOf(objectArray[0])), this.aad(objectArray, 1), this.aad(objectArray, 2)));
    }

    private int cec(String string) {
        String string2 = string.trim().toLowerCase();
        if (string2.startsWith("bers") || string2.startsWith("vamp")) {
            return 1;
        }
        if (string2.startsWith("cut") || string2.startsWith("assa")) {
            return 2;
        }
        if (string2.startsWith("vang") || string2.startsWith("indo")) {
            return 3;
        }
        if (string2.startsWith("elem") || string2.startsWith("arch") || string2.startsWith("mage")) {
            return 4;
        }
        if (string2.startsWith("orac")) {
            return 5;
        }
        if (string2.startsWith("blig")) {
            return 6;
        }
        if (string2.startsWith("dead")) {
            return 7;
        }
        try {
            return Integer.parseInt(string2);
        }
        catch (NumberFormatException numberFormatException) {
            return 0;
        }
    }

    private void ain(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masterySwap() Usage: mastery_swap <mastery>");
            this.aac(new nly("Usage: mastery_swap <mastery>"));
            return;
        }
        int n = this.cec(String.valueOf(objectArray[0]));
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masterySwap() no such mastery: " + String.valueOf(objectArray[0]));
            this.aac(new nly("No such mastery: " + String.valueOf(objectArray[0])));
            return;
        }
        if (SFChatProxyForGamelogic.wqn()) {
            nhv.aav(3, "SFChatProxyForGamelogic", "masterySwap() refused: in combat");
            this.aac(new nmc("mastery_swap_in_combat"));
            return;
        }
        String string = this.wqm();
        if (string != null) {
            nhv.aav(3, "SFChatProxyForGamelogic", "masterySwap() refused: " + string);
            this.aac(new nmc(string));
            return;
        }
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, sFGUID);
        grh2.SkillType = SFSkillConstants.clzl;
        grh2.hjo = 1;
        grh2.ConfigType = 16;
        grh2.xep = 1;
        grh2.xeq = n;
        this.MessageDelegator.abd(grh2);
    }

    private String wqm() {
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (!(sFObject instanceof cuv) || ((cuv)sFObject).hah() == null) {
            return null;
        }
        cnw cnw2 = ((cuv)sFObject).hah().goy();
        if (cnw2 == null) {
            return null;
        }
        if (cnw2.goe() || cnw2.gnm() != 6) {
            return "mastery_swap_not_standing";
        }
        if (cnw2.gnl() != 1) {
            return "mastery_swap_moving";
        }
        return null;
    }

    private static boolean wqn() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        return sFGuiManagerDarkfall != null && sFGuiManagerDarkfall.aofz != null && sFGuiManagerDarkfall.aofz.obi();
    }

    private void wqo() {
        SFGuiManagerDarkfall sFGuiManagerDarkfall = SFGuiManagerDarkfall.aoff;
        if (sFGuiManagerDarkfall == null || sFGuiManagerDarkfall.aofz == null) {
            return;
        }
        boolean bl = !sFGuiManagerDarkfall.aofz.ylh();
        sFGuiManagerDarkfall.aofz.bzy(bl);
        this.aab(new nmc(bl ? "auto_eat_toggled_on" : "auto_eat_toggled_off"));
    }

    private void aix(Object[] objectArray) {
        boolean bl;
        int n = this.aad(objectArray, 0);
        String string = objectArray == null || objectArray.length < 2 || objectArray[1] == null ? "" : String.valueOf(objectArray[1]).trim().toLowerCase();
        boolean bl2 = bl = "true".equals(string) || "1".equals(string);
        if (n <= 0 || !bl && !"false".equals(string) && !"0".equals(string)) {
            this.aac(new nly("Usage: gm_survey <survey_id> <true|false|1|0>"));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 156;
        feg2.agzz = n;
        feg2.ahab = bl;
        feg2.dqb = null;
        this.MessageDelegator.abd(feg2);
    }

    private void aiy(Object[] objectArray) {
        int n;
        String string;
        String string2 = string = objectArray == null || objectArray.length < 1 || objectArray[0] == null ? "" : String.valueOf(objectArray[0]).trim().toLowerCase();
        int n2 = string.length() == 0 ? 0 : ("on".equals(string) || "1".equals(string) || "true".equals(string) ? 1 : (n = "off".equals(string) || "0".equals(string) || "false".equals(string) ? 2 : -1));
        if (n < 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "mountSkinExamples() Usage: mount_skin_examples [on|off], got '" + string + "'");
            this.aac(new nly("Usage: mount_skin_examples [on|off]"));
            return;
        }
        this.aaa(138, n, 0.0f, null);
    }

    private void aio(Object[] objectArray) {
        this.aaa(107, objectArray == null || objectArray.length < 1 ? 0 : this.aad(objectArray, 0), 0.0f, null);
    }

    private void aie(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 2) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setMastery() Usage: set_mastery <mastery> <level>");
            return;
        }
        int n = this.cec(String.valueOf(objectArray[0]));
        int n2 = this.aad(objectArray, 1);
        this.aaa(78, n, (float)n2, null);
    }

    private void aif(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setEssence() Usage: set_essence <amount>");
            return;
        }
        int n = this.aad(objectArray, 0);
        this.aaa(79, n, 0.0f, null);
    }

    private void aiz(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 2);
        if (string == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "setMasteryForPlayer() Usage: set_mastery_for_player <mastery> <level> <player>");
            return;
        }
        this.aab(78, this.cec(String.valueOf(objectArray[0])), this.aad(objectArray, 1), string);
    }

    private void aja(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 1);
        if (string == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryForgetForPlayer() Usage: mastery_forget_for_player <mastery|all> <player>");
            return;
        }
        String string2 = String.valueOf(objectArray[0]).trim();
        int n = string2.equalsIgnoreCase("all") ? -1 : this.cec(string2);
        this.aab(124, n, 0.0f, string);
    }

    private void aab(Object[] objectArray, int n, String string) {
        String string2 = SFChatProxyForGamelogic.aaf(objectArray, 1);
        int n2 = this.aad(objectArray, 0);
        if (string2 == null || n2 <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerPointsChangeForPlayer() Usage: " + string + " <amount above 0> <player>");
            return;
        }
        this.aab(121, n * n2, 0.0f, string2);
    }

    private void ajb(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 1);
        int n = this.aad(objectArray, 0);
        if (string == null || n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerXpGrantForPlayer() Usage: slayer_xp_grant_for_player <amount above 0> <player>");
            return;
        }
        this.aab(136, n, 0.0f, string);
    }

    private void ajc(Object[] objectArray) {
        if (objectArray == null || objectArray.length < 1) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerSetLevel() Usage: slayer_set_level <level>");
            return;
        }
        this.aaa(143, this.aad(objectArray, 0), 0.0f, null);
    }

    private void ajd(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 1);
        if (string == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerSetLevelForPlayer() Usage: slayer_set_level_for_player <level> <player>");
            return;
        }
        this.aab(143, this.aad(objectArray, 0), 0.0f, string);
    }

    private void aje(Object[] objectArray) {
        int n = this.aad(objectArray, 0);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryXpGrant() Usage: mastery_xp_grant <amount above 0>");
            return;
        }
        this.aaa(144, n, 0.0f, null);
    }

    private void ajf(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 1);
        int n = this.aad(objectArray, 0);
        if (string == null || n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryXpGrantForPlayer() Usage: mastery_xp_grant_for_player <amount above 0> <player>");
            return;
        }
        this.aab(144, n, 0.0f, string);
    }

    private void ajg(Object[] objectArray) {
        int n = this.aad(objectArray, 0);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerXpRemove() Usage: slayer_xp_remove <amount above 0>");
            return;
        }
        this.aaa(136, -n, 0.0f, null);
    }

    private void ajh(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 1);
        int n = this.aad(objectArray, 0);
        if (string == null || n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "slayerXpRemoveForPlayer() Usage: slayer_xp_remove_for_player <amount above 0> <player>");
            return;
        }
        this.aab(136, -n, 0.0f, string);
    }

    private void aji(Object[] objectArray) {
        int n = this.aad(objectArray, 0);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryXpRemove() Usage: mastery_xp_remove <amount above 0>");
            return;
        }
        this.aaa(144, -n, 0.0f, null);
    }

    private void ajj(Object[] objectArray) {
        String string = SFChatProxyForGamelogic.aaf(objectArray, 1);
        int n = this.aad(objectArray, 0);
        if (string == null || n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "masteryXpRemoveForPlayer() Usage: mastery_xp_remove_for_player <amount above 0> <player>");
            return;
        }
        this.aab(144, -n, 0.0f, string);
    }

    private void aii(Object[] objectArray) {
        int n;
        int n2;
        int n3;
        if (objectArray == null || objectArray.length < 1 || objectArray[0] == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnPack() Usage: spawn_pack <resource_name> [count]");
            return;
        }
        String string = String.valueOf(objectArray[0]).trim();
        int n4 = n3 = objectArray.length > 1 ? this.aad(objectArray, 1) : 0;
        if (n3 <= 0) {
            n3 = 10;
        }
        if (n3 > 50) {
            n3 = 50;
        }
        if ((n2 = this.ResourceTree.arm(string)) <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnPack() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n2, SFResourceConstants.ucn)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnPack() ResourceName='" + string + "' is not a monster.");
            return;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resource/");
        if (!lqo2.exists()) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnPack() Directory 'xml-files/server/resource/' does not exist.");
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<Integer> arrayList2 = new ArrayList<Integer>();
        lqo[] lqoArray = lqo2.qlt();
        for (n = 0; n < lqoArray.length; ++n) {
            int n5;
            String string2 = lqoArray[n].getName();
            if (!string2.startsWith("r_") || !string2.endsWith(".xml") || (string2 = string2.substring(0, string2.length() - 4)).trim().equals("") || (n5 = this.ResourceTree.arm(string2)) <= 0 || n5 != n2 && !this.ResourceTree.adz(n5, n2)) continue;
            arrayList.add(string2);
            arrayList2.add(n5);
        }
        if (arrayList.isEmpty()) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnPack() No concrete monster with a resource file found under '" + string + "'.");
            return;
        }
        nhv.aav(3, "SFChatProxyForGamelogic", "spawnPack() '" + string + "' -> pool of " + arrayList.size() + ", spawning " + n3);
        for (n = 0; n < n3; ++n) {
            int n6 = n % arrayList.size();
            fon fon2 = (fon)this.MessageDelegator.aap(9237, this.GUID, this.jva.getOSGUID());
            fon2.hig = SFFunctionConstants.nit;
            fon2.SourceObjectGUID = this.jva;
            fon2.TargetObjectGUID = this.jva;
            fon2.ResourceType = (Integer)arrayList2.get(n6);
            fon2.DisplayName = (String)arrayList.get(n6);
            this.aad(this.jva, fon2);
        }
    }

    private void ahy(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            this.aac(new nly("Unknown resource '" + string + "'."));
            return;
        }
        if (!SFResourceConstants.egh(n)) {
            this.aac(new nly("'" + string + "' is not a pet resource (must live under r_Pets)."));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 72;
        feg2.agzy = string;
        this.MessageDelegator.abd(feg2);
    }

    private void unn() {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 73;
        this.MessageDelegator.abd(feg2);
    }

    private void aij(Object[] objectArray) {
        String string;
        if (objectArray == null || objectArray.length < 1 || objectArray[0] == null) {
            this.aac(new nly("Usage: companion <tank|healer|dps> [race] [male|female]"));
            return;
        }
        String string2 = String.valueOf(objectArray[0]).trim().toLowerCase();
        if (!(string2.equals("tank") || string2.equals("healer") || string2.equals("dps"))) {
            this.aac(new nly("Unknown companion role: " + string2 + " (tank, healer or dps)."));
            return;
        }
        String string3 = objectArray.length > 1 && objectArray[1] != null ? String.valueOf(objectArray[1]).trim().toLowerCase() : "";
        String string4 = string = objectArray.length > 2 && objectArray[2] != null ? String.valueOf(objectArray[2]).trim().toLowerCase() : "";
        if (string3.isEmpty() && !string.isEmpty()) {
            this.aac(new nly("A gender needs a race: companion " + string2 + " <race> " + string));
            return;
        }
        Object object = string2;
        if (!string3.isEmpty()) {
            object = (String)object + " " + string3 + (String)(string.isEmpty() ? "" : " " + string);
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 98;
        feg2.agzy = object;
        this.MessageDelegator.abd(feg2);
    }

    private void vir() {
        SFGUID sFGUID = this.ahq(false);
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 101;
        feg2.agzy = sFGUID == null ? "" : sFGUID.getNodeID() + ";" + sFGUID.getObjectSpaceGUID() + ";" + sFGUID.getObjectGUID();
        this.MessageDelegator.abd(feg2);
        if (sFGUID == null) {
            this.aac(new nly("No target - companions standing down."));
        }
    }

    private void vis() {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 99;
        this.MessageDelegator.abd(feg2);
    }

    private void adv(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonsters() MonsterResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n, SFResourceConstants.ucn)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonsters() MonsterResourceName='" + string + "' is not a monster.");
            return;
        }
        lqo lqo2 = new lqo(SFDarkfallConfig.bprh + "xml-files/server/resource/");
        if (!lqo2.exists()) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonsters() Directory 'xml-files/server/resource/' does not exist.");
            return;
        }
        lqo[] lqoArray = lqo2.qlt();
        boolean bl = true;
        for (int i = 0; i < lqoArray.length; ++i) {
            String string2 = lqoArray[i].getName();
            if (!string2.startsWith("r_") || !string2.endsWith(".xml")) continue;
            if ((string2 = string2.substring(0, string2.length() - 4)) == null || string2.trim().equals("")) {
                nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonsters() FileName is invalid.");
                continue;
            }
            int n2 = this.ResourceTree.arm(string2);
            if (n2 <= 0) {
                nhv.aav(5, "SFChatProxyForGamelogic", "spawnMonsters() ResourceName '" + string2 + "' is invalid.");
                continue;
            }
            if (!this.ResourceTree.adz(n2, n)) continue;
            fon fon2 = (fon)this.MessageDelegator.aap(9237, this.GUID, this.jva.getOSGUID());
            fon2.hig = SFFunctionConstants.niu;
            fon2.SourceObjectGUID = this.jva;
            fon2.TargetObjectGUID = this.jva;
            fon2.ResourceType = n2;
            fon2.DisplayName = string2;
            this.aad(this.jva, fon2);
        }
    }

    private void adw(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResource() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n, SFResourceConstants.uci) && !this.ResourceTree.adz(n, SFResourceConstants.ulj)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResource() ResourceName='" + string + "' is not a gankable player or a prop.");
            return;
        }
        SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
        SFGUID sFGUID = sFSystemObjectSpace.kdm().aadx;
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResource() Could not find object " + String.valueOf(sFGUID));
            return;
        }
        SFVector3 sFVector3 = ((css)sFObject).gdz().gav();
        if (sFVector3 == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResource() Position is null.");
            return;
        }
        nir nir2 = chn.aus(sFSystemObjectSpace.kdm().aadx);
        if (nir2 == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResource() Rotation is null.");
            return;
        }
        foh foh2 = (foh)this.MessageDelegator.aap(9234, this.GUID, this.jva.getOSGUID());
        foh2.hig = SFFunctionConstants.nil;
        foh2.SourceObjectGUID = this.jva;
        foh2.TargetObjectGUID = this.jva;
        foh2.ResourceType = n;
        foh2.Position = sFVector3;
        foh2.Rotation = nir2;
        this.aad(this.jva, foh2);
    }

    private void adx(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResourceMesh() ResourceName='" + string + "' is invalid.");
            return;
        }
        SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
        SFGUID sFGUID = sFSystemObjectSpace.kdm().aadx;
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (sFObject == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResourceMesh() Could not find object " + String.valueOf(sFGUID));
            return;
        }
        SFVector3 sFVector3 = ((css)sFObject).gdz().gav();
        if (sFVector3 == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResourceMesh() Position is null.");
            return;
        }
        nir nir2 = chn.aus(sFSystemObjectSpace.kdm().aadx);
        if (nir2 == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnResourceMesh() Rotation is null.");
            return;
        }
        foh foh2 = (foh)this.MessageDelegator.aap(9234, this.GUID, sFGUID.getOSGUID());
        foh2.hig = SFFunctionConstants.nir;
        foh2.SourceObjectGUID = sFSystemObjectSpace.kdm().aadw;
        foh2.TargetObjectGUID = sFSystemObjectSpace.kdm().aadw;
        foh2.ResourceType = n;
        foh2.Position = sFVector3;
        foh2.Rotation = nir2;
        this.aad(this.jva, foh2);
    }

    private void ady(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = this.ResourceTree.arm(string);
        if (n <= 0) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnWildlife() ResourceName='" + string + "' is invalid.");
            return;
        }
        if (!this.ResourceTree.adz(n, SFResourceConstants.ucw)) {
            nhv.aav(5, "SFChatProxyForGamelogic", "spawnWildlife() ResourceName='" + string + "' is not a wildlife.");
            return;
        }
        fon fon2 = (fon)this.MessageDelegator.aap(9237, this.GUID, this.jva.getOSGUID());
        fon2.hig = SFFunctionConstants.niv;
        fon2.SourceObjectGUID = this.jva;
        fon2.TargetObjectGUID = this.jva;
        fon2.ResourceType = n;
        fon2.DisplayName = string;
        this.aad(this.jva, fon2);
    }

    private void adz(Object[] objectArray) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        boolean bl = false;
        if (objectArray.length == 1) {
            bl = ((nek)objectArray[0]).rzh();
        }
        nhv.sgx().aaa(SFOutSocket$OutSocketTypes.ATTRIBUTEINFOHARVESTER);
        try {
            lqq.bejt = false;
            String string = SFDarkfallConfig.bprh + "xml-files/server/resource/";
            mub mub2 = new mub(false);
            mub2.aab(string, bl, false);
            lqq.bejt = true;
        }
        catch (Exception exception) {
            // empty catch block
        }
        this.aab(new nly("Started harvester."));
        nhv.sgx().sgw();
    }

    private void aea(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        fep fep2 = (fep)this.MessageDelegator.aap(16651, this.GUID, this.jva);
        fep2.agvg = 1;
        fep2.SpecialEffectType = n;
        this.MessageDelegator.abd(fep2);
    }

    private void atq(int n) {
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, sFGUID);
        grh2.SkillType = n;
        grh2.hjo = 1;
        this.MessageDelegator.abd(grh2);
    }

    private void aeb(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = SFSpecialEffectConstants.ago(string);
        if (n <= 0) {
            return;
        }
        fep fep2 = (fep)this.MessageDelegator.aap(16651, this.GUID, this.jva);
        fep2.agvg = 2;
        fep2.SpecialEffectType = n;
        this.MessageDelegator.abd(fep2);
    }

    private void aec(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            nhv.aav(5, "SFChatProxyForGamelogic", "summonPlayer() PlayerName is invalid.");
            return;
        }
        fek fek2 = (fek)this.MessageDelegator.aap(16646, this.GUID, this.jva);
        fek2.rjq = 1;
        fek2.dqb = string;
        this.MessageDelegator.abd(fek2);
    }

    private void aed(Object[] objectArray) {
        String string = (String)objectArray[0];
        int n = 0;
        try {
            n = Integer.parseInt(string);
        }
        catch (NumberFormatException numberFormatException) {
            nhv.aav(5, "SFChatProxyForAttribute", "setPvp() " + String.valueOf(numberFormatException));
        }
        if (n < 0) {
            n = 0;
        }
        if (n > 1) {
            n = 1;
        }
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        grh grh2 = (grh)this.MessageDelegator.aap(4617, this.GUID, sFGUID);
        grh2.SkillType = SFSkillConstants.vyh;
        grh2.hjo = 1;
        grh2.ConfigType = 16;
        grh2.xep = 1;
        grh2.xeq = n;
        this.MessageDelegator.abd(grh2);
    }

    private void aee(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        SFSystemObjectSpace sFSystemObjectSpace = (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
        int n = sFSystemObjectSpace.kdm().dfe;
        fek fek2 = (fek)this.MessageDelegator.aap(16646, this.GUID, net.aagg);
        fek2.rjq = 2;
        fek2.dqd = net.bpdb;
        fek2.dfe = n;
        fek2.dqb = string;
        nhv.aav(0, "SFChatProxyForGamelogic", "getPlayerAliases() Sending CommandPlayerMessage to " + String.valueOf(fek2.ess()));
        this.MessageDelegator.abd(fek2);
    }

    private void duc() {
        fek fek2 = (fek)this.MessageDelegator.aap(16646, this.GUID, this.jva);
        fek2.rjq = 3;
        this.MessageDelegator.abd(fek2);
    }

    private void bwd(boolean bl) {
        fek fek2 = (fek)this.MessageDelegator.aap(16646, this.GUID, this.jva);
        fek2.rjq = bl ? 8 : 9;
        this.MessageDelegator.abd(fek2);
    }

    private void ajk(Object[] objectArray) {
        String string = (String.valueOf(objectArray[0]) + " " + String.valueOf(objectArray[1])).trim();
        String string2 = objectArray.length > 2 && objectArray[2] != null ? ((String)objectArray[2]).trim() : "";
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 134;
        feg2.dqb = string;
        feg2.agzy = string2;
        this.MessageDelegator.abd(feg2);
    }

    private void ajl(Object[] objectArray) {
        String string = (String.valueOf(objectArray[0]) + " " + String.valueOf(objectArray[1])).trim();
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 135;
        feg2.dqb = string;
        feg2.agzy = "";
        this.MessageDelegator.abd(feg2);
    }

    private void aae(Object[] objectArray, boolean bl) {
        String string = ((String)objectArray[0]).trim();
        if (string.equals("")) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 4;
        feg2.dqb = string;
        feg2.ahab = bl;
        feg2.agzz = 0;
        this.MessageDelegator.abd(feg2);
    }

    private void aef(Object[] objectArray) {
        float f;
        String string = (String)objectArray[0];
        ngk ngk2 = this.aif(string);
        if (ngk2 == null) {
            this.aac(new nly("Invalid coordinates: '" + string + "'"));
            return;
        }
        SFVector3 sFVector3 = SFDarkfallConfig.aaf(ngk2);
        if (sFVector3 == null) {
            this.aac(new nly("Invalid coordinates: '" + string + "'"));
            return;
        }
        try {
            f = Float.parseFloat((String)objectArray[1]);
        }
        catch (NumberFormatException numberFormatException) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 30;
        feg2.Position = sFVector3;
        feg2.ahaa = f;
        feg2.agzy = (String)objectArray[2];
        this.MessageDelegator.abc(feg2);
    }

    private void aaf(Object[] objectArray, boolean bl) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = SFVector3.fromString(string);
        if (sFVector3 == null) {
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 6;
        feg2.ahab = bl;
        feg2.Position = sFVector3;
        this.MessageDelegator.abd(feg2);
    }

    private void aeg(Object[] objectArray) {
        SFCameraManager sFCameraManager;
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        float f = ((nfu)objectArray[0]).sbe();
        if (f <= 0.0f) {
            assert (false);
            return;
        }
        if (f > 1000.0f) {
            f = 1000.0f;
        }
        if ((sFCameraManager = (SFCameraManager)this.MessageDelegator.kbw().kbs().aad(net.bpbh)) == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 28;
        feg2.Position = sFCameraManager.getCameraPosition();
        feg2.agzy = sFCameraManager.kan().toString();
        feg2.ahaa = f;
        this.MessageDelegator.abd(feg2);
    }

    private ngk aif(String string) {
        int n;
        int n2;
        int n3;
        int n4;
        StringTokenizer stringTokenizer = new StringTokenizer(string = string.trim().toLowerCase(), "'\"nsew ", true);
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
        String string2 = stringTokenizer.nextToken();
        if (string2.equalsIgnoreCase("\"")) {
            if (!stringTokenizer.hasMoreTokens()) {
                return null;
            }
            string2 = stringTokenizer.nextToken();
        }
        if (!string2.equalsIgnoreCase("e")) {
            if (string2.equalsIgnoreCase("w")) {
                n3 *= -1;
                n4 *= -1;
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
            n2 = Integer.parseInt(stringTokenizer.nextToken());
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
            n = Integer.parseInt(stringTokenizer.nextToken());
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
                n *= -1;
                n2 *= -1;
            } else {
                return null;
            }
        }
        return new ngk(n4 * 60 + n3, n2 * 60 + n);
    }

    private void aag(Object[] objectArray, boolean bl) {
        String string = (String)objectArray[0];
        ngk ngk2 = this.aif(string);
        if (ngk2 == null) {
            this.aac(new nly("Invalid coordinates: '" + string + "'"));
            return;
        }
        SFVector3 sFVector3 = SFDarkfallConfig.aaf(ngk2);
        if (sFVector3 == null) {
            this.aac(new nly("Invalid coordinates: '" + string + "'"));
            return;
        }
        sFVector3.y += 500.0f;
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 6;
        feg2.ahab = bl;
        feg2.Position = sFVector3;
        this.MessageDelegator.abd(feg2);
    }

    private void aah(Object[] objectArray, boolean bl) {
        String string = (String)objectArray[0];
        SFVector3 sFVector3 = SFDarkfallConfig.bqr(string);
        if (sFVector3 == null) {
            return;
        }
        sFVector3.x += 480.0f;
        sFVector3.y += 500.0f;
        sFVector3.z += 480.0f;
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 6;
        feg2.ahab = bl;
        feg2.Position = sFVector3;
        this.MessageDelegator.abd(feg2);
    }

    private void aai(Object[] objectArray, boolean bl) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 5;
        feg2.agzy = ((String)objectArray[0]).trim();
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void aaj(Object[] objectArray, boolean bl) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = bl ? 10 : 11;
        feg2.dqb = (String)objectArray[1];
        feg2.agzy = (String)objectArray[0];
        this.MessageDelegator.abd(feg2);
    }

    private void aeh(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 12;
        if (objectArray.length > 0 && objectArray[0] != null) {
            feg2.dqb = (String)objectArray[0];
        }
        this.MessageDelegator.abd(feg2);
    }

    private void aei(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, net.bpca);
        feg2.rjq = 13;
        feg2.dqb = (String)objectArray[0];
        this.MessageDelegator.abd(feg2);
    }

    private void aej(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, net.bpca);
        feg2.rjq = 20;
        feg2.dqb = (String)objectArray[0];
        this.MessageDelegator.abd(feg2);
    }

    private void aek(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 22;
        feg2.dqb = (String)objectArray[0] + " " + (String)objectArray[1];
        this.MessageDelegator.abd(feg2);
    }

    private void dud() {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 23;
        this.MessageDelegator.abd(feg2);
    }

    private void ael(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 24;
        feg2.dqb = (String)objectArray[0] + " " + (String)objectArray[1];
        this.MessageDelegator.abd(feg2);
    }

    private void aem(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 21;
        feg2.dqb = (String)objectArray[0] + " " + (String)objectArray[1];
        feg2.agzy = (String)objectArray[2];
        this.MessageDelegator.abd(feg2);
    }

    private void aen(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 17;
        feg2.dqb = (String)objectArray[1];
        feg2.agzz = ((ngj)objectArray[0]).sfm();
        this.MessageDelegator.abd(feg2);
    }

    private void aak(Object[] objectArray, boolean bl) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 18;
        feg2.dqb = (String)objectArray[0];
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void aeo(Object[] objectArray) {
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 19;
        feg2.dqb = (String)objectArray[0];
        this.MessageDelegator.abd(feg2);
    }

    private void aic(Object[] objectArray) {
        Object object;
        float f = 0.0f;
        if (objectArray.length > 0 && objectArray[0] != null && !((String)(object = ((String)objectArray[0]).trim())).equals("")) {
            try {
                f = Float.parseFloat((String)object);
            }
            catch (NumberFormatException numberFormatException) {
                this.aac(new nly("Invalid radius: '" + (String)object + "'"));
                return;
            }
        }
        object = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        ((feg)object).rjq = 77;
        ((feg)object).ahaa = f;
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aal(Object[] objectArray, boolean bl) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 29;
        feg2.dqb = ((String)objectArray[0]).trim();
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void aep(Object[] objectArray) {
        assert (objectArray != null);
        boolean bl = ((nek)objectArray[0]).rzh();
        for (dxg dxg2 : this.MessageDelegator.kbw().kbs().aby().values()) {
            if (dxg2.kca() != 0) continue;
            for (SFObject sFObject : dxg2.kbr()) {
                if (!(sFObject instanceof cuv)) continue;
                cuv cuv2 = (cuv)sFObject;
                cuv2.aoy(bl);
            }
        }
    }

    private void due() {
        SFGUID sFGUID = net.acu(this.jva, this.GUID.getNodeID());
        cuv cuv2 = (cuv)this.MessageDelegator.kbw().kbs().aad(sFGUID);
        if (cuv2 == null) {
            return;
        }
        cuv2.hgf();
    }

    private void duf() {
        eqr eqr2 = (eqr)this.MessageDelegator.aap(2052, this.GUID, net.bpbh);
        eqr2.ConfigType = 3;
        this.MessageDelegator.abd(eqr2);
    }

    private void aac(int n, Object[] objectArray) {
        SFGUID sFGUID;
        assert (n > 0);
        assert (objectArray != null);
        boolean bl = true;
        if (objectArray.length == 1) {
            bl = ((nek)objectArray[0]).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        fdv fdv2 = (fdv)this.MessageDelegator.aap(16641, this.GUID, sFGUID);
        fdv2.agur = n;
        this.MessageDelegator.abd(fdv2);
    }

    private void aaa(int n, int n2, float f, float f2, Object object) {
        SFGUID sFGUID;
        assert (n > 0);
        assert (n2 > 0);
        assert (f > 0.0f);
        boolean bl = true;
        if (object != null) {
            bl = ((nek)object).rzh();
        }
        if ((sFGUID = this.ahq(bl)) == null) {
            return;
        }
        fdv fdv2 = (fdv)this.MessageDelegator.aap(16641, this.GUID, sFGUID);
        fdv2.agur = n;
        fdv2.EffectType = n2;
        fdv2.Duration = f;
        fdv2.Magnitude = f2;
        if (!bl) {
            fdv2.hjk = this.jva;
        }
        this.MessageDelegator.abd(fdv2);
    }

    private void aeq(Object[] objectArray) {
        boolean bl;
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        drg.yze = bl = ((nek)objectArray[0]).rzh();
    }

    private void aer(Object[] objectArray) {
        boolean bl;
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        drg.yzd = bl = ((nek)objectArray[0]).rzh();
    }

    private void aes(Object[] objectArray) {
        if (!SFDarkfallConfig.sah()) {
            return;
        }
        String string = (String)objectArray[0];
        int n = SFGamelogicInfo.sby().arm(string);
        if (n <= 0) {
            return;
        }
        nhv.sgx().aaa(SFOutSocket$OutSocketTypes.XMLEDITOR);
        String string2 = SFDarkfallConfig.bprh + "xml-files/server/resource/";
        ncf ncf2 = new ncf(false);
        boolean bl = ncf2.abk(string2, n);
        if (bl) {
            this.aab(new nly("One or more resourcefiles were successfully verified."));
        } else {
            this.aab(new nly("One or more resourcefiles failed to be verified."));
        }
        nhv.sgx().sgw();
    }

    void dug() {
        SFDarkfallConfig.bplk = !SFDarkfallConfig.bplk;
        this.aab(new nly("Tick environment state: " + SFDarkfallConfig.bplk));
    }

    void aet(Object[] objectArray) {
        if (objectArray.length == 0) {
            this.aab(new nly("You must specify a value."));
            return;
        }
        double d = SFDarkfallConfig.bpzt;
        SFDarkfallConfig.bpzt = ((ngj)objectArray[0]).sfm();
        this.aab(new nly("New time: " + SFDarkfallConfig.bpzt + " Old Time: " + d));
    }

    void aeu(Object[] objectArray) {
        if (objectArray.length == 0) {
            this.aab(new nly("You must specify a value."));
            return;
        }
        int n = 100800;
        int n2 = ((ngj)objectArray[0]).sfm();
        if (n2 < 0 || n2 > 100) {
            this.aab(new nly("Value out of range, try from 0 - 100."));
            return;
        }
        SFEnvironment.mkc = (int)((float)n2 / 100.0f * 100800.0f);
        this.aab(new nly("Setting current day offset to: " + SFEnvironment.mkc));
    }

    private void aev(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 31;
        feg2.dqb = ((String)objectArray[0]).trim();
        feg2.agzy = "Clan Info";
        this.MessageDelegator.abd(feg2);
    }

    private void aew(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        String string = null;
        int n = 10;
        float f = 0.0f;
        for (Object object : objectArray) {
            if (object instanceof String) {
                string = ((String)object).trim();
                continue;
            }
            if (object instanceof ngj) {
                n = ((ngj)object).sfm();
                continue;
            }
            if (!(object instanceof nfu)) continue;
            f = (int)((nfu)object).sbe() - 1;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 32;
        feg2.dqb = string;
        feg2.agzz = n;
        feg2.ahaa = f;
        feg2.agzy = "Clan Members";
        this.MessageDelegator.abd(feg2);
    }

    private void aex(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 33;
        feg2.dqb = ((String)objectArray[0]).trim();
        feg2.agzy = "Clan Relations";
        this.MessageDelegator.abd(feg2);
    }

    private void aey(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 34;
        feg2.dqb = ((String)objectArray[0]).trim();
        feg2.agzy = "Clan Holdings";
        this.MessageDelegator.abd(feg2);
    }

    private void aez(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "showClanCityOwner() : MessageDelegator is null!");
            assert (false);
            return;
        }
        String string = ((String)objectArray[0]).trim();
        boolean bl = string.toLowerCase().startsWith("regex:");
        if (bl && (string = string.substring(6).trim()).isEmpty()) {
            this.aac(new nly("City name parameter invalid! Must contain more than just 'regex:'! Command aborted!"));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 35;
        feg2.dqb = string;
        feg2.ahab = bl;
        this.MessageDelegator.abd(feg2);
    }

    private void afa(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            return;
        }
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        SFRaceAlliance sFRaceAlliance = SFRaceAlliance.getRaceAllianceFromName(string2);
        if (sFRaceAlliance == null) {
            this.aac(new nly("Could not find any race alliance by name " + string2));
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 61;
        feg2.dqb = string;
        feg2.agzz = sFRaceAlliance.ordinal();
        this.MessageDelegator.abd(feg2);
    }

    private void afb(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            nhv.aav(5, "SFChatProxyForGamelogic", "showClanCityHistory() : MessageDelegator is null!");
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 36;
        feg2.dqb = ((String)objectArray[0]).trim();
        this.MessageDelegator.abd(feg2);
    }

    private void afc(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        String string = null;
        int n = 10;
        float f = 0.0f;
        for (Object object : objectArray) {
            if (object instanceof String) {
                string = ((String)object).trim();
                continue;
            }
            if (object instanceof ngj) {
                n = ((ngj)object).sfm();
                continue;
            }
            if (!(object instanceof nfu)) continue;
            f = (int)((nfu)object).sbe() - 1;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 37;
        feg2.dqb = string;
        feg2.agzz = n;
        feg2.ahaa = f;
        this.MessageDelegator.abd(feg2);
    }

    private void afd(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 38;
        feg2.dqb = ((String)objectArray[0]).trim();
        this.MessageDelegator.abd(feg2);
    }

    private void afe(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 41;
        feg2.dqb = ((String)objectArray[0]).trim();
        feg2.agzy = ((String)objectArray[1]).trim();
        this.MessageDelegator.abd(feg2);
    }

    private void aff(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 42;
        feg2.dqb = ((String)objectArray[0]).trim();
        if (objectArray.length > 1) {
            feg2.agzy = ((String)objectArray[1]).trim();
        }
        this.MessageDelegator.abd(feg2);
    }

    private void afg(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 43;
        feg2.dqb = ((String)objectArray[0]).trim();
        feg2.agzy = ((String)objectArray[1]).trim();
        this.MessageDelegator.abd(feg2);
    }

    private void afh(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 44;
        feg2.dqb = ((String)objectArray[0]).trim();
        this.MessageDelegator.abd(feg2);
    }

    private void duh() {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 45;
        this.MessageDelegator.abd(feg2);
    }

    private void afi(Object[] objectArray) {
        if (this.MessageDelegator == null) {
            assert (false);
            return;
        }
        feg feg2 = (feg)this.MessageDelegator.aap(16645, this.GUID, this.jva);
        feg2.rjq = 49;
        feg2.agzy = ((String)objectArray[0]).trim();
        feg2.agzz = ((ngj)objectArray[1]).sfm();
        this.MessageDelegator.abd(feg2);
    }

    private void afj(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        String string2 = ((String)objectArray[1]).trim();
        Integer n = SFChatProxyForGamelogic.aig(string2);
        if (n == null) {
            this.aac(new nmc("Invalid time delta '" + string2 + "'. Use e.g. -1h, 10m, 1d, 1w."));
            return;
        }
        if (this.aaa(string, (int)n, false)) {
            this.aab(new nmc("Requesting maintenance change of " + string2 + " for holding '" + string + "' (negative values are clamped so it cannot go neutral immediately)..."));
        }
    }

    private void afk(Object[] objectArray) {
        String string = ((String)objectArray[0]).trim();
        if (this.aaa(string, 0, true)) {
            this.aab(new nmc("Looking up maintenance time for holding '" + string + "'..."));
        }
    }

    private void ahu(Object[] objectArray) {
        String string;
        String string2;
        String string3;
        String string4 = objectArray != null && objectArray.length > 0 && objectArray[0] != null ? ((String)objectArray[0]).trim() : null;
        String string5 = string3 = objectArray != null && objectArray.length > 1 && objectArray[1] != null ? ((String)objectArray[1]).trim() : null;
        if ("open".equalsIgnoreCase(string4)) {
            string2 = "open";
            string = string3;
        } else {
            string2 = "status";
            string = string4;
        }
        qan qan2 = (qan)this.MessageDelegator.aap(6171, this.GUID, this.jva);
        qan2.ccrn = string2;
        qan2.ccoz = string != null && !string.isEmpty() ? string : null;
        this.MessageDelegator.abd(qan2);
        String string6 = "open".equals(string2) ? "Requesting node vault open..." : "Requesting node vault status...";
        this.aab(new nmc(string6));
    }

    private void ahv(Object[] objectArray) {
        String string;
        String string2 = objectArray != null && objectArray.length > 0 && objectArray[0] != null ? ((String)objectArray[0]).trim() : null;
        String string3 = objectArray != null && objectArray.length > 1 && objectArray[1] != null ? ((String)objectArray[1]).trim() : null;
        String string4 = string = objectArray != null && objectArray.length > 2 && objectArray[2] != null ? ((String)objectArray[2]).trim() : null;
        String string5 = "activate".equalsIgnoreCase(string2) ? "activate" : ("expire".equalsIgnoreCase(string2) ? "expire" : "status");
        if (!"status".equals(string5) && (string3 == null || string3.isEmpty() || string == null || string.isEmpty())) {
            this.aac(new nmc("citybuff: '" + string5 + "' requires a city name and a buff key."));
            return;
        }
        pzr pzr2 = (pzr)this.MessageDelegator.aap(18763, this.GUID, this.jva);
        pzr2.ccrn = string5;
        pzr2.gql = string3;
        pzr2.ccql = string;
        this.MessageDelegator.abd(pzr2);
        this.aab(new nmc("Requesting city buff " + string5 + "..."));
    }

    private void ahw(Object[] objectArray) {
        String string;
        String string2 = objectArray != null && objectArray.length > 0 && objectArray[0] != null ? ((String)objectArray[0]).trim() : null;
        String string3 = objectArray != null && objectArray.length > 1 && objectArray[1] != null ? ((String)objectArray[1]).trim() : null;
        String string4 = string = objectArray != null && objectArray.length > 2 && objectArray[2] != null ? ((String)objectArray[2]).trim() : null;
        String string5 = "roll".equalsIgnoreCase(string2) ? "roll" : ("credit".equalsIgnoreCase(string2) ? "credit" : ("complete".equalsIgnoreCase(string2) ? "complete" : ("autopay".equalsIgnoreCase(string2) ? "autopay" : ("capital".equalsIgnoreCase(string2) ? "capital" : ("capitalpreview".equalsIgnoreCase(string2) ? "capitalpreview" : ("capitalsweep".equalsIgnoreCase(string2) ? "capitalsweep" : "status"))))));
        boolean bl = "status".equals(string5) || "capitalsweep".equals(string5);
        boolean bl2 = "capitalpreview".equals(string5);
        if (!bl && (string3 == null || string3.isEmpty())) {
            this.aac(new nmc("clantasks: '" + string5 + "' requires " + (bl2 ? "a holding name or x,z." : "a clan name and an argument.")));
            return;
        }
        if (!(bl || bl2 || string != null && !string.isEmpty())) {
            this.aac(new nmc("clantasks: '" + string5 + "' requires a clan name and an argument."));
            return;
        }
        qaj qaj2 = (qaj)this.MessageDelegator.aap(34569, this.GUID, this.jva);
        qaj2.ccrn = string5;
        qaj2.fjk = string3;
        qaj2.ccsd = string;
        this.MessageDelegator.abd(qaj2);
        this.aab(new nmc("Requesting clan tasks " + string5 + "..."));
    }

    private boolean aaa(String string, int n, boolean bl) {
        if (this.MessageDelegator == null) {
            assert (false);
            return false;
        }
        feh feh2 = (feh)this.MessageDelegator.aap(16659, this.GUID, this.jva);
        feh2.gql = string;
        feh2.ahac = n;
        feh2.ahad = bl;
        this.MessageDelegator.abd(feh2);
        return true;
    }

    private static Integer aig(String string) {
        long l;
        long l2;
        if (string == null) {
            return null;
        }
        String string2 = string.trim().toLowerCase();
        if (string2.isEmpty()) {
            return null;
        }
        long l3 = 1L;
        if (string2.charAt(0) == '-') {
            l3 = -1L;
            string2 = string2.substring(1);
        } else if (string2.charAt(0) == '+') {
            string2 = string2.substring(1);
        }
        if (string2.length() < 2) {
            return null;
        }
        char c = string2.charAt(string2.length() - 1);
        String string3 = string2.substring(0, string2.length() - 1);
        switch (c) {
            case 's': {
                l2 = 1L;
                break;
            }
            case 'm': {
                l2 = 60L;
                break;
            }
            case 'h': {
                l2 = 3600L;
                break;
            }
            case 'd': {
                l2 = 86400L;
                break;
            }
            case 'w': {
                l2 = 604800L;
                break;
            }
            default: {
                return null;
            }
        }
        try {
            l = Long.parseLong(string3);
        }
        catch (NumberFormatException numberFormatException) {
            return null;
        }
        return (int)(l3 * l * l2);
    }
}

