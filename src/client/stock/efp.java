// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class efp
extends eem {
    private boolean abzi = false;
    private int abzj = SFClanAccessLevelType.NoMember.ordinal();

    public efp(ecf ecf2) {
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
            this.kjd();
            return;
        }
        this.abzi = true;
        this.abzj = this.klx().abnz;
        this.kjd();
    }

    @Override
    protected void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.abzj).canSeeRostersSection()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Integer n = SFDarkfallConfig.bqm(this.lft);
        if (n == null) {
            // empty if block
        }
        fbd fbd2 = (fbd)this.MessageDelegator.aap(13845, this.getGUID(), this.esz);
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
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[n];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                this.abwb = fbe2;
                if (fbe2.agpo == null || fbe2.agpo.length == 0) {
                    this.lfu = 0;
                    this.lfv = 0;
                    this.kls();
                    this.kjz();
                    return;
                }
                this.lfu = this.abwb.agpl.length;
                this.lfv = fbe2.agpk;
                this.kls();
                this.kjz();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                break;
            }
            case OPERATION_NEEDS_HIGHER_RANK: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
                break;
            }
            case TARGET_PLAYER_NOT_CLANMEMBER: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
                this.kjz();
            }
        }
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.RostersRosterHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RostersHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        String[] stringArray = this.abwb.agpo;
        SFGUID[] sFGUIDArray = this.abwb.agpl;
        int[] nArray = this.abwb.agpm;
        int[] nArray2 = this.abwb.agpp;
        int[] nArray3 = this.abwb.agps;
        int[] nArray4 = this.abwb.agpr;
        boolean[] blArray = this.abwb.agpt;
        Element element = this.kka().aal("Players", false);
        if (stringArray != null) {
            Element element2;
            for (int i = 0; i < sFGUIDArray.length; ++i) {
                element2 = this.kka().aal("Player", false);
                Element element3 = this.kka().aac(stringArray[i], "FullName", false);
                Element element4 = this.kka().aax(sFGUIDArray[i].getObjectSpaceGUID(), false);
                Element element5 = this.kka().aac(SFClanAccessLevelType.Values[nArray[i]].getAccessLevelName(), "RankName", false);
                Element element6 = this.kka().aac(String.valueOf(nArray[i]), "RankIndex", false);
                Element element7 = this.kka().aac(SFDarkfallConstants.aal(nArray4[i]), "Race", false);
                Element element8 = this.kka().aac(SFDarkfallConstants.aau(nArray3[i]), "Gender", false);
                Element element9 = this.kka().aac(String.valueOf(nArray2[i]), "Alignment", false);
                element2.appendChild(element3);
                element2.appendChild(element4);
                element2.appendChild(element5);
                element2.appendChild(element6);
                element2.appendChild(element7);
                element2.appendChild(element8);
                element2.appendChild(element9);
                if (this.abzi) {
                    if (blArray[i]) {
                        element2.appendChild(this.kka().aac("Online", "State", false));
                        element2.appendChild(this.kka().aac(String.valueOf(SFDarkfallConfig.bpjq), "StateIndex", false));
                    } else {
                        element2.appendChild(this.kka().aac("Offline", "State", false));
                        element2.appendChild(this.kka().aac(String.valueOf(SFDarkfallConfig.bpjs), "StateIndex", false));
                    }
                }
                element.appendChild(element2);
            }
            node.appendChild(element);
            if (!this.abzi) {
                Element element10 = this.kka().aal("GridHiddenColumns", false);
                element2 = this.kka().aac("", "GridHiddenColumn", false);
                element2.setAttribute("Index".toLowerCase(), "State");
                element10.appendChild(element2);
                node.appendChild(element10);
            }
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
        this.MessageDelegator.aoi(this.getGUID());
    }
}

