// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class hmx
extends mh {
    private static final int uX = 0;
    private static final int i = 1;
    private static final int TIMESTAMP = 2;
    private static final int n = 3;
    private int ipL = Filters$CityHamletFilters.City.ordinal();
    private int ipM = Filters$CityHamletStatusFilters.TakenOver.ordinal();
    private int euG = Filters$ChallengeFilters.Issued.ordinal();
    private int glu = -1;
    private SFGUID abE = null;
    private List ipN = kvs.cgy();

    public hmx(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        SFGUID sFGUID = this.bMN().eKK;
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.abE = this.bMO().bKa();
        if (this.abE == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.glu = this.bMO().bJX();
        if (this.glu == -1) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        String string;
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester;
        int n2 = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (this.bMN().coM < n2) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string2 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string2 = " Order By " + string + " " + this.tN;
        }
        string = "";
        if (this.tM != null && !this.tM.trim().equals("")) {
            string = " And ObjectName Like '%" + this.tM + "%'";
        }
        this.euG = this.bMO().bJP();
        if (!Filters$ChallengeFilters.isValidOrdinal(this.euG)) {
            this.euG = Filters$ChallengeFilters.Issued.ordinal();
        }
        Filters$ChallengeFilters filters$ChallengeFilters = Filters$ChallengeFilters.getValueByOrdinal(this.euG);
        this.ipM = this.euG == Filters$ChallengeFilters.Received.ordinal() ? Filters$CityHamletStatusFilters.TakenOver.ordinal() : Filters$CityHamletStatusFilters.Lost.ordinal();
        this.ipL = this.bMO().bJQ();
        if (!Filters$CityHamletFilters.isValidOrdinal(this.ipL)) {
            this.ipL = Filters$CityHamletFilters.City.ordinal();
        }
        String string3 = "clan_challenge_history";
        String string4 = "clan_city_ownership_history";
        String string5 = "";
        String string6 = "";
        switch (filters$ChallengeFilters) {
            case Received: {
                this.abE = this.L;
                string5 = "Attacker";
                string6 = "Defender";
                break;
            }
            case Issued: {
                this.abE = this.bMN().eKK;
                string5 = "Defender";
                string6 = "Attacker";
            }
        }
        String string7 = " LIMIT " + this.tK + "," + 20;
        String string8 = "Select " + string5 + "ClanName," + string4 + ".ObjectName,TimeStamp," + "(Select count(" + string4 + ".ObjectName) FROM " + string4 + " Where " + string4 + ".ChallengeID=" + this.glu + " And " + string4 + ".GameID=" + bba + " And " + string4 + ".WorldID=" + bbb + " And " + string6 + "ClanGUID=" + this.abE.getGUID() + " And ObjectStatus=" + this.ipM + " And ObjectType=" + this.ipL + string2 + string + ") AS TotalRows From " + string4 + " Inner join " + string3 + " On " + string3 + "." + string6 + "ClanGUID=" + string4 + ".ChallengerClanGUID " + " And " + string3 + ".GameID=" + string4 + ".GameID " + " And " + string3 + ".WorldID=" + string4 + ".WorldID " + " And " + string3 + ".ChallengeID=" + string4 + ".ChallengeID " + " Where " + string4 + ".ChallengeID=" + this.glu + " And " + string4 + ".GameID=" + bba + " And " + string4 + ".WorldID=" + bbb + " And " + string6 + "ClanGUID=" + this.abE.getGUID() + " And ObjectStatus=" + this.ipM + " And ObjectType=" + this.ipL + string2 + string + string7;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string8);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        this.tP = hiuArray.length;
        if (hiuArray.length == 0) {
            this.d();
            this.Dt();
            return;
        }
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            String string = null;
            String string2 = null;
            String string3 = null;
            block7: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        string = cznArray[i3].toString();
                        continue block7;
                    }
                    case 1: {
                        string2 = cznArray[i3].toString();
                        continue block7;
                    }
                    case 2: {
                        string3 = cznArray[i3].toString();
                        continue block7;
                    }
                    case 3: {
                        if (this.tQ != 0) continue block7;
                        this.tQ = Integer.parseInt(cznArray[i3].toString());
                    }
                }
            }
            this.ipN.add(new hir(string, string2, string3));
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Cities", false);
        int n3 = 0;
        for (hir hir2 : this.ipN) {
            Element element2 = this.Dv().b("City", false);
            element2.appendChild(this.Dv().b(String.valueOf(n3), "ID", false));
            element2.appendChild(this.Dv().b((String)hir2.fGJ, "CityName", false));
            element2.appendChild(this.Dv().b((String)hir2.fGK, "TimeData", false));
            element.appendChild(element2);
            ++n3;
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
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SYSTEM_ERROR_MESSAGE, new String[0]));
                this.Dt();
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.ipN = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

