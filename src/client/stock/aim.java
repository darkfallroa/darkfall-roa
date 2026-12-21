// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.EnumSet;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.object.clan.SFClanRole;
import spenefett.gamelogic.framework.object.clan.applicationmanager.SFPlayerApplicationCheckResult;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants;
import spenefett.gamelogic.framework.object.confirmationserver.SFConfirmationDialogConstants$ButtonTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class aim
extends cgf {
    private final aiq dpt;
    private int dpu = 0;
    private final Map dpv = ner.rzk();
    private Map dpw = ner.rzk();

    public aim(aiq aiq2) {
        this.dpt = aiq2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 13926: {
                this.aaa((ezg)sFMessageBase);
                break;
            }
            case 13924: {
                this.aaa((faj)sFMessageBase);
                break;
            }
            case 13835: {
                this.aaa((fau)sFMessageBase);
                break;
            }
            case 13923: {
                this.aaa((fai)sFMessageBase);
                break;
            }
            case 18180: {
                this.aaa((ffd)sFMessageBase);
            }
        }
    }

    public void adm(SFGUID sFGUID) {
        aio aio22;
        if (sFGUID == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() TargetPSOGUID == NULL.");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = this.dpt.auz();
        if (sFGUID2 == null || sFGUID2.equals(net.boys)) {
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
            return;
        }
        EnumSet enumSet = this.dpt.ayk();
        if (!enumSet.contains((Object)SFClanRole.PERSONNEL_MANAGER)) {
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
            return;
        }
        if (!this.dpv.isEmpty()) {
            for (aio aio22 : this.dpv.values()) {
                if (!sFGUID.equals(aio22.dqd)) continue;
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() There is already a pending request for player " + String.valueOf(sFGUID));
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_PENDING_REQUEST);
                return;
            }
        }
        ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID);
        ery2.nhn = this.dpu;
        this.MessageDelegator.abd(ery2);
        aio22 = new aio(this);
        aio22.dqd = sFGUID;
        this.dpv.put(this.dpu, aio22);
        ++this.dpu;
    }

    private void aaa(erz erz2) {
        SFGUID sFGUID = erz2.aej();
        int n = erz2.hqo();
        aio aio2 = (aio)this.dpv.get(n);
        if (aio2 == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleCharacterNamedPropertiesResponseMessage() TargetPSOGUID " + String.valueOf(sFGUID) + " not in request map.");
            assert (false);
            return;
        }
        int n2 = erz2.aqf();
        int n3 = erz2.axu();
        int n4 = erz2.axw();
        SFGUID sFGUID2 = erz2.auz();
        aio2.dqb = erz2.avw() + " " + erz2.avy();
        aio2.dqc = erz2.awc();
        if (sFGUID2 != null) {
            nly nly2 = new nly(aio2.dqb);
            nly nly3 = new nly(erz2.awc());
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, nly2, nly3);
            this.dpv.remove(n);
            return;
        }
        ezf ezf2 = (ezf)this.MessageDelegator.aap(13925, this.getGUID(), this.dpt.auz());
        ezf2.agmm = n2;
        ezf2.cgvk = erz2.ayu();
        ezf2.agmk = n3;
        ezf2.agml = n4;
        ezf2.nsy = sFGUID;
        ezf2.stv = this.dpt.getGUID();
        ezf2.blt(erz2.hqo());
        this.MessageDelegator.abd(ezf2);
    }

    private void aaa(ezg ezg2) {
        int n = ezg2.hqo();
        SFGUID sFGUID = ezg2.dbz;
        aio aio2 = (aio)this.dpv.get(n);
        if (aio2 == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanCheckPlayerResponseMessage() Player " + String.valueOf(sFGUID) + " not in request map.");
            assert (false);
            return;
        }
        SFGUID sFGUID2 = aio2.dqd;
        assert (sFGUID2 != null);
        assert (sFGUID.equals(sFGUID2));
        int n2 = ezg2.agn;
        SFPlayerApplicationCheckResult sFPlayerApplicationCheckResult = SFPlayerApplicationCheckResult.getValueByOrdinal(n2);
        switch (sFPlayerApplicationCheckResult) {
            case SOURCE_PLAYER_NOT_A_MEMBER: {
                this.dpv.remove(n);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                break;
            }
            case SOURCE_PLAYER_NOT_ENOUGH_RANK: {
                this.dpv.remove(n);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                break;
            }
            case SYSTEM_NOT_READY: {
                this.dpv.remove(n);
                assert (false) : "Can not happen :" + String.valueOf((Object)sFPlayerApplicationCheckResult);
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() System is not ready.");
                nly nly2 = new nly("System is not ready.");
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, nly2);
                break;
            }
            case PLAYER_HAS_ANOTHER_ACTIVE_CHECK: {
                this.dpv.remove(n);
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() Player has another active check.");
                nly nly3 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_HAS_ANOTHER_ACTIVE_CHECK, nly3);
                break;
            }
            case CLAN_DOES_NOT_ACCEPT_APPLICATIONS: {
                this.dpv.remove(n);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_CLAN_CLOSED);
                break;
            }
            case PLAYER_IS_BANNED: {
                this.dpv.remove(n);
                nly nly4 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IS_BANNED, nly4);
                break;
            }
            case PLAYER_IN_KOS: {
                this.dpv.remove(n);
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() Player is in kos list.");
                nly nly5 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IN_KOS, nly5);
                break;
            }
            case PLAYER_RACE_NOT_ALLOWED: {
                this.dpv.remove(n);
                nly nly6 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_RACE_NOT_ALLOWED, nly6);
                break;
            }
            case PLAYER_ALIGNMENT_TOO_LOW: {
                this.dpv.remove(n);
                nly nly7 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ALIGNMENT_TOO_LOW, nly7);
                break;
            }
            case PLAYER_ALIGNMENT_TOO_HIGH: {
                this.dpv.remove(n);
                nly nly8 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ALIGNMENT_TOO_HIGH, nly8);
                break;
            }
            case PLAYER_ALREADY_A_MEMBER: {
                this.dpv.remove(n);
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanInvitationRequest() Player is already a member in clan.");
                nly nly9 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_HAS_ANOTHER_ACTIVE_CHECK, nly9);
                break;
            }
            case PLAYER_CAN_APPLY: {
                SFGUID sFGUID3 = this.dpt.auz();
                if (sFGUID3 == null || sFGUID3.equals(net.boys)) {
                    this.dpv.remove(n);
                    this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                    return;
                }
                int n3 = this.dpt.ava();
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n3);
                if (!sFClanAccessLevelType.canHandleRecruits()) {
                    this.dpv.remove(n);
                    this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                    return;
                }
                fai fai2 = (fai)this.MessageDelegator.aap(13923, this.getGUID(), sFGUID2);
                fai2.stv = this.dpt.getGUID();
                fai2.fjk = this.dpt.awc();
                fai2.agof = this.dpt.ayj().getAccessLevelName();
                fai2.dqb = this.dpt.awb();
                fai2.blt(n);
                this.MessageDelegator.abd(fai2);
                break;
            }
            case PLAYER_HAS_ALREADY_APPLIED: {
                this.dpv.remove(n);
                assert (false) : "Can not happen : " + String.valueOf((Object)sFPlayerApplicationCheckResult);
                break;
            }
            default: {
                this.dpv.remove(n);
                assert (false) : "CheckResult :" + String.valueOf((Object)sFPlayerApplicationCheckResult);
                break;
            }
        }
    }

    private void aaa(faj faj2) {
        int n = faj2.hqo();
        aio aio2 = (aio)this.dpv.get(n);
        if (aio2 == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "SFClanInvitePlayerResponseMessage() MessageTag " + n + " not in request map.");
            assert (false);
            return;
        }
        int n2 = faj2.agop;
        if (n2 == 1) {
            this.dpv.remove(n);
            nly nly2 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_NOT_LOGGED_IN, nly2);
            return;
        }
        if (n2 == 2) {
            this.dpv.remove(n);
            nly nly3 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_IN_IGNORED_LIST, nly3);
            return;
        }
        if (n2 == 3) {
            this.dpv.remove(n);
            nly nly4 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_TARGET_SAME, nly4);
            assert (false) : "Can not happen";
            return;
        }
        if (n2 == 4) {
            this.dpv.remove(n);
            nly nly5 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, nly5);
            return;
        }
        if (n2 == 0) {
            SFGUID sFGUID = this.dpt.auz();
            if (sFGUID == null || sFGUID.equals(net.boys)) {
                this.dpv.remove(n);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                return;
            }
            int n3 = this.dpt.ava();
            SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n3);
            if (!sFClanAccessLevelType.canHandleRecruits()) {
                this.dpv.remove(n);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                return;
            }
            fat fat2 = (fat)this.MessageDelegator.aap(13834, this.getGUID(), this.dpt.auz());
            fat2.aglw = this.dpt.getGUID();
            fat2.abyi = new SFGUID[]{aio2.dqd};
            fat2.aboo = new int[]{SFClanMemberOperations.MemberJoin.ordinal()};
            fat2.agow = true;
            fat2.blt(n);
            this.MessageDelegator.abd(fat2);
            return;
        }
        if (n2 == 6) {
            this.dpv.remove(n);
            nly nly6 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_ADDED_IN_IGNORE, nly6);
            return;
        }
        if (n2 == 9) {
            this.dpv.remove(n);
            nly nly7 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ON_TUTORIAL_ISLAND, nly7);
            return;
        }
        if (n2 == 7) {
            this.dpv.remove(n);
            nly nly8 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_DECLINED, nly8);
            return;
        }
        if (n2 == 8) {
            this.dpv.remove(n);
            nly nly9 = new nly(aio2.dqb);
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_DID_NOT_RESPONDED, nly9);
            return;
        }
    }

    private void aaa(fau fau2) {
        int n = fau2.hqo();
        aio aio2 = (aio)this.dpv.remove(n);
        if (aio2 == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() MessageTag " + n + " not in request map.");
            assert (false);
            return;
        }
        int n2 = fau2.gqi;
        if (!SFClanOperationsResult.isValidOrdinal(n2)) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Unknown Error.");
            nly nly2 = new nly("Unknown Error");
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, nly2);
            assert (false);
            return;
        }
        if (n2 == SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()) {
            if (fau2.agoz == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Player " + String.valueOf(this.dpt.getGUID()) + " not a clan member.");
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_A_MEMBER);
                return;
            }
            if (fau2.agoz == SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()) {
                nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Player " + String.valueOf(this.dpt.getGUID()) + " has not enough rank");
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_NOT_SUFFICIENT_RANK);
                return;
            }
            return;
        }
        SFGUID[] sFGUIDArray = fau2.agoy;
        int[] nArray = fau2.aboy;
        if (sFGUIDArray == null || sFGUIDArray.length != 1 || nArray == null || nArray.length != 1) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleClanMemberApplicationRequestMessage() Invalid response.");
            nly nly3 = new nly("Invalid response");
            this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, nly3);
            return;
        }
        int n3 = nArray[0];
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(n3);
        int n4 = sFGUIDArray[0].getObjectSpaceGUID();
        switch (sFClanOperationsResult) {
            case TARGET_PLAYER_ALREADY_MEMBER: {
                nly nly4 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, nly4);
                break;
            }
            case PLAYER_ALREADY_BANNED: {
                nly nly5 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IS_BANNED, nly5);
                break;
            }
            case TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST: {
                nly nly6 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_IN_KOS, nly6);
                break;
            }
            case PLAYER_APPLICATION_ALREADY_HANDLED: {
                nly nly7 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ALREADY_INVITED, nly7);
                break;
            }
            case INVALID_OPERATION: {
                nly nly8 = new nly("Invalid operation");
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, nly8);
                break;
            }
            case TARGET_PLAYER_ON_TUTORIAL_ISLAND: {
                nly nly9 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ON_TUTORIAL_ISLAND, nly9);
                break;
            }
            case PLAYER_ALREADY_HAS_CLAN: {
                nly nly10 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_PLAYER_MEMBER_OF_CLAN, nly10);
                break;
            }
            case PLAYER_APPLICATION_ACCEPTED: {
                nly nly11 = new nly(aio2.dqb);
                this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_TARGET_ACCEPTED, nly11);
                this.agb(n4);
                break;
            }
            default: {
                assert (false) : "Update Code ClanOperationsResult :" + String.valueOf((Object)sFClanOperationsResult);
                break;
            }
        }
    }

    private void agb(int n) {
        String string = "Delete from clan_application_list Where CharacterID=" + n + " and   WorldID=" + SFDarkfallConfig.abkx + " and   GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(fai fai2) {
        SFGUID sFGUID = fai2.stv;
        int n = 0;
        if (!this.dpt.awu()) {
            n = 1;
        } else if (this.dpt.ado(sFGUID)) {
            n = 2;
        } else if (sFGUID.equals(this.dpt.getGUID())) {
            n = 3;
        } else if (this.dpt.auz() != null) {
            n = 4;
        } else if (this.dpt.uyx()) {
            n = 9;
        }
        if (n > 0) {
            this.aaa(n, fai2);
            return;
        }
        nmc nmc2 = new nmc(fai2.fjk);
        nmc nmc3 = new nmc(fai2.agof);
        nmc nmc4 = new nmc(fai2.dqb);
        nlg[] nlgArray = new nlg[]{nmc3, nmc4, nmc2};
        bko bko2 = new bko();
        SFChatEntryConfig sFChatEntryConfig = bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION, SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION.ordinal());
        nlg nlg2 = null;
        nlg2 = sFChatEntryConfig == null ? bko2.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION, -1, nlgArray) : bko2.aaa(sFChatEntryConfig, nlgArray);
        double d = this.MessageDelegator.fcs().TotalTime + 30.0;
        String[] stringArray = SFConfirmationDialogConstants.mee;
        String string = nlg2.fjh();
        SFGUID sFGUID2 = net.nlu;
        SFGUID sFGUID3 = net.aal(net.nlu, this.dpt.axt(), this.dpt.getGUID().getObjectSpaceGUID());
        SFGUID sFGUID4 = this.MessageDelegator.kbu();
        bpy bpy2 = new bpy(sFGUID4, d, string, stringArray);
        ffc ffc2 = (ffc)this.MessageDelegator.aap(18179, this.getGUID(), sFGUID3);
        ffc2.ahcr = bpy2;
        this.MessageDelegator.abd(ffc2);
        this.dpw.put(sFGUID4, fai2);
    }

    private void aaa(ffd ffd2) {
        if (ffd2.ahcs == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleConfirmationResponse() ConfirmationResponse is null.");
            return;
        }
        SFGUID sFGUID = ffd2.ahcs.mfc;
        fai fai2 = (fai)this.dpw.remove(sFGUID);
        if (fai2 == null) {
            nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleConfirmationResponse() No entry mapped to ConfirmationResponseGUID=" + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        bpz bpz2 = ffd2.ahcs;
        if (bpz2 instanceof bqa) {
            int n = ((bqa)bpz2).mfe;
            SFConfirmationDialogConstants$ButtonTypes sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.getClanInviteButtonType(n);
            if (sFConfirmationDialogConstants$ButtonTypes == null) {
                sFConfirmationDialogConstants$ButtonTypes = SFConfirmationDialogConstants$ButtonTypes.Decline;
            }
            switch (sFConfirmationDialogConstants$ButtonTypes) {
                case Accept: {
                    if (this.dpt.auz() != null) {
                        this.dpt.aac(SFChatConstants$ChatNotificationType.NOTIFICATION_CLAN_INVITATION_SOURCE_PLAYER_ALREADY_CLAN_MEMBER);
                        this.aaa(5, fai2);
                        return;
                    }
                    this.aaa(0, fai2);
                    break;
                }
                case Ignore: {
                    this.dpt.aab(fai2.stv, fai2.dqb, false);
                    this.aaa(6, fai2);
                    break;
                }
                case Decline: {
                    this.aaa(7, fai2);
                    break;
                }
                default: {
                    nhv.aav(5, "SFPersistentSessionClanInvitationManager", "handleConfirmationResponse() Invalid buttontype provided: " + String.valueOf((Object)sFConfirmationDialogConstants$ButtonTypes));
                    this.aaa(8, fai2);
                    break;
                }
            }
        } else if (bpz2 instanceof bqb) {
            this.aaa(8, fai2);
        } else {
            this.aaa(8, fai2);
            return;
        }
    }

    private void aaa(int n, fai fai2) {
        faj faj2 = (faj)this.getMessageDelegator().aap(13924, this.dpt.getGUID(), fai2.aej());
        this.MessageDelegator.aab(fai2, faj2);
        faj2.agop = n;
        faj2.ljs = this.dpt.awb();
        faj2.abpj = this.dpt.getGUID();
        this.MessageDelegator.abd(faj2);
    }
}

