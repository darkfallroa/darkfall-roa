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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class efx
extends ecb {
    private static final int acad = 0;
    private static final int acae = 1;
    private static final int acaf = 2;
    private static final int acag = 3;
    private static final int acah = 4;
    private static final int acai = 5;
    private int aboe = Filters$CityHamletFilters.All.ordinal();
    private int abog = Filters$StructureStateFilters.All.ordinal();
    private List abvb = ner.rzj();

    public efx(ecf ecf2) {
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

    protected void kjd() {
        Object object;
        int n;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeStructures()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.aboe = this.kly().kmh();
        if (!Filters$CityHamletFilters.isValidOrdinal(this.aboe)) {
            this.aboe = Filters$CityHamletFilters.All.ordinal();
        }
        this.abog = this.kly().kmi();
        if (!Filters$StructureStateFilters.isValidOrdinal(this.abog)) {
            this.abog = Filters$StructureStateFilters.All.ordinal();
        }
        Object object2 = "";
        this.aayr = this.kly().kku();
        if (this.aayr != null && !this.aayr.trim().equals("")) {
            object2 = " And ObjectName Like '%" + this.aayr + "%'";
        }
        Object object3 = "";
        if (this.lft != null && this.lfs != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.lft))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case RESOURCE_NAME: {
                    object3 = " Order By DisplayName " + this.lfs;
                    break;
                }
                default: {
                    object = SFDarkfallConfig.bqn(this.lft);
                    if (object == null) break;
                    object3 = " Order By " + (String)object + " " + this.lfs;
                }
            }
        }
        Object object4 = "";
        if (this.abog != Filters$StructureStateFilters.All.ordinal()) {
            object4 = " And Status=" + this.abog;
        }
        object = "";
        if (this.aboe != Filters$CityHamletFilters.All.ordinal()) {
            object = " And ObjectType=" + this.aboe;
        }
        String string = " LIMIT " + this.lfq + ",20";
        long l = this.klx().abny.getGUID();
        String string2 = "Select ObjectName,ObjectType,Status,DisplayName,count(DisplayName) As Quantity,(SELECT COUNT(Distinct DisplayName,ObjectName)  FROM clan_city_structure_history WHERE GameID=" + abkw + " AND   WorldID=" + abkx + " AND   ClanGUID=" + l + (String)object + (String)object4 + (String)object2 + ") AS `ROWS` FROM clan_city_structure_history WHERE GameID=" + abkw + " AND   WorldID=" + abkx + " AND   ClanGUID=" + l + (String)object + (String)object4 + (String)object2 + " Group By DisplayName,ObjectName " + (String)object3 + string;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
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
        efz efz2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            efz2 = new efz(this);
            try {
                block11: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            efz2.ahx = nojArray[j].toString();
                            continue block11;
                        }
                        case 1: {
                            efz2.Type = Integer.parseInt(nojArray[j].toString());
                            continue block11;
                        }
                        case 2: {
                            efz2.gqi = Integer.parseInt(nojArray[j].toString());
                            continue block11;
                        }
                        case 3: {
                            efz2.DisplayName = nojArray[j].toString();
                            continue block11;
                        }
                        case 4: {
                            efz2.Amount = Integer.parseInt(nojArray[j].toString());
                            continue block11;
                        }
                        case 5: {
                            if (this.lfv != 0) continue block11;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.abvb.add(efz2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Object object;
        Object object2;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanEmpireStructuresHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester:" + SFWebGateClanRequest.ClanEmpireStructuresHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("PostData", false);
        element2.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ClanEmpireStructuresDetailsHarvester.ordinal()), "PostCity", false));
        node.appendChild(element2);
        Element element3 = this.kka().aal("Cities", false);
        for (int i = 0; i < this.abvb.size(); ++i) {
            object2 = (efz)this.abvb.get(i);
            Element element4 = this.kka().aal("City", false);
            element4.appendChild(this.kka().aac(((efz)object2).ahx, "CityName", false));
            if (this.aboe == Filters$CityHamletFilters.All.ordinal()) {
                object = Filters$CityHamletFilters.getValueByOrdinal(((efz)object2).Type).name();
                element4.appendChild(this.kka().aac((String)object, "Type", false));
            }
            if (this.abog == Filters$StructureStateFilters.All.ordinal()) {
                object = Filters$StructureStateFilters.getValueByOrdinal(((efz)object2).gqi).name();
                element4.appendChild(this.kka().aac((String)object, "Status", false));
            }
            element4.appendChild(this.kka().aac(String.valueOf(i), "ID", false));
            element4.appendChild(this.kka().aac(String.valueOf(((efz)object2).Amount), "Quantity", false));
            element4.appendChild(this.kka().aac(((efz)object2).DisplayName, "ResourceName", false));
            element3.appendChild(element4);
        }
        node.appendChild(element3);
        Element element5 = this.kka().aal("StatsGridLiveFilters", false);
        object2 = this.kka().aal("StatsGridLiveFilter", false);
        for (int i = 0; i < Filters$CityHamletFilters.values().length; ++i) {
            object = this.kka().aal("CityHamletFilter", false);
            object.appendChild(this.kka().aac(String.valueOf(Filters$CityHamletFilters.values()[i].ordinal()), "Index", false));
            object.appendChild(this.kka().aac(Filters$CityHamletFilters.values()[i].name(), "Name", false));
            if (i == this.aboe) {
                object.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
            }
            object2.appendChild((Node)object);
        }
        element5.appendChild((Node)object2);
        Element element6 = this.kka().aal("StatsGridLiveFilter", false);
        for (int i = 0; i < Filters$StructureStateFilters.values().length; ++i) {
            element = this.kka().aal("StructureStateFilter", false);
            element.appendChild(this.kka().aac(String.valueOf(Filters$StructureStateFilters.values()[i].ordinal()), "Index", false));
            element.appendChild(this.kka().aac(Filters$StructureStateFilters.values()[i].name(), "Name", false));
            if (i == this.abog) {
                element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
            }
            element6.appendChild(element);
        }
        element5.appendChild(element6);
        node.appendChild(element5);
        Element element7 = this.kka().aal("GridHiddenColumns", false);
        if (this.abog != Filters$StructureStateFilters.All.ordinal()) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Status");
            element7.appendChild(element);
        }
        if (this.aboe != Filters$CityHamletFilters.All.ordinal()) {
            element = this.kka().aac("", "GridHiddenColumn", false);
            element.setAttribute("Index".toLowerCase(), "Type");
            element7.appendChild(element);
        }
        node.appendChild(element7);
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
        this.abvb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

