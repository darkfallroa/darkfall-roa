// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.Map;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class jio
extends esw {
    private static final int jAV = 0;
    private static final int jAW = 1;
    private static final int jAX = 2;
    private static final int jAY = 3;
    private static final int jAZ = 4;
    private static final int jBa = 5;
    private static final int jBb = 6;
    private static final int jBc = 7;
    private static final int jBd = 8;
    private static final int jBe = 9;
    private static final int jBf = 10;
    private static final int jBg = 11;
    private static final int jBh = 12;
    public static final int jBi = 13;
    public static final int jBj = 14;
    private static final SFGUID jBk = crh.dTO;
    private static final int hYs = hip.bba;
    private static final int hYt = hip.bbb;
    private boolean jBl = false;
    private jom jBm = null;
    private lyg jBn = null;
    private hhp jBo = null;

    @Override
    public void cleanUp() {
        if (this.jBm != null) {
            this.MessageDelegator.bv(this.jBm.getGUID());
        }
        if (this.jBn != null) {
            this.MessageDelegator.bv(this.jBn.getGUID());
        }
        if (this.jBo != null) {
            this.MessageDelegator.bv(this.jBo.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void initialize() {
        super.initialize();
        if (this.getGUID().getNodeID() == 102) {
            this.jBl = true;
            this.jBm = new jom();
            this.jBm.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.jBm);
            this.jBn = new lyg();
            this.jBn.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.jBn);
            this.jBo = new hhp();
            this.jBo.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(this.jBo);
            this.bQr();
            this.bQs();
            this.bQt();
            aok.a(this);
            this.bQu();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        if (!this.jBl) {
            return;
        }
        switch (sFMessageBase.caC()) {
            case 8713: {
                this.a((lgf)sFMessageBase);
                break;
            }
            case 3588: 
            case 3589: 
            case 3590: 
            case 3591: 
            case 3592: {
                this.jBn.a((df)sFMessageBase, jBk);
                break;
            }
            case 3585: 
            case 3586: 
            case 3587: 
            case 3600: 
            case 3601: 
            case 3602: 
            case 3603: {
                this.jBm.a((df)sFMessageBase);
                break;
            }
            case 3593: {
                this.jBo.a((bcg)sFMessageBase);
                break;
            }
            case 3604: {
                this.a((kfu)sFMessageBase);
                break;
            }
            case 3595: {
                this.a((apb)sFMessageBase);
                break;
            }
            case 3596: {
                this.a((eae)sFMessageBase);
                break;
            }
            case 3597: {
                this.a((ifr)sFMessageBase);
                break;
            }
            case 3598: {
                this.a((irn)sFMessageBase);
                break;
            }
            case 3599: {
                this.a((lua)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.j((ekn)sFMiddlewareMessage);
                break;
            }
            case 270: {
                dkh.c(5, "SFStatsModule", "receiveMiddlewareMessage() ERROR DELIVERING MESSAGE!");
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(lgf lgf2) {
        assert (this.jBl);
    }

    private void a(apb apb2) {
        String string;
        gkw gkw2 = apb2.aNo;
        SFVector3 sFVector3 = apb2.aCl;
        int n2 = apb2.kT.getObjectSpaceGUID();
        String string2 = "'" + eml.ic(hsj.bvK().getName(apb2.aNp)) + "'";
        String string3 = hip.ca(sFVector3);
        String string4 = string = string3 == null ? "'Invalid Position'" : "'" + string3 + "'";
        if (gkw2 != null) {
            String string5 = "'" + eml.ic(gkw2.getResourceName()) + "'";
            Timestamp timestamp = new Timestamp(this.MessageDelegator.aKo().getTimeInMillis());
            String string6 = "'" + timestamp + "'";
            float f2 = aok.v(gkw2.ResourceType, apb2.aNp);
            String string7 = "call updateCraftingOverviewTable(" + hYs + "," + hYt + "," + string6 + "," + n2 + "," + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "," + string5 + "," + gkw2.jW + "," + string2 + "," + string + "," + f2 + ")";
            this.f(string7, 9, "Darkfall");
        }
    }

    private void a(eae eae2) {
        bee bee2 = eae2.faO;
        if (bee2 == null) {
            return;
        }
        if (bee2.Ki() == null) {
            dkh.c(5, "SFStatsModule", "handleStatsEnchantingMessage() EAttrib.getEnchantmentIngredients() Are NULL");
            return;
        }
        boolean bl2 = eae2.faM;
        String string = "'" + eml.ic(eae2.faL) + "'";
        String string2 = "'" + eml.ic(eae2.faN) + "'";
        float f2 = eae2.Oa;
        String string3 = bl2 ? "'" + eml.ic(bee2.getEnchantmentName()) + "'" : "'Transmutation'";
        SFVector3 sFVector3 = eae2.aCl;
        int n2 = eae2.kT.getObjectSpaceGUID();
        int n3 = bee2.Ke();
        float f3 = bee2.Kf();
        String string4 = hip.ca(sFVector3);
        String string5 = string4 == null ? "'Invalid Position'" : "'" + string4 + "'";
        String string6 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        float f4 = aok.a(bee2.Ki(), f2);
        String string7 = "Call updateEnchantingTable(" + hYs + "," + hYt + "," + string6 + "," + n2 + "," + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "," + string + "," + string3 + "," + string2 + "," + n3 + "," + f3 + "," + f4 + "," + string5 + ")";
        this.f(string7, 10, "Darkfall");
    }

    private void a(ifr ifr2) {
        int n2 = ifr2.Ti;
        String string = "'" + eml.ic(hsj.bvJ().getName(n2)) + "'";
        SFVector3 sFVector3 = ifr2.aCl;
        int n3 = ifr2.kT.getObjectSpaceGUID();
        String string2 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        String string3 = hip.ca(sFVector3);
        String string4 = string3 == null ? "'Invalid Position'" : "'" + string3 + "'";
        String string5 = "Insert Into resource_summoning_log (GameID,WorldID,TimeStamp,CharacterID,PositionX,PositionY,PositionZ,ResourceName,IsSpawn,TileID) VALUES(" + hYs + "," + hYt + "," + string2 + "," + n3 + "," + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "," + string + "," + 1 + "," + string4 + ")";
        this.f(string5, 7, "Darkfall");
    }

    private void a(irn irn2) {
        int n2 = irn2.ResourceType;
        String string = "'" + eml.ic(hsj.bvJ().getName(n2)) + "'";
        SFVector3 sFVector3 = irn2.aCl;
        int n3 = irn2.kT.getObjectSpaceGUID();
        String string2 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        String string3 = hip.ca(sFVector3);
        String string4 = string3 == null ? "'Invalid Position'" : "'" + string3 + "'";
        String string5 = "Insert Into resource_summoning_log (GameID,WorldID,TimeStamp,CharacterID,PositionX,PositionY,PositionZ,ResourceName,IsSpawn,TileID) VALUES(" + hYs + "," + hYt + "," + string2 + "," + n3 + "," + sFVector3.x + "," + sFVector3.y + "," + sFVector3.z + "," + string + "," + 0 + "," + string4 + ")";
        this.f(string5, 7, "Darkfall");
    }

    private void a(lua lua2) {
        heu heu2 = lua2.luD;
        hbe[] hbeArray = heu2.aKO;
        if (hbeArray == null || hbeArray.length == 0) {
            dkh.c(5, "SFStatsModule", "handleStatsChatNotificationMessage() Chatparameters are 0");
            return;
        }
        SFGUID sFGUID = lua2.L;
        int n2 = heu2.Ap().ordinal();
        String string = "'" + eml.ic(hbeArray[0].h()) + "'";
        String string2 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        StringBuffer stringBuffer = new StringBuffer("");
        if (hbeArray.length == 1) {
            stringBuffer.append("''");
        } else {
            stringBuffer.append("'");
            for (int i2 = 1; i2 < hbeArray.length; ++i2) {
                if (i2 < hbeArray.length - 1) {
                    stringBuffer.append(eml.ic(hbeArray[i2].h()) + ":::");
                    continue;
                }
                stringBuffer.append(eml.ic(hbeArray[i2].h()) + "'");
            }
        }
        String string3 = "Insert Into clan_all_events (GameID,WorldID,ClanGUID,TimeStamp,EventType,MainParameter,Parameters) VALUES(" + hYs + "," + hYt + "," + sFGUID.getGUID() + "," + string2 + "," + n2 + "," + string + "," + stringBuffer.toString() + ")";
        this.f(string3, 8, "Darkfall");
    }

    private void a(kfu kfu2) {
        SFGUID sFGUID = kfu2.adm;
        String string = "'" + eml.ic(kfu2.dHB) + "'";
        SFVector3 sFVector3 = kfu2.dHD;
        float f2 = sFVector3.x;
        float f3 = sFVector3.y;
        float f4 = sFVector3.z;
        SFGUID sFGUID2 = kfu2.L;
        String string2 = "'" + kfu2.K + "'";
        SFGUID sFGUID3 = kfu2.deD;
        int n2 = sFGUID3.getObjectSpaceGUID();
        String string3 = "'" + new Timestamp(this.MessageDelegator.aKo().getTimeInMillis()) + "'";
        int n3 = kfu2.LZ;
        String string4 = "Insert Into clan_fortress_history (GameID,WorldID,ClanGUID,ClanName,FortressGUID,FortressName,CharacterID,PositionX,PositionY,PositionZ,Timestamp,Reason) VALUES(" + hYs + "," + hYt + "," + sFGUID2.getGUID() + "," + string2 + "," + sFGUID.getGUID() + "," + string + "," + n2 + "," + f2 + "," + f3 + "," + f4 + "," + string3 + "," + n3 + ")";
        this.f(string4, 11, "Darkfall");
    }

    private void j(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        if (hsy2 == null) {
            assert (false);
            return;
        }
        int n2 = ekn2.aDP().getErrorCode();
        int n3 = ekn2.getContext();
        String string = "Unknown";
        switch (n3) {
            case 0: {
                string = "Delete tiles query";
                break;
            }
            case 1: {
                string = "Insert tiles query";
                break;
            }
            case 2: {
                string = "Update challenges table query";
                break;
            }
            case 4: {
                string = "Insert Monsters Weight Factors query";
                break;
            }
            case 3: {
                string = "Delete Monsters Weight Factors query";
                break;
            }
            case 6: {
                string = "Insert Crafting Weight Factors query";
                break;
            }
            case 5: {
                string = "Delete Crafting Weight Factors query";
                break;
            }
            case 9: {
                string = "Update Crafting tables query";
                break;
            }
            case 10: {
                string = "Update Enchanting Tables query";
                break;
            }
            case 7: {
                string = "Update Resource Tables query";
                break;
            }
            case 8: {
                string = "Update Clan Events Table query";
                break;
            }
            case 11: {
                string = "Insert Clan Fortress Stat Message";
                break;
            }
            case 12: {
                string = "Recreate highscore entries Stat Message";
                break;
            }
            case 13: {
                string = "Update weight factors in destroyed resources table Stat Message";
                break;
            }
            case 14: {
                string = "Update players state table";
            }
        }
        if (n2 != 0) {
            dkh.c(5, "SFStatsModule", "handleMiddlewareSQLResultMessage() Query " + string + " failed!!!");
            assert (false);
        }
    }

    private void bQr() {
        String string = "Delete From tileids_names";
        this.f(string, 0, "Darkfall");
        int n2 = 0;
        StringBuffer stringBuffer = new StringBuffer("Values(");
        for (Map.Entry entry : hsj.bwC().entrySet()) {
            String string2 = "'" + (String)entry.getKey() + "'";
            String string3 = "'" + ((String)entry.getValue()).replace("'", "''") + "'";
            stringBuffer.append(string2 + "," + string3 + ")");
            if (++n2 >= hsj.bwC().size()) continue;
            stringBuffer.append(",(");
        }
        string = "Insert Into tileids_names(TileID,TileName)" + stringBuffer;
        this.f(string, 1, "Darkfall");
    }

    private void bQs() {
        String string = "'" + new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis()) + "'";
        String string2 = "Update clan_challenge_history Set AttackerChallengeStatus=" + Filters$ChallengeStatusFilters.TimeOut.ordinal() + ",DefenderChallengeStatus=" + Filters$ChallengeStatusFilters.TimeOut.ordinal() + ",EndTimeStamp=" + string + " Where GameID=" + hip.bba + " And WorldID=" + hip.bbb + " And (AttackerChallengeStatus=" + Filters$ChallengeStatusFilters.Active.ordinal() + " Or DefenderChallengeStatus=" + Filters$ChallengeStatusFilters.Active.ordinal() + ")";
        this.f(string2, 2, "Darkfall");
    }

    private void bQt() {
        String string = "Update login_character_state Set State=" + hip.idz + " Where GameID=" + hip.bba + " And  WorldID=" + hip.bbb;
        this.f(string, 14, "Darkfall");
    }

    private void bQu() {
        String string = "Call startHighscoreManagement(" + hip.bba + "," + hip.bbb + ")";
        this.f(string, 12, "Darkfall");
    }

    private void f(String string, int n2, String string2) {
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), jBk);
        bck2.dw(string2);
        bck2.dx(string);
        bck2.setContext(n2);
        this.MessageDelegator.b(bck2);
    }
}

