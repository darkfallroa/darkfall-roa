// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class jom
extends esw {
    private static final int hYs = hip.bba;
    private static final int hYt = hip.bbb;
    private static final SFGUID jBk = crh.dTO;

    public void a(df df2) {
        int n2 = df2.caC();
        switch (n2) {
            case 3585: {
                this.a((aaa)df2);
                break;
            }
            case 3586: {
                this.a((erj)df2);
                break;
            }
            case 3587: {
                this.a((ipp)df2);
                break;
            }
            case 3601: {
                this.a((ian)df2);
                break;
            }
            case 3600: {
                this.a((jib)df2);
                break;
            }
            case 3602: {
                this.a((jjf)df2);
                break;
            }
            case 3603: {
                assert (false) : "Not handled anymore";
                break;
            }
        }
    }

    private void a(aaa aaa2) {
        if (aaa2.abF == null || aaa2.L == null) {
            dkh.c(5, "SFClanHandler", "handleStatsClanBankLogMessage() ItemsForLogging array:" + aaa2.abF + " ClanGUID:" + aaa2.L);
            return;
        }
        int n2 = aaa2.cC().getObjectSpaceGUID();
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        long l2 = aaa2.L.getGUID();
        jot[] jotArray = aaa2.abF;
        int n3 = aaa2.ObjectType;
        String string2 = "'" + eml.ic(aaa2.dT) + "'";
        long l3 = aaa2.abE != null ? aaa2.abE.getGUID() : 0L;
        for (jot jot2 : jotArray) {
            boolean bl2 = jot2.jMX;
            int n4 = jot2.ResourceType;
            assert (n4 > 0);
            float f2 = jot2.jW;
            String string3 = hsj.bvJ().getName(n4);
            assert (string3 != null);
            string3 = "'" + eml.ic(string3) + "'";
            f2 = !bl2 ? -f2 : f2;
            String string4 = "call updateClanVaultTables(" + hYs + "," + hYt + "," + string + "," + l2 + "," + n2 + "," + string3 + "," + f2 + "," + string2 + "," + n3 + "," + l3 + ")";
            this.pG(string4);
        }
    }

    private void a(erj erj2) {
        SFGUID sFGUID = erj2.fyf;
        SFGUID sFGUID2 = erj2.L;
        int n2 = erj2.fyg;
        SFGUID sFGUID3 = erj2.deD;
        int n3 = erj2.fyh;
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        String string2 = "Insert Into clan_membership_transactions (GameID,WorldID,TimeStamp,ClanGUID,CharacterID,TargetCharacterID,ClanMemberOperation,MemberNewAccessLevel) VALUES(" + hYs + "," + hYt + "," + string + "," + sFGUID2.getGUID() + "," + sFGUID.getObjectSpaceGUID() + "," + sFGUID3.getObjectSpaceGUID() + "," + n2 + "," + n3 + ")";
        this.pG(string2);
    }

    private void a(ipp ipp2) {
        SFGUID sFGUID = ipp2.jbw;
        int n2 = ipp2.emM;
        SFGUID sFGUID2 = ipp2.jbv;
        SFGUID sFGUID3 = ipp2.jbu;
        String string = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        String string2 = "Insert Into clan_politics_transactions (GameID,WorldID,TimeStamp,ThisClanGUID,OtherClanGUID,CharacterID,ClanPoliticType) VALUES(" + hYs + "," + hYt + "," + string + "," + sFGUID3.getGUID() + "," + sFGUID2.getGUID() + "," + sFGUID.getObjectSpaceGUID() + "," + n2 + ")";
        this.pG(string2);
    }

    private void a(ian ian2) {
        SFGUID sFGUID = ian2.bT;
        String string = "'" + eml.ic(ian2.dT) + "'";
        int n2 = ian2.ObjectType;
        SFGUID sFGUID2 = ian2.Ma;
        String string2 = "'" + ian2.ctn + "'";
        if (!ian2.iHZ) {
            String string3 = "Insert Into city_found_history(GameID,WorldID,ClanGUID,ClanName,ObjectGUID,ObjectName,ObjectType) Values(" + hYs + "," + hYt + "," + sFGUID2.getGUID() + "," + string2 + "," + sFGUID.getGUID() + "," + string + "," + n2 + ")";
            this.pG(string3);
            return;
        }
        int n3 = ian2.iHY;
        long l2 = ian2.ai;
        String string4 = "Insert Into clan_city_ownership_history(ChallengeID,GameID,WorldID,ChallengerClanGUID,ObjectGUID,ObjectName,ObjectType,ObjectStatus) Values(" + l2 + "," + hYs + "," + hYt + "," + sFGUID2.getGUID() + "," + sFGUID.getGUID() + "," + string + "," + n2 + "," + n3 + ")";
        this.pG(string4);
    }

    private void a(jjf jjf2) {
        SFGUID sFGUID = jjf2.jCU;
        int n2 = jjf2.dvk;
        String string = "'" + eml.ic(hsj.bvJ().getName(n2)) + "'";
        String string2 = "'" + eml.ic(lft.Jr(n2)) + "'";
        int n3 = jjf2.jCV;
        SFGUID sFGUID2 = jjf2.bT;
        String string3 = "'" + eml.ic(jjf2.dT) + "'";
        int n4 = jjf2.ObjectType;
        String string4 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        String string5 = "Insert Into clan_city_structure_history(GameID,WorldID,ClanGUID,ObjectGUID,ObjectName,ObjectType,ResourceName,DisplayName,Status,TimeStamp) Values(" + hYs + "," + hYt + "," + sFGUID.getGUID() + "," + sFGUID2.getGUID() + "," + string3 + "," + n4 + "," + string + "," + string2 + "," + n3 + "," + string4 + ")";
        this.pG(string5);
    }

    private void a(jib jib2) {
        String string;
        long l2 = jib2.ai;
        SFGUID sFGUID = jib2.Ma;
        String string2 = "'" + jib2.ctn + "'";
        int n2 = jib2.glw;
        if (!Filters$ChallengeStatusFilters.isValidOrdinal(n2)) {
            assert (false) : "Invalid Status:" + n2;
            return;
        }
        SFGUID sFGUID2 = jib2.kb;
        String string3 = "'" + eml.ic(jib2.fG) + "'";
        SFGUID sFGUID3 = jib2.jAM;
        String string4 = "'" + jib2.jAN + "'";
        SFGUID sFGUID4 = jib2.jAL;
        switch (Filters$ChallengeStatusFilters.getValueByOrdinal(n2)) {
            case Won: {
                String string5 = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
                int n3 = Filters$ChallengeStatusFilters.Lost.ordinal();
                string = "Update clan_challenge_history Set AttackerChallengeStatus=" + n2 + "," + "DefenderChallengeStatus=" + n3 + "," + "EndTimeStamp=" + string5 + " Where GameID=" + hYs + " And WorldID=" + hYt + " And AttackerClanGUID=" + sFGUID.getGUID() + " And AttackerClanName=" + string2 + " And DefenderClanGUID=" + sFGUID3.getGUID() + " And DefenderClanName=" + string4 + " And ObjectGUID=" + sFGUID2.getGUID() + " And ChallengeID=" + l2;
                break;
            }
            case Lost: {
                String string6 = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
                int n4 = Filters$ChallengeStatusFilters.Won.ordinal();
                string = "Update clan_challenge_history Set AttackerChallengeStatus=" + n2 + "," + "DefenderChallengeStatus=" + n4 + "," + "EndTimeStamp=" + string6 + " Where GameID=" + hYs + " And WorldID=" + hYt + " And AttackerClanGUID=" + sFGUID.getGUID() + " And AttackerClanName=" + string2 + " And DefenderClanGUID=" + sFGUID3.getGUID() + " And DefenderClanName=" + string4 + " And ObjectGUID=" + sFGUID2.getGUID() + " And ChallengeID=" + l2;
                break;
            }
            case TimeOut: 
            case PeaceTreaty: {
                String string7 = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
                int n5 = n2;
                string = "Update clan_challenge_history Set AttackerChallengeStatus=" + n2 + "," + "DefenderChallengeStatus=" + n5 + "," + "EndTimeStamp=" + string7 + " Where GameID=" + hYs + " And WorldID=" + hYt + " And AttackerClanGUID=" + sFGUID.getGUID() + " And AttackerClanName=" + string2 + " And DefenderClanGUID=" + sFGUID3.getGUID() + " And DefenderClanName=" + string4 + " And ObjectGUID=" + sFGUID2.getGUID() + " And ChallengeID=" + l2;
                break;
            }
            case Active: {
                int n6 = n2;
                String string8 = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
                string = "Insert into clan_challenge_history(ChallengeID,GameID,WorldID,AttackerClanGUID,AttackerClanName,DefenderClanGUID,DefenderClanName,ObjectGUID,ObjectName,CharacterID,AttackerChallengeStatus,DefenderChallengeStatus,TimeStamp) VALUES(" + l2 + "," + hYs + "," + hYt + "," + sFGUID.getGUID() + "," + string2 + "," + sFGUID3.getGUID() + "," + string4 + "," + sFGUID2.getGUID() + "," + string3 + "," + sFGUID4.getGUID() + "," + n2 + "," + n6 + "," + string8 + ")";
                break;
            }
            default: {
                return;
            }
        }
        this.pG(string);
    }

    private void pG(String string) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), jBk);
        bck2.dw("Darkfall");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            default: 
        }
        super.receiveMessage(sFMessageBase);
    }
}

