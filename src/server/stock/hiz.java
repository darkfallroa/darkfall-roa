// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.List;
import java.util.StringTokenizer;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.object.clan.SFClanAccessLevelType;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.framework.webgate.clan.SFWebGateClanRequest;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class hiz
extends mh {
    private static final long ilI = 86400000L;
    private static final long ilJ = 259200000L;
    private static final long ilK = 604800000L;
    private static final int TIMESTAMP = 0;
    private static final int ilL = 1;
    private static final int ilM = 2;
    private static final int ilN = 3;
    private static final int n = 4;
    private List ilO = kvs.cgy();
    private int[] ilP = null;
    private int ilQ = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();

    public hiz(dzx dzx2) {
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
        this.bqW();
    }

    private void bqW() {
        Object object;
        Object object2;
        int n2 = this.bMN().coM;
        if (!SFClanAccessLevelType.getValueByOrdinal(n2).canSeeNewsReel()) {
            this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
            this.Dt();
            return;
        }
        String string = "";
        this.ilP = this.bMO().bJV();
        if (this.ilP == null) {
            this.ilP = Filters$NewsReelFilters.getDefaultValues();
            string = Filters$NewsReelFilters.getDefaultList(this.ilP);
        } else {
            object2 = new Filters$NewsReelFilters[this.ilP.length];
            for (int i2 = 0; i2 < this.ilP.length; ++i2) {
                object = Filters$NewsReelFilters.getValueByOrdinal(this.ilP[i2]);
                if (object == null) {
                    this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                    this.Dv().oU().appendChild(this.Dv().b(this.bMN().eKK, false));
                    this.Dt();
                    assert (false);
                    return;
                }
                object2[i2] = object;
            }
            string = Filters$NewsReelFilters.getEventsList(object2);
        }
        object2 = null;
        this.ilQ = this.bMO().bxI();
        if (!Filters$NewsReelTimeFilters.isValidOrdinal(this.ilQ)) {
            this.ilQ = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();
        }
        Filters$NewsReelTimeFilters filters$NewsReelTimeFilters = Filters$NewsReelTimeFilters.getValueByOrdinal(this.ilQ);
        switch (filters$NewsReelTimeFilters) {
            case ONE_DAY: {
                object2 = new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis() - 86400000L);
                break;
            }
            case THREE_DAYS: {
                object2 = new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis() - 259200000L);
                break;
            }
            case MAXIMUM_DAYS: {
                object2 = new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis() - 604800000L);
                break;
            }
            default: {
                object2 = new Timestamp(this.getMessageDelegator().aKo().getTimeInMillis() - 86400000L);
            }
        }
        object = " And Timestamp >='" + object2 + "'";
        String string2 = "SELECT TimeStamp,EventType,MainParameter,Parameters,(SELECT COUNT(*) FROM clan_all_events WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + (String)object + string + ") AS ROWS" + " FROM " + "clan_all_events" + " WHERE WorldID=" + bbb + " AND   GameID=" + bba + " AND   ClanGUID=" + this.bMN().eKK.getGUID() + (String)object + string + " Order By TimeStamp Desc   " + " LIMIT " + this.tK + "," + 20;
        bck bck2 = (bck)this.MessageDelegator.b(259, this.getGUID(), crh.dTO);
        bck2.dw("Darkfall_Read");
        bck2.dx(string2);
        this.MessageDelegator.b(bck2);
    }

    private void s(ekn ekn2) {
        assert (ekn2.aDP() != null);
        hsy hsy2 = ekn2.aDP();
        lps[] lpsArray = hsy2.bxa();
        hiu[] hiuArray = hsy2.bxb();
        if (hiuArray == null || hiuArray.length == 0) {
            this.tP = 0;
            this.d();
            this.Dt();
            return;
        }
        this.tP = hiuArray.length;
        for (int i2 = 0; i2 < hiuArray.length; ++i2) {
            czn[] cznArray = hiuArray[i2].bqM();
            assert (lpsArray.length == cznArray.length);
            String string = null;
            String string2 = null;
            String string3 = null;
            SFChatEntryConfig sFChatEntryConfig = null;
            fuo fuo2 = new fuo();
            hbe[] hbeArray = null;
            hbe hbe2 = null;
            int n2 = 0;
            try {
                block10: for (int i3 = 0; i3 < cznArray.length; ++i3) {
                    switch (i3) {
                        case 0: {
                            string = cznArray[i3].toString();
                            continue block10;
                        }
                        case 1: {
                            string2 = cznArray[i3].toString();
                            continue block10;
                        }
                        case 2: {
                            string3 = cznArray[i3].toString();
                            continue block10;
                        }
                        case 3: {
                            String string4 = cznArray[i3].toString();
                            StringTokenizer stringTokenizer = new StringTokenizer(string4, ":::", false);
                            int n3 = 1;
                            hbeArray = new hbe[stringTokenizer.countTokens() + 1];
                            hbeArray[0] = new lns(string3);
                            while (stringTokenizer.hasMoreTokens()) {
                                String string5 = stringTokenizer.nextToken();
                                lns lns2 = new lns(string5);
                                hbeArray[n3] = lns2;
                                ++n3;
                            }
                            continue block10;
                        }
                        case 4: {
                            n2 = Integer.parseInt(cznArray[i3].toString());
                            if (n2 <= this.tQ) continue block10;
                            this.tQ = n2;
                        }
                    }
                }
            }
            catch (Exception exception) {
                continue;
            }
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(Integer.parseInt(string2));
            if (sFChatConstants$ChatNotificationType == null) continue;
            sFChatEntryConfig = fuo2.a(sFChatConstants$ChatNotificationType, sFChatConstants$ChatNotificationType.ordinal());
            hbe2 = sFChatEntryConfig == null ? fuo2.a(sFChatConstants$ChatNotificationType, -1, hbeArray) : fuo2.a(sFChatEntryConfig, hbeArray);
            this.ilO.add(new gms(string, hbe2.h()));
        }
        this.d();
        this.Dt();
    }

    @Override
    protected void d() {
        Object object;
        Element element;
        Document document = (Document)fin.gdy.get(SFWebGateClanRequest.NewsReelHarvester.getName());
        if (document == null) {
            this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.Dt();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.NewsReelHarvester.getName();
            return;
        }
        Integer n2 = hdg.iN(this.L);
        this.Dv().a(document, this.Dw(), this.bMN().eNN.amk(), n2, this.tR, new gms[0]);
        Node node = this.Dv().oT();
        this.Dv().a(node, this.tK + 1, this.tP, this.tQ);
        Element element2 = this.Dv().b("Events", false);
        for (gms gms2 : this.ilO) {
            element = this.Dv().b("Event", false);
            object = (String)gms2.fGI;
            String string = this.st((String)gms2.fGJ);
            element.appendChild(this.Dv().b((String)object, "TimeData", false));
            element.appendChild(this.Dv().b(string, "Text", false));
            element2.appendChild(element);
        }
        node.appendChild(element2);
        Element element3 = this.Dv().b("CurrentNewsReels", false);
        if (this.ilP != null) {
            for (int i2 = 0; i2 < this.ilP.length; ++i2) {
                element = this.Dv().b("CurrentNewsReel", false);
                element.appendChild(this.Dv().b(String.valueOf(this.ilP[i2]), "NewsReelIndex", false));
                element3.appendChild(element);
            }
        }
        node.appendChild(element3);
        Filters$NewsReelTimeFilters filters$NewsReelTimeFilters = Filters$NewsReelTimeFilters.getValueByOrdinal(this.ilQ);
        element = this.Dv().b("CurrentTime", false);
        element.appendChild(this.Dv().b(filters$NewsReelTimeFilters.getName(), "TimeName", false));
        element.appendChild(this.Dv().b("New", "TimeLabel", false));
        element.appendChild(this.Dv().b(String.valueOf(filters$NewsReelTimeFilters.ordinal()), "TimeIndex", false));
        node.appendChild(element);
        if (this.tR) {
            object = this.Dv().b("StatsGridLiveFilter", false);
            for (int i3 = 0; i3 < Filters$NewsReelFilters.values().length; ++i3) {
                Element element4 = this.Dv().b("NewsReelFilter", false);
                element4.appendChild(this.Dv().b(String.valueOf(Filters$NewsReelFilters.values()[i3].ordinal()), "Index", false));
                element4.appendChild(this.Dv().b(Filters$NewsReelFilters.values()[i3].getName(), "Name", false));
                element4.appendChild(this.Dv().b(Filters$NewsReelFilters.values()[i3].getTootip(), "Description", false));
                if (Filters$NewsReelFilters.values()[i3].isDefault()) {
                    element4.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Default", false));
                }
                object.appendChild(element4);
            }
            Element element5 = this.Dv().b("StatsGridLiveFilter", false);
            for (int i4 = 0; i4 < Filters$NewsReelTimeFilters.values().length; ++i4) {
                Element element6 = this.Dv().b("TimeFilter", false);
                element6.appendChild(this.Dv().b(String.valueOf(Filters$NewsReelTimeFilters.values()[i4].ordinal()), "Index", false));
                element6.appendChild(this.Dv().b(Filters$NewsReelTimeFilters.values()[i4].getName(), "Name", false));
                element6.appendChild(this.Dv().b("New", "Label", false));
                if (Filters$NewsReelTimeFilters.values()[i4].isDefault()) {
                    element6.appendChild(this.Dv().b(Boolean.TRUE.toString(), "Default", false));
                }
                element5.appendChild(element6);
            }
            node.appendChild((Node)object);
            node.appendChild(element5);
        }
    }

    private String st(String string) {
        if (string == null) {
            return string;
        }
        return string.replaceAll("\\^\\w+?\\^", "");
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 260: {
                this.s((ekn)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void e() {
        this.ilO = null;
        this.MessageDelegator.bv(this.getGUID());
    }
}

