// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Element;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class lat
extends kob {
    private SFGUID[] kTh = null;
    private int[] kTi = null;
    private Map dQU = kvs.cgz();

    public lat(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMO().nu();
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (this.bMN().eKK == null || !this.bMN().eKK.equals(sFGUID)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canHandleRecruits()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        int[] nArray = this.bMO().bJK();
        String[] stringArray = this.bMO().bxM();
        int[] nArray2 = this.bMO().bxO();
        if (nArray2 == null || nArray2.length == 0 || nArray == null || nArray.length == 0 || stringArray == null || stringArray.length == 0 || nArray2.length != stringArray.length || stringArray.length != nArray.length) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[nArray2.length];
        for (int i2 = 0; i2 < nArray2.length; ++i2) {
            this.dQU.put(nArray2[i2], stringArray[i2]);
            sFGUIDArray[i2] = bvd.jH(nArray2[i2]);
        }
        lti lti2 = (lti)this.MessageDelegator.a(13834, this.getGUID(), this.bMN().eKK);
        lti2.kc = this.bMN().eNN.EC();
        lti2.bwF = sFGUIDArray;
        lti2.jhk = nArray;
        this.MessageDelegator.w(lti2);
    }

    private void b(lgz lgz2) {
        int n2;
        int n3 = lgz2.dMu;
        if (!SFClanOperationsResult.isValidOrdinal(n3)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.Dt();
            return;
        }
        if (n3 == SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()) {
            if (lgz2.LZ == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                return;
            }
            if (lgz2.LZ == SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()) {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                return;
            }
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.Dt();
            return;
        }
        this.kTh = lgz2.liM;
        this.kTi = lgz2.kTi;
        if (this.kTh == null || this.kTi == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.Dt();
            return;
        }
        ArrayList arrayList = kvs.cgy();
        ArrayList arrayList2 = kvs.cgy();
        ArrayList arrayList3 = kvs.cgy();
        block6: for (n2 = 0; n2 < this.kTi.length; ++n2) {
            int n4 = this.kTi[n2];
            SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(n4);
            int n5 = this.kTh[n2].getObjectSpaceGUID();
            switch (sFClanOperationsResult) {
                case PLAYER_APPLICATION_ACCEPTED: {
                    arrayList.add(n5);
                    continue block6;
                }
                case TARGET_PLAYER_BANNED: {
                    arrayList2.add(n5);
                }
                case PLAYER_APPLICATION_REJECTED: {
                    arrayList3.add(n5);
                    continue block6;
                }
                case TARGET_PLAYER_ALREADY_MEMBER: 
                case PLAYER_APPLICATION_ALREADY_HANDLED: 
                case PLAYER_ALREADY_HAS_CLAN: 
                case PLAYER_ALREADY_BANNED: 
                case INVALID_OPERATION: 
                case TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST: {
                    continue block6;
                }
            }
        }
        if (arrayList3.size() > 0) {
            this.bm(arrayList3);
        }
        if (arrayList.size() > 0) {
            this.bn(arrayList);
        }
        for (n2 = 0; n2 < arrayList2.size(); ++n2) {
            this.IJ((Integer)arrayList2.get(n2));
        }
        this.gU();
        this.Dt();
    }

    private void IJ(int n2) {
        String string = "Insert into clan_banned_list(GameID,WorldID,ClanGUID,CharacterID) Values(" + hip.bba + "," + hip.bbb + "," + this.bMN().eKK.getGUID() + "," + n2 + ")";
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        bck2.setContext(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.b(bck2);
    }

    private void bm(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            stringBuffer.append(list.get(i2));
            if (i2 >= list.size() - 1) continue;
            stringBuffer.append(",");
        }
        String string = "Delete from clan_application_list Where ClanGUID=" + this.bMN().eKK.getGUID() + " and   CharacterID In (" + stringBuffer + ") " + " and   WorldID=" + hip.bbb + " and   GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        bck2.setContext(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.b(bck2);
    }

    private void bn(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i2 = 0; i2 < list.size(); ++i2) {
            stringBuffer.append(list.get(i2));
            if (i2 >= list.size() - 1) continue;
            stringBuffer.append(",");
        }
        String string = "Delete from clan_application_list Where CharacterID In (" + stringBuffer + ") " + " and   WorldID=" + hip.bbb + " and   GameID=" + hip.bba;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall");
        bck2.dx(string);
        bck2.setContext(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.b(bck2);
    }

    private void gU() {
        this.Dv().bi(this.Dw());
        Element element = this.Dv().b("ResultNode", true);
        for (int i2 = 0; i2 < this.kTi.length; ++i2) {
            String string;
            int n2 = this.kTi[i2];
            int n3 = this.kTh[i2].getObjectSpaceGUID();
            String string2 = (String)this.dQU.get(n3);
            SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.values()[n2];
            switch (sFClanOperationsResult) {
                case PLAYER_APPLICATION_ACCEPTED: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_ACCEPTED, string2);
                    break;
                }
                case TARGET_PLAYER_BANNED: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED, string2);
                    break;
                }
                case PLAYER_APPLICATION_REJECTED: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_REJECTED, string2);
                    break;
                }
                case TARGET_PLAYER_ALREADY_MEMBER: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_MEMBER, string2);
                    break;
                }
                case PLAYER_APPLICATION_ALREADY_HANDLED: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED, string2);
                    break;
                }
                case PLAYER_ALREADY_HAS_CLAN: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_HAS_CLAN, string2);
                    break;
                }
                case PLAYER_ALREADY_BANNED: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_BANNED, string2);
                    break;
                }
                case INVALID_OPERATION: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]);
                    break;
                }
                case TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_KOS_LIST, string2);
                    break;
                }
                default: {
                    string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]);
                }
            }
            Element element2 = this.Dv().b("Result", false);
            element2.appendChild(this.Dv().b(string, "Message", false));
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                this.Dv().a(this.Dw(), Boolean.FALSE, lpv.LD(lpv2.bkN()));
                this.Dt();
                break;
            }
            case 13835: {
                this.b((lgz)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.kTh = null;
        this.kTi = null;
        this.dQU = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

