// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.darkfall.SFDarkfallConstants;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edl
extends ecb {
    private static final int abte = 0;
    private static final int abtf = 1;
    private static final int abtg = 2;
    private static final int abth = 3;
    private static final int abti = 4;
    private static final int abtj = 5;
    private List lfn = ner.rzj();
    private Set abtk = ner.rzl();

    public edl(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        SFGUID sFGUID = this.klx().abny;
        if (sFGUID == null || !sFGUID.equals(this.esz)) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    private void kjd() {
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeRecruits()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Object object = "";
        if (this.aayr != null && !this.aayr.trim().isEmpty()) {
            object = " AND (LastName LIKE '%" + this.aayr + "%' || FirstName Like '%" + this.aayr + "%')";
        }
        Object object2 = "";
        if (this.lfs != null && this.lft != null && (string = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = " Order By " + string + " " + this.lfs;
        }
        string = " Inner Join login_characters On login_characters.CharacterID=clan_application_list.CharacterID And login_characters.GameID=clan_application_list.GameID And login_characters.WorldID=clan_application_list.WorldID";
        String string2 = " LIMIT " + this.lfq + ",20";
        String string3 = "SELECT clan_application_list.CharacterID,LastName,FirstName,Race,Gender,(SELECT COUNT(*) FROM clan_application_list" + string + " WHERE clan_application_list.GameID=" + SFDarkfallConfig.abkw + " AND   clan_application_list.WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + ") AS `ROWS` FROM clan_application_list" + string + " WHERE clan_application_list.GameID=" + SFDarkfallConfig.abkw + " AND   clan_application_list.WorldID=" + SFDarkfallConfig.abkx + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + (String)object2 + string2;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
        this.MessageDelegator.aab(mam2);
    }

    private void aax(man man2) {
        Object object;
        int n;
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (noo2.lrj() != 0) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.kjz();
            return;
        }
        this.lfu = nopArray.length;
        edm edm2 = null;
        for (n = 0; n < nopArray.length; ++n) {
            object = nopArray[n].sqn();
            assert (nohArray.length == ((noj[])object).length);
            edm2 = new edm(this);
            for (int i = 0; i < ((noj[])object).length; ++i) {
                try {
                    switch (i) {
                        case 0: {
                            edm2.dbz = net.dwn(Integer.parseInt(object[i].toString()));
                            break;
                        }
                        case 1: {
                            edm2.LastName = object[i].toString();
                            break;
                        }
                        case 2: {
                            edm2.FirstName = object[i].toString();
                            break;
                        }
                        case 3: {
                            edm2.jhw = SFDarkfallConstants.aal(Integer.parseInt(object[i].toString()));
                            break;
                        }
                        case 4: {
                            edm2.jgz = SFDarkfallConstants.aau(Integer.parseInt(object[i].toString()));
                            break;
                        }
                        case 5: {
                            if (this.lfv != 0) break;
                            this.lfv = Integer.parseInt(object[i].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.lfn.add(edm2);
        }
        if (this.lfn.isEmpty()) {
            this.kls();
            this.kjz();
            return;
        }
        for (n = 0; n < this.lfn.size(); ++n) {
            object = ((edm)this.lfn.get((int)n)).dbz;
            ery ery2 = (ery)this.MessageDelegator.aap(12812, this.getGUID(), (SFGUID)object);
            ery2.avf(true);
            ery2.nhn = n;
            this.MessageDelegator.abd(ery2);
            this.abtk.add(n);
        }
    }

    private void aaa(erz erz2) {
        int n = erz2.hqo();
        if (!this.abtk.contains(n)) {
            return;
        }
        if (!this.abtk.remove(n)) {
            return;
        }
        edm edm2 = (edm)this.lfn.get(n);
        if (edm2 != null) {
            ((edm)this.lfn.get((int)n)).dak = erz2.aqf();
        }
        if (this.abtk.isEmpty()) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Element element;
        Object object3;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.RecruitsHarvester.getName());
        assert (document != null);
        Integer n = ebr.bfq(this.klx().abny);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("Players", false);
        for (int i = 0; i < this.lfn.size(); ++i) {
            object3 = (edm)this.lfn.get(i);
            element = this.kka().aal("Player", false);
            element2.appendChild(element);
            object2 = ((edm)object3).dbz;
            object = ((edm)object3).FirstName;
            String string = ((edm)object3).LastName;
            String string2 = ((edm)object3).jhw;
            String string3 = ((edm)object3).jgz;
            String string4 = String.valueOf(((edm)object3).dak);
            element.appendChild(this.kka().aax(((SFGUID)object2).getObjectSpaceGUID(), false));
            element.appendChild(this.kka().aac((String)object + " " + string, "FullName", false));
            element.appendChild(this.kka().aac(string2, "Race", false));
            element.appendChild(this.kka().aac(string3, "Gender", false));
            element.appendChild(this.kka().aac(string4, "Alignment", false));
        }
        node.appendChild(element2);
        Element element3 = this.kka().aal("PostData", false);
        element3.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element3);
        object3 = this.kka().aal("MemberActions", false);
        element = this.kka().aal("MemberAction", false);
        object3.appendChild(element);
        element.appendChild(this.kka().aac("Accept", "MemberActionName", false));
        element.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberJoin.ordinal()), "MemberActionIndex", false));
        element.appendChild(this.kka().aac("Accept", "MemberActionLabel", false));
        object3.appendChild(element);
        object2 = this.kka().aal("MemberAction", false);
        object3.appendChild((Node)object2);
        object2.appendChild(this.kka().aac("Reject", "MemberActionName", false));
        object2.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.ApplicationRejected.ordinal()), "MemberActionIndex", false));
        object2.appendChild(this.kka().aac("Reject", "MemberActionLabel", false));
        object3.appendChild(element);
        object = this.kka().aal("MemberAction", false);
        object3.appendChild((Node)object);
        object.appendChild(this.kka().aac("Ban", "MemberActionName", false));
        object.appendChild(this.kka().aac(String.valueOf(SFClanMemberOperations.MemberBan.ordinal()), "MemberActionIndex", false));
        object.appendChild(this.kka().aac("Ban", "MemberActionLabel", false));
        object3.appendChild(element);
        node.appendChild((Node)object3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.kjz();
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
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
                this.aax((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.lfn = null;
        this.abtk = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

