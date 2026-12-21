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
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bsx
extends mh {
    private SFClanAccessLevelType cOR;
    private SFClanClearanceLevel cOS;
    private kdh cOT;

    public bsx(dzx dzx2) {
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
        this.cOR = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        this.cOS = this.cOR.getClearanceLevelForRank();
        if (!this.cOR.canSeeCityBuildings()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        SFGUID sFGUID = this.bMO().el();
        if (sFGUID == null) {
            dkh.c(5, this.getClass().getName(), "handlePlayerRequest CityGUID NULL CAN NOT HAPPEN");
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        kao kao2 = (kao)this.MessageDelegator.a(18704, this.getGUID(), sFGUID);
        this.MessageDelegator.w(kao2);
    }

    private void a(kdh kdh2) {
        this.cOT = kdh2;
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.HoldingsCityBuildingsHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.HoldingsCityBuildingsHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        this.VQ();
    }

    private void VQ() {
        Node node = this.Dv().oT();
        Element element = this.Dv().b("Buildings", false);
        node.appendChild(element);
        kbx[] kbxArray = this.cOT.kkI;
        Map map2 = kvs.cgz();
        switch (this.cOS) {
            case UNRESTRICTED: {
                dkh.c(5, this.getClass().getSimpleName(), "It should not be possible for this clearance level to get to this point.");
                assert (false);
                break;
            }
            case Restricted: 
            case Confidential: 
            case Secret: 
            case TopSecret: {
                if (kbxArray != null) {
                    for (kbx object : kbxArray) {
                        SFCityElementCategory sFCityElementCategory = SFCityElementCategory.getCategoryByOrdinal(object.aF);
                        if (!this.cOR.canSeeBuildingCategory(sFCityElementCategory)) continue;
                        try {
                            String string = lft.JB(object.ResourceType);
                            string = string != null ? string.replace("r_Clan ", "").replace("_", " ") : "";
                            String string2 = new aj((float)object.dvo / (float)object.dvl).h();
                            String string3 = new aj(object.jYX / object.jYW).h();
                            Element element2 = this.Dv().b("Building", false);
                            element2.setAttribute("GridFilter", String.valueOf(sFCityElementCategory.ordinal()));
                            Element element3 = this.Dv().b(string3, "HitPoints", false);
                            Element element4 = this.Dv().b(String.valueOf(object.WH), "Power", false);
                            Element element5 = this.Dv().b(string2, "Level", false);
                            Element element6 = this.Dv().b(String.valueOf(object.jYV), "NPC", false);
                            Element element7 = this.Dv().b(String.valueOf(object.dvm), "Racial", false);
                            Element element8 = this.Dv().b(string, "BuildingName", false);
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
                            dkh.c(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.CurrentLevel=" + object.dvo);
                            dkh.c(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.MaxLevel=" + object.dvl);
                            dkh.c(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.CurrentHitPoints=" + object.jYX);
                            dkh.c(5, this.getClass().getSimpleName(), "Possibly Division By Zero Exception building.MaxHitPoints=" + object.jYW);
                        }
                    }
                }
                Element element9 = this.Dv().b("BuildingsGridFilters", false);
                node.appendChild(element9);
                for (Integer n2 : map2.keySet()) {
                    Element element10 = this.Dv().b("BuildingsGridFilter", false);
                    element10.appendChild(this.Dv().b(String.valueOf(n2), "Index", false));
                    element10.appendChild(this.Dv().b((String)map2.get(n2), "Name", false));
                    element9.appendChild(element10);
                }
                break;
            }
            default: {
                dkh.c(5, this.getClass().getSimpleName(), "Cannot get clearance for rank: " + (Object)((Object)this.cOR));
                assert (false);
                break;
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
            case 18705: {
                this.a((kdh)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getSimpleName(), "Cannot handle message type " + sFMessageBase.caC());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.cOR = null;
        this.cOS = null;
        this.cOT = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

