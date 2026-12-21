// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.applicationmanager.SFPlayerApplicationCheckResult;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class hiy
extends esw {
    private final jis gT;
    private int qD = 0;
    private final Map ilH = kvs.cgz();
    private Map hsF = kvs.cgz();

    public hiy(jis jis2) {
        this.gT = jis2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            case 13926: {
                this.a((eul)sFMessageBase);
                break;
            }
            case 13924: {
                this.a((dta)sFMessageBase);
                break;
            }
            case 13835: {
                this.a((lgz)sFMessageBase);
                break;
            }
            case 13923: {
                this.a((bw)sFMessageBase);
                break;
            }
            case 18180: {
                this.c((hzt)sFMessageBase);
            }
        }
    }

    public void ja(SFGUID sFGUID) {
        eya eya22;
        if (sFGUID == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() TargetPSOGUID == NULL.");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = this.gT.nu();
        if (sFGUID2 == null || sFGUID2.equals(bvd.cVR)) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
            return;
        }
        int n2 = this.gT.uB();
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n2);
        if (!sFClanAccessLevelType.canHandleRecruits()) {
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
            return;
        }
        if (!this.ilH.isEmpty()) {
            for (eya eya22 : this.ilH.values()) {
                if (!sFGUID.equals(eya22.Uk)) continue;
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() There is already a pending request for player " + sFGUID);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_PENDING_REQUEST);
                return;
            }
        }
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID);
        gmi2.bu = this.qD;
        this.MessageDelegator.w(gmi2);
        eya22 = new eya(this);
        eya22.Uk = sFGUID;
        this.ilH.put(this.qD, eya22);
        ++this.qD;
    }

    private void a(aem aem2) {
        SFGUID sFGUID = aem2.cC();
        int n2 = aem2.ac();
        eya eya2 = (eya)this.ilH.get(n2);
        if (eya2 == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleCharacterNamedPropertiesResponseMessage() TargetPSOGUID " + sFGUID + " not in request map.");
            assert (false);
            return;
        }
        int n3 = aem2.getAlignment();
        int n4 = aem2.uw();
        int n5 = aem2.uy();
        SFGUID sFGUID2 = aem2.nu();
        eya2.cV = aem2.us() + " " + aem2.ut();
        eya2.eNL = aem2.oP();
        if (sFGUID2 != null) {
            lns lns2 = new lns(eya2.cV);
            lns lns3 = new lns(aem2.oP());
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, lns2, lns3);
            this.ilH.remove(n2);
            return;
        }
        fiw fiw2 = (fiw)this.MessageDelegator.a(13925, this.getGUID(), this.gT.nu());
        fiw2.frG = n3;
        fiw2.geF = n4;
        fiw2.geG = n5;
        fiw2.alV = sFGUID;
        fiw2.cT = this.gT.getGUID();
        fiw2.j(aem2.ac());
        this.MessageDelegator.w(fiw2);
    }

    private void a(eul eul2) {
        int n2 = eul2.ac();
        SFGUID sFGUID = eul2.kT;
        eya eya2 = (eya)this.ilH.get(n2);
        if (eya2 == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanCheckPlayerResponseMessage() Player " + sFGUID + " not in request map.");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = eya2.Uk;
        assert (sFGUID2 != null);
        assert (sFGUID.equals(sFGUID2));
        int n3 = eul2.cW;
        SFPlayerApplicationCheckResult sFPlayerApplicationCheckResult = SFPlayerApplicationCheckResult.getValueByOrdinal(n3);
        switch (sFPlayerApplicationCheckResult) {
            case SOURCE_PLAYER_NOT_A_MEMBER: {
                this.ilH.remove(n2);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                break;
            }
            case SOURCE_PLAYER_NOT_ENOUGH_RANK: {
                this.ilH.remove(n2);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                break;
            }
            case SYSTEM_NOT_READY: {
                this.ilH.remove(n2);
                assert (false) : "Can not happen :" + (Object)((Object)sFPlayerApplicationCheckResult);
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() System is not ready.");
                lns lns2 = new lns("System is not ready.");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, lns2);
                break;
            }
            case PLAYER_HAS_ANOTHER_ACTIVE_CHECK: {
                this.ilH.remove(n2);
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() Player has another active check.");
                lns lns3 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_HAS_ANOTHER_ACTIVE_CHECK, lns3);
                break;
            }
            case CLAN_DOES_NOT_ACCEPT_APPLICATIONS: {
                this.ilH.remove(n2);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_CLAN_CLOSED);
                break;
            }
            case PLAYER_IS_BANNED: {
                this.ilH.remove(n2);
                lns lns4 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IS_BANNED, lns4);
                break;
            }
            case PLAYER_IN_KOS: {
                this.ilH.remove(n2);
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() Player is in kos list.");
                lns lns5 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IN_KOS, lns5);
                break;
            }
            case PLAYER_RACE_NOT_ALLOWED: {
                this.ilH.remove(n2);
                lns lns6 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_RACE_NOT_ALLOWED, lns6);
                break;
            }
            case PLAYER_ALIGNMENT_TOO_LOW: {
                this.ilH.remove(n2);
                lns lns7 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ALIGNMENT_TOO_LOW, lns7);
                break;
            }
            case PLAYER_ALIGNMENT_TOO_HIGH: {
                this.ilH.remove(n2);
                lns lns8 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ALIGNMENT_TOO_HIGH, lns8);
                break;
            }
            case PLAYER_ALREADY_A_MEMBER: {
                this.ilH.remove(n2);
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() Player is already a member in clan.");
                lns lns9 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_HAS_ANOTHER_ACTIVE_CHECK, lns9);
                break;
            }
            case PLAYER_CAN_APPLY: {
                SFGUID sFGUID3 = this.gT.nu();
                if (sFGUID3 == null || sFGUID3.equals(bvd.cVR)) {
                    this.ilH.remove(n2);
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                    return;
                }
                int n4 = this.gT.uB();
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n4);
                if (!sFClanAccessLevelType.canHandleRecruits()) {
                    this.ilH.remove(n2);
                    this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                    return;
                }
                bw bw2 = (bw)this.MessageDelegator.a(13923, this.getGUID(), sFGUID2);
                bw2.cT = this.gT.getGUID();
                bw2.K = this.gT.oP();
                bw2.cU = this.gT.aIp().getAccessLevelName();
                bw2.cV = this.gT.kQ();
                bw2.j(n2);
                this.MessageDelegator.w(bw2);
                break;
            }
            case PLAYER_HAS_ALREADY_APPLIED: {
                this.ilH.remove(n2);
                assert (false) : "Can not happen : " + (Object)((Object)sFPlayerApplicationCheckResult);
                break;
            }
            default: {
                this.ilH.remove(n2);
                assert (false) : "CheckResult :" + (Object)((Object)sFPlayerApplicationCheckResult);
                break;
            }
        }
    }

    private void a(dta dta2) {
        int n2 = dta2.ac();
        eya eya2 = (eya)this.ilH.get(n2);
        if (eya2 == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "SFClanInvitePlayerResponseMessage() MessageTag " + n2 + " not in request map.");
            assert (false);
            return;
        }
        int n3 = dta2.eDT;
        if (n3 == 1) {
            this.ilH.remove(n2);
            lns lns2 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_NOT_LOGGED_IN, lns2);
            return;
        }
        if (n3 == 2) {
            this.ilH.remove(n2);
            lns lns3 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_IN_IGNORED_LIST, lns3);
            return;
        }
        if (n3 == 3) {
            this.ilH.remove(n2);
            lns lns4 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_TARGET_SAME, lns4);
            assert (false) : "Can not happen";
            return;
        }
        if (n3 == 4) {
            this.ilH.remove(n2);
            lns lns5 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, lns5);
            return;
        }
        if (n3 == 0) {
            SFGUID sFGUID = this.gT.nu();
            if (sFGUID == null || sFGUID.equals(bvd.cVR)) {
                this.ilH.remove(n2);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                return;
            }
            int n4 = this.gT.uB();
            SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n4);
            if (!sFClanAccessLevelType.canHandleRecruits()) {
                this.ilH.remove(n2);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                return;
            }
            lti lti2 = (lti)this.MessageDelegator.a(13834, this.getGUID(), this.gT.nu());
            lti2.kc = this.gT.getGUID();
            lti2.bwF = new SFGUID[]{eya2.Uk};
            lti2.jhk = new int[]{SFClanMemberOperations.MemberJoin.ordinal()};
            lti2.ltL = true;
            lti2.j(n2);
            this.MessageDelegator.w(lti2);
            return;
        }
        if (n3 == 6) {
            this.ilH.remove(n2);
            lns lns6 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_ADDED_IN_IGNORE, lns6);
            return;
        }
        if (n3 == 7) {
            this.ilH.remove(n2);
            lns lns7 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_DECLINED, lns7);
            return;
        }
        if (n3 == 8) {
            this.ilH.remove(n2);
            lns lns8 = new lns(eya2.cV);
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_DID_NOT_RESPONDED, lns8);
            return;
        }
    }

    private void a(lgz lgz2) {
        int n2 = lgz2.ac();
        eya eya2 = (eya)this.ilH.remove(n2);
        if (eya2 == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() MessageTag " + n2 + " not in request map.");
            assert (false);
            return;
        }
        int n3 = lgz2.dMu;
        if (!SFClanOperationsResult.isValidOrdinal(n3)) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Unknown Error.");
            lns lns2 = new lns("Unknown Error");
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, lns2);
            assert (false);
            return;
        }
        if (n3 == SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()) {
            if (lgz2.LZ == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Player " + this.gT.getGUID() + " not a clan member.");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                return;
            }
            if (lgz2.LZ == SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()) {
                dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Player " + this.gT.getGUID() + " has not enough rank");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                return;
            }
            return;
        }
        SFGUID[] sFGUIDArray = lgz2.liM;
        int[] nArray = lgz2.kTi;
        if (sFGUIDArray == null || sFGUIDArray.length != 1 || nArray == null || nArray.length != 1) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Invalid response.");
            lns lns3 = new lns("Invalid response");
            this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, lns3);
            return;
        }
        int n4 = nArray[0];
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(n4);
        int n5 = sFGUIDArray[0].getObjectSpaceGUID();
        switch (sFClanOperationsResult) {
            case TARGET_PLAYER_ALREADY_MEMBER: {
                lns lns4 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, lns4);
                break;
            }
            case PLAYER_ALREADY_BANNED: {
                lns lns5 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IS_BANNED, lns5);
                break;
            }
            case TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST: {
                lns lns6 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IN_KOS, lns6);
                break;
            }
            case PLAYER_APPLICATION_ALREADY_HANDLED: {
                lns lns7 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ALREADY_INVITED, lns7);
                break;
            }
            case INVALID_OPERATION: {
                lns lns8 = new lns("Invalid operation");
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, lns8);
                break;
            }
            case PLAYER_ALREADY_HAS_CLAN: {
                lns lns9 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, lns9);
                break;
            }
            case PLAYER_APPLICATION_ACCEPTED: {
                lns lns10 = new lns(eya2.cV);
                this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ACCEPTED, lns10);
                this.zo(n5);
                break;
            }
            default: {
                assert (false) : "Update Code ClanOperationsResult :" + (Object)((Object)sFClanOperationsResult);
                break;
            }
        }
    }

    private void zo(int n2) {
        String string = "Delete from clan_application_list Where CharacterID=" + n2 + " and   WorldID=" + hip.bbb + " and   GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void a(bw bw2) {
        SFGUID sFGUID = bw2.cT;
        int n2 = 0;
        if (!this.gT.bQJ()) {
            n2 = 1;
        } else if (this.gT.kU(sFGUID)) {
            n2 = 2;
        } else if (sFGUID.equals(this.gT.getGUID())) {
            n2 = 3;
        } else if (this.gT.nu() != null) {
            n2 = 4;
        }
        if (n2 > 0) {
            this.a(n2, bw2);
            return;
        }
        fsj fsj2 = new fsj(bw2.K);
        fsj fsj3 = new fsj(bw2.cU);
        fsj fsj4 = new fsj(bw2.cV);
        hbe[] hbeArray = new hbe[]{fsj3, fsj4, fsj2};
        fuo fuo2 = new fuo();
        SFChatEntryConfig sFChatEntryConfig = fuo2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION.ordinal());
        hbe hbe2 = null;
        hbe2 = sFChatEntryConfig == null ? fuo2.a(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION, -1, hbeArray) : fuo2.a(sFChatEntryConfig, hbeArray);
        double d2 = this.MessageDelegator.yx().TotalTime + 30.0;
        String[] stringArray = hnm.irs;
        String string = hbe2.h();
        SFGUID sFGUID2 = bvd.cXc;
        SFGUID sFGUID3 = bvd.f(bvd.cXc, this.gT.uD(), this.gT.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID4 = this.MessageDelegator.DT();
        aws aws2 = new aws(sFGUID4, d2, string, stringArray);
        giv giv2 = (giv)this.MessageDelegator.a(18179, this.getGUID(), sFGUID3);
        giv2.hpu = aws2;
        this.MessageDelegator.w(giv2);
        this.hsF.put(sFGUID4, bw2);
    }

    private void c(hzt hzt2) {
        if (hzt2.dAn == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleConfirmationResponse() ConfirmationResponse is null.");
            return;
        }
        SFGUID sFGUID = hzt2.dAn.NS;
        bw bw2 = (bw)this.hsF.remove(sFGUID);
        if (bw2 == null) {
            dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleConfirmationResponse() No entry mapped to ConfirmationResponseGUID=" + sFGUID);
            assert (false);
            return;
        }
        sk sk2 = hzt2.dAn;
        if (sk2 instanceof dyz) {
            int n2 = ((dyz)sk2).eKV;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getClanInviteButtonType(n2);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.DECLINE;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case ACCEPT: {
                    if (this.gT.nu() != null) {
                        this.gT.g(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_PLAYER_ALREADY_CLAN_MEMBER);
                        this.a(5, bw2);
                        return;
                    }
                    this.a(0, bw2);
                    break;
                }
                case IGNORE: {
                    this.gT.c(bw2.cT, bw2.cV, false);
                    this.a(6, bw2);
                    break;
                }
                case DECLINE: {
                    this.a(7, bw2);
                    break;
                }
                default: {
                    dkh.c(5, "SFPersistentSessionClanInvitationManager", "handleConfirmationResponse() Invalid buttontype provided: " + (Object)((Object)sFConfirmationDialogConstants$ButtonTypes));
                    this.a(8, bw2);
                    break;
                }
            }
        } else if (sk2 instanceof klt) {
            this.a(8, bw2);
        } else {
            this.a(8, bw2);
            return;
        }
    }

    private void a(int n2, bw bw2) {
        dta dta2 = (dta)this.getMessageDelegator().a(13924, this.gT.getGUID(), bw2.cC());
        this.MessageDelegator.a(bw2, dta2);
        dta2.eDT = n2;
        dta2.Ui = this.gT.kQ();
        dta2.abb = this.gT.getGUID();
        this.MessageDelegator.w(dta2);
    }
}

