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

public class eew
extends ecb {
    private static final long abwy = 86400000L;
    private static final long abwz = 259200000L;
    private static final long abxa = 604800000L;
    private static final int abxb = 0;
    private static final int abxc = 1;
    private static final int abxd = 2;
    private static final int abxe = 3;
    private static final int abxf = 4;
    private List aazu = ner.rzj();
    private int[] aazw = null;
    private int aazx = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();

    public eew(ecf ecf2) {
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
        this.knj();
    }

    private void knj() {
        Object object;
        Object object2;
        int n = this.klx().abnz;
        if (!SFClanAccessLevelType.getValueByOrdinal(n).canSeeNewsReel()) {
            this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACCESS_DENIED, new String[0]));
            this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
            this.kjz();
            return;
        }
        String string = "";
        this.aazw = this.kly().kmm();
        if (this.aazw == null) {
            this.aazw = Filters$NewsReelFilters.getDefaultValues();
            string = Filters$NewsReelFilters.getDefaultList(this.aazw);
        } else {
            object2 = new Filters$NewsReelFilters[this.aazw.length];
            for (int i = 0; i < this.aazw.length; ++i) {
                object = Filters$NewsReelFilters.getValueByOrdinal(this.aazw[i]);
                if (object == null) {
                    this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                    this.kka().klp().appendChild(this.kka().abj(this.klx().abny, false));
                    this.kjz();
                    assert (false);
                    return;
                }
                object2[i] = object;
            }
            string = Filters$NewsReelFilters.getEventsList(object2);
        }
        object2 = null;
        this.aazx = this.kly().kkj();
        if (!Filters$NewsReelTimeFilters.isValidOrdinal(this.aazx)) {
            this.aazx = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();
        }
        Filters$NewsReelTimeFilters filters$NewsReelTimeFilters = Filters$NewsReelTimeFilters.getValueByOrdinal(this.aazx);
        switch (filters$NewsReelTimeFilters) {
            case ONE_DAY: {
                object2 = new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis() - 86400000L);
                break;
            }
            case THREE_DAYS: {
                object2 = new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis() - 259200000L);
                break;
            }
            case MAXIMUM_DAYS: {
                object2 = new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis() - 604800000L);
                break;
            }
            default: {
                object2 = new Timestamp(this.getMessageDelegator().kbz().getTimeInMillis() - 86400000L);
            }
        }
        object = " And Timestamp >='" + String.valueOf(object2) + "'";
        String string2 = "SELECT TimeStamp,EventType,MainParameter,Parameters,(SELECT COUNT(*) FROM clan_all_events WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + string + ") AS `ROWS` FROM clan_all_events WHERE WorldID=" + abkx + " AND   GameID=" + abkw + " AND   ClanGUID=" + this.klx().abny.getGUID() + (String)object + string + " Order By TimeStamp Desc    LIMIT " + this.lfq + ",20";
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg("Darkfall_Read");
        mam2.blh(string2);
        this.MessageDelegator.aab(mam2);
    }

    private void abm(man man2) {
        assert (man2.qrc() != null);
        noo noo2 = man2.qrc();
        noh[] nohArray = noo2.sqk();
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.lfu = 0;
            this.kls();
            this.kjz();
            return;
        }
        this.lfu = nopArray.length;
        for (int i = 0; i < nopArray.length; ++i) {
            noj[] nojArray = nopArray[i].sqn();
            assert (nohArray.length == nojArray.length);
            String string = null;
            String string2 = null;
            String string3 = null;
            SFChatEntryConfig sFChatEntryConfig = null;
            bko bko2 = new bko();
            nlg[] nlgArray = null;
            nlg nlg2 = null;
            int n = 0;
            try {
                block10: for (int j = 0; j < nojArray.length; ++j) {
                    switch (j) {
                        case 0: {
                            string = nojArray[j].toString();
                            continue block10;
                        }
                        case 1: {
                            string2 = nojArray[j].toString();
                            continue block10;
                        }
                        case 2: {
                            string3 = nojArray[j].toString();
                            continue block10;
                        }
                        case 3: {
                            String string4 = nojArray[j].toString();
                            StringTokenizer stringTokenizer = new StringTokenizer(string4, ":::", false);
                            int n2 = 1;
                            nlgArray = new nlg[stringTokenizer.countTokens() + 1];
                            nlgArray[0] = new nly(string3);
                            while (stringTokenizer.hasMoreTokens()) {
                                String string5 = stringTokenizer.nextToken();
                                nly nly2 = new nly(string5);
                                nlgArray[n2] = nly2;
                                ++n2;
                            }
                            continue block10;
                        }
                        case 4: {
                            n = Integer.parseInt(nojArray[j].toString());
                            if (n <= this.lfv) continue block10;
                            this.lfv = n;
                        }
                    }
                }
            }
            catch (Exception exception) {
                continue;
            }
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType = SFChatConstants$ChatNotificationType.getValue(Integer.parseInt(string2));
            if (sFChatConstants$ChatNotificationType == null) continue;
            sFChatEntryConfig = bko2.aaa(sFChatConstants$ChatNotificationType, sFChatConstants$ChatNotificationType.ordinal());
            nlg2 = sFChatEntryConfig == null ? bko2.aaa(sFChatConstants$ChatNotificationType, -1, nlgArray) : bko2.aaa(sFChatEntryConfig, nlgArray);
            this.aazu.add(new nhz(string, nlg2.fjh()));
        }
        this.kls();
        this.kjz();
    }

    @Override
    protected void kls() {
        Object object;
        Element element;
        Document document = (Document)ebs.abko.get(SFWebGateClanRequest.NewsReelHarvester.getName());
        if (document == null) {
            this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ERROR_IN_PROCESSING, new String[0]));
            this.kjz();
            assert (false) : "Missing XML OBJECT For Harvester :" + SFWebGateClanRequest.NewsReelHarvester.getName();
            return;
        }
        Integer n = ebr.bfq(this.esz);
        this.kka().aaa(document, this.kkb(), this.klx().abob.klf(), n, this.abni, new nhz[0]);
        Node node = this.kka().klo();
        this.kka().aaa(node, this.lfq + 1, this.lfu, this.lfv);
        Element element2 = this.kka().aal("Events", false);
        for (nhz nhz2 : this.aazu) {
            element = this.kka().aal("Event", false);
            object = (String)nhz2.bszv;
            String string = this.atj((String)nhz2.bszw);
            element.appendChild(this.kka().aac((String)object, "TimeData", false));
            element.appendChild(this.kka().aac(string, "Text", false));
            element2.appendChild(element);
        }
        node.appendChild(element2);
        Element element3 = this.kka().aal("CurrentNewsReels", false);
        if (this.aazw != null) {
            for (int i = 0; i < this.aazw.length; ++i) {
                element = this.kka().aal("CurrentNewsReel", false);
                element.appendChild(this.kka().aac(String.valueOf(this.aazw[i]), "NewsReelIndex", false));
                element3.appendChild(element);
            }
        }
        node.appendChild(element3);
        Filters$NewsReelTimeFilters filters$NewsReelTimeFilters = Filters$NewsReelTimeFilters.getValueByOrdinal(this.aazx);
        element = this.kka().aal("CurrentTime", false);
        element.appendChild(this.kka().aac(filters$NewsReelTimeFilters.getName(), "TimeName", false));
        element.appendChild(this.kka().aac("New", "TimeLabel", false));
        element.appendChild(this.kka().aac(String.valueOf(filters$NewsReelTimeFilters.ordinal()), "TimeIndex", false));
        node.appendChild(element);
        if (this.abni) {
            object = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$NewsReelFilters.values().length; ++i) {
                Element element4 = this.kka().aal("NewsReelFilter", false);
                element4.appendChild(this.kka().aac(String.valueOf(Filters$NewsReelFilters.values()[i].ordinal()), "Index", false));
                element4.appendChild(this.kka().aac(Filters$NewsReelFilters.values()[i].getName(), "Name", false));
                element4.appendChild(this.kka().aac(Filters$NewsReelFilters.values()[i].getTootip(), "Description", false));
                if (Filters$NewsReelFilters.values()[i].isDefault()) {
                    element4.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Default", false));
                }
                object.appendChild(element4);
            }
            Element element5 = this.kka().aal("StatsGridLiveFilter", false);
            for (int i = 0; i < Filters$NewsReelTimeFilters.values().length; ++i) {
                Element element6 = this.kka().aal("TimeFilter", false);
                element6.appendChild(this.kka().aac(String.valueOf(Filters$NewsReelTimeFilters.values()[i].ordinal()), "Index", false));
                element6.appendChild(this.kka().aac(Filters$NewsReelTimeFilters.values()[i].getName(), "Name", false));
                element6.appendChild(this.kka().aac("New", "Label", false));
                if (Filters$NewsReelTimeFilters.values()[i].isDefault()) {
                    element6.appendChild(this.kka().aac(Boolean.TRUE.toString(), "Default", false));
                }
                element5.appendChild(element6);
            }
            node.appendChild((Node)object);
            node.appendChild(element5);
        }
    }

    private String atj(String string) {
        if (string == null) {
            return string;
        }
        return string.replaceAll("\\^\\w+?\\^", "");
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.abm((man)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    protected void kiy() {
        this.aazu = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

