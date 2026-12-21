// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants;
import spenefett.gamelogic.framework.quest.definition.SFComplexQuestDefinitionNew;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.gamelogic.message.party.SFPartyQuestOfferResults;
import spenefett.gamelogic.message.quest.SFQuestAcceptVerifyResults;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFListItemTree;
import spenefett.util.SFVector3;

public class ajd {
    private final aiq ebx;
    private final Map eby = ner.rzk();
    private final List ebz = ner.rzj();
    private int eca = 0;
    private final Map ecb = ner.rzk();
    private final Map ecc = ner.rzk();

    public ajd(aiq aiq2) {
        this.ebx = aiq2;
    }

    protected void aad(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 10272: {
                if (((gls)sFMessageBase).ljy() == 7) {
                    this.acj(((gls)sFMessageBase).xro(), ((gls)sFMessageBase).xrp());
                    break;
                }
                this.ebx.ayo().receiveMessage(sFMessageBase);
                break;
            }
            case 10264: 
            case 10269: {
                this.ebx.ayo().receiveMessage(sFMessageBase);
                break;
            }
            case 10242: {
                this.aaa((gmm)sFMessageBase);
                break;
            }
            case 10243: {
                this.aaa((gmo)sFMessageBase);
                break;
            }
            case 10248: {
                this.aaa((gme)sFMessageBase);
                break;
            }
            case 10252: {
                this.aaa((gmr)sFMessageBase);
                break;
            }
            case 10254: {
                this.aaa((gma)sFMessageBase);
                break;
            }
            case 10256: {
                this.aaa((glu)sFMessageBase);
                break;
            }
            case 10244: {
                this.aaa((gmk)sFMessageBase);
                break;
            }
            case 10260: {
                this.aaa((gmj)sFMessageBase);
                break;
            }
            case 10247: {
                this.aaa((gmi)sFMessageBase);
                break;
            }
            case 10253: {
                this.aaa((gms)sFMessageBase);
                break;
            }
            case 19731: {
                this.aaa((gfk)sFMessageBase);
                break;
            }
            case 19734: {
                this.aaa((ggf)sFMessageBase);
                break;
            }
            case 19735: {
                this.aaa((ggc)sFMessageBase);
                break;
            }
            case 11786: {
                this.aaa((fuk)sFMessageBase);
                break;
            }
            case 10267: {
                this.aaa((glq)sFMessageBase);
                break;
            }
            case 10274: {
                this.aaa((qei)sFMessageBase);
                break;
            }
        }
    }

    private void aaa(gms gms2) {
        int n = gms2.getSkillResourceType();
        int n2 = gms2.fie();
        this.ebx.aaa(n, n2, (SFVector3)null);
    }

    private void aaa(gmm gmm2) {
        assert (this.ebx.ayo() != null);
        int[] nArray = gmm2.aigc;
        assert (nArray != null);
        gmn gmn2 = (gmn)this.ebx.getMessageDelegator().aap(10241, this.ebx.getGUID(), gmm2.aej());
        gmn2.ajlc = this.ebx.ayo().buk();
        Map map2 = this.ebx.ayo().aah(nArray);
        if (map2 != null && !map2.isEmpty()) {
            int[] nArray2 = new int[map2.size()];
            int[] nArray3 = new int[map2.size()];
            int[] nArray4 = new int[map2.size()];
            long[] lArray = new long[map2.size()];
            int n = 0;
            Iterator iterator = map2.keySet().iterator();
            while (iterator.hasNext()) {
                int n2 = (Integer)iterator.next();
                nlc nlc2 = (nlc)map2.get(n2);
                int n3 = (Integer)nlc2.bszv;
                int n4 = (Integer)nlc2.bszw;
                long l = (Long)nlc2.bszx;
                nArray2[n] = n2;
                nArray3[n] = n4;
                nArray4[n] = n3;
                lArray[n] = l;
                ++n;
            }
            gmn2.aigc = nArray2;
            gmn2.ajla = nArray4;
            gmn2.ajkz = nArray3;
            gmn2.ajlb = lArray;
        }
        this.ebx.getMessageDelegator().abd(gmn2);
    }

    private void aaa(gmo gmo2) {
        switch (gmo2.lko()) {
            case 1: {
                this.ebx.ayo().aab(gmo2.llf(), gmo2.fio(), gmo2.lkp());
                break;
            }
            case 2: {
                this.ebx.ayo().aac(gmo2.llf(), gmo2.fio(), gmo2.lkp());
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGET QUEST TYPE";
                break;
            }
        }
    }

    private void aaa(gme gme2) {
        switch (gme2.lko()) {
            case 1: {
                this.ebx.ayo().aac(gme2.getTargetResourceType(), gme2.fio(), gme2.lkp());
                break;
            }
            case 2: {
                this.ebx.ayo().aad(gme2.getTargetResourceType(), gme2.fio(), gme2.lkp());
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void acj(int n, boolean bl) {
        ngx ngx2;
        if (SFSkillConstants.copu <= 0 || n <= 0) {
            return;
        }
        if (bl) {
            if (SFGamelogicInfo.sbz() == null || SFGamelogicInfo.sbz().dxj(n) == null) {
                return;
            }
            this.ebx.amn(n, SFResourceConstants.ucs);
            return;
        }
        SFListItemTree sFListItemTree = SFGamelogicInfo.sby();
        ngx ngx3 = ngx2 = sFListItemTree != null ? sFListItemTree.dxj(n) : null;
        if (!(ngx2 instanceof njb) || ((njb)ngx2).fnn() != SFPaperdollConstants$LayerTypes.LAYER_NONE && ((njb)ngx2).fnn() != SFPaperdollConstants$LayerTypes.LAYER_FOOD) {
            return;
        }
        this.ebx.amn(SFSkillConstants.copu, n);
    }

    private boolean wkm() {
        cux cux2 = this.ebx.axi();
        if (cux2 == null || cux2.gvz() == null || bsb.mqj <= 0) {
            return false;
        }
        agc agc2 = cux2.gvz().ans();
        return agc2 != null && agc2.app() && agc2.aew(bsb.mqj);
    }

    private void aaa(gmr gmr2) {
        switch (gmr2.lko()) {
            case 1: {
                this.ebx.ayo().aaa(gmr2.getSkillResourceType(), gmr2.fie(), gmr2.fio(), gmr2.lkp());
                if (SFSkillConstants.copu > 0 && gmr2.getSkillResourceType() == SFSkillConstants.copu) {
                    this.ebx.uzw();
                }
                this.ebx.ayo().aad(gmr2.getSkillResourceType(), gmr2.fie(), gmr2.fio());
                this.ebx.ayo().abl(gmr2.getSkillResourceType(), gmr2.fio());
                if (SFSkillConstants.vxx > 0 && gmr2.getSkillResourceType() == SFSkillConstants.vxx && this.wkm()) {
                    this.ebx.amm(SFSkillConstants.vxx, gmr2.fie());
                }
                if (SFSkillConstants.vxx <= 0 || gmr2.getSkillResourceType() != SFSkillConstants.vxx) break;
                qki.aab(this.ebx, gmr2.fie());
                break;
            }
            case 2: {
                this.ebx.ayo().aab(gmr2.getSkillResourceType(), gmr2.fie(), gmr2.fio(), gmr2.lkp());
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void aaa(gma gma2) {
        switch (gma2.lko()) {
            case 1: {
                this.ebx.ayo().aag(gma2.lkr(), gma2.fio(), gma2.lkp());
                this.ebx.aad(gma2.lkr(), gma2.lkt());
                break;
            }
            case 2: {
                boolean bl = this.ebx.ayo().aah(gma2.lkr(), gma2.fio(), gma2.lkp());
                if (bl) break;
                nhv.aav(5, "SFPlayerQuestMessageHandler", "handleGatherQuestMessage() COULD NOT FIND QUEST IN ACTIVE TARGET QUESTS");
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerQuestMessageHandler", "handleGatherQuestMessage() UNKNOWN TYPE: " + gma2.lko());
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void aaa(glu glu2) {
        switch (glu2.lko()) {
            case 1: {
                this.ebx.ayo().aae(glu2.gsw(), glu2.fio(), glu2.lkp());
                owi.aaa(this.ebx, glu2.fio(), glu2.lkp(), glu2.gsw());
                if (!this.ebx.awu()) break;
                this.ebx.ayo().adj(glu2.fio(), glu2.gsw());
                break;
            }
            case 2: {
                if (this.ebx.ayo().aaf(glu2.gsw(), glu2.fio(), glu2.lkp())) break;
                break;
            }
            default: {
                assert (false) : "UNKNOWN TARGETQUESTYPE";
                break;
            }
        }
    }

    private void aaa(gmk gmk2) {
        SFGUID sFGUID = gmk2.llb();
        SFGUID sFGUID2 = gmk2.lld();
        String string = gmk2.fge();
        boolean bl = gmk2.llc();
        int n = gmk2.lla();
        int n2 = gmk2.lle();
        int n3 = gmk2.bwp();
        assert (n3 != -1) : "Active Quest With This ID Does not Exist";
        if (sFGUID2 == null && n != 3) {
            assert (false);
            return;
        }
        switch (n) {
            case 0: {
                assert (string != null);
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                if (bl && !this.ebx.awu()) {
                    gmk gmk3 = (gmk)this.ebx.getMessageDelegator().aap(10244, this.ebx.getGUID(), sFGUID2);
                    gmk3.csm(7);
                    gmk3.bij(sFGUID);
                    gmk3.ayf(bl);
                    this.ebx.getMessageDelegator().abd(gmk3);
                    return;
                }
                this.ebx.ayo().aaa(sFGUID, n3, sFGUID2, string, bl, n2);
                break;
            }
            case 1: {
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                if (n3 == 21039) {
                    this.ebx.ayl().lyb();
                    break;
                }
                this.ebx.ayo().ajm(n3);
                this.ebx.ayo().ajl(n3);
                this.ebx.ayo().eve(n3);
                break;
            }
            case 2: {
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                this.ebx.ayo().ajm(n3);
                this.ebx.ayo().abd(n3, n2);
                break;
            }
            case 4: {
                assert (sFGUID != null);
                assert (sFGUID2 != null);
                this.ebx.ayo().ajm(n3);
                break;
            }
            case 5: {
                this.ebx.ayo().ajp(n3);
                break;
            }
            case 6: {
                this.ebx.ayo().ajo(n3);
                break;
            }
            case 3: {
                SFGUID sFGUID3 = gmk2.aej();
                if (!this.ebx.awu() || this.ebx.axi() == null || this.ebx.aek() == null) {
                    gml gml2 = (gml)this.ebx.getMessageDelegator().aap(10245, gmk2.ess(), sFGUID3);
                    gml2.agpg = false;
                    gml2.gcr = n3;
                    this.ebx.getMessageDelegator().abd(gml2);
                    return;
                }
                SFGUID sFGUID4 = this.ebx.ayo().ajj(n3);
                if (sFGUID4 == null) {
                    nhv.aav(5, "SFPlayerQuestMessageHandler", "handleQuestSetQuestStateMessage() : CANCEL QUEST : Vendor For Quest ID [" + n3 + "] Does not Exist");
                    gml gml3 = (gml)this.ebx.getMessageDelegator().aap(10245, gmk2.ess(), sFGUID3);
                    gml3.agpg = false;
                    gml3.gcr = n3;
                    this.ebx.getMessageDelegator().abd(gml3);
                    return;
                }
                SFGUID sFGUID5 = this.ebx.ayo().aji(n3);
                if (sFGUID5 == null) {
                    nhv.aav(5, "SFPlayerQuestMessageHandler", "handleQuestSetQuestStateMessage() Active Quest With ID [" + n3 + "] Does not Exist");
                    gml gml4 = (gml)this.ebx.getMessageDelegator().aap(10245, gmk2.ess(), sFGUID3);
                    gml4.gcr = n3;
                    gml4.agpg = false;
                    this.ebx.getMessageDelegator().abd(gml4);
                    return;
                }
                boolean bl2 = this.ebx.ayo().ajm(n3);
                if (!bl2) {
                    nhv.aav(5, "SFPlayerQuestMessageHandler", "handleQuestSetQuestStateMessage() No active quest with Index :" + n3);
                    gml gml5 = (gml)this.ebx.getMessageDelegator().aap(10245, gmk2.ess(), sFGUID3);
                    gml5.gcr = n3;
                    gml5.agpg = false;
                    this.ebx.getMessageDelegator().abd(gml5);
                    return;
                }
                gmk2.bij(sFGUID5);
                gmk2.bik(sFGUID4);
                gmk2.aal(this.ebx.getGUID());
                gmk2.bfa(sFGUID4);
                gmk2.agk(this.ebx.axt());
                gmk2.aiv(this.ebx.getGUID().getObjectSpaceGUID());
                this.ebx.getMessageDelegator().abd(gmk2);
                SFComplexQuestDefinitionNew sFComplexQuestDefinitionNew = SFGamelogicInfo.sec().cgc(n3);
                if (sFComplexQuestDefinitionNew != null) {
                    if (!sFComplexQuestDefinitionNew.RestartIfCancelled && n2 != 0) {
                        this.ebx.ayo().abc(n3, n2);
                    } else if (sFComplexQuestDefinitionNew.hasStartRewards()) {
                        this.ebx.ayo().abc(n3, 0);
                    }
                }
                gml gml6 = (gml)this.ebx.getMessageDelegator().aap(10245, gmk2.ess(), sFGUID3);
                gml6.gcr = n3;
                gml6.agpg = true;
                this.ebx.getMessageDelegator().abd(gml6);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerQuestMessageHandler", "handleQuestSolvedMessage() UNKNOWN TYPE " + gmk2.getClass().getName() + " Type " + n);
            }
        }
    }

    private void aaa(gmj gmj2) {
        boolean bl = gmj2.ajjz;
        SFGUID sFGUID = gmj2.ComplexQuestGUID;
        SFGUID sFGUID2 = gmj2.ajjx;
        assert (sFGUID != null);
        assert (sFGUID2 != null);
        this.ebx.ayo().abb(gmj2.aigi, gmj2.ajjy);
        if (bl) {
            this.ebx.ayo().aao(sFGUID, sFGUID2);
        } else {
            this.ebx.ayo().ahr(sFGUID);
        }
    }

    private void aaa(gmi gmi2) {
        this.ebx.agi(gmi2.axh());
        this.ebx.ayo().ajr(gmi2.buh());
    }

    private void aaa(gfk gfk2) {
        aqr aqr2 = this.ebx.azz().bdc();
        if (!aqr2.bdd()) {
            if (aqr2.fxr) {
                gfl gfl2 = (gfl)this.ebx.getMessageDelegator().aap(19732, this.ebx.getGUID(), gfk2.aej());
                gfl2.cib(SFPartyQuestOfferResults.PARTY_IS_NOT_CREATED_YET.ordinal());
                this.ebx.getMessageDelegator().abd(gfl2);
            } else {
                gfl gfl3 = (gfl)this.ebx.getMessageDelegator().aap(19732, this.ebx.getGUID(), gfk2.aej());
                gfl3.cib(SFPartyQuestOfferResults.YOU_ARE_NOT_A_MEMBER_IN_A_PARTY.ordinal());
                this.ebx.getMessageDelegator().abd(gfl3);
            }
            return;
        }
        int[] nArray = this.ebx.ayo().btx();
        if (nArray.length == 0) {
            gfl gfl4 = (gfl)this.ebx.getMessageDelegator().aap(19732, this.ebx.getGUID(), gfk2.aej());
            gfl4.cib(SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal());
            this.ebx.getMessageDelegator().abd(gfl4);
            return;
        }
        boolean bl = gfk2.ajaj;
        if (!bl) {
            String string = gfk2.ajai;
            if (string == null || string.trim().equals("")) {
                gfl gfl5 = (gfl)this.ebx.getMessageDelegator().aap(19732, this.ebx.getGUID(), gfk2.aej());
                gfl5.cib(SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal());
                this.ebx.getMessageDelegator().abd(gfl5);
                return;
            }
            String[] stringArray = this.ebx.ayo().btw();
            if (stringArray == null || stringArray.length == 0) {
                gfl gfl6 = (gfl)this.ebx.getMessageDelegator().aap(19732, this.ebx.getGUID(), gfk2.aej());
                gfl6.cib(SFPartyQuestOfferResults.YOU_DO_NOT_HAVE_ACTIVE_QUESTS.ordinal());
                this.ebx.getMessageDelegator().abd(gfl6);
                return;
            }
            for (String string2 : stringArray) {
                if (!string2.toLowerCase().contains(string.toLowerCase())) continue;
                int n = SFGamelogicInfo.sec().ast(string2);
                assert (n != -1) : "Can Not Be -1 Here";
                SFGUID sFGUID = this.ebx.ayo().ajj(n);
                assert (sFGUID != null) : "Can Not Be NULL Here";
                gge gge2 = (gge)this.ebx.getMessageDelegator().aap(19733, this.ebx.getGUID(), aqr2.GUID);
                gge2.ajby = new int[]{n};
                gge2.ajbz = new SFGUID[]{sFGUID};
                gge2.blt(this.eca);
                this.ebx.getMessageDelegator().abd(gge2);
                this.ebz.add(this.eca);
                ++this.eca;
                return;
            }
            gfl gfl7 = (gfl)this.ebx.getMessageDelegator().aap(19732, this.ebx.getGUID(), gfk2.aej());
            gfl7.cib(SFPartyQuestOfferResults.INVALID_QUEST_NAME.ordinal());
            this.ebx.getMessageDelegator().abd(gfl7);
            return;
        }
        gge gge3 = (gge)this.ebx.getMessageDelegator().aap(19733, this.ebx.getGUID(), aqr2.GUID);
        gge3.ajby = nArray;
        gge3.ajbz = new SFGUID[gge3.ajby.length];
        gge3.blt(this.eca);
        for (int i = 0; i < gge3.ajby.length; ++i) {
            gge3.ajbz[i] = this.ebx.ayo().ajj(gge3.ajby[i]);
        }
        this.ebx.getMessageDelegator().abd(gge3);
        this.ebz.add(this.eca);
        ++this.eca;
    }

    private void aaa(ggf ggf2) {
        int n = ggf2.aigi;
        int n2 = ggf2.kph();
        SFPartyQuestOfferResults sFPartyQuestOfferResults = SFPartyQuestOfferResults.getValueByOrdinal(n2);
        String[] stringArray = new String[2];
        if (n != -1) {
            stringArray[0] = SFGamelogicInfo.sec().cgf(ggf2.aigi);
            stringArray[1] = ggf2.dra + " " + ggf2.dqz;
        } else {
            stringArray[0] = "Invalid Quest";
            stringArray[1] = ggf2.dra + " " + ggf2.dqz;
        }
        switch (sFPartyQuestOfferResults) {
            case TARGET_PLAYER_ACCEPTED_QUEST_OFFER: {
                nmc nmc2 = new nmc(stringArray[0]);
                nmc nmc3 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ACCEPTED_QUEST_OFFER, nmc3, nmc2);
                break;
            }
            case TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER: {
                nmc nmc4 = new nmc(stringArray[0]);
                nmc nmc5 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER, nmc5, nmc4);
                break;
            }
            case TARGET_PLAYER_DOES_NOT_MEET_REQS: {
                nmc nmc6 = new nmc(stringArray[0]);
                nmc nmc7 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DOES_NOT_MEET_REQS, nmc7, nmc6);
                break;
            }
            case TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY: {
                nmc nmc8 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY, nmc8);
                break;
            }
            case TARGET_PLAYER_IS_NOT_LOGGED_IN: {
                nmc nmc9 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_IS_NOT_LOGGED_IN, nmc9);
                break;
            }
            case TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE: {
                nmc nmc10 = new nmc(stringArray[0]);
                nmc nmc11 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE, nmc11, nmc10);
                break;
            }
            case TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED: {
                nmc nmc12 = new nmc(stringArray[0]);
                nmc nmc13 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED, nmc13, nmc12);
                break;
            }
            case YOU_ARE_IN_PLAYER_IGNORED_LIST: {
                nmc nmc14 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_IN_PLAYER_IGNORED_LIST, nmc14);
                break;
            }
            case YOU_ARE_NOT_A_MEMBER_IN_A_PARTY: {
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_ARE_NOT_A_MEMBER_IN_A_PARTY);
                break;
            }
            case YOU_CAN_NOT_OFFER_QUEST_TO_SELF: {
                nmc nmc15 = new nmc(stringArray[0]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_CAN_NOT_OFFER_QUEST_TO_SELF, nmc15);
                break;
            }
            case YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS: {
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOUR_PARTY_DOES_NOT_HAVE_ANY_MEMBERS);
                break;
            }
            case YOU_DO_NOT_HAVE_ACTIVE_QUESTS: {
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_DO_NOT_HAVE_ACTIVE_QUESTS);
                break;
            }
            case PARTY_IS_NOT_CREATED_YET: {
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PARTY_IS_NOT_CREATED_YET);
                break;
            }
            case ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY: {
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_ALREADY_A_PENDING_QUEST_OFFER_IN_PARTY);
                break;
            }
            case TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER: {
                nmc nmc16 = new nmc(stringArray[0]);
                nmc nmc17 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_DID_NOT_RESPOND_TO_OFFER, nmc17, nmc16);
                break;
            }
            case YOU_HAVE_ALREADY_A_PENDING_OFFER: {
                nmc nmc18 = new nmc(stringArray[0]);
                nmc nmc19 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_YOU_HAVE_ALREADY_A_PENDING_OFFER, nmc19, nmc18);
                break;
            }
            case TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS: {
                nmc nmc20 = new nmc(stringArray[0]);
                nmc nmc21 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS, nmc21, nmc20);
                break;
            }
            case INVALID_QUEST_NAME: {
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_INVALID_QUEST_NAME);
                break;
            }
            case TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: {
                nmc nmc22 = new nmc(stringArray[0]);
                nmc nmc23 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE, nmc23, nmc22);
                break;
            }
            case TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: {
                nmc nmc24 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE, nmc24);
                break;
            }
            case PLAYER_ALREAD_GETTING_A_QUEST: {
                nmc nmc25 = new nmc(stringArray[0]);
                nmc nmc26 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_ALREAD_GETTING_A_QUEST, nmc25, nmc26);
                break;
            }
            case TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS: {
                nmc nmc27 = new nmc(stringArray[0]);
                nmc nmc28 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS, nmc28, nmc27);
                break;
            }
            case TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS: {
                nmc nmc29 = new nmc(stringArray[0]);
                nmc nmc30 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS, nmc30, nmc29);
                break;
            }
            case TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST: {
                nmc nmc31 = new nmc(stringArray[0]);
                nmc nmc32 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST, nmc32, nmc31);
                break;
            }
            case TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE: {
                nmc nmc33 = new nmc(stringArray[0]);
                nmc nmc34 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE, nmc34, nmc33);
                break;
            }
            case TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE: {
                nmc nmc35 = new nmc(stringArray[0]);
                nmc nmc36 = new nmc(stringArray[1]);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE, nmc36, nmc35);
                break;
            }
            default: {
                assert (false) : "Result :" + n2;
                break;
            }
        }
    }

    private void aaa(ggc ggc2) {
        String string = ggc2.ajai;
        String string2 = ggc2.ajbv;
        String string3 = ggc2.dqz;
        String string4 = ggc2.dra;
        SFGUID sFGUID = ggc2.ajbt;
        if (!this.ebx.awu()) {
            ggd ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), ggc2.aej());
            ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_LOGGED_IN.ordinal();
            ggd2.ajbt = sFGUID;
            ggd2.ajai = string;
            ggd2.ajbx = this.ebx.avw();
            ggd2.ajbw = this.ebx.avy();
            this.ebx.getMessageDelegator().aab(ggc2, ggd2);
            this.ebx.getMessageDelegator().abd(ggd2);
            return;
        }
        if (sFGUID.equals(this.ebx.getGUID())) {
            ggd ggd3 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), ggc2.aej());
            ggd3.agn = SFPartyQuestOfferResults.YOU_CAN_NOT_OFFER_QUEST_TO_SELF.ordinal();
            ggd3.ajbt = sFGUID;
            ggd3.ajai = string;
            ggd3.ajbx = this.ebx.avw();
            ggd3.ajbw = this.ebx.avy();
            this.ebx.getMessageDelegator().aab(ggc2, ggd3);
            this.ebx.getMessageDelegator().abd(ggd3);
            return;
        }
        if (!this.ebx.azz().aec(ggc2.jik)) {
            ggd ggd4 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), ggc2.aej());
            ggd4.agn = SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY.ordinal();
            ggd4.ajbt = sFGUID;
            ggd4.ajai = string;
            ggd4.ajbx = this.ebx.avw();
            ggd4.ajbw = this.ebx.avy();
            this.ebx.getMessageDelegator().aab(ggc2, ggd4);
            this.ebx.getMessageDelegator().abd(ggd4);
            return;
        }
        if (this.ebx.ado(sFGUID)) {
            ggd ggd5 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), ggc2.aej());
            ggd5.agn = SFPartyQuestOfferResults.YOU_ARE_IN_PLAYER_IGNORED_LIST.ordinal();
            ggd5.ajbt = sFGUID;
            ggd5.ajbx = this.ebx.avw();
            ggd5.ajbw = this.ebx.avy();
            ggd5.ajai = string;
            this.ebx.getMessageDelegator().aab(ggc2, ggd5);
            this.ebx.getMessageDelegator().abd(ggd5);
            return;
        }
        double d = this.ebx.getMessageDelegator().fcs().TotalTime + 20.0;
        String[] stringArray = SFConfirmationDialogConstants.mef;
        String string5 = "Player : " + string3 + " " + string4 + " is offering to you\r\nQuest  : " + string + "\r\nTask   : " + string2;
        SFGUID sFGUID2 = net.nlu;
        SFGUID sFGUID3 = net.aal(net.nlu, this.ebx.axt(), this.ebx.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID4 = this.ebx.getMessageDelegator().kbu();
        bpy bpy2 = new bpy(sFGUID4, d, string5, stringArray);
        ffc ffc2 = (ffc)this.ebx.getMessageDelegator().aap(18179, this.ebx.getGUID(), sFGUID3);
        ffc2.ahcr = bpy2;
        ffc2.acom = true;
        this.ebx.getMessageDelegator().abd(ffc2);
        this.eby.put(sFGUID4, ggc2);
    }

    public void aac(ffd ffd2) {
        if (ffd2 == null) {
            nhv.aav(5, "SFPlayerQuestMessageHandler", "handlePartyQuestOfferConfirmationResponseMessage() Response is null");
            return;
        }
        if (ffd2.ahcs == null) {
            nhv.aav(5, "SFPlayerQuestMessageHandler", "handlePartyQuestOfferConfirmationResponseMessage() ConfirmationRespose is null.");
            return;
        }
        SFGUID sFGUID = ffd2.ahcs.mfc;
        ggc ggc2 = (ggc)this.eby.remove(sFGUID);
        assert (ggc2 != null) : "No Entry For This Message Dialog Response";
        if (ggc2 == null) {
            return;
        }
        SFGUID sFGUID2 = ggc2.ajbt;
        int n = ggc2.hqo();
        String string = ggc2.ajai;
        SFGUID sFGUID3 = ggc2.ajbu;
        SFGUID sFGUID4 = ggc2.ComplexQuestGUID;
        SFGUID sFGUID5 = ggc2.aej();
        SFGUID sFGUID6 = ggc2.jik;
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n2 = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getPartyOfferQuestButtonType(n2);
            ggd ggd2 = null;
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    if (!this.ebx.azz().bdd() || !sFGUID6.equals(this.ebx.azj())) {
                        ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID5);
                        ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_IS_NOT_A_MEMBER_IN_THIS_PARTY.ordinal();
                        ggd2.ajbt = sFGUID2;
                        ggd2.ajai = string;
                        ggd2.ajbx = this.ebx.avw();
                        ggd2.ajbw = this.ebx.avy();
                        ggd2.blt(n);
                        this.ebx.getMessageDelegator().abd(ggd2);
                        return;
                    }
                    fuj fuj2 = (fuj)this.ebx.getMessageDelegator().aap(11785, this.ebx.getGUID(), sFGUID3);
                    fuj2.aigf = sFGUID4;
                    fuj2.den = this.ebx.aek();
                    fuj2.dgh = this.ebx.getGUID();
                    fuj2.aigh = false;
                    fuj2.eeq = this.ebx.getGUID();
                    fuj2.aigg = true;
                    this.ebx.getMessageDelegator().abd(fuj2);
                    this.ecb.put(sFGUID4.getObjectGUID(), new nlc(sFGUID2, string, n));
                    this.ecc.put(sFGUID4.getObjectGUID(), sFGUID5);
                    break;
                }
                case Decline: {
                    ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID5);
                    ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER.ordinal();
                    ggd2.ajbt = sFGUID2;
                    ggd2.ajai = string;
                    ggd2.ajbx = this.ebx.avw();
                    ggd2.ajbw = this.ebx.avy();
                    ggd2.blt(n);
                    this.ebx.getMessageDelegator().abd(ggd2);
                    break;
                }
            }
        } else if (bpz2 instanceof bqb) {
            ggd ggd3 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID5);
            ggd3.agn = SFPartyQuestOfferResults.TARGET_PLAYER_DID_NOT_ACCEPT_QUEST_OFFER.ordinal();
            ggd3.ajbt = sFGUID2;
            ggd3.ajai = string;
            ggd3.ajbx = this.ebx.avw();
            ggd3.ajbw = this.ebx.avy();
            ggd3.blt(n);
            this.ebx.getMessageDelegator().abd(ggd3);
        } else {
            return;
        }
    }

    private void aaa(fuk fuk2) {
        int n = fuk2.aigi;
        nlc nlc2 = (nlc)this.ecb.remove(n);
        SFGUID sFGUID = (SFGUID)this.ecc.remove(n);
        if (nlc2 == null) {
            this.ebx.ayo().receiveMessage(fuk2);
            return;
        }
        assert (sFGUID != null) : "If This IS NULL Here Something Is Wrong";
        int n2 = fuk2.agn;
        SFGUID sFGUID2 = (SFGUID)nlc2.bszv;
        String string = (String)nlc2.bszw;
        int n3 = (Integer)nlc2.bszx;
        assert (SFQuestAcceptVerifyResults.isValidOrdinal(n2));
        SFQuestAcceptVerifyResults sFQuestAcceptVerifyResults = SFQuestAcceptVerifyResults.getValueByOrdinal(n2);
        ggd ggd2 = null;
        switch (sFQuestAcceptVerifyResults) {
            case PLAYER_DOES_NOT_MEET_REQUIREMENTS: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_DOES_NOT_MEET_REQS.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case PLAYER_ALREAD_GETTING_A_QUEST: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.PLAYER_ALREAD_GETTING_A_QUEST.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case SUCCESSFULL: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_ACCEPTED_QUEST_OFFER.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case QUEST_ALREADY_ACTIVE: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_ACTIVE.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case QUEST_ALREADY_SOLVED: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_QUEST_IS_ALREADY_SOLVED.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case MAX_ACTIVE_QUESTS_REACHED: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_MAX_ACTIVE_QUESTS.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_HIGHSCORE_QUEST_ACTIVE.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_ALREADY_HAVE_A_TIME_LIMIT_QUEST_ACTIVE.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case QUEST_NEEDS_MORE_SOLVED_FACTION_QUESTS: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_FACTION_QUESTS.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case QUEST_NEEDS_MORE_SOLVED_QUESTS: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_NOT_SOLVED_ENOUGH_QUESTS.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case PLAYER_HAS_ALREADY_A_TRAINING_QUEST: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_A_TRAINING_QUEST.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_PLAYER_HAS_ALREADY_SOLVED_A_TRAINING_QUEST_FROM_OTHER_TILE.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            case QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE: {
                ggd2 = (ggd)this.ebx.getMessageDelegator().aap(19736, this.ebx.getGUID(), sFGUID);
                ggd2.agn = SFPartyQuestOfferResults.TARGET_QUEST_TIME_WINDOW_AVAILABILITY_ACTIVE.ordinal();
                ggd2.ajbt = sFGUID2;
                ggd2.ajai = string;
                ggd2.ajbx = this.ebx.avw();
                ggd2.ajbw = this.ebx.avy();
                ggd2.blt(n3);
                this.ebx.getMessageDelegator().abd(ggd2);
                break;
            }
            default: {
                assert (false) : "Reason :" + n2;
                break;
            }
        }
    }

    private void aaa(glq glq2) {
        boolean bl = true;
        boolean bl2 = glq2.ljt();
        int n = glq2.getRequestType();
        switch (n) {
            case 2: {
                this.aaa(bl, glq2, -1);
                break;
            }
            case 0: {
                bl = this.ebx.ayo().ajs(glq2.lju());
                if (!bl) break;
                String string = this.ebx.ayo().ajv(glq2.lju());
                nly nly2 = new nly(string);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_EARNED, nly2);
                break;
            }
            case 1: {
                nhz nhz2 = this.ebx.ayo().aaf(glq2.lju(), false);
                bl = (Boolean)nhz2.bszv;
                if (bl2) {
                    this.aaa(bl, glq2, (Integer)nhz2.bszw);
                }
                if (!bl) break;
                if (glq2.lju() == -1) {
                    this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_DISABLED);
                    break;
                }
                String string = this.ebx.ayo().bus();
                nly nly3 = new nly(string);
                this.ebx.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_QUEST_TAB_QUEST_ACHIEVEMENT_ACTIVATED, nly3);
            }
        }
    }

    private void aaa(boolean bl, glq glq2, int n) {
        glr glr2 = (glr)this.ebx.getMessageDelegator().aap(10268, this.ebx.getGUID(), glq2.aej());
        this.ebx.getMessageDelegator().aab(glq2, glr2);
        glr2.ayc(bl);
        glr2.aftk = n;
        if (glq2.getRequestType() == 2) {
            glr2.crt(this.ebx.ayo().buo());
            glr2.abl(this.ebx.ayo().buu());
            int[] nArray = new int[this.ebx.ayo().bun().size()];
            for (int i = 0; i < this.ebx.ayo().bun().size(); ++i) {
                nArray[i] = (Integer)this.ebx.ayo().bun().get(i);
            }
            glr2.aby(nArray);
        }
        this.ebx.getMessageDelegator().abd(glr2);
    }

    private void aaa(qei qei2) {
        int n = this.ebx.axt();
        if (n <= 0) {
            nhv.aav(5, "SFPlayerQuestMessageHandler", "handleQuestTurnInStatusMessage() ClientNodeID is invalid: " + n);
            return;
        }
        SFGUID sFGUID = net.asb(n, this.ebx.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID2 = net.acu(qei2.lrg(), n);
        gmo gmo2 = (gmo)this.ebx.getMessageDelegator().aap(10243, this.ebx.getGUID(), sFGUID);
        gmo2.bil(sFGUID2);
        gmo2.arp(sFGUID2);
        gmo2.bii(sFGUID2);
        gmo2.csd(qei2.cqx() ? 1 : 2);
        this.ebx.getMessageDelegator().abd(gmo2);
    }

    public boolean aef(SFGUID sFGUID) {
        return this.eby.containsKey(sFGUID);
    }
}

