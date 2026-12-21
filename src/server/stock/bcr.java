// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanPoliticsTypes;
import spenefett.gamelogic.framework.webgate.Filters$PoliticFilters;
import spenefett.gamelogic.framework.webgate.Filters$SourceClanFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class bcr
extends ioi {
    public bcr(dzx dzx2) {
        super(dzx2);
    }

    @Override
    protected void c() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (!sFClanAccessLevelType.canSeePolitics()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        this.hJS = this.bMO().bJT();
        if (!Filters$PoliticFilters.isValidOrdinal(this.hJS)) {
            this.hJS = Filters$PoliticFilters.ALLIED.ordinal();
        }
        this.jax = this.bMO().bJU();
        if (!Filters$SourceClanFilters.isValidOrdinal(this.jax)) {
            this.jax = Filters$SourceClanFilters.OurStanding.ordinal();
        }
        gvd gvd2 = (gvd)this.MessageDelegator.a(13843, this.getGUID(), this.bMN().eKK);
        gvd2.Uk = this.bMN().eNN.EC();
        gvd2.SU = this.tK;
        gvd2.SV = 20;
        gvd2.hJS = this.hJS;
        gvd2.hJT = this.jax == Filters$SourceClanFilters.OurStanding.ordinal();
        this.MessageDelegator.w(gvd2);
    }

    @Override
    protected void d() {
        Element element;
        Element element2;
        int n2;
        Object object2;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.PoliticsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.PoliticsHarvester.getName();
            return;
        }
        Integer n3 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n3, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        if (this.jat > 0 && this.jat / 1000 > 0) {
            node.appendChild(this.Dv().b(String.valueOf(this.jat / 1000), "TimeData", false));
        }
        Element element3 = this.Dv().b("Clans", false);
        node.appendChild(element3);
        for (Object object2 : this.jar.keySet()) {
            Element element4;
            hir hir2 = (hir)this.jar.get(object2);
            int n4 = (Integer)hir2.fGI;
            n2 = (Integer)hir2.fGJ;
            int n5 = (Integer)hir2.fGK;
            String string = (String)this.jas.get(object2);
            if (string == null) {
                string = "System Error";
            }
            element2 = this.Dv().b("Clan", false);
            element = this.Dv().b(string, "ClanName", false);
            Element element5 = this.Dv().b((SFGUID)object2, false);
            Element element6 = this.Dv().b("OurAffiliation", false);
            element6.appendChild(this.Dv().b(SFClanPoliticsTypes.getValueByOrdinal(n4).name().toLowerCase(), "AffiliationName", false));
            element6.appendChild(this.Dv().b(String.valueOf(n4), "AffiliationIndex", false));
            Element element7 = this.Dv().b("Affiliation", false);
            element7.appendChild(this.Dv().b(SFClanPoliticsTypes.getValueByOrdinal(n2).name().toLowerCase(), "AffiliationName", false));
            element7.appendChild(this.Dv().b(String.valueOf(n2), "AffiliationIndex", false));
            element2.appendChild(element);
            element2.appendChild(element5);
            element2.appendChild(element6);
            element2.appendChild(element7);
            element3.appendChild(element2);
            if (n4 == SFClanPoliticsTypes.ENEMY.ordinal()) {
                element4 = this.Dv().b("PeaceOffersNode", false);
                element2.appendChild(element4);
                switch (n5) {
                    case 1: {
                        element4.appendChild(this.i("Accept", SFClanPoliticsTypes.PEACE_TREATY_ACCEPT.ordinal()));
                        element4.appendChild(this.i("Reject", SFClanPoliticsTypes.PEACE_TREATY_REJECT.ordinal()));
                        break;
                    }
                    case 0: {
                        element4.appendChild(this.i("Cancel", SFClanPoliticsTypes.PEACE_TREATY_CANCEL.ordinal()));
                        break;
                    }
                    default: {
                        element4.appendChild(this.i("Send", SFClanPoliticsTypes.PEACE_TREATY_OFFER.ordinal()));
                    }
                }
            }
            element4 = this.Dv().b("Affiliations", false);
            Map map2 = SFClanPoliticsTypes.getCorrectStates(n4);
            for (String string2 : map2.keySet()) {
                int n6 = (Integer)map2.get(string2);
                Element element8 = this.Dv().b("Affiliation", false);
                element8.appendChild(this.Dv().b(string2.toLowerCase(), "AffiliationName", false));
                element8.appendChild(this.Dv().b(String.valueOf(n6), "AffiliationIndex", false));
                element4.appendChild(element8);
            }
            element2.appendChild(element4);
            element3.appendChild(element2);
        }
        Element element9 = this.Dv().b("AllAffiliations", false);
        object2 = SFClanPoliticsTypes.getAllStates();
        for (String string : object2.keySet()) {
            n2 = (Integer)object2.get(string);
            Element element10 = this.Dv().b("Affiliation", false);
            element10.appendChild(this.Dv().b(string, "AffiliationName", false));
            element10.appendChild(this.Dv().b(String.valueOf(n2), "AffiliationIndex", false));
            element10.appendChild(this.Dv().b("new", "AffiliationLabel", false));
            element9.appendChild(element10);
        }
        node.appendChild(element9);
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        if (sFClanAccessLevelType.canPerformPoliticsOperation()) {
            Element element11 = this.Dv().b("PostData", false);
            element11.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()), "PostSave", false));
            element11.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()), "PostGetClan", false));
            element11.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()), "PostAdd", false));
            node.appendChild(element11);
        }
        if (this.tR) {
            Element element12 = this.Dv().b("StatsGridLiveFilters", false);
            Element element13 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i2 = 0; i2 < Filters$PoliticFilters.values().length; ++i2) {
                element2 = this.Dv().b("PoliticFilter", false);
                element2.appendChild(this.Dv().b(String.valueOf(Filters$PoliticFilters.values()[i2].ordinal()), "Index", false));
                element2.appendChild(this.Dv().b(Filters$PoliticFilters.values()[i2].getName(), "Name", false));
                if (i2 == this.hJS) {
                    element2.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element13.appendChild(element2);
            }
            element12.appendChild(element13);
            Element element14 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$SourceClanFilters.values().length; ++i3) {
                element = this.Dv().b("SourceClanFilter", false);
                element.appendChild(this.Dv().b(String.valueOf(Filters$SourceClanFilters.values()[i3].ordinal()), "Index", false));
                element.appendChild(this.Dv().b(Filters$SourceClanFilters.values()[i3].getName(), "Name", false));
                if (i3 == this.jax) {
                    element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element14.appendChild(element);
            }
            element12.appendChild(element14);
            node.appendChild(element12);
        }
    }

    private Element i(String string, int n2) {
        Element element = this.Dv().b("PeaceOffers", false);
        element.appendChild(this.Dv().b(string, "PeaceOfferName", false));
        element.appendChild(this.Dv().b(String.valueOf(n2), "PeaceOfferIndex", false));
        return element;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.t((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

