// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.collections.MultiMap;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFClanClearanceLevel;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public class hco
extends mh {
    private SFClanAccessLevelType cOR;
    private SFClanClearanceLevel cOS;
    private SFGUID abE = null;
    private hms hTo;
    private static final String[] hTp = new String[]{"A", "B", "C", "D", "E", "F", "G", "H", "I", "J", "K", "L", "M", "N", "O", "P", "Q", "R", "S", "T", "U", "V", "W", "X", "Y", "Z", "AA", "BB", "CC", "DD", "EE", "FF"};
    private List hTq = kvs.cgy();
    private int gXI = 0;
    private Map hTr = kvs.cgz();
    private Map hTs = kvs.cgz();
    private MultiMap hTt = kvs.cgE();
    private Map hTu = kvs.cgz();
    private boolean hTv = false;
    private boolean hTw = false;
    private boolean hTx = false;
    private boolean hTy = false;
    private boolean hTz = false;
    private boolean hTA = false;
    private boolean gXK = false;

    public hco(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        SFGUID sFGUID = this.bMN().eKK;
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.abE = sFGUID;
        this.c();
    }

    private void c() {
        this.cOR = SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM);
        this.cOS = this.cOR.getClearanceLevelForRank();
        if (!this.cOR.canSeeHoldings()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < hTp.length; ++i2) {
            this.hTq.add(String.valueOf(hTp[i2]));
        }
        Integer n2 = hip.lE(this.tO);
        if (n2 == null) {
            // empty if block
        }
        gqv gqv2 = (gqv)this.MessageDelegator.a(18702, this.getGUID(), this.abE);
        gqv2.fG = this.tM;
        gqv2.SU = this.tK;
        gqv2.hBp = this.tN != null && !this.tN.trim().equals("") ? this.tN : "asc";
        gqv2.hBq = n2 != null ? n2.intValue() : SFDarkfallConfig$SortSearchBy.CITY_NAME.ordinal();
        gqv2.SV = 20;
        gqv2.jse = true;
        this.MessageDelegator.w(gqv2);
    }

    private void b(hms hms2) {
        this.hTo = hms2;
        SFGUID[] sFGUIDArray = hms2.fGE;
        if (sFGUIDArray == null || sFGUIDArray.length == 0) {
            this.tP = 0;
            this.tQ = 0;
            this.d();
            this.Dt();
            return;
        }
        this.tP = sFGUIDArray.length;
        this.tQ = hms2.ipA;
        boolean bl2 = this.hTv = this.cOR.canSeeMayors() && sFGUIDArray.length != 0;
        if (!this.hTv) {
            this.d();
            this.Dt();
            return;
        }
        this.hTw = this.cOR.canChangeMayors();
        for (int i2 = 0; i2 < sFGUIDArray.length; ++i2) {
            SFGUID sFGUID = sFGUIDArray[i2];
            kpk kpk2 = (kpk)this.MessageDelegator.a(18720, this.getGUID(), sFGUID);
            kpk2.ia = 2;
            kpk2.j(this.gXI);
            kpk2.jse = true;
            this.MessageDelegator.w(kpk2);
            this.hTr.put(this.gXI, sFGUID);
            ++this.gXI;
        }
    }

    private void b(dpf dpf2) {
        int n2 = dpf2.ac();
        if (!this.hTr.containsKey(n2)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.hTr.remove(n2);
        SFGUID sFGUID2 = dpf2.eyG;
        if (sFGUID2 != null && !this.hTs.containsValue(sFGUID2)) {
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), sFGUID2);
            gmi2.bu = this.gXI;
            gmi2.jse = true;
            this.MessageDelegator.w(gmi2);
            this.hTs.put(this.gXI, sFGUID2);
        }
        this.hTt.put(sFGUID2, sFGUID);
        if (this.hTr.isEmpty() && this.hTs.isEmpty()) {
            this.d();
            this.Dt();
        }
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        if (!this.hTs.containsKey(n2)) {
            return;
        }
        SFGUID sFGUID = (SFGUID)this.hTs.remove(n2);
        ArrayList arrayList = (ArrayList)this.hTt.get(sFGUID);
        for (SFGUID sFGUID2 : arrayList) {
            this.hTu.put(sFGUID2, aem2);
        }
        if (this.hTr.isEmpty() && this.hTs.isEmpty()) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        String string = this.gXK ? SFWebGateClanRequest.CitiesHarvester.getName() : SFWebGateClanRequest.HoldingsHarvester.getName();
        Document document = (Document)fin.gdy.get(string);
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + string;
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        this.bol();
    }

    private void bol() {
        Element element;
        Element element2;
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element3 = this.Dv().b("PostData", false);
        if (!this.gXK) {
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.HoldingsCityBuildingsHarvester.ordinal()), "PostCity", false));
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.HoldingsCityPopulationHarvester.ordinal()), "PostPopulation", false));
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.HoldingsMembersForMayorHarvester.ordinal()), "PostGetMayor", false));
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()), "PostAddMayor", false));
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.HoldingsCityMayorManagementAction.ordinal()), "PostRemoveMayor", false));
        } else {
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.CityPopulationHarvester.ordinal()), "PostPopulation", false));
            element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.CityBindStoneManagementAction.ordinal()), "PostBindStoneManagement", false));
            element3.appendChild(this.Dv().b(String.valueOf(333), "PostOperation", false));
        }
        node.appendChild(element3);
        Element element4 = this.Dv().b("Cities", false);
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
        switch (this.cOS) {
            case TopSecret: 
            case Secret: {
                blArray = this.hTo.ipz;
                this.hTz = true;
            }
            case Confidential: {
                nArray = this.hTo.ipx;
                nArray2 = this.hTo.ipy;
                fArray = this.hTo.ipw;
                fArray2 = this.hTo.ipv;
                sFVector3Array = this.hTo.fGG;
                this.hTy = true;
                this.hTA = true;
            }
            case Restricted: {
                stringArray = this.hTo.ipu;
                sFGUIDArray = this.hTo.fGE;
                this.hTx = true;
            }
            case UNRESTRICTED: {
                stringArray2 = this.hTo.fGF;
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (sFGUIDArray != null) {
            assert (stringArray2 != null);
            for (int i2 = 0; i2 < stringArray2.length; ++i2) {
                Element element5 = this.Dv().b("City", false);
                element5.appendChild(this.Dv().b(stringArray2[i2], "CityName", false));
                if (stringArray != null) {
                    Element element6;
                    Object object;
                    Object object2;
                    Object object3;
                    Object object4;
                    Object object5;
                    element2 = this.Dv().c(sFGUIDArray[i2], false);
                    element = this.Dv().b(stringArray[i2], "TileName", false);
                    if (nArray != null) {
                        assert (nArray2 != null);
                        assert (fArray != null);
                        assert (fArray2 != null);
                        Element element7 = this.Dv().b(new aj((float)nArray[i2] / (float)nArray2[i2]).h().replace("%", ""), "BindedPlayers", false);
                        Element element8 = this.Dv().b(new aj(fArray[i2] / fArray2[i2]).h().replace("%", ""), "Power", false);
                        element5.appendChild(element);
                        element5.appendChild(element2);
                        element5.appendChild(element7);
                        element5.appendChild(this.Dv().b(String.valueOf(new vv(nArray2[i2] - nArray[i2]).h()), "Free", false));
                        element5.appendChild(element8);
                        if (sFVector3Array != null) {
                            object5 = sFVector3Array[i2];
                            object4 = hip.bY((SFVector3)object5);
                            try {
                                int n2;
                                object3 = new StringBuffer();
                                object2 = new StringBuffer();
                                object = ((String)object4).toCharArray();
                                for (n2 = 0; n2 < ((Object)object).length; ++n2) {
                                    if (Character.isLetter((char)object[n2])) {
                                        ((StringBuffer)object3).append((char)object[n2]);
                                        continue;
                                    }
                                    ((StringBuffer)object2).append((char)object[n2]);
                                }
                                n2 = this.hTq.indexOf(String.valueOf(((StringBuffer)object3).toString().toUpperCase())) + 1;
                                int n3 = Integer.valueOf(((StringBuffer)object2).toString());
                                Element element9 = this.Dv().b("Coordinates", false);
                                element9.appendChild(this.Dv().b(String.valueOf(n2), "CoordinateX", false));
                                element9.appendChild(this.Dv().b(String.valueOf(n3), "CoordinateY", false));
                                element5.appendChild(element9);
                            }
                            catch (Exception exception) {
                                assert (false);
                                dkh.c(5, this.getClass().getName(), "Check createCitiesXMLStructure()  TileID: " + (String)object4);
                            }
                        }
                        if (blArray != null) {
                            Element element10 = this.Dv().b(String.valueOf(blArray[i2]), "Vulnerable", false);
                            element5.appendChild(element10);
                        }
                        element6 = this.Dv().b(Boolean.TRUE.toString(), "CreateLinks", false);
                        element4.appendChild(element6);
                    } else {
                        element6 = this.Dv().b(Boolean.FALSE.toString(), "CreateLinks", false);
                        element4.appendChild(element6);
                    }
                    object5 = (aem)this.hTu.get(sFGUIDArray[i2]);
                    object4 = this.Dv().b("MayorActions", false);
                    object3 = this.Dv().b("MayorAction", false);
                    object4.appendChild((Node)object3);
                    if (object5 != null) {
                        object3.appendChild(this.Dv().b(((aem)object5).us() + " " + ((aem)object5).ut(), "MayorActionLabel", false));
                        if (this.hTw) {
                            object3.appendChild(this.Dv().b("TriggerRemove", "MayorActionCase", false));
                            object3.appendChild(this.Dv().b("Remove", "MayorActionName", false));
                            object3.appendChild(this.Dv().b(String.valueOf(1), "MayorActionIndex", false));
                            object2 = this.Dv().b("MayorActionVariables", false);
                            object = this.Dv().d(((SFMessageBase)object5).cC().getObjectSpaceGUID(), false);
                            object2.appendChild((Node)object);
                            object3.appendChild((Node)object2);
                        }
                    } else if (this.hTw) {
                        object3.appendChild(this.Dv().b("Add", "MayorActionName", false));
                        object3.appendChild(this.Dv().b(String.valueOf(0), "MayorActionIndex", false));
                        object3.appendChild(this.Dv().b("TriggerAdd", "MayorActionCase", false));
                    }
                    element5.appendChild((Node)object4);
                }
                element4.appendChild(element5);
            }
        }
        element2 = this.Dv().b("GridHiddenColumns", false);
        if (!this.hTx) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "TileName");
            element2.appendChild(element);
        }
        if (!this.hTy) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "BindedPlayers");
            element2.appendChild(element);
        }
        if (!this.hTv) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "MayorActions");
            element2.appendChild(element);
        }
        if (!this.hTz) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Vulnerable");
            element2.appendChild(element);
        }
        if (!this.hTA) {
            element = this.Dv().b("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Power");
            element2.appendChild(element);
        }
        node.appendChild(element2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.a((lpv)sFMessageBase);
                break;
            }
            case 18703: {
                this.b((hms)sFMessageBase);
                break;
            }
            case 18721: {
                this.b((dpf)sFMessageBase);
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                dkh.c(5, this.getClass().getSimpleName(), "Cannot handle message type " + sFMessageBase.caC());
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(lpv lpv2) {
        int n2 = lpv2.lqP;
        int n3 = lpv2.lqO;
        switch (n3) {
            case 18702: {
                assert (false);
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 18720: {
                SFGUID sFGUID = (SFGUID)this.hTr.remove(n2);
                if (sFGUID == null) {
                    return;
                }
                if (!this.hTr.isEmpty() || !this.hTs.isEmpty()) break;
                this.d();
                this.Dt();
                break;
            }
            case 12811: {
                SFGUID sFGUID = lpv2.lqR;
                SFGUID sFGUID2 = (SFGUID)this.hTs.remove(n2);
                if (sFGUID2 == null) {
                    return;
                }
                if (!this.hTr.isEmpty() || !this.hTs.isEmpty()) break;
                this.d();
                this.Dt();
                break;
            }
            default: {
                assert (false) : "MessageType :" + n3;
                break;
            }
        }
    }

    @Override
    protected void e() {
        this.cOR = null;
        this.cOS = null;
        this.abE = null;
        this.hTo = null;
        this.hTq = null;
        this.hTr = null;
        this.hTs = null;
        this.hTt = null;
        this.hTu = null;
        this.MessageDelegator.bv(this.getGUID());
    }

    public void jk(boolean bl2) {
        this.gXK = bl2;
    }
}

