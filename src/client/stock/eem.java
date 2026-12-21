// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class eem
extends ecb {
    protected fbe abwb = null;

    public eem(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeMembers()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Integer n = SFDarkfallConfig.bqm(this.lft);
        if (n == null) {
            // empty if block
        }
        fbd fbd2 = (fbd)this.MessageDelegator.aap(13845, this.getGUID(), this.klx().abny);
        fbd2.dqd = this.klx().abob.kle();
        fbd2.agpi = this.aayr;
        fbd2.afxe = this.lfq;
        fbd2.ablp = this.lfs != null && !this.lfs.trim().equals("") ? this.lfs : "desc";
        fbd2.aggz = n != null ? n.intValue() : SFDarkfallConfig$SortSearchBy.PLAYER_NAME.ordinal();
        fbd2.afxf = 20;
        this.MessageDelegator.abd(fbd2);
    }

    private void aab(fbe fbe2) {
        int n = fbe2.aglz;
        if (!SFClanOperationsResult.isValidOrdinal(n)) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_UNKNOWN_REQUEST, new String[0]));
            this.kjz();
            return;
        }
        this.abwb = fbe2;
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[fbe2.aglz];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                if (fbe2.agpo == null || fbe2.agpo.length == 0) {
                    this.kls();
                    this.kjz();
                    return;
                }
                this.lfu = fbe2.agpo.length;
                this.lfv = fbe2.agpk;
                this.kls();
                this.kjz();
                break;
            }
            case INVALID_ACCESS_LEVEL: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                return;
            }
        }
    }

    @Override
    protected void kls() {
        Element element;
        Element element2;
        boolean bl = false;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.Members.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.Members.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element3 = this.kka().aal("Players", true);
        String[] stringArray = this.abwb.agpo;
        SFGUID[] sFGUIDArray = this.abwb.agpl;
        int[] nArray = this.abwb.agpm;
        int[] nArray2 = this.abwb.agpp;
        int[] nArray3 = this.abwb.agps;
        int[] nArray4 = this.abwb.agpr;
        boolean[] blArray = this.abwb.agpt;
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                element2 = this.kka().aal("Player", false);
                element = this.kka().aax(sFGUIDArray[i].getObjectSpaceGUID(), false);
                Element element4 = this.kka().aac(stringArray[i], "FullName", false);
                Element element5 = this.kka().aac(SFClanAccessLevelType.getValueByOrdinal(nArray[i]).getAccessLevelName(), "RankName", false);
                Element element6 = this.kka().aac(String.valueOf(nArray2[i]), "Alignment", false);
                Element element7 = this.kka().aac(SFDarkfallConstants.aau(nArray3[i]), "Gender", false);
                Element element8 = this.kka().aac(SFDarkfallConstants.aal(nArray4[i]), "Race", false);
                element2.appendChild(element);
                element2.appendChild(element4);
                element2.appendChild(element5);
                element2.appendChild(element6);
                element2.appendChild(element7);
                element2.appendChild(element8);
                if (blArray[i]) {
                    element2.appendChild(this.kka().aac("Online", "State", false));
                } else {
                    element2.appendChild(this.kka().aac("Offline", "State", false));
                }
                SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
                boolean bl2 = sFClanAccessLevelType.canPerformMemberOperation();
                if (this.klx().abnz > nArray[i] && bl2 && sFGUIDArray[i].getGUID() != this.klx().abob.kle().getGUID()) {
                    Element element9 = this.kka().aal("MemberActions", false);
                    Element element10 = this.kka().aal("MemberAction", false);
                    element9.appendChild(element10);
                    element10.appendChild(this.kka().aac(SFClanMemberOperations.MemberBan.getName(), "MemberActionName", false));
                    element10.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberBan.ordinal()), "MemberActionIndex", false));
                    element2.appendChild(element9);
                    Element element11 = this.kka().aal("MemberAction", false);
                    element11.appendChild(this.kka().aac(SFClanMemberOperations.MemberKick.getName(), "MemberActionName", false));
                    element11.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberKick.ordinal()), "MemberActionIndex", false));
                    element9.appendChild(element11);
                    element2.appendChild(element9);
                    bl = true;
                }
                element3.appendChild(element2);
            }
        }
        node.appendChild(element3);
        Element element12 = this.kka().aal("PostData", false);
        element12.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.MemberManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element12);
        if (!bl) {
            element2 = this.kka().aal("GridHiddenColumns", false);
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "MemberActions");
            element2.appendChild(element);
            node.appendChild(element2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 13846: {
                this.aab((fbe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.abwb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

