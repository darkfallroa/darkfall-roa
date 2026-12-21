// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletFilters;
import spenefett.gamelogic.framework.webgate.Filters$StructureStateFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class i
extends mh {
    private static final int i = 0;
    private static final int j = 1;
    private static final int k = 2;
    private static final int l = 3;
    private static final int m = 4;
    private static final int n = 5;
    private int o = Filters$CityHamletFilters.All.ordinal();
    private int p = Filters$StructureStateFilters.All.ordinal();
    private List q = kvs.cgy();

    public i(dzx dzx2) {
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

    protected void c() {
        String string;
        int n2;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeStructures()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.o = this.bMO().bJQ();
        if (!Filters$CityHamletFilters.isValidOrdinal(this.o)) {
            this.o = Filters$CityHamletFilters.All.ordinal();
        }
        this.p = this.bMO().bJR();
        if (!Filters$StructureStateFilters.isValidOrdinal(this.p)) {
            this.p = Filters$StructureStateFilters.All.ordinal();
        }
        String string2 = "";
        this.tM = this.bMO().bxS();
        if (this.tM != null && !this.tM.trim().equals("")) {
            string2 = " And ObjectName Like '%" + this.tM + "%'";
        }
        String string3 = "";
        if (this.tO != null && this.tN != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.tO))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case RESOURCE_NAME: {
                    string3 = " Order By DisplayName " + this.tN;
                    break;
                }
                default: {
                    string = hip.lF(this.tO);
                    if (string == null) break;
                    string3 = " Order By " + string + " " + this.tN;
                }
            }
        }
        String string4 = "";
        if (this.p != Filters$StructureStateFilters.All.ordinal()) {
            string4 = " And Status=" + this.p;
        }
        string = "";
        if (this.o != Filters$CityHamletFilters.All.ordinal()) {
            string = " And ObjectType=" + this.o;
        }
        String string5 = " LIMIT " + this.tK + "," + 20;
        long l2 = this.bMN().eKK.getGUID();
        String string6 = "Select ObjectName,ObjectType,Status,DisplayName,count(DisplayName) As Quantity,(SELECT COUNT(Distinct DisplayName,ObjectName)  FROM clan_city_structure_history WHERE GameID=" + bba + " AND   WorldID=" + bbb + " AND   ClanGUID=" + l2 + string + string4 + string2 + ") AS ROWS FROM " + "clan_city_structure_history" + " WHERE GameID=" + bba + " AND   WorldID=" + bbb + " AND   ClanGUID=" + l2 + string + string4 + string2 + " Group By DisplayName,ObjectName " + string3 + string5;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string6);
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
        imn imn2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            imn2 = new imn(this);
            try {
                block11: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            imn2.dT = cznArray[i3].toString();
                            continue block11;
                        }
                        case 1: {
                            imn2.Type = Integer.parseInt(cznArray[i3].toString());
                            continue block11;
                        }
                        case 2: {
                            imn2.dMu = Integer.parseInt(cznArray[i3].toString());
                            continue block11;
                        }
                        case 3: {
                            imn2.DisplayName = cznArray[i3].toString();
                            continue block11;
                        }
                        case 4: {
                            imn2.Amount = Integer.parseInt(cznArray[i3].toString());
                            continue block11;
                        }
                        case 5: {
                            if (this.tQ != 0) continue block11;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.q.add(imn2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Object object;
        Object object2;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanEmpireStructuresHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateClanRequest.ClanEmpireStructuresHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("PostData", false);
        element2.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()), "PostCity", false));
        node.appendChild(element2);
        Element element3 = this.Dv().b("Cities", false);
        for (int i2 = 0; i2 < this.q.size(); ++i2) {
            object2 = (imn)this.q.get(i2);
            Element element4 = this.Dv().b("City", false);
            element4.appendChild(this.Dv().b(((imn)object2).dT, "CityName", false));
            if (this.o == Filters$CityHamletFilters.All.ordinal()) {
                object = Filters$CityHamletFilters.getValueByOrdinal(((imn)object2).Type).name();
                element4.appendChild(this.Dv().b((String)object, "Type", false));
            }
            if (this.p == Filters$StructureStateFilters.All.ordinal()) {
                object = Filters$StructureStateFilters.getValueByOrdinal(((imn)object2).dMu).name();
                element4.appendChild(this.Dv().b((String)object, "Status", false));
            }
            element4.appendChild(this.Dv().b(String.valueOf(i2), "ID", false));
            element4.appendChild(this.Dv().b(String.valueOf(((imn)object2).Amount), "Quantity", false));
            element4.appendChild(this.Dv().b(((imn)object2).DisplayName, "ResourceName", false));
            element3.appendChild(element4);
        }
        node.appendChild(element3);
        Element element5 = this.Dv().b("StatsGridLiveFilters", false);
        object2 = this.Dv().b("StatsGridLiveFilter", false);
        for (int i3 = 0; i3 < Filters$CityHamletFilters.values().length; ++i3) {
            object = this.Dv().b("CityHamletFilter", false);
            object.appendChild(this.Dv().b(String.valueOf(Filters$CityHamletFilters.values()[i3].ordinal()), "Index", false));
            object.appendChild(this.Dv().b(Filters$CityHamletFilters.values()[i3].name(), "Name", false));
            if (i3 == this.o) {
                object.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
            }
            object2.appendChild((Node)object);
        }
        element5.appendChild((Node)object2);
        Element element6 = this.Dv().b("StatsGridLiveFilter", false);
        for (int i4 = 0; i4 < Filters$StructureStateFilters.values().length; ++i4) {
            element = this.Dv().b("StructureStateFilter", false);
            element.appendChild(this.Dv().b(String.valueOf(Filters$StructureStateFilters.values()[i4].ordinal()), "Index", false));
            element.appendChild(this.Dv().b(Filters$StructureStateFilters.values()[i4].name(), "Name", false));
            if (i4 == this.p) {
                element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
            }
            element6.appendChild(element);
        }
        element5.appendChild(element6);
        node.appendChild(element5);
        Element element7 = this.Dv().b("GridHiddenColumns", false);
        if (this.p != Filters$StructureStateFilters.All.ordinal()) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Status");
            element7.appendChild(element);
        }
        if (this.o != Filters$CityHamletFilters.All.ordinal()) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Type");
            element7.appendChild(element);
        }
        node.appendChild(element7);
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
        this.q = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

