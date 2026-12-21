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

public class eff
extends edp {
    public eff(ecf ecf2) {
        super(ecf2);
    }

    @Override
    protected void kjd() {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (!sFClanAccessLevelType.canSeePolitics()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.aboi = this.kly().kmk();
        if (!Filters$PoliticFilters.isValidOrdinal(this.aboi)) {
            this.aboi = Filters$PoliticFilters.ALLIED.ordinal();
        }
        this.aboh = this.kly().kml();
        if (!Filters$SourceClanFilters.isValidOrdinal(this.aboh)) {
            this.aboh = Filters$SourceClanFilters.OurStanding.ordinal();
        }
        fch fch2 = (fch)this.MessageDelegator.aap(13843, this.getGUID(), this.klx().abny);
        fch2.dqd = this.klx().abob.kle();
        fch2.afxe = this.lfq;
        fch2.afxf = 20;
        fch2.aboi = this.aboi;
        fch2.agqw = this.aboh == Filters$SourceClanFilters.OurStanding.ordinal();
        this.MessageDelegator.abd(fch2);
    }

    @Override
    protected void kls() {
        Element element;
        Element element2;
        int n;
        Object object2;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.PoliticsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.PoliticsHarvester.getName();
            return;
        }
        Integer n2 = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n2, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        if (this.abtz > 0 && this.abtz / 1000 > 0) {
            node.appendChild(this.kka().aac(String.valueOf(this.abtz / 1000), "TimeData", false));
        }
        Element element3 = this.kka().aal("Clans", false);
        node.appendChild(element3);
        for (Object object2 : this.abtx.keySet()) {
            Element element4;
            nlc nlc2 = (nlc)this.abtx.get(object2);
            int n3 = (Integer)nlc2.bszv;
            n = (Integer)nlc2.bszw;
            int n4 = (Integer)nlc2.bszx;
            String string = (String)this.abty.get(object2);
            if (string == null) {
                string = "System Error";
            }
            element2 = this.kka().aal("Clan", false);
            element = this.kka().aac(string, "ClanName", false);
            Element element5 = this.kka().abj((SFGUID)object2, false);
            Element element6 = this.kka().aal("OurAffiliation", false);
            element6.appendChild(this.kka().aac(SFClanPoliticsTypes.getValueByOrdinal(n3).name().toLowerCase(), "AffiliationName", false));
            element6.appendChild(this.kka().aac(String.valueOf(n3), "AffiliationIndex", false));
            Element element7 = this.kka().aal("Affiliation", false);
            element7.appendChild(this.kka().aac(SFClanPoliticsTypes.getValueByOrdinal(n).name().toLowerCase(), "AffiliationName", false));
            element7.appendChild(this.kka().aac(String.valueOf(n), "AffiliationIndex", false));
            element2.appendChild(element);
            element2.appendChild(element5);
            element2.appendChild(element6);
            element2.appendChild(element7);
            element3.appendChild(element2);
            if (n3 == SFClanPoliticsTypes.ENEMY.ordinal()) {
                element4 = this.kka().aal("PeaceOffersNode", false);
                element2.appendChild(element4);
                switch (n4) {
                    case 1: {
                        element4.appendChild(this.aaq("Accept", SFClanPoliticsTypes.PEACE_TREATY_ACCEPT.ordinal()));
                        element4.appendChild(this.aaq("Reject", SFClanPoliticsTypes.PEACE_TREATY_REJECT.ordinal()));
                        break;
                    }
                    case 0: {
                        element4.appendChild(this.aaq("Cancel", SFClanPoliticsTypes.PEACE_TREATY_CANCEL.ordinal()));
                        break;
                    }
                    default: {
                        element4.appendChild(this.aaq("Send", SFClanPoliticsTypes.PEACE_TREATY_OFFER.ordinal()));
                    }
                }
            }
            element4 = this.kka().aal("Affiliations", false);
            Map map2 = SFClanPoliticsTypes.getCorrectStates(n3);
            for (String string2 : map2.keySet()) {
                int n5 = (Integer)map2.get(string2);
                Element element8 = this.kka().aal("Affiliation", false);
                element8.appendChild(this.kka().aac(string2.toLowerCase(), "AffiliationName", false));
                element8.appendChild(this.kka().aac(String.valueOf(n5), "AffiliationIndex", false));
                element4.appendChild(element8);
            }
            element2.appendChild(element4);
            element3.appendChild(element2);
        }
        Element element9 = this.kka().aal("AllAffiliations", false);
        object2 = SFClanPoliticsTypes.getAllStates();
        for (String string : object2.keySet()) {
            n = (Integer)object2.get(string);
            Element element10 = this.kka().aal("Affiliation", false);
            element10.appendChild(this.kka().aac(string, "AffiliationName", false));
            element10.appendChild(this.kka().aac(String.valueOf(n), "AffiliationIndex", false));
            element10.appendChild(this.kka().aac("new", "AffiliationLabel", false));
            element9.appendChild(element10);
        }
        node.appendChild(element9);
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        if (sFClanAccessLevelType.canPerformPoliticsOperation()) {
            Element element11 = this.kka().aal("PostData", false);
            element11.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()), "PostSave", false));
            element11.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.GetClansForPoliticsHarvester.ordinal()), "PostGetClan", false));
            element11.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ClanPoliticsActionHandler.ordinal()), "PostAdd", false));
            node.appendChild(element11);
        }
        if (this.abni) {
            Element element12 = this.kka().aal("StatsGridLiveFilters", false);
            Element element13 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$PoliticFilters.values().length; ++i) {
                element2 = this.kka().aal("PoliticFilter", false);
                element2.appendChild(this.kka().aac(String.valueOf(Filters$PoliticFilters.values()[i].ordinal()), "Index", false));
                element2.appendChild(this.kka().aac(Filters$PoliticFilters.values()[i].getName(), "Name", false));
                if (i == this.aboi) {
                    element2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element13.appendChild(element2);
            }
            element12.appendChild(element13);
            Element element14 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$SourceClanFilters.values().length; ++i) {
                element = this.kka().aal("SourceClanFilter", false);
                element.appendChild(this.kka().aac(String.valueOf(Filters$SourceClanFilters.values()[i].ordinal()), "Index", false));
                element.appendChild(this.kka().aac(Filters$SourceClanFilters.values()[i].getName(), "Name", false));
                if (i == this.aboh) {
                    element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element14.appendChild(element);
            }
            element12.appendChild(element14);
            node.appendChild(element12);
        }
    }

    private Element aaq(String string, int n) {
        Element element = this.kka().aal("PeaceOffers", false);
        element.appendChild(this.kka().aac(string, "PeaceOfferName", false));
        element.appendChild(this.kka().aac(String.valueOf(n), "PeaceOfferIndex", false));
        return element;
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.abp((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }
}

