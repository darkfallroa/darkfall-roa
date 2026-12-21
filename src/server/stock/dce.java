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
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class dce
extends lrt {
    public dce(dzx dzx2) {
        super(dzx2);
    }

    @Override
    protected void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canChangeRank()) {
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

    @Override
    protected void d() {
        Element element;
        Element element2;
        Element element3;
        Element element4;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.RanksHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RanksHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element5 = this.Dv().b("Players", false);
        String[] stringArray = this.lsR.hKJ;
        SFGUID[] sFGUIDArray = this.lsR.hKH;
        int[] nArray = this.lsR.hKI;
        int[] nArray2 = this.lsR.hKK;
        int[] nArray3 = this.lsR.hKM;
        int[] nArray4 = this.lsR.hKL;
        boolean[] blArray = this.lsR.hKN;
        if (stringArray != null) {
            for (int i2 = 0; i2 < stringArray.length; ++i2) {
                element4 = this.Dv().b("Player", false);
                SFClanAccessLevelType[] sFClanAccessLevelTypeArray = this.Dv().d(sFGUIDArray[i2].getObjectSpaceGUID(), false);
                Element element6 = this.Dv().b(stringArray[i2], "FullName", false);
                Element element7 = this.Dv().b(String.valueOf(nArray2[i2]), "Alignment", false);
                Element object = this.Dv().b(igs.Cy(nArray3[i2]), "Gender", false);
                Element element8 = this.Dv().b(igs.Cq(nArray4[i2]), "Race", false);
                element3 = this.Dv().b("Rank", false);
                element2 = this.Dv().b(SFClanAccessLevelType.getValueByOrdinal(nArray[i2]).getAccessLevelName(), "RankName", false);
                element = this.Dv().b(String.valueOf(nArray[i2]), "RankIndex", false);
                element4.appendChild((Node)sFClanAccessLevelTypeArray);
                element4.appendChild(element6);
                element4.appendChild(element7);
                element4.appendChild(object);
                element4.appendChild(element8);
                element3.appendChild(element2);
                element3.appendChild(element);
                element4.appendChild(element3);
                if (blArray[i2]) {
                    element4.appendChild(this.Dv().b("Online", "State", false));
                } else {
                    element4.appendChild(this.Dv().b("Offline", "State", false));
                }
                element5.appendChild(element4);
            }
        }
        Element element9 = this.Dv().b("PostData", false);
        element9.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.RankManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element9);
        node.appendChild(element5);
        element4 = this.Dv().b("RanksNode", true);
        for (SFClanAccessLevelType sFClanAccessLevelType : SFClanAccessLevelType.Values) {
            boolean bl2;
            boolean bl3 = bl2 = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM) == SFClanAccessLevelType.SupremeGeneral;
            if (this.bMN().coM <= sFClanAccessLevelType.ordinal() && !bl2 || sFClanAccessLevelType == SFClanAccessLevelType.NoMember) continue;
            element3 = this.Dv().b("Rank", false);
            element2 = this.Dv().b(sFClanAccessLevelType.getAccessLevelName(), "RankName", false);
            element = this.Dv().b(String.valueOf(sFClanAccessLevelType.ordinal()), "RankIndex", false);
            element3.appendChild(element2);
            element3.appendChild(element);
            element4.appendChild(element3);
        }
        node.appendChild(element4);
    }
}

