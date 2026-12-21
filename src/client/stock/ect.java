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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ect
extends ecb {
    private static final int abqe = 0;
    private static final int abqf = 1;
    private static final int abqg = 2;
    private static final int abqh = 3;
    private int abqi = Filters$CityHamletFilters.City.ordinal();
    private int abqj = Filters$CityHamletStatusFilters.TakenOver.ordinal();
    private int abqk = Filters$ChallengeFilters.Issued.ordinal();
    private int lnp = -1;
    private SFGUID aayw = null;
    private List abql = ner.rzj();

    public ect(ecf ecf2) {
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
        this.aayw = this.kly().kmq();
        if (this.aayw == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.lnp = this.kly().eii();
        if (this.lnp == -1) {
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
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester;
        int n = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (this.klx().abnz < n) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        Object object2 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object2 = " Order By " + (String)object + " " + this.lfs;
        }
        object = "";
        if (this.aayr != null && !this.aayr.trim().equals("")) {
            object = " And ObjectName Like '%" + this.aayr + "%'";
        }
        this.abqk = this.kly().kmg();
        if (!Filters$ChallengeFilters.isValidOrdinal(this.abqk)) {
            this.abqk = Filters$ChallengeFilters.Issued.ordinal();
        }
        Filters$ChallengeFilters filters$ChallengeFilters = Filters$ChallengeFilters.getValueByOrdinal(this.abqk);
        this.abqj = this.abqk == Filters$ChallengeFilters.Received.ordinal() ? Filters$CityHamletStatusFilters.TakenOver.ordinal() : Filters$CityHamletStatusFilters.Lost.ordinal();
        this.abqi = this.kly().kmh();
        if (!Filters$CityHamletFilters.isValidOrdinal(this.abqi)) {
            this.abqi = Filters$CityHamletFilters.City.ordinal();
        }
        String string = "clan_challenge_history";
        String string2 = "clan_city_ownership_history";
        String string3 = "";
        String string4 = "";
        switch (filters$ChallengeFilters) {
            case Received: {
                this.aayw = this.esz;
                string3 = "Attacker";
                string4 = "Defender";
                break;
            }
            case Issued: {
                this.aayw = this.klx().abny;
                string3 = "Defender";
                string4 = "Attacker";
            }
        }
        String string5 = " LIMIT " + this.lfq + ",20";
        String string6 = "Select " + string3 + "ClanName," + string2 + ".ObjectName,TimeStamp,(Select count(" + string2 + ".ObjectName) FROM " + string2 + " Where " + string2 + ".ChallengeID=" + this.lnp + " And " + string2 + ".GameID=" + abkw + " And " + string2 + ".WorldID=" + abkx + " And " + string4 + "ClanGUID=" + this.aayw.getGUID() + " And ObjectStatus=" + this.abqj + " And ObjectType=" + this.abqi + (String)object2 + (String)object + ") AS TotalRows From " + string2 + " Inner join " + string + " On " + string + "." + string4 + "ClanGUID=" + string2 + ".ChallengerClanGUID  And " + string + ".GameID=" + string2 + ".GameID  And " + string + ".WorldID=" + string2 + ".WorldID  And " + string + ".ChallengeID=" + string2 + ".ChallengeID  Where " + string2 + ".ChallengeID=" + this.lnp + " And " + string2 + ".GameID=" + abkw + " And " + string2 + ".WorldID=" + abkx + " And " + string4 + "ClanGUID=" + this.aayw.getGUID() + " And ObjectStatus=" + this.abqj + " And ObjectType=" + this.abqi + (String)object2 + (String)object + string5;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string6);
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
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            String string = null;
            String string2 = null;
            String string3 = null;
            block7: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        string = nojArray[j].toString();
                        continue block7;
                    }
                    case 1: {
                        string2 = nojArray[j].toString();
                        continue block7;
                    }
                    case 2: {
                        string3 = nojArray[j].toString();
                        continue block7;
                    }
                    case 3: {
                        if (this.lfv != 0) continue block7;
                        this.lfv = Integer.parseInt(nojArray[j].toString());
                    }
                }
            }
            this.abql.add(new nlc(string, string2, string3));
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireChallengesDetailsCitiesHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("Cities", false);
        int n2 = 0;
        for (nlc nlc2 : this.abql) {
            Element element2 = this.kka().aal("City", false);
            element2.appendChild(this.kka().aac(String.valueOf(n2), "ID", false));
            element2.appendChild(this.kka().aac((String)nlc2.bszw, "CityName", false));
            element2.appendChild(this.kka().aac((String)nlc2.bszx, "TimeData", false));
            element.appendChild(element2);
            ++n2;
        }
        node.appendChild(element);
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
        this.abql = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

