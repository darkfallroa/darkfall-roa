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

public class egm
extends ecb {
    private static final int acbo = 0;
    private static final int acbp = 1;
    private static final int acbq = 2;
    private static final int acbr = 3;
    private static final int acbs = 4;
    private int abaw = Filters$VaultTypeFilters.Contributed.ordinal();
    private List acbb = ner.rzj();

    public egm(ecf ecf2) {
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
        String string2;
        String string3 = "login_characters";
        String string4 = "clan_vault_transactions";
        String string5 = " Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID";
        this.abaw = this.kly().kme();
        String string6 = string2 = this.abaw == -1 || this.abaw == Filters$VaultTypeFilters.Contributed.ordinal() ? " And Quantity > 0" : " And Quantity < 0";
        if (this.abaw == -1) {
            this.abaw = Filters$VaultTypeFilters.Contributed.ordinal();
        }
        Object object = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object = " AND (login_characters.FirstName Like '%" + this.aayr + "%' OR login_characters.LastName Like '%" + this.aayr + "%')";
        }
        Object object2 = "";
        if (this.lfs != null && this.lft != null && (string = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = !string.equals("FirstName") ? " Order By " + string + " " + this.lfs : " Order By login_characters.FirstName " + this.lfs;
        }
        string = " Group By ResourceName,FirstName,LastName ";
        String string7 = " LIMIT " + this.lfq + ",20";
        String string8 = "Select login_characters.FirstName,login_characters.LastName,ResourceName,Quantity,(SELECT COUNT(clan_vault_transactions.CharacterID)  FROM clan_vault_transactions Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID WHERE clan_vault_transactions.WorldID=" + SFDarkfallConfig.abkx + " AND   clan_vault_transactions.GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + string2 + ") AS `ROWS` FROM clan_vault_transactions Inner Join login_characters On  login_characters.CharacterID=clan_vault_transactions.CharacterID And login_characters.GameID=clan_vault_transactions.GameID And login_characters.WorldID=clan_vault_transactions.WorldID Where clan_vault_transactions.GameID=" + SFDarkfallConfig.abkw + " And   clan_vault_transactions.WorldID=" + SFDarkfallConfig.abkx + " AND   clan_vault_transactions. ClanGUID=" + this.klx().abny.getGUID() + (String)object + string2 + " Group By ResourceName,FirstName,LastName " + (String)object2 + string7;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string8);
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
        egn egn2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            Object[] objectArray = nopArray[i].sqn();
            assert (nohArray.length == objectArray.length);
            egn2 = new egn(this);
            try {
                block10: for (int j = 0; j < objectArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            egn2.FirstName = objectArray[j].toString();
                            continue block10;
                        }
                        case 1: {
                            egn2.LastName = objectArray[j].toString();
                            continue block10;
                        }
                        case 2: {
                            egn2.ResourceName = SFResourceConstants.aqc(objectArray[j].toString());
                            continue block10;
                        }
                        case 3: {
                            egn2.gjm = (int)Float.parseFloat(objectArray[j].toString());
                            continue block10;
                        }
                        case 4: {
                            if (this.lfv != 0) continue block10;
                            this.lfv = Integer.parseInt(objectArray[j].toString());
                            continue block10;
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFPlayerClanVaultStatisticsPlayersResourcesOverviewHarvester", "handleSqlResultMessage() Error " + Arrays.toString(objectArray));
                continue;
            }
            this.acbb.add(egn2);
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
            object = (egn)this.acbb.get(i);
            Element element3 = this.kka().aal("Player", false);
            element = this.kka().aac(((egn)object).FirstName + " " + ((egn)object).LastName, "FullName", false);
            Element element4 = this.kka().aac(((egn)object).ResourceName, "ResourceName", false);
            Element element5 = this.kka().aac(String.valueOf(Math.abs(((egn)object).gjm)), "Quantity", false);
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

