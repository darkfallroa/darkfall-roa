// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Map;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.object.clan.SFClanOperationsResult;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class eco
extends ecb {
    private SFGUID abpj = null;
    private Map abpk = ner.rzk();
    private List lfn = ner.rzj();
    private Map abpl = ner.rzk();
    private int abpm = 0;
    private static final int abpn = 0;
    private static final int abpo = 1;
    private static final int abpp = 2;
    private static final int abpq = 3;
    private static final int abpr = 4;
    private static final int abps = 5;
    private static final int abpt = 0;
    private static final int abpu = 1;
    private Map abpv = ner.rzk();
    private boolean abpw = false;

    public eco(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (!this.esz.equals(this.klx().abny)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.chq(this.klx().abnz);
    }

    private void chq(int n) {
        SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(n);
        int n2 = this.kly().kkn();
        this.abpw = sFClanAccessLevelType.canRemoveBannedPlayer();
        if (SFClanMemberOperations.isValidOrdinal(n2)) {
            SFClanMemberOperations sFClanMemberOperations = SFClanMemberOperations.getValueByOrdinal(n2);
            switch (sFClanMemberOperations) {
                case MemberUnban: {
                    if (!this.abpw) {
                        this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                        this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                        return;
                    }
                    this.kmx();
                    return;
                }
            }
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        if (!sFClanAccessLevelType.canSeeClanControlsBannedPlayers()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            return;
        }
        this.kmy();
    }

    private void kmx() {
        int[] nArray = this.kly().kkq();
        String[] stringArray = this.kly().kko();
        if (nArray == null || nArray.length == 0 || nArray[0] == -1 || stringArray == null || stringArray.length == 0 || stringArray.length != nArray.length) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        for (int i = 0; i < nArray.length; ++i) {
            int n = nArray[i];
            String string = stringArray[i];
            this.abpj = net.dwn(n);
            fax fax2 = (fax)this.MessageDelegator.aap(13836, this.getGUID(), this.esz);
            fax2.bgq(this.klx().abob.kle());
            fax2.aru(this.abpj);
            fax2.cle(SFClanMemberOperations.MemberUnban.ordinal());
            fax2.cld(this.klx().abnz);
            fax2.blt(this.abpm);
            this.MessageDelegator.abd(fax2);
            this.abpl.put(this.abpm, this.abpj);
            ++this.abpm;
            this.abpv.put(this.abpj, string);
        }
    }

    private void aab(fay fay2) {
        int n = fay2.hqo();
        String string = null;
        SFGUID sFGUID = (SFGUID)this.abpl.remove(n);
        if (sFGUID == null) {
            nhv.aav(5, "SFPlayerClanBannedPlayersHarvester", "handleClanMemberManagementRequestMessage() MESSAGE TAG [" + n + "] NOT IN MAP");
            assert (false);
            return;
        }
        String string2 = (String)this.abpv.get(sFGUID);
        switch (SFClanOperationsResult.getValueByOrdinal(fay2.kva())) {
            case REQUESTING_PLAYER_NOT_CLANMEMBER: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_REQUESTING_PLAYER_NOT_CLANMEMBER, new String[0]);
                this.abpk.put(sFGUID, string);
                break;
            }
            case INVALID_ACCESS_LEVEL: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_INVALID_ACCESS_LEVEL, new String[0]);
                this.abpk.put(sFGUID, string);
                break;
            }
            case PLAYER_IS_NOT_BANNED: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_PLAYER_IS_NOT_BANNED, string2);
                this.abpk.put(sFGUID, string);
                this.bfz(sFGUID);
                break;
            }
            case PLAYER_UNBANNED: {
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_TARGET_PLAYER_UNBANNED, string2);
                this.abpk.put(sFGUID, string);
                this.bfz(sFGUID);
                break;
            }
            default: {
                nhv.aav(5, "SFPlayerClanBannedPlayersHarvester", "handleClanMemberManagementRequestMessage() UNKNOWN RESULT [" + fay2.kva() + "]");
                assert (false);
                string = SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_NO_RESULT, new String[0]);
                this.abpk.put(sFGUID, string);
            }
        }
    }

    private void bfz(SFGUID sFGUID) {
        assert (sFGUID != null);
        String string = "Delete  FROM clan_banned_list WHERE GameID=" + SFDarkfallConfig.abkw + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + this.klx().abny.getGUID() + " AND   CharacterID=" + sFGUID.getObjectSpaceGUID();
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
        if (this.abpl.isEmpty()) {
            this.kmw();
            this.kjz();
        }
    }

    private void kmw() {
        this.kka().aub(this.kkb());
        Element element = this.kka().aal("ResultNode", true);
        for (Map.Entry entry : this.abpk.entrySet()) {
            SFGUID sFGUID = (SFGUID)entry.getKey();
            String string = (String)entry.getValue();
            Element element2 = this.kka().aal("Result", false);
            element2.appendChild(this.kka().aax(sFGUID.getObjectSpaceGUID(), false));
            element2.appendChild(this.kka().aac(string, "Message", false));
            element.appendChild(element2);
        }
    }

    private void kmy() {
        Object object;
        String string = "login_characters";
        String string2 = "clan_banned_list";
        Object object2 = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object2 = " AND (LastName LIKE '%" + this.aayr + "%' || FirstName Like '%" + this.aayr + "%')";
        }
        Object object3 = "";
        if (this.lft != null && this.lfs != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = " Order By " + (String)object + " " + this.lfs;
        }
        object = " LIMIT " + this.lfq + ",20";
        String string3 = " inner join " + string + " on " + string2 + ".CharacterID=" + string + ".CharacterID  And " + string2 + ".GameID=" + string + ".GameID  And " + string2 + ".WorldID=" + string + ".WorldID";
        String string4 = "SELECT " + string2 + ".CharacterID,LastName,FirstName,Race,Gender,(SELECT COUNT(*) FROM clan_banned_list WHERE GameID=" + SFDarkfallConfig.abkw + " AND   WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object2 + ") AS `ROWS` FROM clan_banned_list" + string3 + " WHERE " + string2 + ".GameID=" + abkw + " AND   " + string2 + ".WorldID=" + abkx + " AND ClanGUID=" + this.klx().abny.getGUID() + (String)object2 + (String)object3 + (String)object;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string4);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (man2.qqw() == 0) {
            if (noo2.lrj() != 0) {
                nhv.aav(5, "SFPlayerClanBannedPlayersHarvester", "handleSqlResultMessage() REMOVE PLAYER FROM BANNED LIST FAILED.REQUESTING PLAYER " + String.valueOf(this.klx().abob.kle()));
                nhv.aav(5, "SFPlayerClanBannedPlayersHarvester", "handleSqlResultMessage() REMOVE PLAYER FROM BANNED LIST FAILED.FOR CLAN " + String.valueOf(this.klx().abny));
                nhv.aav(5, "SFPlayerClanBannedPlayersHarvester", "handleSqlResultMessage() ERROR CODE " + noo2.lrj());
            }
            return;
        }
        this.lfu = nopArray.length;
        ecq ecq2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            ecq2 = new ecq(this);
            block11: for (int j = 0; j < nojArray.length; ++j) {
                try {
                    if (nojArray[j] == null) continue;
                    switch (j) {
                        case 0: {
                            ecq2.dfe = Integer.parseInt(nojArray[j].toString());
                            break;
                        }
                        case 1: {
                            String string;
                            ecq2.LastName = string = nojArray[j].toString();
                            break;
                        }
                        case 2: {
                            String string;
                            ecq2.FirstName = string = nojArray[j].toString();
                            break;
                        }
                        case 3: {
                            String string;
                            int n = Integer.valueOf(nojArray[j].toString());
                            ecq2.jhw = string = SFDarkfallConstants.aal(n);
                            break;
                        }
                        case 4: {
                            String string;
                            int n = Integer.valueOf(nojArray[j].toString());
                            ecq2.jgz = string = SFDarkfallConstants.aau(n);
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) continue block11;
                            this.lfv = Integer.valueOf(nojArray[j].toString());
                            break;
                        }
                        default: {
                            assert (false) : "Field Value:" + nojArray[j].toString();
                            continue block11;
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.lfn.add(ecq2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Object object3;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.BannedPlayersHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.BannedPlayersHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.klx().abny);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Players", true);
        for (int i = 0; i < this.lfn.size(); ++i) {
            object3 = (ecq)this.lfn.get(i);
            object2 = ((ecq)object3).LastName;
            object = ((ecq)object3).FirstName;
            String string = ((ecq)object3).jhw;
            String string2 = ((ecq)object3).jgz;
            Element element2 = this.kka().aal("Player", false);
            element2.appendChild(this.kka().aax(((ecq)object3).dfe, false));
            element2.appendChild(this.kka().aac((String)object + " " + (String)object2, "FullName", false));
            element2.appendChild(this.kka().aac(string, "Race", false));
            element2.appendChild(this.kka().aac(string2, "Gender", false));
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.kka().aal("BannedActions", false);
        node.appendChild(element3);
        if (this.abpw) {
            object3 = this.kka().aal("PostData", false);
            object3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.BannedPlayersHarvester.ordinal()), "PostSave", false));
            object3.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberUnban.ordinal()), "PostType", false));
            node.appendChild((Node)object3);
            object2 = this.kka().aal("BannedAction", false);
            object2.appendChild(this.kka().aac(SFClanMemberOperations.MemberBan.getName(), "BannedActionName", false));
            object2.appendChild(this.kka().aac(String.valueOf(0), "BannedActionCheck", false));
            object2.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberBan.ordinal()), "BannedActionIndex", false));
            element3.appendChild((Node)object2);
            object = this.kka().aal("BannedAction", false);
            object.appendChild(this.kka().aac(SFClanMemberOperations.MemberUnban.getName(), "BannedActionName", false));
            object.appendChild(this.kka().aac(String.valueOf(1), "BannedActionCheck", false));
            object.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberUnban.ordinal()), "BannedActionIndex", false));
            element3.appendChild((Node)object);
        } else {
            object3 = this.kka().aal("GridHiddenColumns", false);
            object2 = this.kka().aac("", "GridHiddenColumn", false);
            object2.setAttribute("Index".toLowerCase(), "BannedActions");
            object3.appendChild((Node)object2);
            node.appendChild((Node)object3);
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
            case 13837: {
                this.aab((fay)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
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
    protected void kiy() {
        this.abpl = null;
        this.abpj = null;
        this.abpk = null;
        this.lfn = null;
        this.abpv = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

