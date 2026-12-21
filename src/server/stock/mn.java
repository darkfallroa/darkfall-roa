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
import spenefett.util.SFDarkfallConfig$SortSearchBy;
import spenefett.util.SFGUID;

public class mn
extends afz {
    private static final int uV = 6;
    private static final int uW = 0;
    private static final int uX = 1;
    private static final int uY = 2;
    private static final int mS = 3;
    private int uZ = Filters$TimeFilters.Day.ordinal();
    private List va = kvs.cgy();

    public mn(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2;
        String string = "clan_control_points_highscore_";
        this.uZ = this.bIe().bxI();
        if (!Filters$TimeFilters.isValidOrdinal(this.uZ)) {
            this.uZ = Filters$TimeFilters.Day.ordinal();
        }
        Filters$TimeFilters filters$TimeFilters = Filters$TimeFilters.getValueByOrdinal(this.uZ);
        switch (filters$TimeFilters) {
            case Day: {
                string = string + "day";
                break;
            }
            case Week: {
                string = string + "week";
                break;
            }
            case Month: {
                string = string + "month";
                break;
            }
            case AllTime: {
                string = string + "all_time";
                break;
            }
            default: {
                string = string + "day";
            }
        }
        String string2 = "";
        if (this.aqf != null && this.tM != null && SFDarkfallConfig$SortSearchBy.isValidOrdinal(n2 = hip.lG(this.aqf))) {
            switch (SFDarkfallConfig$SortSearchBy.getValueByOrdinal(n2)) {
                case CLAN_NAME: {
                    string2 = " AND " + this.aqf + " Like '%" + this.tM + "%')";
                    break;
                }
            }
        }
        n2 = 17;
        int n3 = this.bIe().bxK();
        if (n3 > 6) {
            n3 = 6;
        }
        if (n3 < 1) {
            this.tK = 0;
            n2 = 20;
        } else {
            this.tK = n3 * n2 + 3 - n2;
        }
        String string3 = " LIMIT " + this.tK + "," + n2;
        String string4 = "Select ClanGUID,ClanName,Cast(sum(Counter) As Unsigned) As Total,(SELECT COUNT(ClanGUID)  FROM " + string + " WHERE GameID=" + bba + " AND   WorldID=" + bbb + string2 + ") AS TOTAL_ENTRIES" + " From " + string + " Where GameID=" + bba + " And   WorldID=" + bbb + string2 + " Group By ClanName " + " Order By Total desc " + string3;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string4);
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
            SFGUID sFGUID = null;
            String string = null;
            int n2 = 0;
            try {
                block9: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            sFGUID = SFGUID.fromLong(Long.parseLong(cznArray[i3].toString()));
                            continue block9;
                        }
                        case 1: {
                            string = cznArray[i3].toString();
                            continue block9;
                        }
                        case 2: {
                            n2 = Integer.parseInt(cznArray[i3].toString());
                            continue block9;
                        }
                        case 3: {
                            if (this.tQ != 0) continue block9;
                            this.tQ = Integer.parseInt(cznArray[i3].toString());
                        }
                    }
                }
            }
            catch (NumberFormatException numberFormatException) {
                continue;
            }
            this.va.add(new hir(sFGUID, string, n2));
        }
        if (this.tQ > 100) {
            this.tQ = 100;
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Element element;
        Document document = (Document)fin.gdy.get(SFWebGateJournalRequest.HighscoreControlPoints.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT Harvester :" + SFWebGateJournalRequest.HighscoreControlPoints.getName();
            return;
        }
        this.Dv().a(document, this.Dw(), this.bId().eNN.amk(), null, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().c(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("Entries", false);
        node.appendChild(element2);
        Element element3 = this.Dv().b("Clans", false);
        node.appendChild(element3);
        int n2 = 0;
        for (int i2 = 0; i2 < this.va.size(); ++i2) {
            n2 = this.tK + i2 + 1;
            hir hir2 = (hir)this.va.get(i2);
            element = i2 < 3 && this.bIe().bxK() < 1 ? this.Dv().b("Entry", false) : this.Dv().b("Clan", false);
            Element element4 = this.Dv().b(String.valueOf(n2), "Index", false);
            Element element5 = this.Dv().b((String)hir2.fGJ, "ClanName", false);
            Element element6 = this.Dv().b(String.valueOf(hir2.fGK), "Counter", false);
            element.appendChild(element4);
            element.appendChild(element5);
            element.appendChild(element6);
            if (i2 < 3 && this.bIe().bxK() < 1) {
                element2.appendChild(element);
                continue;
            }
            element3.appendChild(element);
        }
        Element element7 = this.Dv().b("StatsGridLiveFilter", false);
        for (int i3 = 0; i3 < Filters$TimeFilters.values().length; ++i3) {
            element = this.Dv().b("TimeFilter", false);
            element.appendChild(this.Dv().b(String.valueOf(Filters$TimeFilters.values()[i3].ordinal()), "Index", false));
            element.appendChild(this.Dv().b(Filters$TimeFilters.values()[i3].getNameForControlPointsHighscore(), "Name", false));
            if (i3 == this.uZ) {
                element.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Selected", false));
            }
            element7.appendChild(element);
        }
        node.appendChild(element7);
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
    protected void e() {
        this.va.clear();
        this.va = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

