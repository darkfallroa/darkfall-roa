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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class edc
extends ecb {
    private static final int abru = 0;
    private static final int abrv = 1;
    private static final int abrw = 0;
    private static final int abrx = 1;
    private static final int abry = 2;
    private static final int abrz = 3;
    private static final int absa = 4;
    private List absb = ner.rzj();
    private int aboe = Filters$CityHamletFilters.All.ordinal();
    private int abof = Filters$CityHamletStatusFilters.All.ordinal();
    private Filters$CityHamletFilters absc = null;
    private Filters$CityHamletStatusFilters absd = null;
    private boolean abse = false;
    private boolean absf = false;
    private int absg = 0;
    private int absh = 0;

    public edc(ecf ecf2) {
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
        this.kjd();
    }

    protected void kjd() {
        Object object;
        if (!SFClanAccessLevelType.getValueByOrdinal(this.klx().abnz).canSeeCities()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string = "clan_challenge_history";
        String string2 = "clan_city_ownership_history";
        Object object2 = "";
        if (this.aayr != null && !this.aayr.trim().equals("")) {
            object2 = " And clan_city_ownership_history.ObjectName Like '%" + this.aayr + "%'";
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = " Order By " + (String)object + " " + this.lfs;
        }
        this.aboe = this.kly().kmh();
        if (!Filters$CityHamletFilters.isValidOrdinal(this.aboe)) {
            this.aboe = Filters$CityHamletFilters.All.ordinal();
        }
        this.abof = this.kly().kmj();
        if (!Filters$CityHamletStatusFilters.isValidOrdinal(this.abof)) {
            this.abof = Filters$CityHamletStatusFilters.All.ordinal();
        }
        this.absc = Filters$CityHamletFilters.getValueByOrdinal(this.aboe);
        this.absd = Filters$CityHamletStatusFilters.getValueByOrdinal(this.abof);
        object = "";
        switch (this.absc) {
            case City: 
            case Hamlet: {
                object = " And ObjectType =" + this.absc.ordinal();
                break;
            }
        }
        Object object4 = "";
        Object object5 = "";
        switch (this.absd) {
            case Lost: 
            case TakenOver: {
                object4 = " And ObjectStatus=" + this.absd.ordinal();
                object5 = " And ObjectStatus=" + Filters$CityHamletStatusFilters.getOppositeValueByOrdinal(this.absd.ordinal()).ordinal();
                break;
            }
        }
        long l = this.klx().abny.getGUID();
        String string3 = " Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID";
        String string4 = "SELECT DefenderClanName As ClanName,clan_city_ownership_history.ObjectName,ObjectType,ObjectStatus,(Select count(clan_city_ownership_history.ObjectName) FROM clan_city_ownership_history Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID Where ChallengerClanGUID=" + l + (String)object4 + (String)object + (String)object2 + " And clan_city_ownership_history.GameID=" + abkw + " And clan_city_ownership_history.WorldID=" + abkx + ") AS TotalRows From clan_city_ownership_history Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID Where ChallengerClanGUID=" + l + (String)object4 + (String)object + (String)object2 + " And clan_city_ownership_history.GameID=" + abkw + " And clan_city_ownership_history.WorldID=" + abkx;
        String string5 = "Select AttackerClanName As ClanName,clan_city_ownership_history.ObjectName,ObjectType,ObjectStatus,(Select count(clan_city_ownership_history.ObjectName) FROM clan_city_ownership_history Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID Where DefenderClanGUID=" + l + (String)object5 + (String)object + (String)object2 + " And clan_city_ownership_history.GameID=" + abkw + " And clan_city_ownership_history.WorldID=" + abkx + ") AS TotalRows From clan_city_ownership_history Inner Join clan_challenge_history On  clan_challenge_history.GameID           =clan_city_ownership_history.GameID And clan_challenge_history.WorldID          =clan_city_ownership_history.WorldID And clan_challenge_history.ChallengeID      =clan_city_ownership_history.ChallengeID And clan_challenge_history.AttackerClanGUID =clan_city_ownership_history.ChallengerClanGUID Where DefenderClanGUID= " + l + (String)object5 + (String)object + (String)object2 + " And clan_city_ownership_history.GameID=" + abkw + " And clan_city_ownership_history.Worldid=" + abkx + (String)object3 + " LIMIT " + this.lfq + ",20";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string4);
        mam2.dmf(0);
        this.MessageDelegator.aab(mam2);
        mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string5);
        mam2.dmf(1);
        this.MessageDelegator.aab(mam2);
    }

    private void aak(man man2) {
        noo noo2 = man2.qrc();
        assert (noo2 != null);
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        boolean bl = false;
        ede ede2 = null;
        boolean bl2 = false;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            ede2 = new ede(this);
            block8: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        ede2.fjk = nojArray[j].toString();
                        continue block8;
                    }
                    case 1: {
                        ede2.absl = nojArray[j].toString();
                        continue block8;
                    }
                    case 2: {
                        ede2.absm = Filters$CityHamletFilters.getValueByOrdinal(Integer.parseInt(nojArray[j].toString())).name();
                        continue block8;
                    }
                    case 3: {
                        if (man2.qqw() == 1) {
                            ede2.absn = Filters$CityHamletStatusFilters.getValueByOrdinal(Integer.parseInt(nojArray[j].toString())).getName();
                            continue block8;
                        }
                        ede2.absn = Filters$CityHamletStatusFilters.getOppositeValueByOrdinal(Integer.parseInt(nojArray[j].toString())).getName();
                        continue block8;
                    }
                    case 4: {
                        if (this.lfv == 0) {
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                            continue block8;
                        }
                        if (this.abse && this.absf || bl || bl2) continue block8;
                        this.lfv += Integer.parseInt(nojArray[j].toString());
                        bl = true;
                    }
                }
            }
            bl2 = true;
            this.absb.add(ede2);
        }
        if (man2.qqw() == 0) {
            this.abse = true;
            this.absg = nopArray.length;
        }
        if (man2.qqw() == 1) {
            this.absf = true;
            this.absh = nopArray.length;
        }
        if (this.abse && this.absf) {
            this.lfu = this.absg + this.absh;
        }
        if (this.abse && this.absf) {
            this.kls();
            this.kjz();
        }
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Object object3;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireChallengesCitiesHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Cities", false);
        for (int i = 0; i < this.absb.size(); ++i) {
            object3 = (ede)this.absb.get(i);
            String string = ((ede)object3).fjk;
            object2 = ((ede)object3).absl;
            object = ((ede)object3).absm;
            String string2 = ((ede)object3).absn;
            Element element2 = this.kka().aal("City", false);
            element2.appendChild(this.kka().aac(String.valueOf(i), "ID", false));
            element2.appendChild(this.kka().aac(string, "ClanName", false));
            element2.appendChild(this.kka().aac((String)object2, "CityName", false));
            if (this.absc.ordinal() == Filters$CityHamletFilters.All.ordinal()) {
                element2.appendChild(this.kka().aac((String)object, "Type", false));
            }
            if (this.absd.ordinal() == Filters$CityHamletStatusFilters.All.ordinal()) {
                element2.appendChild(this.kka().aac(string2, "Status", false));
            }
            element.appendChild(element2);
        }
        node.appendChild(element);
        Element element3 = this.kka().aal("StatsGridLiveFilters", false);
        object3 = this.kka().aal("StatsGridLiveFilter", false);
        for (int i = 0; i < Filters$CityHamletFilters.values().length; ++i) {
            object2 = this.kka().aal("CityHamletFilter", false);
            object2.appendChild(this.kka().aac(String.valueOf(Filters$CityHamletFilters.values()[i].ordinal()), "Index", false));
            object2.appendChild(this.kka().aac(Filters$CityHamletFilters.values()[i].name(), "Name", false));
            if (i == this.aboe) {
                object2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
            }
            object3.appendChild((Node)object2);
        }
        element3.appendChild((Node)object3);
        Element element4 = this.kka().aal("StatsGridLiveFilter", false);
        for (int i = 0; i < Filters$CityHamletStatusFilters.values().length; ++i) {
            object = this.kka().aal("CityHamletStatusFilter", false);
            object.appendChild(this.kka().aac(String.valueOf(Filters$CityHamletStatusFilters.values()[i].ordinal()), "Index", false));
            object.appendChild(this.kka().aac(Filters$CityHamletStatusFilters.values()[i].getName(), "Name", false));
            if (i == this.abof) {
                object.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
            }
            element4.appendChild((Node)object);
        }
        element3.appendChild(element4);
        node.appendChild(element3);
        Element element5 = this.kka().aal("GridHiddenColumns", false);
        if (this.aboe != Filters$CityHamletFilters.All.ordinal()) {
            object = this.kka().aac("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "Type");
            element5.appendChild((Node)object);
        }
        if (this.abof != Filters$CityHamletStatusFilters.All.ordinal()) {
            object = this.kka().aac("", "GridHiddenColumn", false);
            object.setAttribute("Index".toLowerCase(), "Status");
            element5.appendChild((Node)object);
        }
        node.appendChild(element5);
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
        this.absc = null;
        this.absd = null;
        this.absb = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

