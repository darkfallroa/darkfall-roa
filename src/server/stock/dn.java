// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$StructureStateFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class dn
extends mh {
    private static final int fF = 0;
    private static final int TIMESTAMP = 1;
    private static final int k = 2;
    private static final int n = 3;
    private int p = Filters$StructureStateFilters.All.ordinal();
    private String fG = null;
    private List fH = kvs.cgy();

    public dn(dzx dzx2) {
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
        this.fG = this.bMO().pe();
        if (this.fG == null || this.fG.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.fG = "'" + this.fG + "'";
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        int n2;
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeStructuresDetails()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dt();
            return;
        }
        this.p = this.bMO().bJR();
        this.p = Filters$StructureStateFilters.getValueByOrdinal(this.p).ordinal();
        String string2 = "";
        if (this.p != Filters$StructureStateFilters.All.ordinal()) {
            string2 = "And Status=" + this.p;
        }
        String string3 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string3 = " Order By DisplayName " + this.tN;
                    break;
                }
                default: {
                    string3 = " Order By " + string + " " + this.tN;
                }
            }
        }
        string = "Select DisplayName,TimeStamp,Status,(Select Count(DisplayName) From clan_city_structure_history Where GameID=" + bba + " And   WorldID=" + bbb + " And   ClanGUID=" + this.bMN().eKK.getGUID() + " And   ObjectName=" + this.fG + string2 + ") As TotalRows From " + "clan_city_structure_history" + " Where GameID=" + bba + " And   WorldID=" + bbb + " And   ClanGUID=" + this.bMN().eKK.getGUID() + " And   ObjectName=" + this.fG + string2 + string3 + " LIMIT " + this.tK + "," + 20;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        if (hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        cma cma2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            Object[] objectArray = hiuArray[i2].bqM();
            assert (lpsArray.length == objectArray.length);
            cma2 = new cma(this);
            try {
                block9: for (int i3 = 0; i3 < objectArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            cma2.DisplayName = objectArray[i3].toString();
                            continue block9;
                        }
                        case 1: {
                            cma2.dMt = objectArray[i3].toString();
                            continue block9;
                        }
                        case 2: {
                            cma2.dMu = Integer.parseInt(objectArray[i3].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.tQ != 0) continue block9;
                            this.tQ = Integer.parseInt(objectArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                dkh.c(0, "SFPlayerClanStructuresStatisticsDetailsHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.fH.add(cma2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Cities", false);
        for (int i2 = 0; i2 < this.fH.size(); ++i2) {
            object = (cma)this.fH.get(i2);
            Element element2 = this.Dv().b("City", false);
            element2.appendChild(this.Dv().b(((cma)object).DisplayName, "ResourceName", false));
            element2.appendChild(this.Dv().b(((cma)object).dMt, "TimeData", false));
            if (this.p == Filters$StructureStateFilters.All.ordinal()) {
                element2.appendChild(this.Dv().b(Filters$StructureStateFilters.getValueByOrdinal(((cma)object).dMu).name(), "Status", false));
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.Dv().b("GridHiddenColumns", false);
        if (this.p != Filters$StructureStateFilters.All.ordinal()) {
            object = this.Dv().b("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "Status");
            element3.appendChild((Node)object);
        }
        node.appendChild(element3);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.fG = null;
        this.fH = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

