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
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ecy
extends ecb {
    private static final int abrd = 0;
    private static final int abre = 1;
    private static final int abrf = 2;
    private static final int abrg = 3;
    private static final int abrh = 4;
    private static final int abri = 5;
    private static final int abrj = 6;
    private static final int abrk = 7;
    private static final int abrl = 8;
    private int abod = Filters$ChallengeFilters.Issued.ordinal();
    private int aboc = Filters$ChallengeStatusFilters.All.ordinal();
    private List abqw = ner.rzj();

    public ecy(ecf ecf2) {
        super(ecf2);
    }

    @Override
    public void eck() {
        if (this.esz == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
            this.kjz();
            return;
        }
        this.kjd();
    }

    protected void kjd() {
        Object object;
        SFWebGateClanRequest sFWebGateClanRequest = SFWebGateClanRequest.ClanEmpireChallengesHarvester;
        int n = sFWebGateClanRequest.getRequiredAccessLevel().ordinal();
        if (this.klx().abnz < n) {
            if (this.klx().abny != null) {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
                this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                this.kjz();
            } else {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
            }
            return;
        }
        this.abod = this.kly().kmg();
        if (!Filters$ChallengeFilters.isValidOrdinal(this.abod)) {
            this.abod = Filters$ChallengeFilters.Issued.ordinal();
        }
        Filters$ChallengeFilters filters$ChallengeFilters = Filters$ChallengeFilters.getValueByOrdinal(this.abod);
        this.aboc = this.kly().kmf();
        if (!Filters$ChallengeStatusFilters.isValidOrdinal(this.aboc)) {
            this.aboc = Filters$ChallengeStatusFilters.All.ordinal();
        }
        Filters$ChallengeStatusFilters filters$ChallengeStatusFilters = Filters$ChallengeStatusFilters.getValueByOrdinal(this.aboc);
        String string = "";
        String string2 = "";
        Object object2 = "";
        switch (filters$ChallengeFilters) {
            case Issued: {
                string2 = "Attacker";
                string = "Defender";
                if (this.aayr == null) break;
                object2 = " And DefenderClanName Like '%" + this.aayr + "%'";
                break;
            }
            case Received: {
                string2 = "Defender";
                string = "Attacker";
                if (this.aayr == null) break;
                object2 = " And AttackerClanName Like '%" + this.aayr + "%'";
                break;
            }
            default: {
                assert (false) : "Update Code";
                break;
            }
        }
        Object object3 = "";
        if (this.lfs != null && this.lft != null && (object = SFDarkfallConfig.bqn(this.lft)) != null) {
            object3 = ((String)object).equals("ClanName") ? " Order By " + string + (String)object + " " + this.lfs : " Order By " + (String)object + " " + this.lfs;
        }
        object = "";
        if (filters$ChallengeStatusFilters.ordinal() != Filters$ChallengeStatusFilters.All.ordinal()) {
            object = " And " + string2 + "ChallengeStatus =" + filters$ChallengeStatusFilters.ordinal();
        }
        long l = this.esz.getGUID();
        String string3 = "Select ChallengeID," + string + "ClanGUID," + string + "ClanName,ObjectGUID,ObjectName," + string2 + "ChallengeStatus,TimeStamp,EndTimeStamp,(Select count(" + string2 + "ClanGUID) FROM clan_challenge_history Where GameID =" + abkw + " And   WorldID =" + abkx + " And " + string2 + "ClanGUID =" + l + (String)object + (String)object2 + ") AS TotalRows from clan_challenge_history Where GameID =" + abkw + " And   WorldID =" + abkx + " And " + string2 + "ClanGUID =" + l + (String)object + (String)object2 + (String)object3 + " LIMIT " + this.lfq + ",20";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string3);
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
        eda eda2 = null;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            eda2 = new eda(this);
            block12: for (int j = 0; j < nojArray.length; ++j) {
                switch (j) {
                    case 0: {
                        eda2.abro = j + nojArray[j].toString() + i;
                        continue block12;
                    }
                    case 1: {
                        eda2.abrp = SFGUID.fromLong(Long.parseLong(nojArray[j].toString()));
                        continue block12;
                    }
                    case 2: {
                        eda2.fjk = nojArray[j].toString();
                        continue block12;
                    }
                    case 3: {
                        eda2.lms = SFGUID.fromLong(Long.parseLong(nojArray[j].toString()));
                        continue block12;
                    }
                    case 4: {
                        eda2.gql = nojArray[j].toString();
                        continue block12;
                    }
                    case 5: {
                        eda2.abra = Integer.parseInt(nojArray[j].toString());
                        continue block12;
                    }
                    case 6: {
                        eda2.abrq = nojArray[j].toString();
                        continue block12;
                    }
                    case 7: {
                        eda2.abrr = nojArray[j].toString();
                        continue block12;
                    }
                    case 8: {
                        if (this.lfv != 0) continue block12;
                        this.lfv = Integer.parseInt(nojArray[j].toString());
                    }
                }
            }
            this.abqw.add(eda2);
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Object object2;
        Object object3;
        boolean bl;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.ClanEmpireChallengesHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.ClanEmpireChallengesHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element = this.kka().aal("PostData", false);
        element.appendChild(this.kka().aac(String.valueOf(SFWebGateClanRequest.ClanEmpireChallengesDetailsHarvester.ordinal()), "PostClan", false));
        node.appendChild(element);
        boolean bl2 = this.klx().abny != null && this.klx().abny.equals(this.esz);
        boolean bl3 = bl = SFClanAccessLevelType.getRequiredRankToSeeChallengesDetails().ordinal() <= this.klx().abnz;
        if (bl2 && bl) {
            node.appendChild(this.kka().aac("TriggerCity", "CityActionCase", false));
        }
        Element element2 = this.kka().aal("Clans", false);
        for (int i = 0; i < this.abqw.size(); ++i) {
            object3 = (eda)this.abqw.get(i);
            SFGUID sFGUID = ((eda)object3).abrp;
            object2 = ((eda)object3).fjk;
            object = ((eda)object3).lms;
            String string = ((eda)object3).gql;
            int n2 = ((eda)object3).abra;
            String string2 = ((eda)object3).abrq;
            String string3 = ((eda)object3).abrr;
            Element element3 = this.kka().aal("Clan", false);
            element3.appendChild(this.kka().aac(String.valueOf(((SFGUID)object).getGUID() + (long)((eda)object3).abro.hashCode()), "ID", false));
            element3.appendChild(this.kka().abj(sFGUID, false));
            element3.appendChild(this.kka().aac(String.valueOf(i), "ID", false));
            element3.appendChild(this.kka().aac((String)object2, "ClanName", false));
            element3.appendChild(this.kka().aac(Filters$ChallengeStatusFilters.getValueByOrdinal(n2).getName(), "Status", false));
            element3.appendChild(this.kka().abk((SFGUID)object, false));
            element3.appendChild(this.kka().aac(string, "CityName", false));
            element3.appendChild(this.kka().aac(string2, "TimeData", false));
            if (this.aboc != Filters$ChallengeStatusFilters.Active.ordinal()) {
                if (Filters$ChallengeStatusFilters.getValueByOrdinal(n2) != Filters$ChallengeStatusFilters.Active) {
                    element3.appendChild(this.kka().aac(string3, "EndTimeData", false));
                } else {
                    element3.appendChild(this.kka().aac("In Progress.", "EndTimeData", false));
                }
            }
            element2.appendChild(element3);
        }
        node.appendChild(element2);
        if (this.abni) {
            Element element4 = this.kka().aal("StatsGridLiveFilters", false);
            object3 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$ChallengeStatusFilters.values().length; ++i) {
                object2 = this.kka().aal("StatusFilter", false);
                object2.appendChild(this.kka().aac(String.valueOf(Filters$ChallengeStatusFilters.values()[i].ordinal()), "Index", false));
                object2.appendChild(this.kka().aac(Filters$ChallengeStatusFilters.values()[i].getName(), "Name", false));
                if (i == this.aboc) {
                    object2.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                object3.appendChild((Node)object2);
            }
            element4.appendChild((Node)object3);
            Element element5 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$ChallengeFilters.values().length; ++i) {
                object = this.kka().aal("ChallengeFilter", false);
                object.appendChild(this.kka().aac(String.valueOf(Filters$ChallengeFilters.values()[i].ordinal()), "Index", false));
                object.appendChild(this.kka().aac(Filters$ChallengeFilters.values()[i].name(), "Name", false));
                if (i == this.abod) {
                    object.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
                }
                element5.appendChild((Node)object);
            }
            element4.appendChild(element5);
            node.appendChild(element4);
        }
        Element element6 = this.kka().aal("GridHiddenColumns", false);
        if (this.aboc != Filters$ChallengeStatusFilters.All.ordinal()) {
            object3 = this.kka().aac("", "GridHiddenColumn", false);
            object3.setAttribute("Index".toLowerCase(), "Status");
            element6.appendChild((Node)object3);
        }
        if (this.aboc == Filters$ChallengeStatusFilters.Active.ordinal()) {
            object3 = this.kka().aac("", "GridHiddenColumn", false);
            object3.setAttribute("Index".toLowerCase(), "EndTimeData");
            element6.appendChild((Node)object3);
        }
        node.appendChild(element6);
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

