// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class efg
extends eem {
    public efg(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kjd() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canChangeRank()) {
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

    @Override
    protected void kls() {
        Element element;
        Element element2;
        Element element3;
        Element element4;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.RanksHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RanksHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element5 = this.kka().aal("Players", false);
        String[] stringArray = this.abwb.agpo;
        SFGUID[] sFGUIDArray = this.abwb.agpl;
        int[] nArray = this.abwb.agpm;
        int[] nArray2 = this.abwb.agpp;
        int[] nArray3 = this.abwb.agps;
        int[] nArray4 = this.abwb.agpr;
        boolean[] blArray = this.abwb.agpt;
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                element4 = this.kka().aal("Player", false);
                SFClanAccessLevelType[] sFClanAccessLevelTypeArray = this.kka().aax(sFGUIDArray[i].getObjectSpaceGUID(), false);
                Element element6 = this.kka().aac(stringArray[i], "FullName", false);
                Element element7 = this.kka().aac(String.valueOf(nArray2[i]), "Alignment", false);
                Element object = this.kka().aac(SFDarkfallConstants.aau(nArray3[i]), "Gender", false);
                Element element8 = this.kka().aac(SFDarkfallConstants.aal(nArray4[i]), "Race", false);
                element3 = this.kka().aal("Rank", false);
                element2 = this.kka().aac(SFClanAccessLevelType.getValueByOrdinal(nArray[i]).getAccessLevelName(), "RankName", false);
                element = this.kka().aac(String.valueOf(nArray[i]), "RankIndex", false);
                element4.appendChild((Node)sFClanAccessLevelTypeArray);
                element4.appendChild(element6);
                element4.appendChild(element7);
                element4.appendChild(object);
                element4.appendChild(element8);
                element3.appendChild(element2);
                element3.appendChild(element);
                element4.appendChild(element3);
                if (blArray[i]) {
                    element4.appendChild(this.kka().aac("Online", "State", false));
                } else {
                    element4.appendChild(this.kka().aac("Offline", "State", false));
                }
                element5.appendChild(element4);
            }
        }
        Element element9 = this.kka().aal("PostData", false);
        element9.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.RankManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element9);
        node.appendChild(element5);
        element4 = this.kka().aal("RanksNode", true);
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            boolean bl;
            boolean bl2 = bl = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz) == SFClanAccessLevelType.SupremeGeneral;
            if (this.klx().abnz <= sFClanAccessLevelType.ordinal() && !bl || sFClanAccessLevelType == SFClanAccessLevelType.NoMember) continue;
            element3 = this.kka().aal("Rank", false);
            element2 = this.kka().aac(sFClanAccessLevelType.getAccessLevelName(), "RankName", false);
            element = this.kka().aac(String.valueOf(sFClanAccessLevelType.ordinal()), "RankIndex", false);
            element3.appendChild(element2);
            element3.appendChild(element);
            element4.appendChild(element3);
        }
        node.appendChild(element4);
    }
}

