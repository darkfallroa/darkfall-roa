// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class fwy
extends mh {
    private int gXI = 0;
    private List gXJ = kvs.cgy();
    private boolean gXK = false;

    public fwy(dzx dzx2) {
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

    private void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canSeeCityPopulation()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        SFGUID sFGUID = this.bMO().el();
        if (sFGUID == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        uq uq2 = (uq)this.MessageDelegator.a(18718, this.getGUID(), sFGUID);
        uq2.SR = this.bMN().eNN.EC();
        uq2.ST = this.bMN().coM;
        uq2.SS = this.bMN().eKK;
        uq2.SU = this.tK;
        uq2.SV = 20;
        this.MessageDelegator.w(uq2);
    }

    private void a(ixc ixc2) {
        int n2 = ixc2.cW;
        switch (n2) {
            case 0: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
                this.Dt();
                return;
            }
            case 1: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
                return;
            }
        }
        SFGUID[] sFGUIDArray = ixc2.kd;
        this.tP = 0;
        this.tQ = 0;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        this.tP = sFGUIDArray.length;
        this.tQ = ixc2.jkN;
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUIDArray[i2]);
            this.MessageDelegator.w(gmi2);
            ++this.gXI;
        }
    }

    private void a(aem aem2) {
        --this.gXI;
        this.gXJ.add(aem2);
        if (this.gXI == 0) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        String string = this.gXK ? SFWebGateClanRequest.CityPopulationHarvester.getName() : SFWebGateClanRequest.HoldingsCityPopulationHarvester.getName();
        Document document = (Document)fin.gdy.get(string);
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + string;
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        this.aXK();
    }

    private void aXK() {
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (int i2 = 0; i2 < this.gXJ.size(); ++i2) {
            Element element2 = this.Dv().b("Player", false);
            aem aem2 = (aem)this.gXJ.get(i2);
            String string = aem2.oP();
            String string2 = SFClanAccessLevelType.getValueByOrdinal(aem2.uB()).getAccessLevelName();
            String string3 = igs.Cq(aem2.uw());
            String string4 = aem2.us() + " " + aem2.ut();
            int n2 = aem2.getAlignment();
            Element element3 = this.Dv().d(aem2.cC().getObjectSpaceGUID(), false);
            Element element4 = this.Dv().b(string4, "FullName", false);
            Element element5 = this.Dv().b(string3, "Race", false);
            Element element6 = this.Dv().b(string, "ClanName", false);
            Element element7 = this.Dv().b(string2, "RankName", false);
            Element element8 = this.Dv().b(String.valueOf(n2), "Alignment", false);
            element2.appendChild(element3);
            element2.appendChild(element4);
            element2.appendChild(element5);
            element2.appendChild(element6);
            element2.appendChild(element7);
            element2.appendChild(element8);
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n2 = lpv2.cpa();
                if (n2 == 12811) {
                    --this.gXI;
                    if (this.gXI == 0) {
                        this.d();
                        this.Dt();
                    }
                    return;
                }
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 18719: {
                this.a((ixc)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.gXJ = null;
        this.MessageDelegator.bv(this.getGUID());
    }

    public void jk(boolean bl2) {
        this.gXK = bl2;
    }
}

