// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletFilters;
import spenefett.gamelogic.framework.webgate.Filters$CityHamletStatusFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class kyw
extends mh {
    private static final int kQl = 0;
    private static final int kQm = 1;
    private static final int uX = 0;
    private static final int i = 1;
    private static final int j = 2;
    private static final int kQn = 3;
    private static final int n = 4;
    private List kQo = kvs.cgy();
    private int o = Filters$CityHamletFilters.All.ordinal();
    private int jhf = Filters$CityHamletStatusFilters.All.ordinal();
    private Filters$CityHamletFilters kQp = null;
    private Filters$CityHamletStatusFilters kQq = null;
    private boolean kQr = false;
    private boolean kQs = false;
    private int kQt = 0;
    private int kQu = 0;

    public kyw(dzx dzx2) {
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
        if (!SFClanAccessLevelType.getValueByOrdinal(this.bMN().coM).canSeeCities()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string2 = "clan_challenge_history";
        String string3 = "clan_city_ownership_history";
        String string4 = "";
        if (this.tM != null && !this.tM.trim().equals("")) {
            string4 = " And clan_city_ownership_history.ObjectName Like '%" + this.tM + "%'";
        }
        String string5 = "";
        if (this.tN != null && this.tO != null && (string = hip.lF(this.tO)) != null) {
            string5 = " Order By " + string + " " + this.tN;
        }
        this.o = this.bMO().bJQ();
        if (!Filters$CityHamletFilters.isValidOrdinal(this.o)) {
            this.o = Filters$CityHamletFilters.All.ordinal();
        }
        this.jhf = this.bMO().bJS();
        if (!Filters$CityHamletStatusFilters.isValidOrdinal(this.jhf)) {
            this.jhf = Filters$CityHamletStatusFilters.All.ordinal();
        }
        this.kQp = Filters$CityHamletFilters.getValueByOrdinal(this.o);
        this.kQq = Filters$CityHamletStatusFilters.getValueByOrdinal(this.jhf);
        string = "";
        switch (this.kQp) {
            case City: 
            case Hamlet: {
                string = " And ObjectType =" + this.kQp.ordinal();
                break;
            }
        }
        String string6 = "";
        String string7 = "";
        switch (this.kQq) {
            case Lost: 
            case TakenOver: {
                string6 = " And ObjectStatus=" + this.kQq.ordinal();
                string7 = " And ObjectStatus=" + Filters$CityHamletStatusFilters.getOppositeValueByOrdinal(this.kQq.ordinal()).ordinal();
                break;
            }
        }
        long l2 = this.bMN().eKK.getGUID();
        String string8 = " Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID";
        String string9 = "SELECT DefenderClanName As ClanName,clan_city_ownership_history.ObjectName,ObjectType,ObjectStatus,(Select count(clan_city_ownership_history.ObjectName) FROM clan_city_ownership_history Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID Where ChallengerClanGUID=" + l2 + string6 + string + string4 + " And " + "clan_city_ownership_history" + ".GameID=" + bba + " And " + "clan_city_ownership_history" + ".WorldID=" + bbb + ") AS TotalRows From " + "clan_city_ownership_history" + " Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID" + " Where ChallengerClanGUID=" + l2 + string6 + string + string4 + " And " + "clan_city_ownership_history" + ".GameID=" + bba + " And " + "clan_city_ownership_history" + ".WorldID=" + bbb;
        String string10 = "Select AttackerClanName As ClanName,clan_city_ownership_history.ObjectName,ObjectType,ObjectStatus,(Select count(clan_city_ownership_history.ObjectName) FROM clan_city_ownership_history Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID Where DefenderClanGUID=" + l2 + string7 + string + string4 + " And " + "clan_city_ownership_history" + ".GameID=" + bba + " And " + "clan_city_ownership_history" + ".WorldID=" + bbb + ") AS TotalRows From " + "clan_city_ownership_history" + " Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID" + " Where DefenderClanGUID= " + l2 + string7 + string + string4 + " And " + "clan_city_ownership_history" + ".GameID=" + bba + " And " + "clan_city_ownership_history" + ".Worldid=" + bbb + string5 + " LIMIT " + this.tK + "," + 20;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string9);
        bck2.setContext(0);
        this.MessageDelegator.b(bck2);
        bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string10);
        bck2.setContext(1);
        this.MessageDelegator.b(bck2);
    }

    private void a(ekn ekn2) {
        hsy hsy2 = ekn2.aDP();
        assert (hsy2 != null);
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        boolean bl2 = false;
        cnd cnd2 = null;
        boolean bl3 = false;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            cnd2 = new cnd(this);
            block8: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                switch (i3) {
                    case 0: {
                        cnd2.K = cznArray[i3].toString();
                        continue block8;
                    }
                    case 1: {
                        cnd2.dNK = cznArray[i3].toString();
                        continue block8;
                    }
                    case 2: {
                        cnd2.dNL = Filters$CityHamletFilters.getValueByOrdinal(Integer.parseInt(cznArray[i3].toString())).name();
                        continue block8;
                    }
                    case 3: {
                        if (ekn2.getContext() == 1) {
                            cnd2.dNM = Filters$CityHamletStatusFilters.getValueByOrdinal(Integer.parseInt(cznArray[i3].toString())).getName();
                            continue block8;
                        }
                        cnd2.dNM = Filters$CityHamletStatusFilters.getOppositeValueByOrdinal(Integer.parseInt(cznArray[i3].toString())).getName();
                        continue block8;
                    }
                    case 4: {
                        if (this.tQ == 0) {
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                            continue block8;
                        }
                        if (this.kQr && this.kQs || bl2 || bl3) continue block8;
                        this.tQ += Integer.parseInt(cznArray[i3].toString());
                        bl2 = true;
                    }
                }
            }
            bl3 = true;
            this.kQo.add(cnd2);
        }
        if (ekn2.getContext() == 0) {
            this.kQr = true;
            this.kQt = hiuArray.length;
        }
        if (ekn2.getContext() == 1) {
            this.kQs = true;
            this.kQu = hiuArray.length;
        }
        if (this.kQr && this.kQs) {
            this.tP = this.kQt + this.kQu;
        }
        if (this.kQr && this.kQs) {
            this.d();
            this.Dt();
        }
    }

    @Override
    protected void d() {
        Object object;
        Object object2;
        Object object3;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element = this.Dv().b("Cities", false);
        for (int i2 = 0; i2 < this.kQo.size(); ++i2) {
            object3 = (cnd)this.kQo.get(i2);
            String string = ((cnd)object3).K;
            object2 = ((cnd)object3).dNK;
            object = ((cnd)object3).dNL;
            String string2 = ((cnd)object3).dNM;
            Element element2 = this.Dv().b("City", false);
            element2.appendChild(this.Dv().b(String.valueOf(i2), "ID", false));
            element2.appendChild(this.Dv().b(string, "ClanName", false));
            element2.appendChild(this.Dv().b((String)object2, "CityName", false));
            if (this.kQp.ordinal() == Filters$CityHamletFilters.All.ordinal()) {
                element2.appendChild(this.Dv().b((String)object, "Type", false));
            }
            if (this.kQq.ordinal() == Filters$CityHamletStatusFilters.All.ordinal()) {
                element2.appendChild(this.Dv().b(string2, "Status", false));
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.Dv().b("StatsGridLiveFilters", false);
        object3 = this.Dv().b("StatsGridLiveFilter", false);
        for (int i3 = 0; i3 < Filters$CityHamletFilters.values().length; ++i3) {
            object2 = this.Dv().b("CityHamletFilter", false);
            object2.appendChild(this.Dv().b(String.valueOf(Filters$CityHamletFilters.values()[i3].ordinal()), "Index", false));
            object2.appendChild(this.Dv().b(Filters$CityHamletFilters.values()[i3].name(), "Name", false));
            if (i3 == this.o) {
                object2.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
            }
            object3.appendChild((Node)object2);
        }
        element3.appendChild((Node)object3);
        Element element4 = this.Dv().b("StatsGridLiveFilter", false);
        for (int i4 = 0; i4 < Filters$CityHamletStatusFilters.values().length; ++i4) {
            object = this.Dv().b("CityHamletStatusFilter", false);
            object.appendChild(this.Dv().b(String.valueOf(Filters$CityHamletStatusFilters.values()[i4].ordinal()), "Index", false));
            object.appendChild(this.Dv().b(Filters$CityHamletStatusFilters.values()[i4].getName(), "Name", false));
            if (i4 == this.jhf) {
                object.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
            }
            element4.appendChild((Node)object);
        }
        element3.appendChild(element4);
        node.appendChild(element3);
        Element element5 = this.Dv().b("GridHiddenColumns", false);
        if (this.o != Filters$CityHamletFilters.All.ordinal()) {
            object = this.Dv().b("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "Type");
            element5.appendChild((Node)object);
        }
        if (this.jhf != Filters$CityHamletStatusFilters.All.ordinal()) {
            object = this.Dv().b("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "Status");
            element5.appendChild((Node)object);
        }
        node.appendChild(element5);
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
        this.kQp = null;
        this.kQq = null;
        this.kQo = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

