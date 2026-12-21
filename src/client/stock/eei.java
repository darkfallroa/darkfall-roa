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
import spenefett.util.SFGUID;

public class eei
extends egc {
    public eei(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.HoldingsMembersForMayorHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.HoldingsMembersForMayorHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Players", false);
        String[] stringArray = this.abwb.agpo;
        SFGUID[] sFGUIDArray = this.abwb.agpl;
        int[] nArray = this.abwb.agpm;
        int[] nArray2 = this.abwb.agpp;
        int[] nArray3 = this.abwb.agps;
        int[] nArray4 = this.abwb.agpr;
        if (stringArray != null) {
            for (int i = 0; i < stringArray.length; ++i) {
                Element element3 = this.kka().aal("Player", false);
                Element element4 = this.kka().aax(sFGUIDArray[i].getObjectSpaceGUID(), false);
                Element element5 = this.kka().aac(stringArray[i], "FullName", false);
                Element element6 = this.kka().aac(SFClanAccessLevelType.getValueByOrdinal(nArray[i]).name(), "RankName", false);
                Element element7 = this.kka().aac(String.valueOf(nArray2[i]), "Alignment", false);
                Element element8 = this.kka().aac(SFDarkfallConstants.aau(nArray3[i]), "Gender", false);
                Element element9 = this.kka().aac(SFDarkfallConstants.aal(nArray4[i]), "Race", false);
                element3.appendChild(element4);
                element3.appendChild(element5);
                element3.appendChild(element6);
                element3.appendChild(element7);
                element3.appendChild(element8);
                element3.appendChild(element9);
                element2.appendChild(element3);
            }
        }
        node.appendChild(element2);
    }
}

