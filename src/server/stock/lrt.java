// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class lrt
extends mh {
    protected gwe lsR = null;

    public lrt(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeMembers()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        Integer n2 = hip.lE(this.tO);
        if (n2 == null) {
            // empty if block
        }
        hqe hqe2 = (hqe)this.MessageDelegator.a(13845, this.getGUID(), this.bMN().eKK);
        hqe2.Uk = this.bMN().eNN.EC();
        hqe2.iuI = this.tM;
        hqe2.SU = this.tK;
        hqe2.hBp = this.tN != null && !this.tN.trim().equals("") ? this.tN : "desc";
        hqe2.hBq = n2 != null ? n2.intValue() : SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal();
        hqe2.SV = 20;
        this.MessageDelegator.w(hqe2);
    }

    private void b(gwe gwe2) {
        int n2 = gwe2.cvJ;
        if (!SFClanOperationsResult.isValidOrdinal(n2)) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
            this.Dt();
            return;
        }
        this.lsR = gwe2;
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[gwe2.cvJ];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                if (gwe2.hKJ == null || gwe2.hKJ.length == 0) {
                    this.d();
                    this.Dt();
                    return;
                }
                this.tP = gwe2.hKJ.length;
                this.tQ = gwe2.hKG;
                this.d();
                this.Dt();
                break;
            }
            case INVALID_ACCESS_LEVEL: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                return;
            }
        }
    }

    @Override
    protected void d() {
        Element element;
        Element element2;
        boolean bl2 = false;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.Members.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.Members.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element3 = this.Dv().b("Players", true);
        String[] stringArray = this.lsR.hKJ;
        SFGUID[] sFGUIDArray = this.lsR.hKH;
        int[] nArray = this.lsR.hKI;
        int[] nArray2 = this.lsR.hKK;
        int[] nArray3 = this.lsR.hKM;
        int[] nArray4 = this.lsR.hKL;
        boolean[] blArray = this.lsR.hKN;
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                element2 = this.Dv().b("Player", false);
                element = this.Dv().d(sFGUIDArray[i2].getObjectSpaceGUID(), false);
                Element element4 = this.Dv().b(stringArray[i2], "FullName", false);
                Element element5 = this.Dv().b(SFClanAccessLevelType.getValueByOrdinal(nArray[i2]).getAccessLevelName(), "RankName", false);
                Element element6 = this.Dv().b(String.valueOf(nArray2[i2]), "Alignment", false);
                Element element7 = this.Dv().b(igs.Cy(nArray3[i2]), "Gender", false);
                Element element8 = this.Dv().b(igs.Cq(nArray4[i2]), "Race", false);
                element2.appendChild(element);
                element2.appendChild(element4);
                element2.appendChild(element5);
                element2.appendChild(element6);
                element2.appendChild(element7);
                element2.appendChild(element8);
                if (blArray[i2]) {
                    element2.appendChild(this.Dv().b("Online", "State", false));
                } else {
                    element2.appendChild(this.Dv().b("Offline", "State", false));
                }
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
                boolean bl3 = sFClanAccessLevelType.canPerformMemberOperation();
                if (this.bMN().coM > nArray[i2] && bl3 && sFGUIDArray[i2].getGUID() != this.bMN().eNN.EC().getGUID()) {
                    Element element9 = this.Dv().b("MemberActions", false);
                    Element element10 = this.Dv().b("MemberAction", false);
                    element9.appendChild(element10);
                    element10.appendChild(this.Dv().b(SFClanMemberOperations.MemberBan.getName(), "MemberActionName", false));
                    element10.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberBan.ordinal()), "MemberActionIndex", false));
                    element2.appendChild(element9);
                    Element element11 = this.Dv().b("MemberAction", false);
                    element11.appendChild(this.Dv().b(SFClanMemberOperations.MemberKick.getName(), "MemberActionName", false));
                    element11.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberKick.ordinal()), "MemberActionIndex", false));
                    element9.appendChild(element11);
                    element2.appendChild(element9);
                    bl2 = true;
                }
                element3.appendChild(element2);
            }
        }
        node.appendChild(element3);
        Element element12 = this.Dv().b("PostData", false);
        element12.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.MemberManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element12);
        if (!bl2) {
            element2 = this.Dv().b("GridHiddenColumns", false);
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "MemberActions");
            element2.appendChild(element);
            node.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13846: {
                this.b((gwe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.lsR = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

