// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.webgate.Filters$TimeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.journal.SFWebGateJournalRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class ehr
extends ehj {
    private static final int acei = 6;
    private static final int acej = 0;
    private static final int acek = 1;
    private static final int acel = 2;
    private static final int acem = 3;
    private int abav = Filters$TimeFilters.Day.ordinal();
    private List abui = ner.rzj();

    public ehr(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n;
        Object object = "clan_control_points_highscore_";
        this.abav = this.knv().kkj();
        if (!Filters$TimeFilters.isValidOrdinal(this.abav)) {
            this.abav = Filters$TimeFilters.Day.ordinal();
        }
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.abav);
        switch (filters$TimeFilters) {
            case Day: {
                object = (String)object + "day";
                break;
            }
            case Week: {
                object = (String)object + "week";
                break;
            }
            case Month: {
                object = (String)object + "month";
                break;
            }
            case AllTime: {
                object = (String)object + "all_time";
                break;
            }
            default: {
                object = (String)object + "day";
            }
        }
        Object object2 = "";
        if (this.acdl != null && this.aayr != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n = SFDarkfallConfig.bqo(this.acdl))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n)) {
                case CLAN_NAME: {
                    object2 = " AND " + this.acdl + " Like '%" + this.aayr + "%')";
                    break;
                }
            }
        }
        n = 17;
        int n2 = this.knv().kkl();
        if (n2 > 6) {
            n2 = 6;
        }
        if (n2 < 1) {
            this.lfq = 0;
            n = 20;
        } else {
            this.lfq = n2 * n + 3 - n;
        }
        String string = " LIMIT " + this.lfq + "," + n;
        String string2 = "Select ClanGUID,ClanName,Cast(sum(Counter) As Unsigned) As Total,(SELECT COUNT(ClanGUID)  FROM " + (String)object + " WHERE GameID=" + abkw + " AND   WorldID=" + abkx + (String)object2 + ") AS TOTAL_ENTRIES From " + (String)object + " Where GameID=" + abkw + " And   WorldID=" + abkx + (String)object2 + " Group By ClanName  Order By Total desc " + string;
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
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
            SFGUID sFGUID = null;
            String string = null;
            int n = 0;
            try {
                block9: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            sFGUID = SFGUID.fromLong(Long.parseLong(nojArray[j].toString()));
                            continue block9;
                        }
                        case 1: {
                            string = nojArray[j].toString();
                            continue block9;
                        }
                        case 2: {
                            n = Integer.parseInt(nojArray[j].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.lfv != 0) continue block9;
                            this.lfv = Integer.parseInt(nojArray[j].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.abui.add(new nlc(sFGUID, string, n));
        }
        if (this.lfv > 100) {
            this.lfv = 100;
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Element element;
        Document document = (Document)ebs.abko.get(SFWebGateJournalRequest.HighscoreControlPoints.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateJournalRequest.HighscoreControlPoints.getName();
            return;
        }
        this.kka().aaa(document, this.kkb(), this.knu().abob.klf(), null, this.acdo, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aac(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("Entries", false);
        node.appendChild(element2);
        Element element3 = this.kka().aal("Clans", false);
        node.appendChild(element3);
        int n = 0;
        for (int i = 0; i < this.abui.size(); ++i) {
            n = this.lfq + i + 1;
            nlc nlc2 = (nlc)this.abui.get(i);
            element = i < 3 && this.knv().kkl() < 1 ? this.kka().aal("Entry", false) : this.kka().aal("Clan", false);
            Element element4 = this.kka().aac(String.valueOf(n), "Index", false);
            Element element5 = this.kka().aac((String)nlc2.bszw, "ClanName", false);
            Element element6 = this.kka().aac(String.valueOf(nlc2.bszx), "Counter", false);
            element.appendChild(element4);
            element.appendChild(element5);
            element.appendChild(element6);
            if (i < 3 && this.knv().kkl() < 1) {
                element2.appendChild(element);
                continue;
            }
            element3.appendChild(element);
        }
        Element element7 = this.kka().aal("StatsGridLiveFilter", false);
        for (int i = 0; i < Filters$TimeFilters.values().length; ++i) {
            element = this.kka().aal("TimeFilter", false);
            element.appendChild(this.kka().aac(String.valueOf(Filters$TimeFilters.values()[i].ordinal()), "Index", false));
            element.appendChild(this.kka().aac(Filters$TimeFilters.values()[i].getNameForControlPointsHighscore(), "Name", false));
            if (i == this.abav) {
                element.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Selected", false));
            }
            element7.appendChild(element);
        }
        node.appendChild(element7);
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
    protected void kiy() {
        this.abui.clear();
        this.abui = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

