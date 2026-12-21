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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ecj
extends eca {
    private SFGUID[] abox = null;
    private int[] aboy = null;
    private Map aboz = ner.rzk();

    public ecj(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.kly().auz();
        if (sFGUID == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (this.klx().abny == null || !this.klx().abny.equals(sFGUID)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canHandleRecruits()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        int[] nArray = this.kly().klz();
        String[] stringArray = this.kly().kko();
        int[] nArray2 = this.kly().kkq();
        if (nArray2 == null || nArray2.length == 0 || nArray == null || nArray.length == 0 || stringArray == null || stringArray.length == 0 || nArray2.length != stringArray.length || stringArray.length != nArray.length) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID[] sFGUIDArray = new SFGUID[nArray2.length];
        for (int i = 0; i < nArray2.length; ++i) {
            this.aboz.put(nArray2[i], stringArray[i]);
            sFGUIDArray[i] = net.dwn(nArray2[i]);
        }
        fat fat2 = (fat)this.MessageDelegator.aap(13834, this.getGUID(), this.klx().abny);
        fat2.aglw = this.klx().abob.kle();
        fat2.abyi = sFGUIDArray;
        fat2.aboo = nArray;
        this.MessageDelegator.abd(fat2);
    }

    private void aab(fau fau2) {
        int n;
        int n2 = fau2.gqi;
        if (!SFClanOperationsResult.isValidOrdinal(n2)) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.kjz();
            return;
        }
        if (n2 == SFClanOperationsResult.OPERATION_UNSUCCESSFULL.ordinal()) {
            if (fau2.agoz == SFClanOperationsResult.REQUESTING_PLAYER_NOT_CLANMEMBER.ordinal()) {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                return;
            }
            if (fau2.agoz == SFClanOperationsResult.OPERATION_NEEDS_HIGHER_RANK.ordinal()) {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                return;
            }
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.kjz();
            return;
        }
        this.abox = fau2.agoy;
        this.aboy = fau2.aboy;
        if (this.abox == null || this.aboy == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]));
            this.kjz();
            return;
        }
        ArrayList arrayList = ner.rzj();
        ArrayList arrayList2 = ner.rzj();
        ArrayList arrayList3 = ner.rzj();
        block6: for (n = 0; n < this.aboy.length; ++n) {
            int n3 = this.aboy[n];
            SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.getValueByOrdinal(n3);
            int n4 = this.abox[n].getObjectSpaceGUID();
            switch (sFClanOperationsResult) {
                case PLAYER_APPLICATION_ACCEPTED: {
                    arrayList.add(n4);
                    continue block6;
                }
                case TARGET_PLAYER_BANNED: {
                    arrayList2.add(n4);
                }
                case PLAYER_APPLICATION_REJECTED: {
                    arrayList3.add(n4);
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
            this.abq(arrayList3);
        }
        if (arrayList.size() > 0) {
            this.abr(arrayList);
        }
        for (n = 0; n < arrayList2.size(); ++n) {
            this.aut((Integer)arrayList2.get(n));
        }
        this.kmw();
        this.kjz();
    }

    private void aut(int n) {
        String string = "Insert into clan_banned_list(GameID,WorldID,ClanGUID,CharacterID) Values(" + SFDarkfallConfig.abkw + "," + SFDarkfallConfig.abkx + "," + this.klx().abny.getGUID() + "," + n + ")";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void abq(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); ++i) {
            stringBuffer.append(list.get(i));
            if (i >= list.size() - 1) continue;
            stringBuffer.append(",");
        }
        String string = "Delete from clan_application_list Where ClanGUID=" + this.klx().abny.getGUID() + " and   CharacterID In (" + String.valueOf(stringBuffer) + ")  and   WorldID=" + SFDarkfallConfig.abkx + " and   GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void abr(List list) {
        StringBuffer stringBuffer = new StringBuffer();
        for (int i = 0; i < list.size(); ++i) {
            stringBuffer.append(list.get(i));
            if (i >= list.size() - 1) continue;
            stringBuffer.append(",");
        }
        String string = "Delete from clan_application_list Where CharacterID In (" + String.valueOf(stringBuffer) + ")  and   WorldID=" + SFDarkfallConfig.abkx + " and   GameID=" + SFDarkfallConfig.abkw;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall");
        mam2.blh(string);
        mam2.dmf(SFClanMemberOperations.ApplicationRejected.ordinal());
        this.MessageDelegator.aab(mam2);
    }

    private void kmw() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (int i = 0; i < this.aboy.length; ++i) {
            int n = this.aboy[i];
            int n2 = this.abox[i].getObjectSpaceGUID();
            String string = (String)this.aboz.get(n2);
            SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.values()[n];
            String string2 = switch (sFClanOperationsResult) {
                case SFClanOperationsResult.PLAYER_APPLICATION_ACCEPTED -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_ACCEPTED, string);
                case SFClanOperationsResult.TARGET_PLAYER_BANNED -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IS_BANNED, string);
                case SFClanOperationsResult.PLAYER_APPLICATION_REJECTED -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_REJECTED, string);
                case SFClanOperationsResult.TARGET_PLAYER_ALREADY_MEMBER -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_ALREADY_MEMBER, string);
                case SFClanOperationsResult.PLAYER_APPLICATION_ALREADY_HANDLED -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_APPLICATION_ALREADY_HANDLED, string);
                case SFClanOperationsResult.PLAYER_ALREADY_HAS_CLAN -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_HAS_CLAN, string);
                case SFClanOperationsResult.PLAYER_ALREADY_BANNED -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_ALREADY_BANNED, string);
                case SFClanOperationsResult.INVALID_OPERATION -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_OPERATION, new String[0]);
                case SFClanOperationsResult.TARGET_PLAYER_IN_KILL_ON_SIGHT_LIST -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_IN_KOS_LIST, string);
                default -> SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_ERROR, new String[0]);
            };
            Element element2 = this.kka().aal("Result", false);
            element2.appendChild(this.kka().aac(string2, "Message", false));
            element.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                this.kka().aab(this.kkb(), Boolean.FALSE, gxy.cuf(gxy2.lpa()));
                this.kjz();
                break;
            }
            case 13835: {
                this.aab((fau)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abox = null;
        this.aboy = null;
        this.aboz = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

