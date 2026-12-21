// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.city.SFCityElementCategory;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class eec
extends ecb {
    private SFClanAccessLevelType aayu;
    private SFClanClearanceLevel aayv;
    private evp abvn;

    public eec(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        this.aayu = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        this.aayv = this.aayu.getClearanceLevelForRank();
        if (!this.aayu.canSeeCityBuildings()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.kly().bod();
        if (sFGUID == null) {
            nhv.aav(5, this.getClass().getName(), "handlePlayerRequest CityGUID NULL CAN NOT HAPPEN");
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        evo evo2 = (evo)this.MessageDelegator.aap(18704, this.getGUID(), sFGUID);
        this.MessageDelegator.abd(evo2);
    }

    private void aaa(evp evp2) {
        this.abvn = evp2;
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.HoldingsCityBuildingsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.HoldingsCityBuildingsHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        this.knb();
    }

    private void knb() {
        Node node = this.kka().klo();
        Element element = this.kka().aal("Buildings", false);
        node.appendChild(element);
        evh[] evhArray = this.abvn.agff;
        Map map2 = ner.rzk();
        switch (this.aayv) {
            case UNRESTRICTED: {
                nhv.aav(5, this.getClass().getSimpleName(), "It should not be possible for this clearance level to get to this point.");
                assert (false);
                break;
            }
            case Restricted: 
            case Confidential: 
            case Secret: 
            case TopSecret: {
                if (evhArray != null) {
                    for (evh object : evhArray) {
                        SFCityElementCategory sFCityElementCategory = SFCityElementCategory.getCategoryByOrdinal(object.zhi);
                        if (!this.aayu.canSeeBuildingCategory(sFCityElementCategory)) continue;
                        try {
                            String string = SFResourceConstants.bsl(object.ResourceType);
                            string = string != null ? string.replace("r_Clan ", "").replace("_", " ") : "";
                            String string2 = new nlw((float)object.kwz / (float)object.kwu).fjh();
                            String string3 = new nlw(object.agec / object.ageb).fjh();
                            Element element2 = this.kka().aal("Building", false);
                            element2.setAttribute("GridFilter", String.valueOf(sFCityElementCategory.ordinal()));
                            Element element3 = this.kka().aac(string3, "HitPoints", false);
                            Element element4 = this.kka().aac(String.valueOf(object.kvh), "Power", false);
                            Element element5 = this.kka().aac(string2, "Level", false);
                            Element element6 = this.kka().aac(String.valueOf(object.agea), "NPC", false);
                            Element element7 = this.kka().aac(String.valueOf(object.kwv), "Racial", false);
                            Element element8 = this.kka().aac(string, "BuildingName", false);
                            element2.appendChild(element3);
                            element2.appendChild(element4);
                            element2.appendChild(element5);
                            element2.appendChild(element6);
                            element2.appendChild(element7);
                            element2.appendChild(element8);
                            element.appendChild(element2);
                            map2.put(sFCityElementCategory.ordinal(), sFCityElementCategory.getCategoryName());
                        }
                        catch (Exception exception) {
                            nhv.aav(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.CurrentLevel=" + object.kwz);
                            nhv.aav(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.MaxLevel=" + object.kwu);
                            nhv.aav(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.CurrentHitPoints=" + object.agec);
                            nhv.aav(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.MaxHitPoints=" + object.ageb);
                        }
                    }
                }
                Element element9 = this.kka().aal("BuildingsGridFilters", false);
                node.appendChild(element9);
                for (Integer n : map2.keySet()) {
                    Element element10 = this.kka().aal("BuildingsGridFilter", false);
                    element10.appendChild(this.kka().aac(String.valueOf(n), "Index", false));
                    element10.appendChild(this.kka().aac((String)map2.get(n), "Name", false));
                    element9.appendChild(element10);
                }
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "Cannot get clearance for rank: " + String.valueOf((Object)this.aayu));
                assert (false);
                break;
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 18705: {
                this.aaa((evp)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "Cannot handle message type " + sFMessageBase.kor());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.aayu = null;
        this.aayv = null;
        this.abvn = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

