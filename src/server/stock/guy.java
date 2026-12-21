// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import java.util.Set;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class guy
extends mh {
    private static final int gU = 0;
    private static final int gW = 1;
    private static final int gV = 2;
    private static final int gX = 3;
    private static final int gY = 4;
    private static final int frX = 5;
    private List gZ = kvs.cgy();
    private Set hJO = kvs.cgA();

    public guy(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeRecruits()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string2 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string2 = " AND (LastName LIKE '%" + this.tM + "%' || FirstName Like '%" + this.tM + "%')";
        }
        String string3 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string3 = " Order By " + string + " " + this.tN;
        }
        string = " Inner Join login_characters On login_characters.CharacterID=clan_application_list.CharacterID And login_characters.GameID=clan_application_list.GameID And login_characters.WorldID=clan_application_list.WorldID";
        String string4 = " LIMIT " + this.tK + "," + 20;
        String string5 = "SELECT clan_application_list.CharacterID,LastName,FirstName,Race,Gender,(SELECT COUNT(*) FROM clan_application_list" + string + " WHERE " + "clan_application_list" + ".GameID=" + hip.bba + " AND   " + "clan_application_list" + ".WorldID=" + hip.bbb + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string2 + ")" + " AS ROWS" + " FROM " + "clan_application_list" + string + " WHERE " + "clan_application_list" + ".GameID=" + hip.bba + " AND   " + "clan_application_list" + ".WorldID=" + hip.bbb + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + string2 + string3 + string4;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string5);
        this.MessageDelegator.b(bck2);
    }

    private void b(ekn ekn2) {
        Object object;
        int n2;
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        atp atp2 = null;
        for (n2 = 0; n2 < hiuArray.length; ++n2) {
            object = hiuArray[n2].bqM();
            assert (lpsArray.length == ((czn[])object).length);
            atp2 = new atp(this);
            for (int i2 = 0; i2 < ((czn[])object).length; ++i2) {
                try {
                    switch (i2) {
                        case 0: {
                            atp2.kT = bvd.jH(Integer.parseInt(object[i2].toString()));
                            break;
                        }
                        case 1: {
                            atp2.LastName = object[i2].toString();
                            break;
                        }
                        case 2: {
                            atp2.FirstName = object[i2].toString();
                            break;
                        }
                        case 3: {
                            atp2.bhi = igs.Cq(Integer.parseInt(object[i2].toString()));
                            break;
                        }
                        case 4: {
                            atp2.bhj = igs.Cy(Integer.parseInt(object[i2].toString()));
                            break;
                        }
                        case 5: {
                            if (this.tQ != 0) break;
                            this.tQ = Integer.parseInt(object[i2].toString());
                        }
                    }
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
            this.gZ.add(atp2);
        }
        if (this.gZ.isEmpty()) {
            this.d();
            this.Dt();
            return;
        }
        for (n2 = 0; n2 < this.gZ.size(); ++n2) {
            object = ((atp)this.gZ.get((int)n2)).kT;
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), (SFGUID)object);
            gmi2.mP(true);
            gmi2.bu = n2;
            this.MessageDelegator.w(gmi2);
            this.hJO.add(n2);
        }
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        if (!this.hJO.contains(n2)) {
            return;
        }
        if (!this.hJO.remove(n2)) {
            return;
        }
        atp atp2 = (atp)this.gZ.get(n2);
        if (atp2 != null) {
            ((atp)this.gZ.get((int)n2)).kS = aem2.getAlignment();
        }
        if (this.hJO.isEmpty()) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Element element;
        Object object3;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.RecruitsHarvester.getName());
        assert (document != null);
        Integer n2 = hdg.iN(this.bMN().eKK);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("Players", false);
        for (int i2 = 0; i2 < this.gZ.size(); ++i2) {
            object3 = (atp)this.gZ.get(i2);
            element = this.Dv().b("Player", false);
            element2.appendChild(element);
            object2 = ((atp)object3).kT;
            object = ((atp)object3).FirstName;
            String string = ((atp)object3).LastName;
            String string2 = ((atp)object3).bhi;
            String string3 = ((atp)object3).bhj;
            String string4 = String.valueOf(((atp)object3).kS);
            element.appendChild(this.Dv().d(((SFGUID)object2).getObjectSpaceGUID(), false));
            element.appendChild(this.Dv().b((String)object + " " + string, "FullName", false));
            element.appendChild(this.Dv().b(string2, "Race", false));
            element.appendChild(this.Dv().b(string3, "Gender", false));
            element.appendChild(this.Dv().b(string4, "Alignment", false));
        }
        node.appendChild(element2);
        Element element3 = this.Dv().b("PostData", false);
        element3.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ApplicationsToClanManagementAction.ordinal()), "PostSave", false));
        node.appendChild(element3);
        object3 = this.Dv().b("MemberActions", false);
        element = this.Dv().b("MemberAction", false);
        object3.appendChild(element);
        element.appendChild(this.Dv().b("Accept", "MemberActionName", false));
        element.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberJoin.ordinal()), "MemberActionIndex", false));
        element.appendChild(this.Dv().b("Accept", "MemberActionLabel", false));
        object3.appendChild(element);
        object2 = this.Dv().b("MemberAction", false);
        object3.appendChild((Node)object2);
        object2.appendChild(this.Dv().b("Reject", "MemberActionName", false));
        object2.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.ApplicationRejected.ordinal()), "MemberActionIndex", false));
        object2.appendChild(this.Dv().b("Reject", "MemberActionLabel", false));
        object3.appendChild(element);
        object = this.Dv().b("MemberAction", false);
        object3.appendChild((Node)object);
        object.appendChild(this.Dv().b("Ban", "MemberActionName", false));
        object.appendChild(this.Dv().b(String.valueOf(SFClanMemberOperations.MemberBan.ordinal()), "MemberActionIndex", false));
        object.appendChild(this.Dv().b("Ban", "MemberActionLabel", false));
        object3.appendChild(element);
        node.appendChild((Node)object3);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            case 12812: {
                this.a((aem)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.b((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.gZ = null;
        this.hJO = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

