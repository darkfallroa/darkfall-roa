// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class eeg
extends ecb {
    private SFClanAccessLevelType aayu;
    private SFClanClearanceLevel aayv;
    private SFGUID aayw = null;
    private ewm aayx;
    private static final String[] abvs = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
    private List aayz = ner.rzj();
    private int aaza = 0;
    private Map aazb = ner.rzk();
    private Map aazc = ner.rzk();
    private nea aazd = ner.rzp();
    private Map aaze = ner.rzk();
    private boolean aazf = false;
    private boolean aazg = false;
    private boolean aazh = false;
    private boolean aazi = false;
    private boolean aazj = false;
    private boolean aazk = false;
    private boolean aazl = false;

    public eeg(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        SFGUID sFGUID = this.klx().abny;
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.aayw = sFGUID;
        this.kjd();
    }

    private void kjd() {
        this.aayu = SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz);
        this.aayv = this.aayu.getClearanceLevelForRank();
        if (!this.aayu.canSeeHoldings()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        for (int i = 0; i < abvs.length; ++i) {
            this.aayz.add(String.valueOf(abvs[i]));
        }
        Integer n = SFDarkfallConfig.bqm(this.lft);
        if (n == null) {
            // empty if block
        }
        ewl ewl2 = (ewl)this.MessageDelegator.aap(18702, this.getGUID(), this.aayw);
        ewl2.gql = this.aayr;
        ewl2.afxe = this.lfq;
        ewl2.ablp = this.lfs != null && !this.lfs.trim().equals("") ? this.lfs : "asc";
        ewl2.aggz = n != null ? n.intValue() : SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal();
        ewl2.afxf = 20;
        ewl2.acom = true;
        this.MessageDelegator.abd(ewl2);
    }

    private void aac(ewm ewm2) {
        this.aayx = ewm2;
        SFGUID[] sFGUIDArray = ewm2.aghe;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.lfu = 0;
            this.lfv = 0;
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = sFGUIDArray.length;
        this.lfv = ewm2.aghm;
        boolean bl = this.aazf = this.aayu.canSeeMayors() && sFGUIDArray.length != 0;
        if (!this.aazf) {
            this.kls();
            this.kjz();
            return;
        }
        this.aazg = this.aayu.canChangeMayors();
        for (int i = 0; i < sFGUIDArray.length; ++i) {
            SFGUID sFGUID = sFGUIDArray[i];
            eww eww2 = (eww)this.MessageDelegator.aap(18720, this.getGUID(), sFGUID);
            eww2.aft = 2;
            eww2.blt(this.aaza);
            eww2.acom = true;
            this.MessageDelegator.abd(eww2);
            this.aazb.put(this.aaza, sFGUID);
            ++this.aaza;
        }
    }

    private void aac(ewx ewx2) {
        int n = ewx2.hqo();
        if (!this.aazb.containsKey(n)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.aazb.remove(n);
        SFGUID sFGUID2 = ewx2.kzm;
        if (sFGUID2 != null && !this.aazc.containsValue(sFGUID2)) {
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), sFGUID2);
            ery2.nhn = this.aaza;
            ery2.acom = true;
            this.MessageDelegator.abd(ery2);
            this.aazc.put(this.aaza, sFGUID2);
        }
        this.aazd.put(sFGUID2, sFGUID);
        if (this.aazb.isEmpty() && this.aazc.isEmpty()) {
            this.kls();
            this.kjz();
        }
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        if (!this.aazc.containsKey(n)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.aazc.remove(n);
        ArrayList arrayList = this.aazd.abp(sFGUID);
        for (SFGUID sFGUID2 : arrayList) {
            this.aaze.put(sFGUID2, erz2);
        }
        if (this.aazb.isEmpty() && this.aazc.isEmpty()) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        String string = this.aazl ? SFWebGateClanRequest.CitiesHarvester.getName() : SFWebGateClanRequest.HoldingsHarvester.getName();
        Document document = (Document)ebs.abko.get(string);
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + string;
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        this.knd();
    }

    private void knd() {
        Element element;
        Element element2;
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element3 = this.kka().aal("PostData", false);
        if (!this.aazl) {
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()), "PostCity", false));
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()), "PostPopulation", false));
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()), "PostGetMayor", false));
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()), "PostAddMayor", false));
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()), "PostRemoveMayor", false));
        } else {
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.CityPopulationHarvester.ordinal()), "PostPopulation", false));
            element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()), "PostBindStoneManagement", false));
            element3.appendChild(this.kka().aac(String.valueOf(333), "PostOperation", false));
        }
        node.appendChild(element3);
        Element element4 = this.kka().aal("Cities", false);
        node.appendChild(element4);
        boolean[] blArray = null;
        int[] nArray = null;
        int[] nArray2 = null;
        float[] fArray = null;
        float[] fArray2 = null;
        String[] stringArray = null;
        SFGUID[] sFGUIDArray = null;
        String[] stringArray2 = null;
        SFVector3[] sFVector3Array = null;
        switch (this.aayv) {
            case TopSecret: 
            case Secret: {
                blArray = this.aayx.aghj;
                this.aazj = true;
            }
            case Confidential: {
                nArray = this.aayx.aghh;
                nArray2 = this.aayx.aghi;
                fArray = this.aayx.aghg;
                fArray2 = this.aayx.aghf;
                sFVector3Array = this.aayx.aghk;
                this.aazi = true;
                this.aazk = true;
            }
            case Restricted: {
                stringArray = this.aayx.aghd;
                sFGUIDArray = this.aayx.aghe;
                this.aazh = true;
            }
            case UNRESTRICTED: {
                stringArray2 = this.aayx.aghc;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (sFGUIDArray != null) {
            assert (stringArray2 != null);
            for (int i = 0; i < stringArray2.length; ++i) {
                Element element5 = this.kka().aal("City", false);
                element5.appendChild(this.kka().aac(stringArray2[i], "CityName", false));
                if (stringArray != null) {
                    Object object;
                    Object object2;
                    Object object3;
                    Object object4;
                    Object object5;
                    element2 = this.kka().abk(sFGUIDArray[i], false);
                    element = this.kka().aac(stringArray[i], "TileName", false);
                    if (nArray != null) {
                        assert (nArray2 != null);
                        assert (fArray != null);
                        assert (fArray2 != null);
                        Element element6 = this.kka().aac(new nlw((float)nArray[i] / (float)nArray2[i]).fjh().replace("%", ""), "BindedPlayers", false);
                        Element element7 = this.kka().aac(new nlw(fArray[i] / fArray2[i]).fjh().replace("%", ""), "Power", false);
                        element5.appendChild(element);
                        element5.appendChild(element2);
                        element5.appendChild(element6);
                        element5.appendChild(this.kka().aac(String.valueOf(new nls(nArray2[i] - nArray[i]).fjh()), "Free", false));
                        element5.appendChild(element7);
                        if (sFVector3Array != null) {
                            object5 = sFVector3Array[i];
                            object4 = SFDarkfallConfig.ajh((SFVector3)object5);
                            try {
                                int n;
                                object3 = new StringBuffer();
                                object2 = new StringBuffer();
                                object = ((String)object4).toCharArray();
                                for (n = 0; n < ((Object)object).length; ++n) {
                                    if (Character.isLetter((char)object[n])) {
                                        ((StringBuffer)object3).append((char)object[n]);
                                        continue;
                                    }
                                    ((StringBuffer)object2).append((char)object[n]);
                                }
                                n = this.aayz.indexOf(String.valueOf(((StringBuffer)object3).toString().toUpperCase())) + 1;
                                int n2 = Integer.valueOf(((StringBuffer)object2).toString());
                                Element element8 = this.kka().aal("Coordinates", false);
                                element8.appendChild(this.kka().aac(String.valueOf(n), "CoordinateX", false));
                                element8.appendChild(this.kka().aac(String.valueOf(n2), "CoordinateY", false));
                                element5.appendChild(element8);
                            }
                            catch (Exception exception) {
                                assert (false);
                                nhv.aav(5, this.getClass().getName(), "Check createCitiesXMLStructure()  TileID: " + (String)object4);
                            }
                        }
                        if (blArray != null) {
                            Element element9 = this.kka().aac(String.valueOf(blArray[i]), "Vulnerable", false);
                            element5.appendChild(element9);
                        }
                        var18_19 = this.kka().aac(Boolean.TRUE.toString(), "CreateLinks", false);
                        element4.appendChild(var18_19);
                    } else {
                        var18_19 = this.kka().aac(Boolean.FALSE.toString(), "CreateLinks", false);
                        element4.appendChild(var18_19);
                    }
                    object5 = (erz)this.aaze.get(sFGUIDArray[i]);
                    object4 = this.kka().aal("MayorActions", false);
                    object3 = this.kka().aal("MayorAction", false);
                    object4.appendChild((Node)object3);
                    if (object5 != null) {
                        object3.appendChild(this.kka().aac(((erz)object5).avw() + " " + ((erz)object5).avy(), "MayorActionLabel", false));
                        if (this.aazg) {
                            object3.appendChild(this.kka().aac("TriggerRemove", "MayorActionCase", false));
                            object3.appendChild(this.kka().aac("Remove", "MayorActionName", false));
                            object3.appendChild(this.kka().aac(String.valueOf(1), "MayorActionIndex", false));
                            object2 = this.kka().aal("MayorActionVariables", false);
                            object = this.kka().aax(((SFMessageBase)object5).aej().getObjectSpaceGUID(), false);
                            object2.appendChild((Node)object);
                            object3.appendChild((Node)object2);
                        }
                    } else if (this.aazg) {
                        object3.appendChild(this.kka().aac("Add", "MayorActionName", false));
                        object3.appendChild(this.kka().aac(String.valueOf(0), "MayorActionIndex", false));
                        object3.appendChild(this.kka().aac("TriggerAdd", "MayorActionCase", false));
                    }
                    element5.appendChild((Node)object4);
                }
                element4.appendChild(element5);
            }
        }
        element2 = this.kka().aal("GridHiddenColumns", false);
        if (!this.aazh) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "TileName");
            element2.appendChild(element);
        }
        if (!this.aazi) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "BindedPlayers");
            element2.appendChild(element);
        }
        if (!this.aazf) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "MayorActions");
            element2.appendChild(element);
        }
        if (!this.aazj) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Vulnerable");
            element2.appendChild(element);
        }
        if (!this.aazk) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Power");
            element2.appendChild(element);
        }
        node.appendChild(element2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.aac((gxy)sFMessageBase);
                break;
            }
            case 18703: {
                this.aac((ewm)sFMessageBase);
                break;
            }
            case 18721: {
                this.aac((ewx)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getSimpleName(), "Cannot handle message type " + sFMessageBase.kor());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aac(gxy gxy2) {
        int n = gxy2.akcj;
        int n2 = gxy2.akci;
        switch (n2) {
            case 18702: {
                assert (false);
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 18720: {
                SFGUID sFGUID = (SFGUID)this.aazb.remove(n);
                if (sFGUID == null) {
                    return;
                }
                if (!this.aazb.isEmpty() || !this.aazc.isEmpty()) break;
                this.kls();
                this.kjz();
                break;
            }
            case 12812: {
                SFGUID sFGUID = gxy2.akcl;
                SFGUID sFGUID2 = (SFGUID)this.aazc.remove(n);
                if (sFGUID2 == null) {
                    return;
                }
                if (!this.aazb.isEmpty() || !this.aazc.isEmpty()) break;
                this.kls();
                this.kjz();
                break;
            }
            default: {
                assert (false) : "MessageType :" + n2;
                break;
            }
        }
    }

    @Override
    protected void kiy() {
        this.aayu = null;
        this.aayv = null;
        this.aayw = null;
        this.aayx = null;
        this.aayz = null;
        this.aazb = null;
        this.aazc = null;
        this.aazd = null;
        this.aaze = null;
        this.MessageDelegator.aoi(this.getGUID());
    }

    public void avc(boolean bl) {
        this.aazl = bl;
    }
}

