// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.sql.Timestamp;
import java.util.List;
import java.util.StringTokenizer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatEntryConfig;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelFilters;
import spenefett.gamelogic.framework.webgate.Filters$NewsReelTimeFilters;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;

public class ebg
extends cgf {
    private static final long aazm = 86400000L;
    private static final long aazn = 259200000L;
    private static final long aazo = 604800000L;
    private static final int aazp = 0;
    private static final int aazq = 1;
    private static final int aazr = 2;
    private static final int aazs = 3;
    private static final int aazt = 4;
    private List aazu = ner.rzj();
    private List azgv = ner.rzj();
    private fbn aazv;
    private int[] aazw = null;
    private int aazx = Filters$NewsReelTimeFilters.ONE_DAY.ordinal();
    private int lfq = 0;
    private int lfu = 0;
    private int lfv = 20;
    private static final int aazy = 1000;

    public ebg(fbn fbn2) {
        this.aazv = fbn2;
    }

    public void eck() {
        SFGUID sFGUID = this.aazv.abab;
        if (sFGUID == null) {
            this.kjb();
            return;
        }
        this.kja();
    }

    private void kja() {
        Object object;
        Object object2;
        String string = "";
        this.aazw = this.aazv.agpy;
        if (this.aazw == null || this.aazw.length == 0) {
            this.aazw = Filters$NewsReelFilters.getDefaultValues();
            string = Filters$NewsReelFilters.getDefaultList(this.aazw);
        } else {
            object2 = new Filters$NewsReelFilters[this.aazw.length];
            for (int i = 0; i < this.aazw.length; ++i) {
                object = Filters$NewsReelFilters.getValueByOrdinal(this.aazw[i]);
                if (object == null) {
                    this.kjb();
                    return;
                }
                object2[i] = object;
            }
            string = Filters$NewsReelFilters.getEventsList(object2);
        }
        object2 = null;
        this.aazx = this.aazv.agpw;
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
        String string2 = "SELECT TimeStamp,EventType,MainParameter,Parameters,(SELECT COUNT(*) FROM clan_all_events WHERE WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.aazv.abab.getGUID() + (String)object + string + ") AS `ROWS` FROM clan_all_events WHERE WorldID=" + SFDarkfallConfig.abkx + " AND   GameID=" + SFDarkfallConfig.abkw + " AND   ClanGUID=" + this.aazv.abab.getGUID() + (String)object + string + " Order By TimeStamp Desc    LIMIT " + this.lfq + ",1000";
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
            this.ecl();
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
            this.azgv.add(Filters$NewsReelFilters.getFilterForEventType(sFChatConstants$ChatNotificationType.ordinal()).ordinal());
        }
        this.ecl();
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

    private void kjb() {
        this.ecl();
    }

    private void ecl() {
        fbo fbo2 = (fbo)this.MessageDelegator.aap(13959, this.GUID, this.aazv.aej());
        int n = 0;
        fbo2.agqa = new String[this.aazu.size()];
        fbo2.agpz = new String[this.aazu.size()];
        fbo2.cewc = new int[this.aazu.size()];
        for (nhz nhz2 : this.aazu) {
            fbo2.agpz[n] = (String)nhz2.bszv;
            fbo2.agqa[n] = (String)nhz2.bszw;
            fbo2.cewc[n] = (Integer)this.azgv.get(n);
            ++n;
        }
        this.MessageDelegator.abc(fbo2);
        this.kiy();
    }

    private void kiy() {
        this.aazu = null;
        this.azgv = null;
        this.MessageDelegator.aoi(this.getGUID());
    }
}

