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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class efu
extends ecb {
    private static final int abzv = 0;
    private static final int abzw = 1;
    private static final int abzx = 2;
    private static final int abzy = 3;
    private int abog = Filters$StructureStateFilters.All.ordinal();
    private String gql = null;
    private List abzz = ner.rzj();

    public efu(ecf ecf2) {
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
        this.gql = this.kly().dxa();
        if (this.gql == null || this.gql.trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.gql = "'" + this.gql + "'";
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        int n;
        Object object;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeStructuresDetails()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kjz();
            return;
        }
        this.abog = this.kly().kmi();
        this.abog = Filters$StructureStateFilters.getValueByOrdinal(this.abog).ordinal();
        Object object2 = "";
        if (this.abog != Filters$StructureStateFilters.All.ordinal()) {
            object2 = "And Status=" + this.abog;
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object3 = " Order By DisplayName " + this.lfs;
                    break;
                }
                default: {
                    object3 = " Order By " + (String)object + " " + this.lfs;
                }
            }
        }
        object = "Select DisplayName,TimeStamp,Status,(Select Count(DisplayName) From clan_city_structure_history Where GameID=" + abkw + " And   WorldID=" + abkx + " And   ClanGUID=" + this.klx().abny.getGUID() + " And   ObjectName=" + this.gql + (String)object2 + ") As TotalRows From clan_city_structure_history Where GameID=" + abkw + " And   WorldID=" + abkx + " And   ClanGUID=" + this.klx().abny.getGUID() + " And   ObjectName=" + this.gql + (String)object2 + (String)object3 + " LIMIT " + this.lfq + ",20";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh((String)object);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        if (nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        efw efw2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            efw2 = new efw(this);
            try {
                block9: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            efw2.DisplayName = objectArray[j].toString();
                            continue block9;
                        }
                        case 1: {
                            efw2.acac = objectArray[j].toString();
                            continue block9;
                        }
                        case 2: {
                            efw2.gqi = Integer.parseInt(objectArray[j].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.lfv != 0) continue block9;
                            this.lfv = Integer.parseInt(objectArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(0, "SFPlayerClanStructuresStatisticsDetailsHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.abzz.add(efw2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Cities", false);
        for (int i = 0; i < this.abzz.size(); ++i) {
            object = (efw)this.abzz.get(i);
            Element element2 = this.kka().aal("City", false);
            element2.appendChild(this.kka().aac(((efw)object).DisplayName, "ResourceName", false));
            element2.appendChild(this.kka().aac(((efw)object).acac, "TimeData", false));
            if (this.abog == Filters$StructureStateFilters.All.ordinal()) {
                element2.appendChild(this.kka().aac(Filters$StructureStateFilters.getValueByOrdinal(((efw)object).gqi).name(), "Status", false));
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.kka().aal("GridHiddenColumns", false);
        if (this.abog != Filters$StructureStateFilters.All.ordinal()) {
            object = this.kka().aac("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "Status");
            element3.appendChild((Node)object);
        }
        node.appendChild(element3);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aak((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.gql = null;
        this.abzz = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

