// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeFilters;
import spenefett.gamelogic.framework.webgate.Filters$ChallengeStatusFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class avw
extends mh {
    private static final int blx = 0;
    private static final int uW = 1;
    private static final int uX = 2;
    private static final int bly = 3;
    private static final int i = 4;
    private static final int blz = 5;
    private static final int TIMESTAMP = 6;
    private static final int blA = 7;
    private static final int n = 8;
    private int blB = Filters$ChallengeFilters.Issued.ordinal();
    private int blC = Filters$ChallengeStatusFilters.All.ordinal();
    private List blD = kvs.cgy();

    public avw(dzx dzx2) {
        super(dzx2);
    }

    @Override
    public void b() {
        if (this.L == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.Dt();
            return;
        }
        this.c();
    }

    protected void c() {
        String string;
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanEmpireChallengesHarvester;
        int n2 = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (this.bMN().coM < n2) {
            if (this.bMN().eKK != null) {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                this.Dt();
            } else {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
            return;
        }
        this.blB = this.bMO().bJP();
        if (!Filters$ChallengeFilters.isValidOrdinal(this.blB)) {
            this.blB = Filters$ChallengeFilters.Issued.ordinal();
        }
        Filters$ChallengeFilters filters$ChallengeFilters = Filters$ChallengeFilters.getValueByOrdinal(this.blB);
        this.blC = this.bMO().bJO();
        if (!Filters$ChallengeStatusFilters.isValidOrdinal(this.blC)) {
            this.blC = Filters$ChallengeStatusFilters.All.ordinal();
        }
        Filters$ChallengeStatusFilters filters$ChallengeStatusFilters = Filters$ChallengeStatusFilters.getValueByOrdinal(this.blC);
        String string2 = "";
        String string3 = "";
        String string4 = "";
        switch (filters$ChallengeFilters) {
            case Issued: {
                string3 = "Attacker";
                string2 = "Defender";
                if (this.tM == null) break;
                string4 = " And DefenderClanName Like '%" + this.tM + "%'";
                break;
            }
            case Received: {
                string3 = "Defender";
                string2 = "Attacker";
                if (this.tM == null) break;
                string4 = " And AttackerClanName Like '%" + this.tM + "%'";
                break;
            }
            default: {
                assert (false) : "Update Code";
                break;
            }
        }
        String string5 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string5 = string.equals("ClanName") ? " Order By " + string2 + string + " " + this.tN : " Order By " + string + " " + this.tN;
        }
        string = "";
        if (filters$ChallengeStatusFilters.ordinal() != Filters$ChallengeStatusFilters.All.ordinal()) {
            string = " And " + string3 + "ChallengeStatus =" + filters$ChallengeStatusFilters.ordinal();
        }
        long l2 = this.L.getGUID();
        String string6 = "Select ChallengeID," + string2 + "ClanGUID," + string2 + "ClanName,ObjectGUID,ObjectName," + string3 + "ChallengeStatus,TimeStamp,EndTimeStamp,(Select count(" + string3 + "ClanGUID) FROM " + "clan_challenge_history" + " Where GameID =" + bba + " And   WorldID =" + bbb + " And " + string3 + "ClanGUID =" + l2 + string + string4 + ") AS TotalRows from " + "clan_challenge_history" + " Where GameID =" + bba + " And   WorldID =" + bbb + " And " + string3 + "ClanGUID =" + l2 + string + string4 + string5 + " LIMIT " + this.tK + "," + 20;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string6);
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
        lee lee2 = null;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            lee2 = new lee(this);
            block12: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        lee2.kVM = i3 + cznArray[i3].toString() + i2;
                        continue block12;
                    }
                    case 1: {
                        lee2.kVN = SFGUID.fromLong(Long.parseLong(cznArray[i3].toString()));
                        continue block12;
                    }
                    case 2: {
                        lee2.K = cznArray[i3].toString();
                        continue block12;
                    }
                    case 3: {
                        lee2.kb = SFGUID.fromLong(Long.parseLong(cznArray[i3].toString()));
                        continue block12;
                    }
                    case 4: {
                        lee2.fG = cznArray[i3].toString();
                        continue block12;
                    }
                    case 5: {
                        lee2.glw = Integer.parseInt(cznArray[i3].toString());
                        continue block12;
                    }
                    case 6: {
                        lee2.kVO = cznArray[i3].toString();
                        continue block12;
                    }
                    case 7: {
                        lee2.kVP = cznArray[i3].toString();
                        continue block12;
                    }
                    case 8: {
                        if (this.tQ != 0) continue block12;
                        this.tQ = Integer.parseInt(cznArray[i3].toString());
                    }
                }
            }
            this.blD.add(lee2);
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Object object3;
        boolean bl2;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanEmpireChallengesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireChallengesHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("PostData", false);
        element.appendChild(this.Dv().b(String.valueOf(SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()), "PostClan", false));
        node.appendChild(element);
        boolean bl3 = this.bMN().eKK != null && this.bMN().eKK.equals(this.L);
        boolean bl4 = bl2 = SFClanAccessLevelType.getRequiredRankToSeeChallengesDetails().ordinal() <= this.bMN().coM;
        if (bl3 && bl2) {
            node.appendChild(this.Dv().b("TriggerCity", "CityActionCase", false));
        }
        Element element2 = this.Dv().b("Clans", false);
        for (int i2 = 0; i2 < this.blD.size(); ++i2) {
            object3 = (lee)this.blD.get(i2);
            SFGUID sFGUID = ((lee)object3).kVN;
            object2 = ((lee)object3).K;
            object = ((lee)object3).kb;
            String string = ((lee)object3).fG;
            int n3 = ((lee)object3).glw;
            String string2 = ((lee)object3).kVO;
            String string3 = ((lee)object3).kVP;
            Element element3 = this.Dv().b("Clan", false);
            element3.appendChild(this.Dv().b(String.valueOf(((SFGUID)object).getGUID() + (long)((lee)object3).kVM.hashCode()), "ID", false));
            element3.appendChild(this.Dv().b(sFGUID, false));
            element3.appendChild(this.Dv().b(String.valueOf(i2), "ID", false));
            element3.appendChild(this.Dv().b((String)object2, "ClanName", false));
            element3.appendChild(this.Dv().b(Filters$ChallengeStatusFilters.getValueByOrdinal(n3).getName(), "Status", false));
            element3.appendChild(this.Dv().c((SFGUID)object, false));
            element3.appendChild(this.Dv().b(string, "CityName", false));
            element3.appendChild(this.Dv().b(string2, "TimeData", false));
            if (this.blC != Filters$ChallengeStatusFilters.Active.ordinal()) {
                if (Filters$ChallengeStatusFilters.getValueByOrdinal(n3) != Filters$ChallengeStatusFilters.Active) {
                    element3.appendChild(this.Dv().b(string3, "EndTimeData", false));
                } else {
                    element3.appendChild(this.Dv().b("In Progress.", "EndTimeData", false));
                }
            }
            element2.appendChild(element3);
        }
        node.appendChild(element2);
        if (this.tR) {
            Element element4 = this.Dv().b("StatsGridLiveFilters", false);
            object3 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$ChallengeStatusFilters.values().length; ++i3) {
                object2 = this.Dv().b("StatusFilter", false);
                object2.appendChild(this.Dv().b(String.valueOf(Filters$ChallengeStatusFilters.values()[i3].ordinal()), "Index", false));
                object2.appendChild(this.Dv().b(Filters$ChallengeStatusFilters.values()[i3].getName(), "Name", false));
                if (i3 == this.blC) {
                    object2.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                object3.appendChild((Node)object2);
            }
            element4.appendChild((Node)object3);
            Element element5 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i4 = 0; i4 < Filters$ChallengeFilters.values().length; ++i4) {
                object = this.Dv().b("ChallengeFilter", false);
                object.appendChild(this.Dv().b(String.valueOf(Filters$ChallengeFilters.values()[i4].ordinal()), "Index", false));
                object.appendChild(this.Dv().b(Filters$ChallengeFilters.values()[i4].name(), "Name", false));
                if (i4 == this.blB) {
                    object.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
                }
                element5.appendChild((Node)object);
            }
            element4.appendChild(element5);
            node.appendChild(element4);
        }
        Element element6 = this.Dv().b("GridHiddenColumns", false);
        if (this.blC != Filters$ChallengeStatusFilters.All.ordinal()) {
            object3 = this.Dv().b("", "GridHiddenColumn", false);
            object3.setAttribute("Index".toLowerCase(), "Status");
            element6.appendChild((Node)object3);
        }
        if (this.blC == Filters$ChallengeStatusFilters.Active.ordinal()) {
            object3 = this.Dv().b("", "GridHiddenColumn", false);
            object3.setAttribute("Index".toLowerCase(), "EndTimeData");
            element6.appendChild((Node)object3);
        }
        node.appendChild(element6);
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

