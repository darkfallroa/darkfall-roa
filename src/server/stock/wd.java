// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;
import spenefett.util.SFGUID;

public class wd {
    private final jis gT;
    private final Map US = kvs.cgz();
    private final List UT = kvs.cgy();
    private int UU = 0;
    private final Map UV = kvs.cgz();
    private final Map UW = kvs.cgz();

    public wd(jis jis2) {
        this.gT = jis2;
    }

    protected void c(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 10264: 
            case 10269: {
                this.gT.bRg().receiveMessage(sFMessageBase);
                break;
            }
            case 10242: {
                this.a((hdo)sFMessageBase);
                break;
            }
            case 10243: {
                this.a((kqp)sFMessageBase);
                break;
            }
            case 10248: {
                this.a((bhn)sFMessageBase);
                break;
            }
            case 10252: {
                this.a((kvo)sFMessageBase);
                break;
            }
            case 10254: {
                this.a((laa)sFMessageBase);
                break;
            }
            case 10256: {
                this.a((csx)sFMessageBase);
                break;
            }
            case 10244: {
                this.a((cuu)sFMessageBase);
                break;
            }
            case 10260: {
                this.a((huc)sFMessageBase);
                break;
            }
            case 10247: {
                this.a((gga)sFMessageBase);
                break;
            }
            case 10253: {
                this.a((mf)sFMessageBase);
                break;
            }
            case 19731: {
                this.a((jdf)sFMessageBase);
                break;
            }
            case 19734: {
                this.a((jdg)sFMessageBase);
                break;
            }
            case 19735: {
                this.a((egb)sFMessageBase);
                break;
            }
            case 11786: {
                this.a((ivx)sFMessageBase);
                break;
            }
            case 10267: {
                this.a((jvf)sFMessageBase);
                break;
            }
        }
    }

    private void a(mf mf2) {
        int n2 = mf2.getSkillResourceType();
        int n3 = mf2.ir();
        this.gT.c(n2, n3, null);
    }

    private void a(hdo hdo2) {
        assert (this.gT.bRg() != null);
        int[] nArray = hdo2.ctT;
        assert (nArray != null);
        gfv gfv2 = (gfv)this.gT.getMessageDelegator().a(10241, this.gT.getGUID(), hdo2.cC());
        gfv2.hjo = this.gT.bRg().aPU();
        Map map2 = this.gT.bRg().A(nArray);
        if (map2 != null && !map2.isEmpty()) {
            int[] nArray2 = new int[map2.size()];
            int[] nArray3 = new int[map2.size()];
            int[] nArray4 = new int[map2.size()];
            long[] lArray = new long[map2.size()];
            int n2 = 0;
            Iterator iterator = map2.keySet().iterator();
            while (iterator.hasNext()) {
                int n3 = (Integer)iterator.next();
                hir hir2 = (hir)map2.get(n3);
                int n4 = (Integer)hir2.fGI;
                int n5 = (Integer)hir2.fGJ;
                long l2 = (Long)hir2.fGK;
                nArray2[n2] = n3;
                nArray3[n2] = n5;
                nArray4[n2] = n4;
                lArray[n2] = l2;
                ++n2;
            }
            gfv2.ctT = nArray2;
            gfv2.hjm = nArray4;
            gfv2.hjl = nArray3;
            gfv2.hjn = lArray;
        }
        this.gT.getMessageDelegator().w(gfv2);
    }

    private void a(kqp kqp2) {
        switch (kqp2.Mg()) {
            case 1: {
                this.gT.bRg().a(kqp2.ajv(), kqp2.Mh(), kqp2.Mi());
                break;
            }
            case 2: {
                this.gT.bRg().b(kqp2.ajv(), kqp2.Mh(), kqp2.Mi());
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGET QUEST TYPE";
                break;
            }
        }
    }

    private void a(bhn bhn2) {
        switch (bhn2.Mg()) {
            case 1: {
                this.gT.bRg().d(bhn2.getTargetResourceType(), bhn2.Mh(), bhn2.Mi());
                break;
            }
            case 2: {
                this.gT.bRg().e(bhn2.getTargetResourceType(), bhn2.Mh(), bhn2.Mi());
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void a(kvo kvo2) {
        switch (kvo2.Mg()) {
            case 1: {
                this.gT.bRg().c(kvo2.getSkillResourceType(), kvo2.ir(), kvo2.Mh(), kvo2.Mi());
                break;
            }
            case 2: {
                this.gT.bRg().d(kvo2.getSkillResourceType(), kvo2.ir(), kvo2.Mh(), kvo2.Mi());
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void a(laa laa2) {
        switch (laa2.Mg()) {
            case 1: {
                this.gT.bRg().h(laa2.cjz(), laa2.Mh(), laa2.Mi());
                this.gT.L(laa2.cjz(), laa2.cjB());
                break;
            }
            case 2: {
                boolean bl2 = this.gT.bRg().i(laa2.cjz(), laa2.Mh(), laa2.Mi());
                if (bl2) break;
                dkh.c(5, "SFPlayerQuestMessageHandler", "handleGatherQuestMessage() COULD NOT FIND QUEST IN ACTIVE TARGET QUESTS");
                break;
            }
            default: {
                dkh.c(5, "SFPlayerQuestMessageHandler", "handleGatherQuestMessage() UNKNOWN TYPE: " + laa2.Mg());
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void a(csx csx2) {
        switch (csx2.Mg()) {
            case 1: {
                this.gT.bRg().f(csx2.ajt(), csx2.Mh(), csx2.Mi());
                break;
            }
            case 2: {
                if (this.gT.bRg().g(csx2.ajt(), csx2.Mh(), csx2.Mi())) break;
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void a(cuu cuu2) {
        SFGUID sFGUID = cuu2.ajD();
        SFGUID sFGUID2 = cuu2.ajF();
        String string = cuu2.getVendorName();
        boolean bl2 = cuu2.ajE();
        int n2 = cuu2.ajC();
        int n3 = cuu2.ajG();
        int n4 = cuu2.Fy();
        assert (n4 != -1) : "Active Quest With This ID Does not Exist";
        if (sFGUID2 == null && n2 != 3) {
            assert (false);
            return;
        }
        switch (n2) {
            case 0: {
                assert (string != null);
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                if (bl2 && !this.gT.bQJ()) {
                    cuu cuu3 = (cuu)this.gT.getMessageDelegator().a(10244, this.gT.getGUID(), sFGUID2);
                    cuu3.mv(7);
                    cuu3.eQ(sFGUID);
                    cuu3.eS(bl2);
                    this.gT.getMessageDelegator().w(cuu3);
                    return;
                }
                this.gT.bRg().a(sFGUID, n4, sFGUID2, string, bl2, n3);
                break;
            }
            case 1: {
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                this.gT.bRg().tm(n4);
                this.gT.bRg().tl(n4);
                break;
            }
            case 2: {
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                this.gT.bRg().tm(n4);
                this.gT.bRg().ba(n4, n3);
                break;
            }
            case 4: {
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                this.gT.bRg().tm(n4);
                break;
            }
            case 5: {
                this.gT.bRg().tp(n4);
                break;
            }
            case 6: {
                this.gT.bRg().to(n4);
                break;
            }
            case 3: {
                SFGUID sFGUID3 = cuu2.cC();
                if (!this.gT.bQJ() || this.gT.bQR() == null || this.gT.cD() == null) {
                    fon fon2 = (fon)this.gT.getMessageDelegator().a(10245, cuu2.alC(), sFGUID3);
                    fon2.gkf = false;
                    this.gT.getMessageDelegator().w(fon2);
                    return;
                }
                SFGUID sFGUID4 = this.gT.bRg().tj(n4);
                if (sFGUID4 == null) {
                    dkh.c(5, "SFPlayerQuestMessageHandler", "handleQuestSetQuestStateMessage() : CANCEL QUEST : Vendor For Quest ID [" + n4 + "] Does not Exist");
                    fon fon3 = (fon)this.gT.getMessageDelegator().a(10245, cuu2.alC(), sFGUID3);
                    fon3.gkf = false;
                    this.gT.getMessageDelegator().w(fon3);
                    return;
                }
                SFGUID sFGUID5 = this.gT.bRg().ti(n4);
                if (sFGUID5 == null) {
                    dkh.c(5, "SFPlayerQuestMessageHandler", "handleQuestSetQuestStateMessage() Active Quest With ID [" + n4 + "] Does not Exist");
                    fon fon4 = (fon)this.gT.getMessageDelegator().a(10245, cuu2.alC(), sFGUID3);
                    fon4.gkf = false;
                    this.gT.getMessageDelegator().w(fon4);
                    return;
                }
                boolean bl3 = this.gT.bRg().tm(n4);
                if (!bl3) {
                    dkh.c(5, "SFPlayerQuestMessageHandler", "handleQuestSetQuestStateMessage() No active quest with Index :" + n4);
                    fon fon5 = (fon)this.gT.getMessageDelegator().a(10245, cuu2.alC(), sFGUID3);
                    fon5.gkf = false;
                    this.gT.getMessageDelegator().w(fon5);
                    return;
                }
                cuu2.eQ(sFGUID5);
                cuu2.eR(sFGUID4);
                cuu2.l(this.gT.getGUID());
                cuu2.hD(sFGUID4);
                this.gT.getMessageDelegator().w(cuu2);
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = hsj.bwE().ql(n4);
                if (sFComplexQuestDefinitionNew != null && !sFComplexQuestDefinitionNew.RestartIfCancelled && n3 != 0) {
                    this.gT.bRg().aZ(n4, n3);
                }
                fon fon6 = (fon)this.gT.getMessageDelegator().a(10245, cuu2.alC(), sFGUID3);
                fon6.gkf = true;
                this.gT.getMessageDelegator().w(fon6);
                break;
            }
            default: {
                dkh.c(5, "SFPlayerQuestMessageHandler", "handleQuestSolvedMessage() UNKNOWN TYPE " + cuu2.getClass().getName() + " Type " + n2);
            }
        }
    }

    private void a(huc huc2) {
        boolean bl2 = huc2.izU;
        SFGUID sFGUID = huc2.ComplexQuestGUID;
        SFGUID sFGUID2 = huc2.eau;
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        this.gT.bRg().aY(huc2.edd, huc2.eav);
        if (bl2) {
            this.gT.bRg().H(sFGUID, sFGUID2);
        } else {
            this.gT.bRg().gW(sFGUID);
        }
    }

    private void a(gga gga2) {
        this.gT.Fl(gga2.ux());
        this.gT.bRg().tr(gga2.aPR());
    }

    private void a(jdf jdf2) {
        jfz jfz2 = this.gT.bRx().bfH();
        if (!jfz2.bfI()) {
            if (jfz2.jyK) {
                kvp kvp2 = (kvp)this.gT.getMessageDelegator().a(19732, this.gT.getGUID(), jdf2.cC());
                kvp2.aM(SFPartyQuestOfferResults.PARTY_IS_NOT_CREATED_YET.ordinal());
                this.gT.getMessageDelegator().w(kvp2);
            } else {
                kvp kvp3 = (kvp)this.gT.getMessageDelegator().a(19732, this.gT.getGUID(), jdf2.cC());
                kvp3.aM(SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal());
                this.gT.getMessageDelegator().w(kvp3);
            }
            return;
        }
        int[] nArray = this.gT.bRg().aPH();
        if (nArray.length == 0) {
            kvp kvp4 = (kvp)this.gT.getMessageDelegator().a(19732, this.gT.getGUID(), jdf2.cC());
            kvp4.aM(SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal());
            this.gT.getMessageDelegator().w(kvp4);
            return;
        }
        boolean bl2 = jdf2.jwv;
        if (!bl2) {
            String string = jdf2.eDb;
            if (string == null || string.trim().equals("")) {
                kvp kvp5 = (kvp)this.gT.getMessageDelegator().a(19732, this.gT.getGUID(), jdf2.cC());
                kvp5.aM(SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal());
                this.gT.getMessageDelegator().w(kvp5);
                return;
            }
            String[] stringArray = this.gT.bRg().aPG();
            if (stringArray == null || stringArray.length == 0) {
                kvp kvp6 = (kvp)this.gT.getMessageDelegator().a(19732, this.gT.getGUID(), jdf2.cC());
                kvp6.aM(SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal());
                this.gT.getMessageDelegator().w(kvp6);
                return;
            }
            for (String string2 : stringArray) {
                if (!string2.toLowerCase().contains(string.toLowerCase())) continue;
                int n2 = hsj.bwE().hU(string2);
                assert (n2 != -1) : "Can Not Be -1 Here";
                SFGUID sFGUID = this.gT.bRg().tj(n2);
                assert (sFGUID != null) : "Can Not Be NULL Here";
                btd btd2 = (btd)this.gT.getMessageDelegator().a(19733, this.gT.getGUID(), jfz2.GUID);
                btd2.cPL = new int[]{n2};
                btd2.cPM = new SFGUID[]{sFGUID};
                btd2.j(this.UU);
                this.gT.getMessageDelegator().w(btd2);
                this.UT.add(this.UU);
                ++this.UU;
                return;
            }
            kvp kvp7 = (kvp)this.gT.getMessageDelegator().a(19732, this.gT.getGUID(), jdf2.cC());
            kvp7.aM(SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal());
            this.gT.getMessageDelegator().w(kvp7);
            return;
        }
        btd btd3 = (btd)this.gT.getMessageDelegator().a(19733, this.gT.getGUID(), jfz2.GUID);
        btd3.cPL = nArray;
        btd3.cPM = new SFGUID[btd3.cPL.length];
        btd3.j(this.UU);
        for (int i2 = 0; i2 < btd3.cPL.length; ++i2) {
            btd3.cPM[i2] = this.gT.bRg().tj(btd3.cPL[i2]);
        }
        this.gT.getMessageDelegator().w(btd3);
        this.UT.add(this.UU);
        ++this.UU;
    }

    private void a(jdg jdg2) {
        int n2 = jdg2.edd;
        int n3 = jdg2.getResult();
        SFPartyQuestOfferResults sFPartyQuestOfferResults = SFPartyQuestOfferResults.getValueByOrdinal(n3);
        String[] stringArray = new String[2];
        if (n2 != -1) {
            stringArray[0] = hsj.bwE().qo(jdg2.edd);
            stringArray[1] = jdg2.kW + " " + jdg2.kV;
        } else {
            stringArray[0] = "Invalid Quest";
            stringArray[1] = jdg2.kW + " " + jdg2.kV;
        }
        switch (sFPartyQuestOfferResults) {
            case TARGET_PLAYER_ACCEPTED_QUEST_OFFER: {
                fsj fsj2 = new fsj(stringArray[0]);
                fsj fsj3 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ACCEPTED_QUEST_OFFER, fsj3, fsj2);
                break;
            }
            case TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER: {
                fsj fsj4 = new fsj(stringArray[0]);
                fsj fsj5 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER, fsj5, fsj4);
                break;
            }
            case TARGET_PLAYER_DOES_NOT_MEET_REQS: {
                fsj fsj6 = new fsj(stringArray[0]);
                fsj fsj7 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DOES_NOT_MEET_REQS, fsj7, fsj6);
                break;
            }
            case TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY: {
                fsj fsj8 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY, fsj8);
                break;
            }
            case TARGET_PLAYER_IS_NOT_LOGGED_IN: {
                fsj fsj9 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_IS_NOT_LOGGED_IN, fsj9);
                break;
            }
            case TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE: {
                fsj fsj10 = new fsj(stringArray[0]);
                fsj fsj11 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE, fsj11, fsj10);
                break;
            }
            case TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED: {
                fsj fsj12 = new fsj(stringArray[0]);
                fsj fsj13 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED, fsj13, fsj12);
                break;
            }
            case YOU_ARE_IN_PLAYER_IGNORED_LIST: {
                fsj fsj14 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_IN_PLAYER_IGNORED_LIST, fsj14);
                break;
            }
            case YOU_ARE_NOT_A_MEMBER_IN_A_PARTY: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
                break;
            }
            case YOU_CAN_NOT_OFFER_QUEST_TO_SELF: {
                fsj fsj15 = new fsj(stringArray[0]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_CAN_NOT_OFFER_QUEST_TO_SELF, fsj15);
                break;
            }
            case YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS);
                break;
            }
            case YOU_DO_NOT_HAVE_ACTIVE_QUESTS: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_DO_NOT_HAVE_ACTIVE_QUESTS);
                break;
            }
            case PARTY_IS_NOT_CREATED_YET: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IS_NOT_CREATED_YET);
                break;
            }
            case ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY);
                break;
            }
            case TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER: {
                fsj fsj16 = new fsj(stringArray[0]);
                fsj fsj17 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER, fsj17, fsj16);
                break;
            }
            case YOU_HAVE_ALREADY_A_PENDING_OFFER: {
                fsj fsj18 = new fsj(stringArray[0]);
                fsj fsj19 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_HAVE_ALREADY_A_PENDING_OFFER, fsj19, fsj18);
                break;
            }
            case TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS: {
                fsj fsj20 = new fsj(stringArray[0]);
                fsj fsj21 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS, fsj21, fsj20);
                break;
            }
            case INVALID_QUEST_NAME: {
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_INVALID_QUEST_NAME);
                break;
            }
            case TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: {
                fsj fsj22 = new fsj(stringArray[0]);
                fsj fsj23 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE, fsj23, fsj22);
                break;
            }
            case TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: {
                fsj fsj24 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE, fsj24);
                break;
            }
            case PLAYER_ALREAD_GETTING_A_QUEST: {
                fsj fsj25 = new fsj(stringArray[0]);
                fsj fsj26 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_ALREAD_GETTING_A_QUEST, fsj25, fsj26);
                break;
            }
            case TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS: {
                fsj fsj27 = new fsj(stringArray[0]);
                fsj fsj28 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS, fsj28, fsj27);
                break;
            }
            case TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS: {
                fsj fsj29 = new fsj(stringArray[0]);
                fsj fsj30 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS, fsj30, fsj29);
                break;
            }
            case TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST: {
                fsj fsj31 = new fsj(stringArray[0]);
                fsj fsj32 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST, fsj32, fsj31);
                break;
            }
            case TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE: {
                fsj fsj33 = new fsj(stringArray[0]);
                fsj fsj34 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE, fsj34, fsj33);
                break;
            }
            case TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE: {
                fsj fsj35 = new fsj(stringArray[0]);
                fsj fsj36 = new fsj(stringArray[1]);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE, fsj36, fsj35);
                break;
            }
            default: {
                assert (false) : "Result :" + n3;
                break;
            }
        }
    }

    private void a(egb egb2) {
        String string = egb2.eDb;
        String string2 = egb2.fji;
        String string3 = egb2.kV;
        String string4 = egb2.kW;
        SFGUID sFGUID = egb2.eDc;
        if (!this.gT.bQJ()) {
            dsx dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), egb2.cC());
            dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_LOGGED_IN.ordinal();
            dsx2.eDc = sFGUID;
            dsx2.eDb = string;
            dsx2.eDe = this.gT.us();
            dsx2.eDd = this.gT.ut();
            this.gT.getMessageDelegator().a(egb2, dsx2);
            this.gT.getMessageDelegator().w(dsx2);
            return;
        }
        if (sFGUID.equals(this.gT.getGUID())) {
            dsx dsx3 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), egb2.cC());
            dsx3.cW = SFPartyQuestOfferResults.YOU_CAN_NOT_OFFER_QUEST_TO_SELF.ordinal();
            dsx3.eDc = sFGUID;
            dsx3.eDb = string;
            dsx3.eDe = this.gT.us();
            dsx3.eDd = this.gT.ut();
            this.gT.getMessageDelegator().a(egb2, dsx3);
            this.gT.getMessageDelegator().w(dsx3);
            return;
        }
        if (!this.gT.bRx().hV(egb2.UY)) {
            dsx dsx4 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), egb2.cC());
            dsx4.cW = SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY.ordinal();
            dsx4.eDc = sFGUID;
            dsx4.eDb = string;
            dsx4.eDe = this.gT.us();
            dsx4.eDd = this.gT.ut();
            this.gT.getMessageDelegator().a(egb2, dsx4);
            this.gT.getMessageDelegator().w(dsx4);
            return;
        }
        if (this.gT.kU(sFGUID)) {
            dsx dsx5 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), egb2.cC());
            dsx5.cW = SFPartyQuestOfferResults.YOU_ARE_IN_PLAYER_IGNORED_LIST.ordinal();
            dsx5.eDc = sFGUID;
            dsx5.eDe = this.gT.us();
            dsx5.eDd = this.gT.ut();
            dsx5.eDb = string;
            this.gT.getMessageDelegator().a(egb2, dsx5);
            this.gT.getMessageDelegator().w(dsx5);
            return;
        }
        double d2 = this.gT.getMessageDelegator().yx().TotalTime + 20.0;
        String[] stringArray = hnm.irt;
        String string5 = "Player : " + string3 + " " + string4 + " is offering to you\r\n" + "Quest  : " + string + "\r\n" + "Task   : " + string2;
        SFGUID sFGUID2 = bvd.cXc;
        SFGUID sFGUID3 = bvd.f(bvd.cXc, this.gT.uD(), this.gT.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID4 = this.gT.getMessageDelegator().DT();
        aws aws2 = new aws(sFGUID4, d2, string5, stringArray);
        giv giv2 = (giv)this.gT.getMessageDelegator().a(18179, this.gT.getGUID(), sFGUID3);
        giv2.hpu = aws2;
        giv2.jse = true;
        this.gT.getMessageDelegator().w(giv2);
        this.US.put(sFGUID4, egb2);
    }

    public void a(hzt hzt2) {
        if (hzt2 == null) {
            dkh.c(5, "SFPlayerQuestMessageHandler", "handlePartyQuestOfferConfirmationResponseMessage() Response is null");
            return;
        }
        if (hzt2.dAn == null) {
            dkh.c(5, "SFPlayerQuestMessageHandler", "handlePartyQuestOfferConfirmationResponseMessage() ConfirmationRespose is null.");
            return;
        }
        SFGUID sFGUID = hzt2.dAn.NS;
        egb egb2 = (egb)this.US.remove(sFGUID);
        assert (egb2 != null) : "No Entry For This Message Dialog Response";
        if (egb2 == null) {
            return;
        }
        SFGUID sFGUID2 = egb2.eDc;
        int n2 = egb2.ac();
        String string = egb2.eDb;
        SFGUID sFGUID3 = egb2.fjh;
        SFGUID sFGUID4 = egb2.ComplexQuestGUID;
        SFGUID sFGUID5 = egb2.cC();
        SFGUID sFGUID6 = egb2.UY;
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n3 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPartyOfferQuestButtonType(n3);
            dsx dsx2 = null;
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    if (!this.gT.bRx().bfI() || !sFGUID6.equals(this.gT.uz())) {
                        dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID5);
                        dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY.ordinal();
                        dsx2.eDc = sFGUID2;
                        dsx2.eDb = string;
                        dsx2.eDe = this.gT.us();
                        dsx2.eDd = this.gT.ut();
                        dsx2.j(n2);
                        this.gT.getMessageDelegator().w(dsx2);
                        return;
                    }
                    ho ho2 = (ho)this.gT.getMessageDelegator().a(11785, this.gT.getGUID(), sFGUID3);
                    ho2.mt = sFGUID4;
                    ho2.mu = this.gT.cD();
                    ho2.my = this.gT.getGUID();
                    ho2.mx = false;
                    ho2.mv = this.gT.getGUID();
                    ho2.mw = true;
                    this.gT.getMessageDelegator().w(ho2);
                    this.UV.put(sFGUID4.getObjectGUID(), new hir(sFGUID2, string, n2));
                    this.UW.put(sFGUID4.getObjectGUID(), sFGUID5);
                    break;
                }
                case DECLINE: {
                    dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID5);
                    dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER.ordinal();
                    dsx2.eDc = sFGUID2;
                    dsx2.eDb = string;
                    dsx2.eDe = this.gT.us();
                    dsx2.eDd = this.gT.ut();
                    dsx2.j(n2);
                    this.gT.getMessageDelegator().w(dsx2);
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            dsx dsx3 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID5);
            dsx3.cW = SFPartyQuestOfferResults.TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER.ordinal();
            dsx3.eDc = sFGUID2;
            dsx3.eDb = string;
            dsx3.eDe = this.gT.us();
            dsx3.eDd = this.gT.ut();
            dsx3.j(n2);
            this.gT.getMessageDelegator().w(dsx3);
        } else {
            return;
        }
    }

    private void a(ivx ivx2) {
        int n2 = ivx2.edd;
        hir hir2 = (hir)this.UV.remove(n2);
        SFGUID sFGUID = (SFGUID)this.UW.remove(n2);
        if (hir2 == null) {
            this.gT.bRg().receiveMessage(ivx2);
            return;
        }
        assert (sFGUID != null) : "If This IS NULL Here Something Is Wrong";
        int n3 = ivx2.cW;
        SFGUID sFGUID2 = (SFGUID)hir2.fGI;
        String string = (String)hir2.fGJ;
        int n4 = (Integer)hir2.fGK;
        assert (SFQuestAcceptVerifyResults.isValidOrdinal(n3));
        SFQuestAcceptVerifyResults sFQuestAcceptVerifyResults = SFQuestAcceptVerifyResults.getValueByOrdinal(n3);
        dsx dsx2 = null;
        switch (sFQuestAcceptVerifyResults) {
            case PLAYER_DOES_NOT_MEET_REQUIREMENTS: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case PLAYER_ALREAD_GETTING_A_QUEST: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case SUCCESSFULL: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_ACCEPTED_QUEST_OFFER.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case QUEST_ALREADY_ACTIVE: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case QUEST_ALREADY_SOLVED: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case MAX_ACTIVE_QUESTS_REACHED: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case QUEST_NEEDS_MORE_SOLVED_QUESTS: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case PLAYER_HAS_ALREADY_A_TRAINING_QUEST: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            case QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE: {
                dsx2 = (dsx)this.gT.getMessageDelegator().a(19736, this.gT.getGUID(), sFGUID);
                dsx2.cW = SFPartyQuestOfferResults.TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal();
                dsx2.eDc = sFGUID2;
                dsx2.eDb = string;
                dsx2.eDe = this.gT.us();
                dsx2.eDd = this.gT.ut();
                dsx2.j(n4);
                this.gT.getMessageDelegator().w(dsx2);
                break;
            }
            default: {
                assert (false) : "Reason :" + n3;
                break;
            }
        }
    }

    private void a(jvf jvf2) {
        boolean bl2 = true;
        boolean bl3 = jvf2.bVe();
        int n2 = jvf2.getRequestType();
        switch (n2) {
            case 2: {
                this.a(bl2, jvf2, -1);
                break;
            }
            case 0: {
                bl2 = this.gT.bRg().ts(jvf2.bVf());
                if (!bl2) break;
                String string = this.gT.bRg().tv(jvf2.bVf());
                lns lns2 = new lns(string);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_EARNED, lns2);
                break;
            }
            case 1: {
                gms gms2 = this.gT.bRg().v(jvf2.bVf(), false);
                bl2 = (Boolean)gms2.fGI;
                if (bl3) {
                    this.a(bl2, jvf2, (Integer)gms2.fGJ);
                }
                if (!bl2) break;
                if (jvf2.bVf() == -1) {
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_DISABLED);
                    break;
                }
                String string = this.gT.bRg().aQc();
                lns lns3 = new lns(string);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_ACTIVATED, lns3);
            }
        }
    }

    private void a(boolean bl2, jvf jvf2, int n2) {
        ivb ivb2 = (ivb)this.gT.getMessageDelegator().a(10268, this.gT.getGUID(), jvf2.cC());
        this.gT.getMessageDelegator().a(jvf2, ivb2);
        ivb2.mu(bl2);
        ivb2.gcv = n2;
        if (jvf2.getRequestType() == 2) {
            ivb2.DU(this.gT.bRg().aPY());
            ivb2.w(this.gT.bRg().aQe());
            int[] nArray = new int[this.gT.bRg().aPX().size()];
            for (int i2 = 0; i2 < this.gT.bRg().aPX().size(); ++i2) {
                nArray[i2] = (Integer)this.gT.bRg().aPX().get(i2);
            }
            ivb2.X(nArray);
        }
        this.gT.getMessageDelegator().w(ivb2);
    }

    public boolean at(SFGUID sFGUID) {
        return this.US.containsKey(sFGUID);
    }
}

