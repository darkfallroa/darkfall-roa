// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.util.SFGUID;

public class hf
extends dnx {
    public hf(dzx dzx2) {
        super(dzx2);
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.HoldingsMembersForMayorHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.HoldingsMembersForMayorHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Players", false);
        String[] stringArray = this.lsR.hKJ;
        SFGUID[] sFGUIDArray = this.lsR.hKH;
        int[] nArray = this.lsR.hKI;
        int[] nArray2 = this.lsR.hKK;
        int[] nArray3 = this.lsR.hKM;
        int[] nArray4 = this.lsR.hKL;
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                Element element3 = this.Dv().b("Player", false);
                Element element4 = this.Dv().d(sFGUIDArray[i2].getObjectSpaceGUID(), false);
                Element element5 = this.Dv().b(stringArray[i2], "FullName", false);
                Element element6 = this.Dv().b(SFClanAccessLevelType.getValueByOrdinal(nArray[i2]).name(), "RankName", false);
                Element element7 = this.Dv().b(String.valueOf(nArray2[i2]), "Alignment", false);
                Element element8 = this.Dv().b(igs.Cy(nArray3[i2]), "Gender", false);
                Element element9 = this.Dv().b(igs.Cq(nArray4[i2]), "Race", false);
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

