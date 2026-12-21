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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ecv
extends ecb {
    private static final int abqo = 0;
    private static final int abqp = 1;
    private static final int abqq = 2;
    private static final int abqr = 3;
    private static final int abqs = 4;
    private static final int abqt = 5;
    private static final int abqu = 6;
    private int abqk = Filters$ChallengeFilters.Issued.ordinal();
    private int abqv = Filters$ChallengeStatusFilters.All.ordinal();
    private List abqw = ner.rzj();

    public ecv(ecf ecf2) {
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
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester;
        int n = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (this.klx().abnz < n) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Object object2 = this.kly().awc();
        if (object2 == null || ((String)object2).trim().equals("")) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        object2 = "'" + (String)object2 + "'";
        String string = "clan_challenge_history";
        String string2 = "clan_city_ownership_history";
        this.abqk = this.kly().kmg();
        if (!Filters$ChallengeFilters.isValidOrdinal(this.abqk)) {
            this.abqk = Filters$ChallengeFilters.Issued.ordinal();
        }
        Filters$ChallengeFilters filters$ChallengeFilters = Filters$ChallengeFilters.getValueByOrdinal(this.abqk);
        this.abqv = this.kly().kmf();
        if (!Filters$ChallengeStatusFilters.isValidOrdinal(this.abqv)) {
            this.abqv = Filters$ChallengeStatusFilters.All.ordinal();
        }
        int n2 = -1;
        String string3 = "";
        String string4 = "";
        switch (filters$ChallengeFilters) {
            case Received: {
                n2 = Filters$CityHamletStatusFilters.TakenOver.ordinal();
                string3 = "Attacker";
                string4 = "Defender";
                break;
            }
            case Issued: {
                n2 = Filters$CityHamletStatusFilters.Lost.ordinal();
                string3 = "Defender";
                string4 = "Attacker";
            }
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = ((String)object).equals("ClanName") ? " Order By " + string3 + (String)object + " " + this.lfs : " Order By " + (String)object + " " + this.lfs;
        }
        object = "";
        if (this.abqv != Filters$ChallengeStatusFilters.All.ordinal()) {
            object = " And " + string4 + "ChallengeStatus=" + this.abqv;
        }
        String string5 = "Select " + string + ".ChallengeID," + string3 + "ClanGUID," + string + ".ObjectName," + string4 + "ChallengeStatus,(SELECT COUNT(ObjectType) From " + string2 + " Where " + string2 + ".WorldID=" + abkx + " And " + string2 + ".GameID=" + abkw + " And " + string2 + ".ChallengerClanGUID=" + string + ".AttackerClanGUID  And " + string2 + ".ChallengeID=" + string + ".ChallengeID   And ObjectStatus=" + n2 + " And ObjectType=" + Filters$CityHamletFilters.City.ordinal() + " And AttackerClanGUID=" + this.esz.getGUID() + ") As NoOfLostCities, (SELECT COUNT(ObjectType) From " + string2 + " Where " + string2 + ".WorldID=" + abkx + " And " + string2 + ".GameID=" + abkw + " And " + string2 + ".ChallengerClanGUID=" + string + ".AttackerClanGUID And " + string2 + ".ChallengeID=" + string + ".ChallengeID  And ObjectStatus=" + n2 + " And ObjectType=" + Filters$CityHamletFilters.Hamlet.ordinal() + " And AttackerClanGUID=" + this.esz.getGUID() + ") As NoOfLostHamlets, (SELECT COUNT(" + string3 + "ClanGUID) From " + string + " Where " + string + ".WorldID=" + abkx + " And " + string + ".GameID=" + abkw + " And " + string4 + "ClanGUID=" + this.esz.getGUID() + " And " + string3 + "ClanName=" + (String)object2 + ")  As TotalRows  From " + string + "," + string2 + " Where " + string + ".WorldID=" + abkx + " And " + string + ".GameID=" + abkw + " And " + string + "." + string4 + "ClanGUID=" + this.esz.getGUID() + (String)object + " And " + string3 + "ClanName=" + (String)object2 + " GROUP BY " + string + ".ChallengeID" + (String)object3;
        string5 = string5 + " LIMIT " + this.lfq + ",20";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string5);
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
        ecx ecx2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            ecx2 = new ecx(this);
            try {
                block12: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            ecx2.lnp = Integer.parseInt(nojArray[j].toString());
                            continue block12;
                        }
                        case 1: {
                            ecx2.abqz = SFGUID.fromLong(Long.parseLong(nojArray[j].toString()));
                            continue block12;
                        }
                        case 2: {
                            ecx2.gql = nojArray[j].toString();
                            continue block12;
                        }
                        case 3: {
                            ecx2.abra = Integer.parseInt(nojArray[j].toString());
                            continue block12;
                        }
                        case 4: {
                            ecx2.abrb = Integer.parseInt(nojArray[j].toString());
                            continue block12;
                        }
                        case 5: {
                            ecx2.abrc = Integer.parseInt(nojArray[j].toString());
                            continue block12;
                        }
                        case 6: {
                            if (this.lfv != 0) continue block12;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.abqw.add(ecx2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        String string = this.abqk == Filters$ChallengeFilters.Received.ordinal() ? SFWebGateClanRequest.ClanEmpireChallengesDetailsDefenceHarvester.getName() : SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.getName();
        Document document = (Document)ebs.abko.get(string);
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + string;
            return;
        }
        Integer n = ebr.bfq(this.klx().abny);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()), "PostCity", false));
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.ordinal()), "PostHamlet", false));
        element.appendChild(this.kka().aac(String.valueOf(this.abqv), "StatusFilter", false));
        element.appendChild(this.kka().aac(String.valueOf(this.abqk), "ChallengeFilter", false));
        node.appendChild(element);
        Element element2 = this.kka().aal("Cities", false);
        for (int i = 0; i < this.abqw.size(); ++i) {
            ecx ecx2 = (ecx)this.abqw.get(i);
            Element element3 = this.kka().aal("City", false);
            String string2 = String.valueOf(i + element3.hashCode() + 20);
            element3.appendChild(this.kka().aac(string2, "ID", false));
            String string3 = String.valueOf(ecx2.lnp);
            SFGUID sFGUID = ecx2.abqz;
            String string4 = ecx2.gql;
            String string5 = Filters$ChallengeStatusFilters.getValueByOrdinal(ecx2.abra).getName();
            String string6 = String.valueOf(ecx2.abrb);
            String string7 = String.valueOf(ecx2.abrc);
            element3.appendChild(this.kka().abj(sFGUID, false));
            element3.appendChild(this.kka().aac(string3, "ChallengeID", false));
            element3.appendChild(this.kka().aac(string4, "CityName", false));
            element3.appendChild(this.kka().aac(string5, "Status", false));
            element3.appendChild(this.kka().aac(string6, "NoCities", false));
            element3.appendChild(this.kka().aac(String.valueOf(Filters$CityHamletFilters.City.ordinal()), "CityFilter", false));
            element3.appendChild(this.kka().aac(string7, "NoHamlets", false));
            element3.appendChild(this.kka().aac(String.valueOf(Filters$CityHamletFilters.Hamlet.ordinal()), "HamletFilter", false));
            element2.appendChild(element3);
        }
        node.appendChild(element2);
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
        this.abqw = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

