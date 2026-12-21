// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class aef
extends lrt {
    private boolean amY = false;
    private int amZ = SFClanAccessLevelType.NoMember.ordinal();

    public aef(dzx dzx2) {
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
            this.c();
            return;
        }
        this.amY = true;
        this.amZ = this.bMN().coM;
        this.c();
    }

    @Override
    protected void c() {
        if (!SFClanAccessLevelType.getValueByOrdinal(this.amZ).canSeeRostersSection()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        Integer n2 = hip.lE(this.tO);
        if (n2 == null) {
            // empty if block
        }
        hqe hqe2 = (hqe)this.MessageDelegator.a(13845, this.getGUID(), this.L);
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
        SFClanOperationsResult sFClanOperationsResult = SFClanOperationsResult.Values[n2];
        switch (sFClanOperationsResult) {
            case OPERATION_SUCCESSFULL: {
                this.lsR = gwe2;
                if (gwe2.hKJ == null || gwe2.hKJ.length == 0) {
                    this.tP = 0;
                    this.tQ = 0;
                    this.d();
                    this.Dt();
                    return;
                }
                this.tP = this.lsR.hKH.length;
                this.tQ = gwe2.hKG;
                this.d();
                this.Dt();
                break;
            }
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                break;
            }
            case OPERATION_NEEDS_HIGHER_RANK: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_NEEDS_HIGHER_RANK, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                break;
            }
            case TARGET_PLAYER_NOT_CLANMEMBER: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_NOT_CLANMEMBER, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]));
                this.Dt();
            }
        }
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.RostersRosterHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.RostersHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        String[] stringArray = this.lsR.hKJ;
        SFGUID[] sFGUIDArray = this.lsR.hKH;
        int[] nArray = this.lsR.hKI;
        int[] nArray2 = this.lsR.hKK;
        int[] nArray3 = this.lsR.hKM;
        int[] nArray4 = this.lsR.hKL;
        boolean[] blArray = this.lsR.hKN;
        Element element = this.Dv().b("Players", false);
        if (stringArray != null) {
            Element element2;
            for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
                element2 = this.Dv().b("Player", false);
                Element element3 = this.Dv().b(stringArray[i2], "FullName", false);
                Element element4 = this.Dv().d(sFGUIDArray[i2].getObjectSpaceGUID(), false);
                Element element5 = this.Dv().b(SFClanAccessLevelType.Values[nArray[i2]].getAccessLevelName(), "RankName", false);
                Element element6 = this.Dv().b(String.valueOf(nArray[i2]), "RankIndex", false);
                Element element7 = this.Dv().b(igs.Cq(nArray4[i2]), "Race", false);
                Element element8 = this.Dv().b(igs.Cy(nArray3[i2]), "Gender", false);
                Element element9 = this.Dv().b(String.valueOf(nArray2[i2]), "Alignment", false);
                element2.appendChild(element3);
                element2.appendChild(element4);
                element2.appendChild(element5);
                element2.appendChild(element6);
                element2.appendChild(element7);
                element2.appendChild(element8);
                element2.appendChild(element9);
                if (this.amY) {
                    if (blArray[i2]) {
                        element2.appendChild(this.Dv().b("Online", "State", false));
                        element2.appendChild(this.Dv().b(String.valueOf(hip.idx), "StateIndex", false));
                    } else {
                        element2.appendChild(this.Dv().b("Offline", "State", false));
                        element2.appendChild(this.Dv().b(String.valueOf(hip.idz), "StateIndex", false));
                    }
                }
                element.appendChild(element2);
            }
            node.appendChild(element);
            if (!this.amY) {
                Element element10 = this.Dv().b("GridHiddenColumns", false);
                element2 = this.Dv().b("", "GridHiddenColumn", false);
                element2.setAttribute("Index".toLowerCase(), "State");
                element10.appendChild(element2);
                node.appendChild(element10);
            }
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
        this.MessageDelegator.bv(this.getGUID());
    }
}

