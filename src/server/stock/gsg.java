// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class gsg
extends mh {
    private static final int gU = 0;
    private static final int n = 1;
    private List hCG = kvs.cgy();
    private int qD = 0;
    private List gXJ = kvs.cgy();

    public gsg(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (!this.L.equals(this.bMN().eKK)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    private void c() {
        String string;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canPerformKillOnSightOperation()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        if (this.tM == null || this.tM.length() < 3) {
            this.d();
            this.Dt();
            return;
        }
        String string2 = "";
        if (this.tM != null && !this.tM.trim().isEmpty()) {
            string2 = " And  FirstName='" + this.tM + "'";
        }
        String string3 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string3 = " Order By " + string + " " + this.tN;
        }
        string = " LIMIT " + this.tK + "," + 20;
        String string4 = "SELECT CharacterID,(SELECT COUNT(*) FROM login_characters WHERE WorldID=" + hip.bbb + " AND GameID=" + hip.bba + " AND CharacterID Not In      (" + this.bMN().eNN.EC().getObjectSpaceGUID() + ")" + " AND Enabled=" + 1 + string2 + ")" + " AS ROWS FROM " + "login_characters" + " WHERE WorldID=" + hip.bbb + " AND GameID=" + hip.bba + " AND CharacterID Not In      (" + this.bMN().eNN.EC().getObjectSpaceGUID() + ")" + " AND Enabled=" + 1 + string2 + string3 + string;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string4);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        Object object;
        int n2;
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hsy2.getErrorCode() != 0) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
            this.Dt();
            return;
        }
        if (hiuArray == null || hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        ArrayList arrayList = kvs.cgy();
        for (n2 = 0; n2 < hiuArray.length; ++n2) {
            object = hiuArray[n2].bqM();
            assert (lpsArray.length == ((czn[])object).length);
            block8: for (int i2 = 0; i2 < ((czn[])object).length; ++i2) {
                try {
                    switch (i2) {
                        case 0: {
                            int n3 = Integer.valueOf(object[i2].toString());
                            SFGUID sFGUID = bvd.jH(n3);
                            arrayList.add(sFGUID);
                            break;
                        }
                        case 1: {
                            if (this.tQ != 0) continue block8;
                            this.tQ = Integer.valueOf(object[i2].toString());
                            break;
                        }
                        default: {
                            assert (false) : "Field Value:" + object[i2].toString();
                            continue block8;
                        }
                    }
                    continue;
                }
                catch (NullPointerException nullPointerException) {
                    continue;
                }
                catch (NumberFormatException numberFormatException) {
                    // empty catch block
                }
            }
        }
        if (arrayList.isEmpty()) {
            this.d();
            this.Dt();
            return;
        }
        for (n2 = 0; n2 < arrayList.size(); ++n2) {
            object = (SFGUID)arrayList.get(n2);
            gmi gmi2 = (gmi)this.MessageDelegator.a(12811, this.getGUID(), (SFGUID)object);
            gmi2.mP(true);
            gmi2.bu = this.qD;
            this.MessageDelegator.w(gmi2);
            this.hCG.add(this.qD);
            ++this.qD;
        }
    }

    private void a(aem aem2) {
        int n2 = aem2.ac();
        if (!this.hCG.contains(n2)) {
            return;
        }
        this.hCG.remove((Object)n2);
        this.gXJ.add(aem2);
        if (this.hCG.isEmpty()) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.GetAllPlayersInGame.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.GetAllPlayersInGame.getName();
            return;
        }
        Integer n2 = hdg.iN(this.bMN().eKK);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Players", true);
        for (int i2 = 0; i2 < this.gXJ.size(); ++i2) {
            aem aem2 = (aem)this.gXJ.get(i2);
            SFGUID sFGUID = aem2.cC();
            String string = aem2.ut();
            String string2 = aem2.us();
            String string3 = igs.Cq(aem2.uw());
            String string4 = igs.Cy(aem2.uy());
            String string5 = aem2.oP();
            SFClanAccessLevelType sFClanAccessLevelType = SFClanAccessLevelType.getValueByOrdinal(aem2.uB());
            String string6 = sFClanAccessLevelType != SFClanAccessLevelType.NoMember ? sFClanAccessLevelType.getAccessLevelName() : "";
            Element element2 = this.Dv().b("Player", false);
            element2.appendChild(this.Dv().d(sFGUID.getObjectSpaceGUID(), false));
            element2.appendChild(this.Dv().b(string2 + " " + string, "FullName", false));
            element2.appendChild(this.Dv().b(string3, "Race", false));
            element2.appendChild(this.Dv().b(string4, "Gender", false));
            if (this.L != null && !this.L.equals(bvd.cVR)) {
                element2.appendChild(this.Dv().b(string5, "Clan", false));
                element2.appendChild(this.Dv().b(string6, "RankName", false));
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.a((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                int n2 = lpv2.lqP;
                int n3 = lpv2.lqO;
                if (n3 != 12811) {
                    return;
                }
                if (!this.hCG.contains(n2)) {
                    return;
                }
                this.hCG.remove((Object)n2);
                if (!this.hCG.isEmpty()) break;
                this.d();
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
    protected void e() {
        this.gXJ = null;
        this.hCG = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

