// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.object.chat;

import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForServer$CommandTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.input.gamelogic.SFGamelogicActionHandler;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class SFChatProxyForServer
extends bja {
    private static final int kon = 0;
    private static final int koo = 1;
    private static final int kop = 2;
    private static final int koq = 3;
    private static final SFChatCommandParameter[] kor = new SFChatCommandParameter[]{new SFChatCommandParameter("firstname", SFChatCommandParameter$TYPE.STRING, false, nfb.bqin), new SFChatCommandParameter("surname", SFChatCommandParameter$TYPE.STRING, false, nfb.bqio), new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqip)};
    private static final SFChatCommandParameter[] kos = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjc)};
    private static final SFChatCommandParameter[] kot = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjc)};
    private static final SFChatCommandParameter[] kou = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjg)};
    private static final SFChatCommandParameter[] kov = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjc)};
    private static final SFChatCommandParameter[] kow = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjc)};
    private static final SFChatCommandParameter[] kox = new SFChatCommandParameter[]{new SFChatCommandParameter("node", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqjn), new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjm)};
    private static final SFChatCommandParameter[] koy = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjq)};
    private static final SFChatCommandParameter[] koz = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, nfb.bqjs)};
    private static final SFChatCommandParameter[] kpa = new SFChatCommandParameter[]{new SFChatCommandParameter("nick", SFChatCommandParameter$TYPE.STRING, false, nfb.bqju), new SFChatCommandParameter("reason", SFChatCommandParameter$TYPE.STRING, false, nfb.bqjv), new SFChatCommandParameter("type", SFChatCommandParameter$TYPE.STRING, true, nfb.bqjw)};
    private static final SFChatCommandParameter[] kpb = new SFChatCommandParameter[]{new SFChatCommandParameter("nick", SFChatCommandParameter$TYPE.STRING, false, nfb.bqjy)};
    private static final SFChatCommandParameter[] kpc = new SFChatCommandParameter[]{new SFChatCommandParameter("nick", SFChatCommandParameter$TYPE.STRING, false, new nmc("the character to voice mute / unmute"))};
    private static final SFChatCommandParameter[] kpd = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kpe = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.STRING, false, nfb.bqkb), new SFChatCommandParameter("position", SFChatCommandParameter$TYPE.STRING, false, new nmc("position to place this annotation"))};
    private static final SFChatCommandParameter[] kpf = new SFChatCommandParameter[]{new SFChatCommandParameter("text", SFChatCommandParameter$TYPE.STRING, false, nfb.bqkb)};
    private static final SFChatCommandParameter[] kpg = new SFChatCommandParameter[]{new SFChatCommandParameter("id", SFChatCommandParameter$TYPE.INTEGER, false, nfb.bqkd)};
    private static final SFChatCommandParameter[] kph = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kpi = new SFChatCommandParameter[]{new SFChatCommandParameter("teamcommandtype", SFChatCommandParameter$TYPE.STRING, false, nfb.bqkg), new SFChatCommandParameter("param_value1", SFChatCommandParameter$TYPE.STRING, true, nfb.bqkh), new SFChatCommandParameter("param_value2", SFChatCommandParameter$TYPE.STRING, true, nfb.bqki)};
    private static final dao[] kpj = new dao[]{new dau(SFPlayerAccessLevelType.ADMIN, 0, "n_client_to_server_updaterate", false, new ngj(25), 1, 25, nfb.bqkj), new dau(SFPlayerAccessLevelType.ADMIN, 1, "n_server_to_client_updaterate", false, new ngj(25), 1, 25, nfb.bqkk), new dap(SFPlayerAccessLevelType.ADMIN, 2, "n_additive_updatecheck", false, new nek(false), nfb.bqkl), new dau(SFPlayerAccessLevelType.ADMIN, 3, "n_subscriber_updaterate", false, new ngj(25), 1, 25, nfb.bqkm)};
    private static final SFChatCommandParameter[] kpk = new SFChatCommandParameter[0];
    private static final SFChatCommandParameter[] kpl = new SFChatCommandParameter[]{new SFChatCommandParameter("d_number", SFChatCommandParameter$TYPE.STRING, true, nfb.bqkv)};
    private boolean Initialized = false;
    private SFGUID jva = null;
    private bkn kpm = null;
    private nku kpn = new nku(3.0, 5.0, true);
    private SFSystemObjectSpace kpo = null;

    private static SFChatProxyForServer$CommandTypes aaa(SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel) {
        return SFChatProxyForServer$CommandTypes.valueOf("SAY_GM_" + sFChatConstants$GMRaceChannel.name());
    }

    private static SFChatConstants$GMRaceChannel aaa(SFChatProxyForServer$CommandTypes sFChatProxyForServer$CommandTypes) {
        String string = "SAY_GM_";
        if (!sFChatProxyForServer$CommandTypes.name().startsWith("SAY_GM_")) {
            return null;
        }
        try {
            return SFChatConstants$GMRaceChannel.valueOf(sFChatProxyForServer$CommandTypes.name().substring("SAY_GM_".length()));
        }
        catch (IllegalArgumentException illegalArgumentException) {
            return null;
        }
    }

    public SFChatProxyForServer() {
        super(new bbf(SFChatProxyForServer.class, bja.jtu, "ChatProxyForServer", kpj, null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2321: {
                this.aaa((ett)sFMessageBase);
                break;
            }
            case 2326: {
                this.aaa((evf)sFMessageBase);
                break;
            }
            case 22788: {
                this.aaa((enr)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public final void cnd() {
        assert (!this.Initialized);
        super.cnd();
        this.Initialized = true;
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.MSG.ordinal(), "msg", nfb.bqim, kor);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY.ordinal(), "say", nfb.bqjb, kos);
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForServer$CommandTypes.SAY_GM.ordinal(), "say_gm", nfb.bqis, kos);
        this.aaa(SFPlayerAccessLevelType.MASTER, SFChatProxyForServer$CommandTypes.SAY_MGM.ordinal(), "say_mgm", nfb.bqit, kos);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.SAY_ADMIN.ordinal(), "say_admin", nfb.bqiu, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN.ordinal(), "say_clan", nfb.bqjd, kot);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_OFFICERS.ordinal(), "say_clan_officers", nfb.bqjf, kou);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_PARTY.ordinal(), "say_party", nfb.bqjh, kov);
        this.aaa(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForServer$CommandTypes.SAY_GLOBAL.ordinal(), "say_global", nfb.bqjj, kow);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.SAY_NODE.ordinal(), "say_node", nfb.bqjl, kox);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.GM_HELP.ordinal(), "gm_help", nfb.bqjp, koy);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.GM_REPORT.ordinal(), "gm_report", nfb.bqjr, koz);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.IGNORE.ordinal(), "ignore", nfb.bqjt, kpa);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.UNIGNORE.ordinal(), "unignore", nfb.bqjx, kpb);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.IGNORELIST.ordinal(), "ignorelist", nfb.bqjz, kpd);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.VOICEMUTE.ordinal(), "voicemute", new nmc("mute a player's voice chat (their text chat is unaffected)"), kpc);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.VOICEUNMUTE.ordinal(), "voiceunmute", new nmc("lift your voice mute of a player"), kpc);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_ADD.ordinal(), "annotation_add", nfb.bqka, kpf);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_ADD_AT_POSITION.ordinal(), "annotation_add_at_position", nfb.bqka, kpe);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_REMOVE.ordinal(), "annotation_remove", nfb.bqkc, kpg);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_LIST.ordinal(), "annotation_list", nfb.bqke, kph);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.TEAM.ordinal(), "team", nfb.bqkf, kpi);
        if (SFChatConstants.RaceChatEnabled) {
            this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE.ordinal(), "say_race", nfb.bqiq, kos);
        }
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE_ALLIANCE.ordinal(), "say_alliance", nfb.bqir, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_ALLIES.ordinal(), "say_clan_alliance", nfb.bqix, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_NEWPLAYERS.ordinal(), "say_newplayers", nfb.bqiz, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_TRADE.ordinal(), "say_trade", nfb.bqja, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RECRUITMENT.ordinal(), "say_recruitment", nfb.cxjf, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RECRUITMENT_ALIAS.ordinal(), "recruit", nfb.cxjf, kos);
        this.aaa(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForServer$CommandTypes.SAY_GM_EVENTS.ordinal(), "say_gm_events", nfb.bqkz, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.MSG_ALIAS.ordinal(), "tell", nfb.bqim, kor);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_ALIAS.ordinal(), "clan", nfb.bqjd, kot);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_OFFICERS_ALIAS.ordinal(), "officers", nfb.bqjf, kou);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_PARTY_ALIAS.ordinal(), "party", nfb.bqjh, kov);
        if (SFChatConstants.RaceChatEnabled) {
            this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE_ALIAS.ordinal(), "race", nfb.bqiq, kos);
        }
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE_ALLIANCE_ALIAS.ordinal(), "alliance", nfb.bqir, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_ALLIES_ALIAS.ordinal(), "calliance", nfb.bqix, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_TRADE_ALIAS.ordinal(), "trade", nfb.bqja, kos);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ROLL.ordinal(), "roll", nfb.bqks, kpl);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ROLL_CLAN.ordinal(), "roll_clan", nfb.bqkt, kpl);
        this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ROLL_PARTY.ordinal(), "roll_party", nfb.bqku, kpl);
        this.aaa(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.SPAMCHAT.ordinal(), "spamchat", new nmc("chat spam"), new SFChatCommandParameter[]{new SFChatCommandParameter("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new nmc("text"))});
        for (SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel : SFChatConstants$GMRaceChannel.values()) {
            if (!sFChatConstants$GMRaceChannel.isAvailable()) continue;
            this.aaa(SFPlayerAccessLevelType.GAME_MASTER_01, SFChatProxyForServer.aaa(sFChatConstants$GMRaceChannel).ordinal(), sFChatConstants$GMRaceChannel.Command, nfb.cxje, kos);
        }
        if (SFChatConstants.RestrictRedsChatAccess) {
            this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CHAOS.ordinal(), "say_chaos", nfb.bqjo, kos);
            this.aaa(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CHAOS_ALIAS.ordinal(), "chaos", nfb.bqjo, kos);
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
    public final void aab(int n, Object[] objectArray, String string) {
        if (this.jva == null) {
            return;
        }
        SFChatProxyForServer$CommandTypes[] sFChatProxyForServer$CommandTypesArray = (SFChatProxyForServer$CommandTypes[])SFChatProxyForServer$CommandTypes.class.getEnumConstants();
        SFChatProxyForServer$CommandTypes sFChatProxyForServer$CommandTypes = sFChatProxyForServer$CommandTypesArray[n];
        switch (sFChatProxyForServer$CommandTypes.ordinal()) {
            case 0: 
            case 28: {
                assert (objectArray.length == 3);
                this.aab((String)objectArray[0] + " " + (String)objectArray[1], (String)objectArray[2], string);
                return;
            }
            case 1: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_AREA, (String)objectArray[0]);
                return;
            }
            case 7: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_GM, (String)objectArray[0]);
                return;
            }
            case 10: {
                assert (objectArray.length == 1);
                this.aiv((String)objectArray[0]);
                return;
            }
            case 11: {
                assert (objectArray.length == 1);
                this.aiw((String)objectArray[0]);
                return;
            }
            case 8: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_MGM, (String)objectArray[0]);
                return;
            }
            case 9: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_ADMIN, (String)objectArray[0]);
                return;
            }
            case 19: 
            case 25: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, (String)objectArray[0]);
                return;
            }
            case 45: 
            case 46: 
            case 47: 
            case 48: 
            case 49: 
            case 50: 
            case 51: 
            case 52: 
            case 53: {
                assert (objectArray.length == 1);
                SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel = SFChatProxyForServer.aaa(sFChatProxyForServer$CommandTypes);
                if (sFChatConstants$GMRaceChannel != null) {
                    this.aaa(sFChatConstants$GMRaceChannel.Target, (String)objectArray[0]);
                }
                return;
            }
            case 20: 
            case 26: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE, (String)objectArray[0]);
                return;
            }
            case 21: 
            case 27: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE, (String)objectArray[0]);
                return;
            }
            case 2: 
            case 22: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN, (String)objectArray[0]);
                return;
            }
            case 3: 
            case 23: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS, (String)objectArray[0]);
                return;
            }
            case 4: 
            case 24: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY, (String)objectArray[0]);
                return;
            }
            case 5: {
                assert (objectArray.length == 1);
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL, (String)objectArray[0]);
                return;
            }
            case 6: {
                assert (objectArray.length == 2);
                this.aae(((ngj)objectArray[0]).sfm(), (String)objectArray[1]);
                return;
            }
            case 39: 
            case 40: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS, (String)objectArray[0]);
                return;
            }
            case 41: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_NEWPLAYERS, (String)objectArray[0]);
                return;
            }
            case 29: 
            case 30: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE, (String)objectArray[0]);
                return;
            }
            case 31: 
            case 32: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT, (String)objectArray[0]);
                return;
            }
            case 42: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_GM_EVENTS, (String)objectArray[0]);
                return;
            }
            case 12: {
                if (objectArray.length < 3) {
                    this.aac((String)objectArray[0], (String)objectArray[1], "public,private");
                } else {
                    this.aac((String)objectArray[0], (String)objectArray[1], (String)objectArray[2]);
                }
                return;
            }
            case 13: {
                this.aix((String)objectArray[0]);
                return;
            }
            case 14: {
                this.dvy();
                return;
            }
            case 43: {
                this.aaf((String)objectArray[0], true);
                return;
            }
            case 44: {
                this.aaf((String)objectArray[0], false);
                return;
            }
            case 33: {
                if (objectArray.length == 1) {
                    this.aaa(2, new String[]{(String)objectArray[0]});
                } else if (objectArray.length == 2) {
                    this.aaa(2, new String[]{(String)objectArray[0], (String)objectArray[1]});
                } else if (objectArray.length == 3) {
                    this.aaa(2, new String[]{(String)objectArray[0], (String)objectArray[1], (String)objectArray[2]});
                }
                return;
            }
            case 15: {
                this.ait((String)objectArray[0]);
                return;
            }
            case 16: {
                this.aau((String)objectArray[0], (String)objectArray[1]);
                return;
            }
            case 18: {
                this.dvx();
                return;
            }
            case 17: {
                this.aab((ngj)objectArray[0]);
                return;
            }
            case 34: {
                this.aiu((String)objectArray[0]);
                break;
            }
            case 36: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_USER, objectArray);
                break;
            }
            case 37: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN, objectArray);
                break;
            }
            case 38: {
                this.aaa(SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY, objectArray);
                break;
            }
            default: {
                super.aab(n, objectArray, string);
            }
        }
    }

    @Override
    public void aab(int n, Object object) {
        switch (n) {
            case 0: {
                int n2 = ((ngj)this.aqk(0)).sfm();
                if (n2 <= 0) {
                    return;
                }
                gzf gzf2 = (gzf)this.MessageDelegator.aap(11032, this.GUID, net.bpbk);
                gzf2.cuh(1);
                gzf2.ahb(1.0 / (double)n2);
                this.MessageDelegator.abd(gzf2);
                return;
            }
            case 1: {
                int n3 = ((ngj)this.aqk(1)).sfm();
                if (n3 <= 0) {
                    return;
                }
                gzf gzf3 = (gzf)this.MessageDelegator.aap(11032, this.GUID, net.boyz);
                gzf3.cuh(1);
                gzf3.ahb(1.0 / (double)n3);
                this.MessageDelegator.abd(gzf3);
                return;
            }
            case 2: {
                boolean bl = ((nek)this.aqk(2)).rzh();
                gzf gzf4 = (gzf)this.MessageDelegator.aap(11032, this.GUID, net.boyz);
                gzf4.cuh(2);
                gzf4.azc(bl);
                this.MessageDelegator.abd(gzf4);
                return;
            }
            case 3: {
                int n4 = ((ngj)this.aqk(3)).sfm();
                gzf gzf5 = (gzf)this.MessageDelegator.aap(11032, this.GUID, net.boyz);
                gzf5.cuh(4);
                gzf5.cui(1 / n4);
                this.MessageDelegator.abd(gzf5);
                return;
            }
        }
        super.aab(n, object);
    }

    private void aaa(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForServer$CommandTypes sFChatProxyForServer$CommandTypes, nlg nlg2, SFChatCommandParameter[] sFChatCommandParameterArray) {
        this.aaa(sFPlayerAccessLevelType, sFChatProxyForServer$CommandTypes.ordinal(), sFChatProxyForServer$CommandTypes.name().toLowerCase(), nlg2, sFChatCommandParameterArray);
    }

    private void aaa(int n, String[] stringArray) {
        fer fer2 = (fer)this.aag(16653, net.ozp);
        fer2.agvg = n;
        fer2.ahci = stringArray;
        this.aaj(fer2);
    }

    protected SFSystemObjectSpace dvw() {
        return (SFSystemObjectSpace)this.MessageDelegator.kbw().kbs().beo(net.bowd);
    }

    private void aau(String string, String string2) {
        SFVector3 sFVector3 = SFVector3.fromString(string2);
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.dvw().kdm().aadw);
        enm2.ResourceType = SFResourceConstants.vbb;
        enm2.gnq = string;
        enm2.gnr = true;
        enm2.Position = sFVector3;
        this.MessageDelegator.abd(enm2);
    }

    private void ait(String string) {
        SFGamelogicActionHandler sFGamelogicActionHandler = (SFGamelogicActionHandler)this.dvw().aad(net.bpbg);
        if (sFGamelogicActionHandler.qis().qje().gdz().gav() == null) {
            nhv.aav(5, "SFChatProxyForServer", "handleCommandAnnotationAdd(): No player position");
            return;
        }
        enm enm2 = (enm)this.MessageDelegator.aap(22785, this.getGUID(), this.dvw().kdm().aadw);
        enm2.ResourceType = SFResourceConstants.vbb;
        enm2.gnq = string;
        enm2.gnr = true;
        enm2.Position = sFGamelogicActionHandler.qis().qje().gdz().gav().createCopy();
        this.MessageDelegator.abd(enm2);
    }

    private void dvx() {
        enn enn2 = (enn)this.MessageDelegator.aap(22787, this.getGUID(), this.dvw().kdm().aadw);
        enn2.afrj = false;
        this.MessageDelegator.abd(enn2);
    }

    private void aab(ngj ngj2) {
        enq enq2 = (enq)this.MessageDelegator.aap(22786, this.getGUID(), this.dvw().kdm().aadw);
        enq2.afrk = ngj2.sfm();
        this.MessageDelegator.abd(enq2);
    }

    private void aiu(String string) {
        if (this.kpm == null) {
            this.kpm = new bkn(string);
            this.kpm.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(this.kpm);
        } else {
            this.MessageDelegator.aoi(this.kpm.getGUID());
            this.kpm = null;
        }
    }

    private void aaa(enr enr2) {
        switch (enr2.ago) {
            case 2: {
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_ADDED);
                euj2.agbe = new nlg[]{new nmc("" + enr2.dsi[0].ID), new nmc(enr2.dsi[0].gnq)};
                this.MessageDelegator.abd(euj2);
                break;
            }
            case 4: {
                this.aac(new nmc("Could not add annotation"));
                break;
            }
            case 1: {
                euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_LIST);
                euj3.agbe = new nlg[]{new nmc("" + enr2.dsi.length)};
                this.MessageDelegator.abd(euj3);
                if (enr2.dsi.length <= 0) break;
                for (int i = 0; i < enr2.dsi.length; ++i) {
                    euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                    euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_LIST_ITEM);
                    euj3.agbe = new nlg[]{new nmc("" + enr2.dsi[i].ID), new nmc(enr2.dsi[i].gnq), new nmc(String.valueOf(enr2.dsi[i].Position))};
                    this.MessageDelegator.abd(euj3);
                }
                break;
            }
            case 5: {
                this.aac(new nmc("Could not remove annotation"));
                break;
            }
            case 3: {
                euj euj4 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
                euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_REMOVED);
                euj4.agbe = new nlg[]{new nmc("" + enr2.dsi[0].ID)};
                this.MessageDelegator.abd(euj4);
                break;
            }
        }
    }

    private void aab(String string, String string2, String string3) {
        if (this.kpn.ajd(1.0)) {
            evg evg2 = (evg)this.aag(2316, net.bozb);
            evg2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
            evg2.agbq = string;
            evg2.agbr = string2;
            this.aaj(evg2);
        } else {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            euj2.agbe = new nlg[]{new nly(string), new nly(string2)};
            euj2.jtj = string3;
            this.MessageDelegator.abd(euj2);
        }
    }

    private void aaa(SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, String string) {
        if (this.kpn.ajd(1.0)) {
            evg evg2 = (evg)this.aag(2316, net.bozb);
            evg2.agbo = sFChatConstants$ChatMessageTarget.ordinal();
            evg2.agbr = string;
            this.aaj(evg2);
        } else {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            euj2.agbe = new nlg[]{new nly(String.valueOf((Object)sFChatConstants$ChatMessageTarget)), new nly(string)};
            this.MessageDelegator.abd(euj2);
        }
    }

    private void aiv(String string) {
        evg evg2 = (evg)this.aag(2316, net.bozb);
        evg2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_HELP.ordinal();
        evg2.agbr = string;
        this.aaj(evg2);
    }

    private void aiw(String string) {
        evg evg2 = (evg)this.aag(2316, net.bozb);
        evg2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_REPORT.ordinal();
        evg2.agbr = string;
        this.aaj(evg2);
    }

    private void aae(int n, String string) {
        if (this.kpn.ajd(1.0)) {
            evg evg2 = (evg)this.aag(2316, net.bozb);
            evg2.agbq = "" + n;
            evg2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_NODE.ordinal();
            evg2.agbr = string;
            this.aaj(evg2);
        } else {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), net.bpdb);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            euj2.agbe = new nlg[]{new nly(String.valueOf((Object)SFChatConstants$ChatMessageTarget.CHATTARGET_NODE)), new nly(string)};
            this.MessageDelegator.abd(euj2);
        }
    }

    private void aac(String string, String string2, String string3) {
        eve eve2 = (eve)this.aag(2325, net.bozb);
        eve2.agdq = new bil();
        eve2.agdq.deo = string;
        eve2.agdq.fnw = string2;
        eve2.aft = 1;
        StringTokenizer stringTokenizer = new StringTokenizer(string3, ",", false);
        while (stringTokenizer.hasMoreTokens()) {
            String string4 = stringTokenizer.nextToken();
            if (string4.equalsIgnoreCase("public")) {
                eve2.agdq.jrc |= 2;
                continue;
            }
            if (string4.equalsIgnoreCase("private")) {
                eve2.agdq.jrc |= 1;
                continue;
            }
            if (string4.equalsIgnoreCase("voice")) {
                eve2.agdq.jrc |= 0x10;
                continue;
            }
            this.aac(new nmc("Invalid ignore type: " + string4 + " - Supported types are private,public,voice"));
            return;
        }
        this.MessageDelegator.abc(eve2);
    }

    private void aix(String string) {
        eve eve2 = (eve)this.aag(2325, net.bozb);
        eve2.agdq = new bil();
        eve2.agdq.deo = string;
        eve2.aft = 2;
        this.MessageDelegator.abc(eve2);
    }

    private void aaf(String string, boolean bl) {
        eve eve2 = (eve)this.aag(2325, net.bozb);
        eve2.agdq = new bil();
        eve2.agdq.deo = string;
        eve2.aft = bl ? 3 : 4;
        this.MessageDelegator.abc(eve2);
    }

    private void dvy() {
        eve eve2 = (eve)this.aag(2325, net.bozb);
        eve2.agdq = new bil();
        eve2.aft = 0;
        this.MessageDelegator.abc(eve2);
    }

    private void aaa(evf evf2) {
        switch (evf2.ago) {
            case 0: {
                if (evf2.agbh == null || evf2.agbh.length == 0) {
                    this.aab(new nmc("Ignore list is empty"));
                    return;
                }
                this.aab(new nmc("You have " + evf2.agbh.length + " ignores"));
                for (int i = 0; i < evf2.agbh.length; ++i) {
                    String string = bil.atf(evf2.agbh[i].jrc) + " from " + evf2.agbh[i].deo + " with reason \"" + evf2.agbh[i].fnw + "\"";
                    this.aab(new nmc(string));
                }
                break;
            }
            case 2: {
                assert (evf2.agbh != null);
                assert (evf2.agbh.length == 1);
                this.aab(new nmc("Added " + bil.atf(evf2.agbh[0].jrc) + " ignore of " + evf2.agbh[0].deo + " with reason \"" + evf2.agbh[0].fnw + "\""));
                break;
            }
            case 3: {
                assert (evf2.agbh != null);
                assert (evf2.agbh.length == 1);
                this.aab(new nmc("Removed ignore of " + evf2.agbh[0].deo));
                break;
            }
            case 1: {
                assert (evf2.agbh != null);
                assert (evf2.agbh.length == 1);
                this.aab(new nmc("Updated " + bil.atf(evf2.agbh[0].jrc) + " ignore of " + evf2.agbh[0].deo + " with reason \"" + evf2.agbh[0].fnw + "\""));
                break;
            }
            case 4: {
                this.aab(new nmc("Ignore list is full"));
                break;
            }
            case 5: {
                assert (evf2.agbh != null);
                assert (evf2.agbh.length == 1);
                this.aab(new nmc("Could not find ignore of " + evf2.agbh[0].deo));
                break;
            }
            case 6: {
                assert (evf2.agbh != null);
                assert (evf2.agbh.length == 1);
                this.aab(new nmc("Could not find anyone named " + evf2.agbh[0].deo));
                break;
            }
        }
    }

    private void aaa(ett ett2) {
        if (ett2.jva == null) {
            return;
        }
        this.jva = ett2.jva;
    }

    private void aaa(SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, Object[] objectArray) {
        Object object;
        int n = 6;
        if (objectArray != null && objectArray.length > 0) {
            object = (String)objectArray[0];
            if (!((String)object).startsWith("D") && !((String)object).startsWith("d")) {
                this.aac(new nmc("Invalid parameter, must be of the form 'Dx', where 'x' is any whole number between 2 and 100, inclusive!"));
                return;
            }
            try {
                n = Integer.parseInt(((String)object).substring(1));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (n < 2 || n > 100) {
                this.aac(new nmc("Invalid parameter, must be of the form 'Dx', where 'x' is any whole number between 2 and 100, inclusive!"));
                return;
            }
        }
        if (this.kpn.ajd(1.0)) {
            float f = niu.six().siy();
            int n2 = (int)(f * (float)n) + 1;
            nlg[] nlgArray = new nlg[]{new nls(n2), new nls(n), new nmc("Player_Name")};
            if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_USER) {
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ROLL_RESULT_PERSONAL);
                euj2.agbe = nlgArray;
                this.MessageDelegator.abd(euj2);
            } else if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY) {
                etw etw2 = (etw)this.MessageDelegator.aap(2332, this.GUID, this.jva);
                etw2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ROLL_RESULT_PARTY);
                etw2.jth = SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal();
                etw2.agbe = nlgArray;
                this.MessageDelegator.abd(etw2);
            } else if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN) {
                etw etw3 = (etw)this.MessageDelegator.aap(2332, this.GUID, this.jva);
                etw3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_ROLL_RESULT_CLAN);
                etw3.jth = SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal();
                etw3.agbe = nlgArray;
                this.MessageDelegator.abd(etw3);
            }
        } else {
            object = "/roll";
            if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN) {
                object = (String)object + "_clan";
            } else if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY) {
                object = (String)object + "_party";
            }
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.GUID, net.bpdb);
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            euj3.agbe = new nlg[]{new nly("Roll Command Spamming!"), new nly((String)object + " D" + n)};
            this.MessageDelegator.abd(euj3);
        }
    }
}

