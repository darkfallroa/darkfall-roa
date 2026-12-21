// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Arrays;
import java.util.GregorianCalendar;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class egg
extends ecb {
    private static final int acau = 0;
    private static final int acav = 1;
    private static final int acaw = 2;
    private static final int acax = 3;
    private static final int acay = 4;
    private static final int acaz = 5;
    private static final int acba = 6;
    private int abav = Filters$TimeFilters.Day.ordinal();
    private int abaw = Filters$VaultTypeFilters.Contributed.ordinal();
    private List acbb = ner.rzj();

    public egg(ecf ecf2) {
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
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeInventoryContent()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        Object object;
        String string;
        String string2 = "login_characters";
        String string3 = "clan_vault_transactions";
        GregorianCalendar gregorianCalendar = this.MessageDelegator.kbz();
        int n = gregorianCalendar.get(7);
        int n2 = gregorianCalendar.get(2) + 1;
        int n3 = gregorianCalendar.get(1);
        boolean bl = true;
        this.abaw = this.kly().kme();
        String string4 = string = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
        if (this.abaw == -1) {
            this.abaw = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        Object object2 = "";
        this.abav = this.kly().kkj();
        if (!Filters$TimeFilters.isValidOrdinal(this.abav)) {
            this.abav = Filters$TimeFilters.Day.ordinal();
        }
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.abav);
        switch (filters$TimeFilters) {
            case AllTime: {
                break;
            }
            case Day: {
                object2 = " And Year(TimeStamp) = " + n3 + " And Month(TimeStamp) = " + n2 + " And DayOfWeek(TimeStamp) =" + n;
                break;
            }
            case Month: {
                object2 = " And Year(TimeStamp) = " + n3 + " And Month(TimeStamp) = " + n2;
                break;
            }
            case Week: {
                object2 = " And Year(TimeStamp) = " + n3 + " And Month(TimeStamp) = " + n2 + " And DayOfWeek(TimeStamp) >=1";
                break;
            }
            default: {
                object2 = " And Year(TimeStamp) = " + n3 + " And Month(TimeStamp) = " + n2 + " And DayOfWeek(TimeStamp) =" + n;
            }
        }
        Object object3 = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object3 = " AND (login_characters.FirstName Like '%" + this.aayr + "%' OR login_characters.LastName Like '%" + this.aayr + "%')";
        }
        Object object4 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object4 = !((String)object).equals("FirstName") ? " Order By " + (String)object + " " + this.lfs : " Order By login_characters.FirstName " + this.lfs;
        }
        object = " LIMIT " + this.lfq + ",20";
        String string5 = " Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID";
        String string6 = "Select clan_vault_transactions.CharacterID,login_characters.FirstName,login_characters.LastName,ResourceName,Quantity,Timestamp,(SELECT COUNT(clan_vault_transactions.CharacterID)  FROM clan_vault_transactions Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID WHERE clan_vault_transactions.WorldID=" + SFDarkfallConfig.abkx + " AND   clan_vault_transactions.GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object3 + string + (String)object2 + ") AS `ROWS` FROM clan_vault_transactions Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID WHERE clan_vault_transactions.WorldID=" + SFDarkfallConfig.abkx + " AND   clan_vault_transactions.GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object3 + string + (String)object2 + (String)object4 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string6);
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
        egi egi2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            egi2 = new egi(this);
            try {
                block12: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            egi2.dfe = Integer.parseInt(objectArray[j].toString());
                            continue block12;
                        }
                        case 1: {
                            egi2.FirstName = objectArray[j].toString();
                            continue block12;
                        }
                        case 2: {
                            egi2.LastName = objectArray[j].toString();
                            continue block12;
                        }
                        case 3: {
                            egi2.ResourceName = SFResourceConstants.aqc(objectArray[j].toString());
                            continue block12;
                        }
                        case 4: {
                            egi2.gjm = (int)Float.parseFloat(objectArray[j].toString());
                            continue block12;
                        }
                        case 5: {
                            egi2.abbc = objectArray[j].toString();
                            continue block12;
                        }
                        case 6: {
                            if (this.lfv != 0) continue block12;
                            this.lfv = Integer.parseInt(objectArray[j].toString());
                            continue block12;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerClanVaultStatisticsOverviewHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.acbb.add(egi2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Element element2;
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsOverviewHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element3 = this.kka().aal("Players", true);
        for (int i = 0; i < this.acbb.size(); ++i) {
            object = (egi)this.acbb.get(i);
            Element element4 = this.kka().aal("Player", false);
            element2 = this.kka().aac(((egi)object).FirstName + " " + ((egi)object).LastName, "FullName", false);
            element = this.kka().aax(((egi)object).dfe, false);
            Element element5 = this.kka().aac(((egi)object).ResourceName, "ResourceName", false);
            Element element6 = this.kka().aac(String.valueOf(Math.abs(((egi)object).gjm)), "Quantity", false);
            Element element7 = this.kka().aac(((egi)object).abbc, "TimeData", false);
            element4.appendChild(element2);
            element4.appendChild(element);
            element4.appendChild(element5);
            element4.appendChild(element6);
            element4.appendChild(element7);
            element3.appendChild(element4);
        }
        node.appendChild(element3);
        if (this.abni) {
            Element element8 = this.kka().aal("StatsGridLiveFilters", false);
            object = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$TimeFilters.values().length; ++i) {
                element2 = this.kka().aal("TimeFilter", false);
                element2.appendChild(this.kka().aac(String.valueOf(Filters$TimeFilters.values()[i].ordinal()), "Index", false));
                element2.appendChild(this.kka().aac(Filters$TimeFilters.values()[i].getName(), "Name", false));
                if (i == this.abav) {
                    element2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element2);
            }
            element8.appendChild((Node)object);
            Element element9 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$VaultTypeFilters.values().length; ++i) {
                element = this.kka().aal("TypeFilter", false);
                element.appendChild(this.kka().aac(String.valueOf(Filters$VaultTypeFilters.values()[i].ordinal()), "Index", false));
                element.appendChild(this.kka().aac(Filters$VaultTypeFilters.values()[i].name(), "Name", false));
                if (i == this.abaw) {
                    element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element9.appendChild(element);
            }
            element8.appendChild(element9);
            node.appendChild(element8);
        }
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
        this.acbb = null;
        this.lfs = null;
        this.lft = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

