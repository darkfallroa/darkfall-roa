// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatProxyForServer$CommandTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.chat.SFChatCommandParameter$TYPE;
import spenefett.util.SFGUID;

public class akg
extends hwv {
    private static final int aEc = 0;
    private static final int aEd = 1;
    private static final int aEe = 2;
    private static final int aEf = 3;
    private static final aan[] aEg = new aan[]{new aan("firstname", SFChatCommandParameter$TYPE.STRING, false, eab.eQb), new aan("surname", SFChatCommandParameter$TYPE.STRING, false, eab.eQc), new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQd)};
    private static final aan[] aEh = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQm)};
    private static final aan[] aEi = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQm)};
    private static final aan[] aEj = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQq)};
    private static final aan[] aEk = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQm)};
    private static final aan[] aEl = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQm)};
    private static final aan[] aEm = new aan[]{new aan("node", SFChatCommandParameter$TYPE.INTEGER, false, eab.eQx), new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQw)};
    private static final aan[] aEn = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQz)};
    private static final aan[] aEo = new aan[]{new aan("text", SFChatCommandParameter$TYPE.SINGLE_STRING, false, eab.eQB)};
    private static final aan[] aEp = new aan[]{new aan("nick", SFChatCommandParameter$TYPE.STRING, false, eab.eQD), new aan("reason", SFChatCommandParameter$TYPE.STRING, false, eab.eQE), new aan("type", SFChatCommandParameter$TYPE.STRING, true, eab.eQF)};
    private static final aan[] aEq = new aan[]{new aan("nick", SFChatCommandParameter$TYPE.STRING, false, eab.eQH)};
    private static final aan[] aEr = new aan[0];
    private static final aan[] aEs = new aan[]{new aan("text", SFChatCommandParameter$TYPE.STRING, false, eab.eQK)};
    private static final aan[] aEt = new aan[]{new aan("id", SFChatCommandParameter$TYPE.INTEGER, false, eab.eQM)};
    private static final aan[] aEu = new aan[0];
    private static final aan[] aEv = new aan[]{new aan("teamcommandtype", SFChatCommandParameter$TYPE.STRING, false, eab.eQP), new aan("param_value1", SFChatCommandParameter$TYPE.STRING, true, eab.eQQ), new aan("param_value2", SFChatCommandParameter$TYPE.STRING, true, eab.eQR)};
    private static final ezp[] eH = new ezp[]{new emd(SFPlayerAccessLevelType.ADMIN, 0, "n_client_to_server_updaterate", false, new lth(25), 1, 25, eab.eQS), new emd(SFPlayerAccessLevelType.ADMIN, 1, "n_server_to_client_updaterate", false, new lth(25), 1, 25, eab.eQT), new hyv(SFPlayerAccessLevelType.ADMIN, 2, "n_additive_updatecheck", false, new hnz(false), eab.eQU), new emd(SFPlayerAccessLevelType.ADMIN, 3, "n_subscriber_updaterate", false, new lth(25), 1, 25, eab.eQV)};
    private static final aan[] aEw = new aan[0];
    private static final aan[] aEx = new aan[]{new aan("d_number", SFChatCommandParameter$TYPE.STRING, true, eab.eRe)};
    private boolean Initialized = false;
    private SFGUID Ix = null;
    private gde aEy = null;
    private dvp aEz = new dvp(10.0, 1.0, true);
    private kjn aEA = null;

    public akg() {
        super(new ahr(akg.class, hwv.iDE, "ChatProxyForServer", eH, null));
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2321: {
                this.a((lzl)sFMessageBase);
                break;
            }
            case 2326: {
                this.a((vg)sFMessageBase);
                break;
            }
            case 22788: {
                this.a((fnn)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected final void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.MSG.ordinal(), "msg", eab.eQa, aEg);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY.ordinal(), "say", eab.eQl, aEh);
        this.a(SFPlayerAccessLevelType.TRAINEE, SFChatProxyForServer$CommandTypes.SAY_GM.ordinal(), "say_gm", eab.eQe, aEh);
        this.a(SFPlayerAccessLevelType.MASTER, SFChatProxyForServer$CommandTypes.SAY_MGM.ordinal(), "say_mgm", eab.eQf, aEh);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.SAY_ADMIN.ordinal(), "say_admin", eab.eQg, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN.ordinal(), "say_clan", eab.eQn, aEi);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_OFFICERS.ordinal(), "say_clan_officers", eab.eQp, aEj);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_PARTY.ordinal(), "say_party", eab.eQr, aEk);
        this.a(SFPlayerAccessLevelType.EXPERIENCED, SFChatProxyForServer$CommandTypes.SAY_GLOBAL.ordinal(), "say_global", eab.eQt, aEl);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.SAY_NODE.ordinal(), "say_node", eab.eQv, aEm);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.GM_HELP.ordinal(), "gm_help", eab.eQy, aEn);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.GM_REPORT.ordinal(), "gm_report", eab.eQA, aEo);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.IGNORE.ordinal(), "ignore", eab.eQC, aEp);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.UNIGNORE.ordinal(), "unignore", eab.eQG, aEq);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.IGNORELIST.ordinal(), "ignorelist", eab.eQI, aEr);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_ADD.ordinal(), "annotation_add", eab.eQJ, aEs);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_REMOVE.ordinal(), "annotation_remove", eab.eQL, aEt);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ANNOTATION_LIST.ordinal(), "annotation_list", eab.eQN, aEu);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.TEAM.ordinal(), "team", eab.eQO, aEv);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE.ordinal(), "say_race", eab.eQh, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE_ALLIANCE.ordinal(), "say_alliance", eab.eQi, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_ALLIES.ordinal(), "say_clan_alliance", eab.eQj, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_TRADE.ordinal(), "say_trade", eab.eQk, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.MSG_ALIAS.ordinal(), "tell", eab.eQa, aEg);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_ALIAS.ordinal(), "clan", eab.eQn, aEi);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_OFFICERS_ALIAS.ordinal(), "officers", eab.eQp, aEj);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_PARTY_ALIAS.ordinal(), "party", eab.eQr, aEk);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE_ALIAS.ordinal(), "race", eab.eQh, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_RACE_ALLIANCE_ALIAS.ordinal(), "alliance", eab.eQi, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CLAN_ALLIES_ALIAS.ordinal(), "calliance", eab.eQj, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_TRADE_ALIAS.ordinal(), "trade", eab.eQk, aEh);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ROLL.ordinal(), "roll", eab.eRb, aEx);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ROLL_CLAN.ordinal(), "roll_clan", eab.eRc, aEx);
        this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.ROLL_PARTY.ordinal(), "roll_party", eab.eRd, aEx);
        this.a(SFPlayerAccessLevelType.ADMIN, SFChatProxyForServer$CommandTypes.SPAMCHAT.ordinal(), "spamchat", (hbe)new fsj("chat spam"), new aan[]{new aan("message", SFChatCommandParameter$TYPE.SINGLE_STRING, false, new fsj("text"))});
        if (SFChatConstants.RestrictRedsChatAccess) {
            this.a(SFPlayerAccessLevelType.PLAYER, SFChatProxyForServer$CommandTypes.SAY_CHAOS.ordinal(), "say_chaos", eab.lHZ, aEh);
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
    protected final void a(int n2, Object[] objectArray, String string) {
        if (this.Ix == null) {
            return;
        }
        SFChatProxyForServer$CommandTypes[] sFChatProxyForServer$CommandTypesArray = (SFChatProxyForServer$CommandTypes[])SFChatProxyForServer$CommandTypes.class.getEnumConstants();
        SFChatProxyForServer$CommandTypes sFChatProxyForServer$CommandTypes = sFChatProxyForServer$CommandTypesArray[n2];
        switch (sFChatProxyForServer$CommandTypes) {
            case MSG: 
            case MSG_ALIAS: {
                assert (objectArray.length == 3);
                this.b((String)objectArray[0] + " " + (String)objectArray[1], (String)objectArray[2], string);
                return;
            }
            case SAY: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_AREA, (String)objectArray[0]);
                return;
            }
            case SAY_GM: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_GM, (String)objectArray[0]);
                return;
            }
            case GM_HELP: {
                assert (objectArray.length == 1);
                this.cl((String)objectArray[0]);
                return;
            }
            case GM_REPORT: {
                assert (objectArray.length == 1);
                this.cm((String)objectArray[0]);
                return;
            }
            case SAY_MGM: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_MGM, (String)objectArray[0]);
                return;
            }
            case SAY_ADMIN: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_ADMIN, (String)objectArray[0]);
                return;
            }
            case SAY_RACE: 
            case SAY_RACE_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE, (String)objectArray[0]);
                return;
            }
            case SAY_RACE_ALLIANCE: 
            case SAY_RACE_ALLIANCE_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE, (String)objectArray[0]);
                return;
            }
            case SAY_TRADE: 
            case SAY_TRADE_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE, (String)objectArray[0]);
                return;
            }
            case SAY_CLAN_ALLIES: 
            case SAY_CLAN_ALLIES_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_ALLIANCE, (String)objectArray[0]);
                return;
            }
            case SAY_CLAN: 
            case SAY_CLAN_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN, (String)objectArray[0]);
                return;
            }
            case SAY_CLAN_OFFICERS: 
            case SAY_CLAN_OFFICERS_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS, (String)objectArray[0]);
                return;
            }
            case SAY_PARTY: 
            case SAY_PARTY_ALIAS: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY, (String)objectArray[0]);
                return;
            }
            case SAY_GLOBAL: {
                assert (objectArray.length == 1);
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL, (String)objectArray[0]);
                return;
            }
            case SAY_NODE: {
                assert (objectArray.length == 2);
                this.k(((lth)objectArray[0]).intValue(), (String)objectArray[1]);
                return;
            }
            case SAY_CHAOS: {
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS, (String)objectArray[0]);
                return;
            }
            case IGNORE: {
                if (objectArray.length < 3) {
                    this.c((String)objectArray[0], (String)objectArray[1], "public,private");
                } else {
                    this.c((String)objectArray[0], (String)objectArray[1], (String)objectArray[2]);
                }
                return;
            }
            case UNIGNORE: {
                this.cn((String)objectArray[0]);
                return;
            }
            case IGNORELIST: {
                this.ya();
                return;
            }
            case TEAM: {
                if (objectArray.length == 1) {
                    this.a(2, new String[]{(String)objectArray[0]});
                } else if (objectArray.length == 2) {
                    this.a(2, new String[]{(String)objectArray[0], (String)objectArray[1]});
                } else if (objectArray.length == 3) {
                    this.a(2, new String[]{(String)objectArray[0], (String)objectArray[1], (String)objectArray[2]});
                }
                return;
            }
            case ANNOTATION_ADD: {
                this.cj((String)objectArray[0]);
                return;
            }
            case ANNOTATION_LIST: {
                this.xZ();
                return;
            }
            case ANNOTATION_REMOVE: {
                this.b((lth)objectArray[0]);
                return;
            }
            case SPAMCHAT: {
                this.ck((String)objectArray[0]);
                break;
            }
            case ROLL: {
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_USER, objectArray);
                break;
            }
            case ROLL_CLAN: {
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN, objectArray);
                break;
            }
            case ROLL_PARTY: {
                this.a(SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY, objectArray);
                break;
            }
            default: {
                super.a(n2, objectArray, string);
            }
        }
    }

    @Override
    protected void b(int n2, Object object) {
        switch (n2) {
            case 0: {
                int n3 = ((lth)this.C(0)).intValue();
                if (n3 <= 0) {
                    return;
                }
                jdk jdk2 = (jdk)this.MessageDelegator.a(11032, this.GUID, bvd.cXa);
                jdk2.ES(1);
                jdk2.bw(1.0 / (double)n3);
                this.MessageDelegator.w(jdk2);
                return;
            }
            case 1: {
                int n4 = ((lth)this.C(1)).intValue();
                if (n4 <= 0) {
                    return;
                }
                jdk jdk3 = (jdk)this.MessageDelegator.a(11032, this.GUID, bvd.cVZ);
                jdk3.ES(1);
                jdk3.bw(1.0 / (double)n4);
                this.MessageDelegator.w(jdk3);
                return;
            }
            case 2: {
                boolean bl2 = ((hnz)this.C(2)).booleanValue();
                jdk jdk4 = (jdk)this.MessageDelegator.a(11032, this.GUID, bvd.cVZ);
                jdk4.ES(2);
                jdk4.mR(bl2);
                this.MessageDelegator.w(jdk4);
                return;
            }
            case 3: {
                int n5 = ((lth)this.C(3)).intValue();
                jdk jdk5 = (jdk)this.MessageDelegator.a(11032, this.GUID, bvd.cVZ);
                jdk5.ES(4);
                jdk5.ET(1 / n5);
                this.MessageDelegator.w(jdk5);
                return;
            }
        }
        super.b(n2, object);
    }

    private void a(SFPlayerAccessLevelType sFPlayerAccessLevelType, SFChatProxyForServer$CommandTypes sFChatProxyForServer$CommandTypes, hbe hbe2, aan[] aanArray) {
        this.a(sFPlayerAccessLevelType, sFChatProxyForServer$CommandTypes.ordinal(), sFChatProxyForServer$CommandTypes.name().toLowerCase(), hbe2, aanArray);
    }

    private void a(int n2, String[] stringArray) {
        efw efw2 = (efw)this.n(16653, bvd.aDx);
        efw2.fiK = n2;
        efw2.fiL = stringArray;
        this.a(efw2);
    }

    protected kjn xY() {
        return (kjn)this.MessageDelegator.aKm().bkz().bu(bvd.cUM);
    }

    private void cj(String string) {
        jhk jhk2 = (jhk)this.xY().br(bvd.cWW);
        if (jhk2.bPW().dy().bu().getPosition() == null) {
            dkh.c(5, "SFChatProxyForServer", "handleCommandAnnotationAdd(): No player position");
            return;
        }
        cfw cfw2 = (cfw)this.MessageDelegator.a(22785, this.getGUID(), this.xY().cca().lie);
        cfw2.ResourceType = lft.lfd;
        cfw2.bD = string;
        cfw2.dCB = true;
        cfw2.Position = jhk2.bPW().dy().bu().getPosition().createCopy();
        this.MessageDelegator.w(cfw2);
    }

    private void xZ() {
        ash ash2 = (ash)this.MessageDelegator.a(22787, this.getGUID(), this.xY().cca().lie);
        ash2.bac = false;
        this.MessageDelegator.w(ash2);
    }

    private void b(lth lth2) {
        fky fky2 = (fky)this.MessageDelegator.a(22786, this.getGUID(), this.xY().cca().lie);
        fky2.ggu = lth2.intValue();
        this.MessageDelegator.w(fky2);
    }

    private void ck(String string) {
        if (this.aEy == null) {
            this.aEy = new gde(string);
            this.aEy.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.aEy);
        } else {
            this.MessageDelegator.bv(this.aEy.getGUID());
            this.aEy = null;
        }
    }

    private void a(fnn fnn2) {
        switch (fnn2.TQ) {
            case 2: {
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_ADDED);
                heu2.aKO = new hbe[]{new fsj("" + fnn2.gjr[0].ID), new fsj(fnn2.gjr[0].bD)};
                this.MessageDelegator.w(heu2);
                break;
            }
            case 4: {
                this.m(new fsj("Could not add annotation"));
                break;
            }
            case 1: {
                heu heu3 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_LIST);
                heu3.aKO = new hbe[]{new fsj("" + fnn2.gjr.length)};
                this.MessageDelegator.w(heu3);
                if (fnn2.gjr.length <= 0) break;
                for (int i2 = 0; i2 < fnn2.gjr.length; ++i2) {
                    heu3 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                    heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_LIST_ITEM);
                    heu3.aKO = new hbe[]{new fsj("" + fnn2.gjr[i2].ID), new fsj("" + fnn2.gjr[i2].bD), new fsj("" + fnn2.gjr[i2].Position)};
                    this.MessageDelegator.w(heu3);
                }
                break;
            }
            case 5: {
                this.m(new fsj("Could not remove annotation"));
                break;
            }
            case 3: {
                heu heu4 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
                heu4.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ANNOTATION_REMOVED);
                heu4.aKO = new hbe[]{new fsj("" + fnn2.gjr[0].ID)};
                this.MessageDelegator.w(heu4);
                break;
            }
        }
    }

    private void b(String string, String string2, String string3) {
        if (this.aEz.ah(1.0)) {
            cmt cmt2 = (cmt)this.n(2316, bvd.cWb);
            cmt2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
            cmt2.dNj = string;
            cmt2.dNk = string2;
            this.a(cmt2);
        } else {
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            heu2.aKO = new hbe[]{new lns(string), new lns(string2)};
            heu2.bmb = string3;
            this.MessageDelegator.w(heu2);
        }
    }

    private void a(SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, String string) {
        if (this.aEz.ah(1.0)) {
            cmt cmt2 = (cmt)this.n(2316, bvd.cWb);
            cmt2.dNi = sFChatConstants$ChatMessageTarget.ordinal();
            cmt2.dNk = string;
            this.a(cmt2);
        } else {
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            heu2.aKO = new hbe[]{new lns("" + (Object)((Object)sFChatConstants$ChatMessageTarget)), new lns(string)};
            this.MessageDelegator.w(heu2);
        }
    }

    private void cl(String string) {
        cmt cmt2 = (cmt)this.n(2316, bvd.cWb);
        cmt2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_HELP.ordinal();
        cmt2.dNk = string;
        this.a(cmt2);
    }

    private void cm(String string) {
        cmt cmt2 = (cmt)this.n(2316, bvd.cWb);
        cmt2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_GM_REPORT.ordinal();
        cmt2.dNk = string;
        this.a(cmt2);
    }

    private void k(int n2, String string) {
        if (this.aEz.ah(1.0)) {
            cmt cmt2 = (cmt)this.n(2316, bvd.cWb);
            cmt2.dNj = "" + n2;
            cmt2.dNi = SFChatConstants$ChatMessageTarget.CHATTARGET_NODE.ordinal();
            cmt2.dNk = string;
            this.a(cmt2);
        } else {
            heu heu2 = (heu)this.MessageDelegator.a(2305, this.getGUID(), bvd.cXO);
            heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            heu2.aKO = new hbe[]{new lns("" + (Object)((Object)SFChatConstants$ChatMessageTarget.CHATTARGET_NODE)), new lns(string)};
            this.MessageDelegator.w(heu2);
        }
    }

    private void c(String string, String string2, String string3) {
        hrf hrf2 = (hrf)this.n(2325, bvd.cWb);
        hrf2.ivv = new hph();
        hrf2.ivv.gaP = string;
        hrf2.ivv.elf = string2;
        hrf2.ia = 1;
        StringTokenizer stringTokenizer = new StringTokenizer(string3, ",", false);
        while (stringTokenizer.hasMoreTokens()) {
            String string4 = stringTokenizer.nextToken();
            if (string4.equalsIgnoreCase("public")) {
                hrf2.ivv.iut |= 2;
                continue;
            }
            if (string4.equalsIgnoreCase("private")) {
                hrf2.ivv.iut |= 1;
                continue;
            }
            this.m(new fsj("Invalid ignore type: " + string4 + " - Supported types are private,public"));
            return;
        }
        this.MessageDelegator.d(hrf2);
    }

    private void cn(String string) {
        hrf hrf2 = (hrf)this.n(2325, bvd.cWb);
        hrf2.ivv = new hph();
        hrf2.ivv.gaP = string;
        hrf2.ia = 2;
        this.MessageDelegator.d(hrf2);
    }

    private void ya() {
        hrf hrf2 = (hrf)this.n(2325, bvd.cWb);
        hrf2.ivv = new hph();
        hrf2.ia = 0;
        this.MessageDelegator.d(hrf2);
    }

    private void a(vg vg2) {
        switch (vg2.TQ) {
            case 0: {
                if (vg2.KL == null || vg2.KL.length == 0) {
                    this.l(new fsj("Ignore list is empty"));
                    return;
                }
                this.l(new fsj("You have " + vg2.KL.length + " ignores"));
                for (int i2 = 0; i2 < vg2.KL.length; ++i2) {
                    String string = hph.zX(vg2.KL[i2].iut) + " from " + vg2.KL[i2].gaP + " with reason \"" + vg2.KL[i2].elf + "\"";
                    this.l(new fsj(string));
                }
                break;
            }
            case 2: {
                assert (vg2.KL != null);
                assert (vg2.KL.length == 1);
                this.l(new fsj("Added " + hph.zX(vg2.KL[0].iut) + " ignore of " + vg2.KL[0].gaP + " with reason \"" + vg2.KL[0].elf + "\""));
                break;
            }
            case 3: {
                assert (vg2.KL != null);
                assert (vg2.KL.length == 1);
                this.l(new fsj("Removed ignore of " + vg2.KL[0].gaP));
                break;
            }
            case 1: {
                assert (vg2.KL != null);
                assert (vg2.KL.length == 1);
                this.l(new fsj("Updated " + hph.zX(vg2.KL[0].iut) + " ignore of " + vg2.KL[0].gaP + " with reason \"" + vg2.KL[0].elf + "\""));
                break;
            }
            case 4: {
                this.l(new fsj("Ignore list is full"));
                break;
            }
            case 5: {
                assert (vg2.KL != null);
                assert (vg2.KL.length == 1);
                this.l(new fsj("Could not find ignore of " + vg2.KL[0].gaP));
                break;
            }
            case 6: {
                assert (vg2.KL != null);
                assert (vg2.KL.length == 1);
                this.l(new fsj("Could not find anyone named " + vg2.KL[0].gaP));
                break;
            }
        }
    }

    private void a(lzl lzl2) {
        if (lzl2.Ix == null) {
            return;
        }
        this.Ix = lzl2.Ix;
    }

    private void a(SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget, Object[] objectArray) {
        String string;
        int n2 = 6;
        if (objectArray != null && objectArray.length > 0) {
            string = (String)objectArray[0];
            if (!string.startsWith("D") && !string.startsWith("d")) {
                this.m(new fsj("Invalid parameter, must be of the form 'Dx', where 'x' is any whole number between 2 and 100, inclusive!"));
                return;
            }
            try {
                n2 = Integer.parseInt(string.substring(1));
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (n2 < 2 || n2 > 100) {
                this.m(new fsj("Invalid parameter, must be of the form 'Dx', where 'x' is any whole number between 2 and 100, inclusive!"));
                return;
            }
        }
        if (this.aEz.ah(1.0)) {
            float f2 = lbh.ckg().nextFloat();
            int n3 = (int)(f2 * (float)n2) + 1;
            hbe[] hbeArray = new hbe[]{new vv(n3), new vv(n2), new fsj("Player_Name")};
            if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_USER) {
                heu heu2 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
                heu2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ROLL_RESULT_PERSONAL);
                heu2.aKO = hbeArray;
                this.MessageDelegator.w(heu2);
            } else if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY) {
                anq anq2 = (anq)this.MessageDelegator.a(2332, this.GUID, this.Ix);
                anq2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ROLL_RESULT_PARTY);
                anq2.aKN = SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal();
                anq2.aKO = hbeArray;
                this.MessageDelegator.w(anq2);
            } else if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN) {
                anq anq3 = (anq)this.MessageDelegator.a(2332, this.GUID, this.Ix);
                anq3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_ROLL_RESULT_CLAN);
                anq3.aKN = SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN.ordinal();
                anq3.aKO = hbeArray;
                this.MessageDelegator.w(anq3);
            }
        } else {
            string = "/roll";
            if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN) {
                string = string + "_clan";
            } else if (sFChatConstants$ChatMessageTarget == SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY) {
                string = string + "_party";
            }
            heu heu3 = (heu)this.MessageDelegator.a(2305, this.GUID, bvd.cXO);
            heu3.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RATE_LIMITED);
            heu3.aKO = new hbe[]{new lns("Roll Command Spamming!"), new lns(string + " D" + n2)};
            this.MessageDelegator.w(heu3);
        }
    }
}

