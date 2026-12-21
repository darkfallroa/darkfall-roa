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
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class cpr
extends mh {
    private jhd dSP = new jhd(this);

    public cpr(dzx dzx2) {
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
        if (this.L.equals(sFGUID)) {
            this.dSP.glv = sFGUID;
            this.cN(this.bMN().coM);
            return;
        }
        this.dSP.glv = this.L;
        this.cN(SFClanAccessLevelType.NoMember.ordinal());
    }

    private void cN(int n2) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n2);
        if (!sFClanAccessLevelType.canSeeOverview()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        aul aul2 = (aul)this.MessageDelegator.a(13825, this.getGUID(), this.dSP.glv);
        this.MessageDelegator.w(aul2);
    }

    private void a(iiy iiy2) {
        this.dSP.kS = iiy2.Df();
        this.dSP.eBa = iiy2.CV();
        this.dSP.amn = iiy2.bEY();
        this.dSP.jzC = iiy2.Dg();
        this.dSP.Name = iiy2.oP();
        this.dSP.jzD = iiy2.CQ();
        this.dSP.glx = iiy2.bEZ();
        gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), this.dSP.eBa);
        this.MessageDelegator.w(gmi2);
    }

    private void d(aem aem2) {
        this.dSP.jzz = aem2.us();
        this.dSP.jzA = aem2.ut();
        String string = " SELECT ClanMotto FROM clan_info WHERE  GameID=" + hip.bba + " AND    WorldID=" + hip.bbb + " AND    ClanGUID=" + this.dSP.glv.getGUID();
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void k(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (lpsArray != null && hiuArray != null && lpsArray.length > 0 && hiuArray.length > 0 && hiuArray[0] != null && hiuArray[0].bqM() != null && hiuArray[0].bqM().length > 0 && hiuArray[0].bqM()[0] != null) {
            this.dSP.jzB = hiuArray[0].bqM()[0].toString();
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.OverviewHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.OverviewHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        Element element = this.Dv().b("OverviewNode", false);
        if (this.dSP.jzB == null || this.dSP.jzB.trim().equals("")) {
            this.dSP.jzB = "Motto not set";
        }
        Element element2 = this.Dv().b(this.dSP.jzB, "Motto", false);
        element.appendChild(element2);
        element2 = this.Dv().b(this.dSP.Name, "ClanName", false);
        element.appendChild(element2);
        Element element3 = this.Dv().b("Player", false);
        element3.appendChild(this.Dv().d(this.dSP.eBa.getObjectSpaceGUID(), false));
        element3.appendChild(this.Dv().b(this.dSP.jzz + " " + this.dSP.jzA, "FullName", false));
        element.appendChild(element3);
        element2 = this.Dv().b(String.valueOf(this.dSP.amn), "MembersNumber", false);
        element.appendChild(element2);
        element2 = this.Dv().b(String.valueOf(this.dSP.glx), "Holdings", false);
        element.appendChild(element2);
        element2 = this.Dv().b(String.valueOf(this.dSP.jzC), "PopularityScore", false);
        element.appendChild(element2);
        element2 = this.Dv().b(String.valueOf(this.dSP.kS), "Alignment", false);
        element.appendChild(element2);
        String[] stringArray = this.dSP.jzD;
        if (this.dSP.jzD != null) {
            StringBuffer stringBuffer = new StringBuffer();
            for (String string : stringArray) {
                if (stringBuffer.length() > 0) {
                    stringBuffer.append("," + string);
                    continue;
                }
                stringBuffer.append(string);
            }
            element2 = this.Dv().b(stringBuffer.toString(), "Races", false);
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 13826: {
                this.a((iiy)sFMessageBase);
                break;
            }
            case 12812: {
                this.d((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.k((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.dSP = null;
        fin.iV(this.bMO().bpk());
        this.MessageDelegator.bv(this.getGUID());
    }
}

