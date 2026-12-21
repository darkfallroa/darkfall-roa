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
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.Filters$VaultTypeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ego
extends ecb {
    private static final int acbu = 0;
    private static final int acbv = 1;
    private static final int acbw = 2;
    private static final int acbx = 3;
    private int abaw = Filters$VaultTypeFilters.Contributed.ordinal();
    private List acbb = ner.rzj();

    public ego(ecf ecf2) {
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
        String string;
        String string2 = "login_characters";
        String string3 = "historic_characters";
        this.abaw = this.kly().kme();
        if (this.abaw == -1) {
            this.abaw = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        String string4 = this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? "clan_vault_transactions_players_contributed_overview" : "clan_vault_transactions_players_withdrawn_overview";
        String string5 = " Left Join login_characters On  login_characters.CharacterID=" + string4 + ".CharacterID And login_characters.GameID=" + string4 + ".GameID And login_characters.WorldID=" + string4 + ".WorldID Left Join historic_characters On  historic_characters.CharacterID=" + string4 + ".CharacterID And historic_characters.GameID=" + string4 + ".GameID And historic_characters.WorldID=" + string4 + ".WorldID";
        Object object = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object = " AND (if(" + string4 + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) Like '%" + this.aayr + "%')";
        }
        Object object2 = "";
        if (this.lfs != null && this.lft != null && (string = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = !string.equals("FirstName") ? " Order By " + string + " " + this.lfs : " Order By if(" + string4 + ".CharacterID<10000000,login_characters.FirstName,historic_characters.FirstName)" + this.lfs;
        }
        string = " Group By ResourceName,PlayerName ";
        String string6 = " LIMIT " + this.lfq + ",20";
        String string7 = "Select if(" + string4 + ".CharacterID<10000000,concat(login_characters.FirstName,' ',login_characters.LastName),concat(historic_characters.FirstName,' ',historic_characters.LastName)) As PlayerName,ResourceName,Quantity,(SELECT COUNT(" + string4 + ".CharacterID)  FROM " + string4 + string5 + " WHERE " + string4 + ".GameID=" + SFDarkfallConfig.abkw + " AND   " + string4 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + ") AS `ROWS` FROM " + string4 + string5 + " Where " + string4 + ".GameID=" + SFDarkfallConfig.abkw + " And   " + string4 + ".WorldID=" + SFDarkfallConfig.abkx + " AND   " + string4 + ".ClanGUID=" + this.klx().abny.getGUID() + (String)object + " Group By ResourceName,PlayerName " + (String)object2 + string6;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string7);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            assert (false);
            return;
        }
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        this.lfu = nopArray.length;
        if (nopArray.length == 0) {
            this.kls();
            this.kjz();
            return;
        }
        egp egp2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            egp2 = new egp(this);
            try {
                block9: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            egp2.dqb = objectArray[j].toString();
                            continue block9;
                        }
                        case 1: {
                            egp2.ResourceName = SFResourceConstants.aqc(objectArray[j].toString());
                            continue block9;
                        }
                        case 2: {
                            egp2.gjm = (int)Float.parseFloat(objectArray[j].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.lfv != 0) continue block9;
                            this.lfv = Integer.parseInt(objectArray[j].toString());
                            continue block9;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerClanVaultStatisticsPlayersResourcesOverviewHarvesterNew", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.acbb.add(egp2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Object object;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateClanRequest.ClanVaultStatisticsPlayerResourceOverviewHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("Players", true);
        for (int i = 0; i < this.acbb.size(); ++i) {
            object = (egp)this.acbb.get(i);
            Element element3 = this.kka().aal("Player", false);
            element = this.kka().aac(((egp)object).dqb, "FullName", false);
            Element element4 = this.kka().aac(((egp)object).ResourceName, "ResourceName", false);
            Element element5 = this.kka().aac(String.valueOf(Math.abs(((egp)object).gjm)), "Quantity", false);
            element3.appendChild(element);
            element3.appendChild(element4);
            element3.appendChild(element5);
            element2.appendChild(element3);
        }
        node.appendChild(element2);
        if (this.abni) {
            Element element6 = this.kka().aal("StatsGridLiveFilters", false);
            object = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$VaultTypeFilters.values().length; ++i) {
                element = this.kka().aal("TypeFilter", false);
                element.appendChild(this.kka().aac(String.valueOf(Filters$VaultTypeFilters.values()[i].ordinal()), "Index", false));
                element.appendChild(this.kka().aac(Filters$VaultTypeFilters.values()[i].name(), "Name", false));
                if (i == this.abaw) {
                    element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                object.appendChild(element);
            }
            element6.appendChild((Node)object);
            node.appendChild(element6);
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

