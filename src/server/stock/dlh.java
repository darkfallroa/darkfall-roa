// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class dlh
extends mh {
    private static final int blx = 0;
    private static final int euD = 1;
    private static final int i = 2;
    private static final int blz = 3;
    private static final int euE = 4;
    private static final int euF = 5;
    private static final int n = 6;
    private int euG = Filters$ChallengeFilters.Issued.ordinal();
    private int euH = Filters$ChallengeStatusFilters.All.ordinal();
    private List blD = kvs.cgy();

    public dlh(dzx dzx2) {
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
        if (sFGUID == null || !sFGUID.equals(this.L)) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SOURCE_PLAYER_IS_NOT_MEMBER_IN_CLAN, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        String string;
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester;
        int n2 = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (this.bMN().coM < n2) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string2 = this.bMO().oP();
        if (string2 == null || string2.trim().equals("")) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        string2 = "'" + string2 + "'";
        String string3 = "clan_challenge_history";
        String string4 = "clan_city_ownership_history";
        this.euG = this.bMO().bJP();
        if (!Filters$ChallengeFilters.isValidOrdinal(this.euG)) {
            this.euG = Filters$ChallengeFilters.Issued.ordinal();
        }
        Filters$ChallengeFilters filters$ChallengeFilters = Filters$ChallengeFilters.getValueByOrdinal(this.euG);
        this.euH = this.bMO().bJO();
        if (!Filters$ChallengeStatusFilters.isValidOrdinal(this.euH)) {
            this.euH = Filters$ChallengeStatusFilters.All.ordinal();
        }
        int n3 = -1;
        String string5 = "";
        String string6 = "";
        switch (filters$ChallengeFilters) {
            case Received: {
                n3 = Filters$CityHamletStatusFilters.TakenOver.ordinal();
                string5 = "Attacker";
                string6 = "Defender";
                break;
            }
            case Issued: {
                n3 = Filters$CityHamletStatusFilters.Lost.ordinal();
                string5 = "Defender";
                string6 = "Attacker";
            }
        }
        String string7 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string7 = string.equals("ClanName") ? " Order By " + string5 + string + " " + this.tN : " Order By " + string + " " + this.tN;
        }
        string = "";
        if (this.euH != Filters$ChallengeStatusFilters.All.ordinal()) {
            string = " And " + string6 + "ChallengeStatus=" + this.euH;
        }
        String string8 = "Select " + string3 + ".ChallengeID," + string5 + "ClanGUID," + string3 + ".ObjectName," + string6 + "ChallengeStatus," + "(SELECT COUNT(ObjectType) From " + string4 + " Where " + string4 + ".WorldID=" + bbb + " And " + string4 + ".GameID=" + bba + " And " + string4 + ".ChallengerClanGUID=" + string3 + ".AttackerClanGUID " + " And " + string4 + ".ChallengeID=" + string3 + ".ChallengeID  " + " And " + "ObjectStatus=" + n3 + " And " + "ObjectType=" + Filters$CityHamletFilters.City.ordinal() + " And " + "AttackerClanGUID=" + this.L.getGUID() + ") As NoOfLostCities, " + "(SELECT COUNT(ObjectType) From " + string4 + " Where " + string4 + ".WorldID=" + bbb + " And " + string4 + ".GameID=" + bba + " And " + string4 + ".ChallengerClanGUID=" + string3 + ".AttackerClanGUID" + " And " + string4 + ".ChallengeID=" + string3 + ".ChallengeID " + " And " + "ObjectStatus=" + n3 + " And " + "ObjectType=" + Filters$CityHamletFilters.Hamlet.ordinal() + " And " + "AttackerClanGUID=" + this.L.getGUID() + ") As NoOfLostHamlets, " + "(SELECT COUNT(" + string5 + "ClanGUID) From " + string3 + " Where " + string3 + ".WorldID=" + bbb + " And " + string3 + ".GameID=" + bba + " And " + string6 + "ClanGUID=" + this.L.getGUID() + " And " + string5 + "ClanName=" + string2 + ")  As TotalRows " + " From " + string3 + "," + string4 + " Where " + string3 + ".WorldID=" + bbb + " And " + string3 + ".GameID=" + bba + " And " + string3 + "." + string6 + "ClanGUID=" + this.L.getGUID() + string + " And " + string5 + "ClanName=" + string2 + " GROUP BY " + string3 + ".ChallengeID" + string7;
        string8 = string8 + " LIMIT " + this.tK + "," + 20;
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
        fph fph2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            fph2 = new fph(this);
            try {
                block12: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            fph2.glu = Integer.parseInt(cznArray[i3].toString());
                            continue block12;
                        }
                        case 1: {
                            fph2.glv = SFGUID.fromLong(Long.parseLong(cznArray[i3].toString()));
                            continue block12;
                        }
                        case 2: {
                            fph2.fG = cznArray[i3].toString();
                            continue block12;
                        }
                        case 3: {
                            fph2.glw = Integer.parseInt(cznArray[i3].toString());
                            continue block12;
                        }
                        case 4: {
                            fph2.glx = Integer.parseInt(cznArray[i3].toString());
                            continue block12;
                        }
                        case 5: {
                            fph2.gly = Integer.parseInt(cznArray[i3].toString());
                            continue block12;
                        }
                        case 6: {
                            if (this.tQ != 0) continue block12;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.blD.add(fph2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        String string = this.euG == Filters$ChallengeFilters.Received.ordinal() ? SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.getName() : SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.getName();
        Document document = (Document)fin.gdy.get(string);
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + string;
            return;
        }
        Integer n2 = hdg.iN(this.bMN().eKK);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()), "PostCity", false));
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()), "PostHamlet", false));
        element.appendChild(this.Dv().b(String.valueOf(this.euH), "StatusFilter", false));
        element.appendChild(this.Dv().b(String.valueOf(this.euG), "ChallengeFilter", false));
        node.appendChild(element);
        Element element2 = this.Dv().b("Cities", false);
        for (int i2 = 0; i2 < this.blD.size(); ++i2) {
            fph fph2 = (fph)this.blD.get(i2);
            Element element3 = this.Dv().b("City", false);
            String string2 = String.valueOf(i2 + element3.hashCode() + 20);
            element3.appendChild(this.Dv().b(string2, "ID", false));
            String string3 = String.valueOf(fph2.glu);
            SFGUID sFGUID = fph2.glv;
            String string4 = fph2.fG;
            String string5 = Filters$ChallengeStatusFilters.getValueByOrdinal(fph2.glw).getName();
            String string6 = String.valueOf(fph2.glx);
            String string7 = String.valueOf(fph2.gly);
            element3.appendChild(this.Dv().b(sFGUID, false));
            element3.appendChild(this.Dv().b(string3, "ChallengeID", false));
            element3.appendChild(this.Dv().b(string4, "CityName", false));
            element3.appendChild(this.Dv().b(string5, "Status", false));
            element3.appendChild(this.Dv().b(string6, "NoCities", false));
            element3.appendChild(this.Dv().b(String.valueOf(Filters$CityHamletFilters.City.ordinal()), "CityFilter", false));
            element3.appendChild(this.Dv().b(string7, "NoHamlets", false));
            element3.appendChild(this.Dv().b(String.valueOf(Filters$CityHamletFilters.Hamlet.ordinal()), "HamletFilter", false));
            element2.appendChild(element3);
        }
        node.appendChild(element2);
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
        this.blD = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

