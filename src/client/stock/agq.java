// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.io.Serializable;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMChannelSendType;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$GMRaceChannel$GMRace;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.middlewaremessage.SFMiddlewareLogMessage;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventSubType;
import spenefett.middlewaremessage.SFMiddlewareLogMessage$LogEventType;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.response.SFResponseBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;
import spenefett.util.SFVector3;

public class agq
extends cgf
implements cgj,
idw {
    private static final boolean dcp = true;
    private static final int dcq = 25;
    private static final int dcr = 4;
    private static final int dcs = 8;
    private static final int bywy = 2;
    private Map dct = ner.rzk();
    private Map dcu = ner.rzk();
    private Map dcv = ner.rzk();
    private Map dcw = ner.rzk();
    private Map bywz = ner.rzk();
    private Map dcx = ner.rzk();
    private Map dcy = ner.rzk();
    private Map dcz = ner.rzk();
    private Map dda = ner.rzk();
    private Map ddb = ner.rzk();
    private Map ddc = ner.rzk();
    private Map deh = ner.rzk();
    private Map ddd = ner.rzk();
    private static final float aojj = 50.0f;
    private static final float aojk = 1000.0f;
    private static final int chxl = 200;
    private Set dde = ner.rzl();
    private Set ddf = ner.rzl();
    private Set ddg = ner.rzl();
    private Set ddh = ner.rzl();
    private Set ddi = ner.rzl();
    private Set arsl = ner.rzl();
    public static final String arsm = "Game Master";
    private Set ddj = ner.rzl();
    private Set ddk = ner.rzl();
    private Set ddl = ner.rzl();
    private Set ddm = ner.rzl();
    private Set ddn = ner.rzl();
    private Set ddo = ner.rzl();
    private Set ddp = ner.rzl();
    private Set ddq = ner.rzl();
    private Map ddr = ner.rzk();
    private Map dds = ner.rzk();
    private Map byxb = ner.rzk();
    private Map ddu = ner.rzk();
    private Map ddv = ner.rzk();
    private static final long ddw = 4070908800000L;
    private static final String ddx = "'2099-01-01 00:00:00'";
    private List ddy = ner.rzj();
    private int ddz = 16;
    private int dea = 0;
    private Map deb = ner.rzk();
    private Map dec = ner.rzk();
    private Map ccdd = ner.rzk();
    private Map ccde = ner.rzk();
    private Set ccdk = ner.rzl();
    private Map ccgu = ner.rzk();
    private Map ccmg = ner.rzk();
    private static final long ccsu = 60000L;
    private Set ccsv = ner.rzl();
    private static final long ccsw = 10000L;
    private static final long ccts = 60000L;
    private Map ccxi = ner.rzk();
    private Map dee = ner.rzt();
    int def = 1;
    private idv cdeh = null;
    private static final long cdei = 600000L;
    private static final int cdej = 20;
    private long cdek = 0L;
    private int cdel = 0;

    private boolean aae(ags ags2) {
        return this.aad(ags2);
    }

    private boolean aad(ags ags2) {
        return ags2 != null && ags2.dep != null && ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal();
    }

    private boolean aaf(ags ags2) {
        return this.aad(ags2);
    }

    private boolean aaa(ags ags2, int n) {
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS.ordinal() && !SFChatConstants.RestrictRedsChatAccess) {
            return true;
        }
        if (this.aaf(ags2)) {
            return false;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS.ordinal()) {
            return SFChatConstants.OnlyRedCanWriteChaos && ags2.der == 2;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal()) {
            return SFChatConstants.RestrictRedsChatAccess && ags2.der == 1;
        }
        return false;
    }

    private static boolean ejh(int n) {
        return n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal();
    }

    private static boolean aab(ags ags2, int n) {
        return ags2 != null && agq.ejh(n) && ags2.der == 1;
    }

    private void aaj(ags ags2, euk euk2) {
        for (ags ags3 : new ArrayList(this.dcw.values())) {
            if (ags3 == null || ags3.dbz == null || ags3.der != 1 || this.aaa(ags2, ags3.dbz)) continue;
            euk euk3 = (euk)euk2.clone();
            euk3.bfa(ags3.dbz);
            this.MessageDelegator.abc(euk3);
        }
        boolean bl = euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal();
        this.aaa(bl ? "Recruitment Lawless" : "Faction Lawless", euk2);
    }

    private Map ejr(int n) {
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal()) {
            return this.dec;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal()) {
            return this.ccdd;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal()) {
            return this.ccde;
        }
        return null;
    }

    private double elm(int n) {
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal()) {
            return 900000.0;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal()) {
            return 15000.0;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal()) {
            return 900000.0;
        }
        return 0.0;
    }

    private boolean aac(ags ags2, int n) {
        return this.aaa(this.ejr(n), ags2) > 0L;
    }

    public boolean aby(SFGUID sFGUID) {
        return this.dct.containsKey(sFGUID);
    }

    public boolean abz(SFGUID sFGUID) {
        return this.dcu.containsKey(sFGUID);
    }

    public boolean aca(SFGUID sFGUID) {
        return this.dcv.containsKey(sFGUID);
    }

    public boolean acb(SFGUID sFGUID) {
        return this.dcw.containsKey(sFGUID);
    }

    public boolean ack(String string) {
        return this.dcx.containsKey(string.toLowerCase());
    }

    private ags acc(SFGUID sFGUID) {
        return (ags)this.dct.get(sFGUID);
    }

    private ags acd(SFGUID sFGUID) {
        return (ags)this.dcu.get(sFGUID);
    }

    private ags ace(SFGUID sFGUID) {
        return (ags)this.dcv.get(sFGUID);
    }

    private ags acf(SFGUID sFGUID) {
        return (ags)this.dcw.get(sFGUID);
    }

    public Set acg(SFGUID sFGUID) {
        ags ags2 = (ags)this.dcw.get(sFGUID);
        if (ags2 == null) {
            return null;
        }
        return Collections.unmodifiableSet(ags2.des);
    }

    public Set aaa(SFGUID sFGUID, int[] nArray) {
        ags ags2 = (ags)this.dcw.get(sFGUID);
        if (ags2 == null) {
            return null;
        }
        Set set2 = ags2.cder ? ags2.cdem : ags2.des;
        Set set3 = ags2.cder ? ags2.cden : ags2.det;
        int n = set2 != null ? set2.size() : 0;
        int n2 = set3 != null ? set3.size() : 0;
        Set set4 = ner.rzl();
        if (set2 != null) {
            set4.addAll(set2);
        }
        int n3 = 0;
        if (set3 != null) {
            for (SFGUID sFGUID2 : set3) {
                if (!set4.add(sFGUID2)) continue;
                ++n3;
            }
        }
        if (nArray != null && nArray.length >= 2) {
            nArray[0] = n;
            nArray[1] = n3;
        }
        return set4;
    }

    public SFGUID ach(SFGUID sFGUID) {
        ags ags2 = (ags)this.dcw.get(sFGUID);
        return ags2 != null ? ags2.den : null;
    }

    public SFGUID aff(int n) {
        SFGUID sFGUID = net.acu(net.bpdb, n);
        ags ags2 = (ags)this.dcu.get(sFGUID);
        return ags2 != null ? ags2.dbz : null;
    }

    public int aci(SFGUID sFGUID) {
        ags ags2 = (ags)this.dcw.get(sFGUID);
        if (ags2 == null || ags2.dem == null) {
            return 0;
        }
        return ags2.dem.getNodeID();
    }

    public String acj(SFGUID sFGUID) {
        ags ags2 = (ags)this.dcw.get(sFGUID);
        return ags2 != null ? ags2.deo : null;
    }

    public boolean aaa(SFGUID sFGUID, SFGUID sFGUID2) {
        ags ags2 = (ags)this.dcw.get(sFGUID);
        if (ags2 == null || ags2.deu == null) {
            return false;
        }
        bil bil2 = (bil)ags2.deu.get(sFGUID2);
        if (bil2 == null) {
            return false;
        }
        return (bil2.jrc & 0x12) != 0;
    }

    public boolean ack(SFGUID sFGUID) {
        if (sFGUID == null || this.ddu.isEmpty()) {
            return false;
        }
        ags ags2 = (ags)this.dcw.get(sFGUID);
        if (ags2 == null) {
            return false;
        }
        Date date = (Date)this.ddu.get(ags2.aol);
        if (date == null) {
            return false;
        }
        Date date2 = new Date(Calendar.getInstance().getTimeInMillis());
        if (date.before(date2)) {
            this.ddu.remove(ags2.aol);
            this.acp(sFGUID);
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            euj2.agbe = new nlg[]{new nmc("Your voice chat mute has expired.")};
            this.MessageDelegator.abc(euj2);
            return false;
        }
        return true;
    }

    private ags acl(String string) {
        return (ags)this.dcx.get(string.toLowerCase());
    }

    int acl(SFGUID sFGUID) {
        int n = this.def++;
        this.dee.put(n, sFGUID);
        return n;
    }

    SFGUID afg(int n) {
        return (SFGUID)this.dee.remove(n);
    }

    public void asa() {
        String string = "SELECT AccountID, expire, manualExpire from muteduser ORDER BY id DESC";
        this.aaa("SELECT AccountID, expire, manualExpire from muteduser ORDER BY id DESC", 4, "Accounts");
    }

    private void aab(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFChatManager", "handleLoadMutedPlayersSQLResponse() SQL Result is NULL");
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            return;
        }
        noh[] nohArray = noo2.sqk();
        if (nohArray == null || nohArray.length != 3) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date(Calendar.getInstance().getTimeInMillis());
        for (nop nop2 : nopArray) {
            noj[] nojArray = nop2.sqn();
            assert (nojArray.length == nohArray.length);
            int n = -1;
            try {
                n = Integer.parseInt(nojArray[0].toString());
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatManager", "handleLoadMutedPlayersSQLResponse() field :" + nojArray[0].toString());
            }
            Date date2 = null;
            try {
                date2 = simpleDateFormat.parse(nojArray[1].toString());
            }
            catch (ParseException parseException) {
                nhv.aav(5, "SFChatManager", "handleLoadMutedPlayersSQLResponse() Error parsing SQL Date: " + nojArray[1].toString());
            }
            if (n == -1 || date2 == null) {
                nhv.aav(5, "SFChatManager", "handleLoadMutedPlayersSQLResponse() Could not get SQL row" + nop2.toString());
                return;
            }
            if (Integer.parseInt(nojArray[2].toString()) == 1) {
                return;
            }
            if (!date2.after(date)) continue;
            this.ddr.put(n, date2);
        }
    }

    public void gva() {
        String string = "SELECT AccountID, reason FROM newplayer_muteduser WHERE removed = 0 ORDER BY id DESC";
        this.aaa("SELECT AccountID, reason FROM newplayer_muteduser WHERE removed = 0 ORDER BY id DESC", 2, "Accounts");
    }

    private void aci(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFChatManager", "handleLoadNewPlayerMutedAccountsSQLResponse() SQL result is null or failed - New Player chat mutes NOT loaded (table missing?)");
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null) {
            return;
        }
        for (nop nop2 : nopArray) {
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length != 2) continue;
            try {
                String string;
                Integer n = Integer.parseInt(nojArray[0].toString());
                if (!this.ccdk.add(n)) continue;
                String string2 = string = nojArray[1] == null || nojArray[1].sqi() ? "" : nojArray[1].toString().trim();
                if (string.isEmpty()) continue;
                this.ccgu.put(n, string);
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatManager", "handleLoadNewPlayerMutedAccountsSQLResponse() field: " + nojArray[0].toString());
            }
        }
    }

    public void asb() {
        String string = "SELECT AccountID, expire, manualExpire from voicemuteduser ORDER BY id DESC";
        this.aaa("SELECT AccountID, expire, manualExpire from voicemuteduser ORDER BY id DESC", 8, "Accounts");
    }

    private void aac(man man2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            nhv.aav(5, "SFChatManager", "handleLoadVoiceMutedPlayersSQLResponse() SQL Result is NULL");
            return;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            return;
        }
        noh[] nohArray = noo2.sqk();
        if (nohArray == null || nohArray.length != 3) {
            return;
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = new Date(Calendar.getInstance().getTimeInMillis());
        Set set2 = ner.rzl();
        for (nop nop2 : nopArray) {
            int n;
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length != 3) continue;
            try {
                n = Integer.parseInt(nojArray[0].toString());
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatManager", "handleLoadVoiceMutedPlayersSQLResponse() Bad AccountID: " + nojArray[0].toString());
                continue;
            }
            if (!set2.add(n)) continue;
            int n2 = 0;
            try {
                n2 = Integer.parseInt(nojArray[2].toString());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            if (n2 == 1) continue;
            Date date2 = null;
            try {
                date2 = simpleDateFormat.parse(nojArray[1].toString());
            }
            catch (ParseException parseException) {
                nhv.aav(5, "SFChatManager", "handleLoadVoiceMutedPlayersSQLResponse() Bad expire date: " + nojArray[1].toString());
                continue;
            }
            if (!date2.after(date)) continue;
            this.ddu.put(n, date2);
        }
    }

    private boolean aaa(SFGUID sFGUID, SFGUID sFGUID2, String string, int n, int n2, int n3) {
        nlg[] nlgArray;
        if (sFGUID == null) {
            return false;
        }
        if (string == null) {
            return false;
        }
        if (sFGUID2 == null) {
            return false;
        }
        SFGUID sFGUID3 = net.aal(net.bowd, sFGUID.getNodeID(), sFGUID2.getObjectSpaceGUID());
        SFGUID sFGUID4 = net.ajp(sFGUID2.getNodeID(), sFGUID2.getObjectSpaceGUID());
        if (this.aby(sFGUID3)) {
            return false;
        }
        if (this.abz(sFGUID)) {
            return false;
        }
        if (this.aca(sFGUID2)) {
            return false;
        }
        if (this.acb(sFGUID4)) {
            return false;
        }
        if (this.ack(string)) {
            return false;
        }
        ags ags2 = new ags(this);
        ags2.dem = sFGUID;
        ags2.den = sFGUID2;
        ags2.dbz = sFGUID4;
        ags2.del = sFGUID3;
        ags2.deo = string;
        ags2.deq = n3;
        ags2.dep = SFPlayerAccessLevelType.Values[n];
        ags2.aol = n2;
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.ddf.add(sFGUID4);
            this.ddp.add(sFGUID4);
        }
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
            this.ddg.add(sFGUID4);
        }
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
            this.ddh.add(sFGUID4);
        }
        if (ags2.deq == SFResourceConstants.uen) {
            this.ddj.add(sFGUID4);
        } else if (ags2.deq == SFResourceConstants.ueq) {
            this.ddk.add(sFGUID4);
        } else if (ags2.deq == SFResourceConstants.uem) {
            this.ddl.add(sFGUID4);
        } else if (ags2.deq == SFResourceConstants.ueo) {
            this.ddm.add(sFGUID4);
        } else if (ags2.deq == SFResourceConstants.uep) {
            this.ddn.add(sFGUID4);
        } else if (ags2.deq == SFResourceConstants.uel) {
            this.ddo.add(sFGUID4);
        }
        this.ddq.add(sFGUID4);
        this.aco(sFGUID4);
        this.dct.put(sFGUID3, ags2);
        this.dcv.put(sFGUID2, ags2);
        this.dcu.put(sFGUID, ags2);
        this.dcx.put(string.toLowerCase(), ags2);
        this.dcw.put(ags2.dbz, ags2);
        this.bywz.put(ags2.aol, ags2);
        this.aaa(ags2);
        ety ety2 = (ety)this.MessageDelegator.aap(2323, this.getGUID(), sFGUID4);
        ety2.aft = 0;
        this.MessageDelegator.abd(ety2);
        if (SFChatConstants.RestrictRedsChatAccess) {
            nlgArray = (nlg[])this.MessageDelegator.aap(12812, this.GUID, ags2.dbz);
            nlgArray.nhn = this.dea;
            this.deb.put(this.dea++, ags2);
            this.MessageDelegator.abd((SFMessageBase)nlgArray);
        }
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                nlgArray = new nlg[]{new nly(string), new nly(ags2.dep.displayName())};
                euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_CONNECT, 0, nlgArray, null);
                this.aac(euj2);
                this.acm(sFGUID4);
            } else if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                nlgArray = new nlg[]{new nly(string), new nly(ags2.dep.displayName())};
                euj euj3 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_CONNECT, 0, nlgArray, null);
                this.aab(euj3);
                this.acm(sFGUID4);
            } else if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                nlgArray = new nlg[]{new nly(string), new nly(ags2.dep.displayName())};
                euj euj4 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_CONNECT, 0, nlgArray, null);
                this.aaa(euj4);
                this.acm(sFGUID4);
            }
        }
        return true;
    }

    private void acm(SFGUID sFGUID) {
        ags ags2 = this.acf(sFGUID);
        if (ags2 == null) {
            nhv.aav(5, "SFChatManager", "listOnlineGMs(): Could not find chat client for " + String.valueOf(sFGUID));
            return;
        }
        for (SFGUID sFGUID2 : this.ddf) {
            if (sFGUID2.equals(sFGUID)) continue;
            ags ags3 = this.acf(sFGUID2);
            if (ags3 == null) {
                nhv.aav(5, "SFChatManager", "listOnlineGMs(): Could not find GM's chat client for " + String.valueOf(sFGUID2));
                continue;
            }
            if (ags3.dep.ordinal() > ags2.dep.ordinal()) continue;
            nlg[] nlgArray = new nlg[]{new nly(ags3.deo), new nly(ags3.dep.displayName())};
            euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CONNECTED_GM, 0, nlgArray, sFGUID);
            this.MessageDelegator.abc(euj2);
        }
    }

    private void acn(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        ags ags2 = (ags)this.dcu.remove(sFGUID);
        if (ags2 == null) {
            return;
        }
        if (this.dcv.remove(ags2.den) == null) assert (false);
        if (this.dct.remove(ags2.del) == null) assert (false);
        this.bywz.remove(ags2.aol, ags2);
        if (this.dcw.remove(ags2.dbz) == null) assert (false);
        this.btr(ags2.dbz);
        if (this.dcx.remove(ags2.deo.toLowerCase()) == null) assert (false);
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                nlg[] nlgArray = new nlg[]{new nly(ags2.deo), new nly(ags2.dep.displayName())};
                euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_DISCONNECT, 0, nlgArray, null);
                this.aac(euj2);
            } else if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                nlg[] nlgArray = new nlg[]{new nly(ags2.deo), new nly(ags2.dep.displayName())};
                euj euj3 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_DISCONNECT, 0, nlgArray, null);
                this.aab(euj3);
            } else if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                nlg[] nlgArray = new nlg[]{new nly(ags2.deo), new nly(ags2.dep.displayName())};
                euj euj4 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CLIENT_DISCONNECT, 0, nlgArray, null);
                this.aaa(euj4);
            }
        }
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
            this.ddf.remove(ags2.dbz);
        }
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
            this.ddg.remove(ags2.dbz);
        }
        if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
            this.ddh.remove(ags2.dbz);
        }
        if (this.ddp.contains(ags2.dbz)) {
            this.ddp.remove(ags2.dbz);
        }
        if (ags2.deq == SFResourceConstants.uen) {
            this.ddj.remove(ags2.dbz);
        } else if (ags2.deq == SFResourceConstants.ueq) {
            this.ddk.remove(ags2.dbz);
        } else if (ags2.deq == SFResourceConstants.uem) {
            this.ddl.remove(ags2.dbz);
        } else if (ags2.deq == SFResourceConstants.ueo) {
            this.ddm.remove(ags2.dbz);
        } else if (ags2.deq == SFResourceConstants.uep) {
            this.ddn.remove(ags2.dbz);
        } else if (ags2.deq == SFResourceConstants.uel) {
            this.ddo.remove(ags2.dbz);
        }
        this.dec.remove(ags2.aol);
        this.ccdd.remove(ags2.aol);
        this.ccde.remove(ags2.aol);
        this.ccmg.remove(ags2.aol);
        this.aam(ags2);
        this.ccsv.remove(ags2);
        if (ags2.cefr == SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_JOINED_GM) {
            this.abc(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_LEFT_GM, new nlg[]{new nly(ags2.deo)});
        }
    }

    private void aaa(lzy lzy2) {
        if (this.ddi.contains(lzy2.acon)) {
            this.ddi.remove(lzy2.acon);
        }
    }

    private void aad(man man2) {
        int n = man2.qqw();
        if (this.cdeh != null && this.cdeh.eir(n)) {
            this.cdeh.aab(n, man2.qrc());
            return;
        }
        switch (n) {
            case 4: {
                this.aab(man2);
                return;
            }
            case 8: {
                this.aac(man2);
                return;
            }
            case 2: {
                this.aci(man2);
                return;
            }
        }
        ags ags2 = (ags)this.ddd.remove(n);
        if (ags2 != null) {
            this.aaa(man2, ags2);
            return;
        }
        iix iix2 = (iix)this.ccxi.remove(n);
        if (iix2 != null) {
            this.aaa(man2, iix2);
            return;
        }
        feg feg2 = (feg)this.byxb.remove(n);
        if (feg2 != null) {
            switch (feg2.rjq) {
                case 50: {
                    this.aaa(man2, feg2);
                    break;
                }
                case 134: 
                case 135: {
                    this.aaf(man2, feg2);
                    break;
                }
                default: {
                    nhv.aav(5, "SFChatManager", "handleMiddlewareSqlQueryResponse() AccountID lookup reply for unrouted GM operation " + feg2.rjq);
                    this.aaa(feg2, "Request for player " + feg2.dqb + " failed: operation " + feg2.rjq + " has no offline-target handler.");
                }
            }
            return;
        }
        agt agt2 = (agt)this.dds.remove(n);
        if (agt2 != null) {
            this.aaa(man2, agt2);
            return;
        }
        feg feg3 = (feg)this.ddv.remove(n);
        if (feg3 != null) {
            this.aab(man2, feg3);
            return;
        }
        super.receiveMiddlewareMessage(man2);
    }

    private void aaa(man man2, feg feg2) {
        int n = this.aaa(man2.qrc(), feg2, "Mute");
        if (n < 0) {
            return;
        }
        int n2 = this.ddz++;
        this.aaa(feg2, n, n2);
    }

    private int aaa(noo noo2, feg feg2, String string) {
        if (noo2 == null || noo2.lrj() != 0) {
            this.aaa(feg2, string + " request for player " + feg2.dqb + " failed, due to database error!");
            return -1;
        }
        nop[] nopArray = noo2.sql();
        if (nopArray == null || nopArray.length == 0) {
            this.aaa(feg2, "Player " + feg2.dqb + " was not found.");
            return -1;
        }
        if (nopArray.length > 1) {
            this.aaa(feg2, "More than one character is called " + feg2.dqb + ".");
            return -1;
        }
        int n = -1;
        noj[] nojArray = nopArray[0].sqn();
        if (nojArray != null && nojArray.length == 1) {
            try {
                n = Integer.parseInt(nojArray[0].toString());
            }
            catch (NumberFormatException numberFormatException) {
                n = -1;
            }
        }
        if (n < 0) {
            this.aaa(feg2, string + " request for player " + feg2.dqb + " failed, unexpected database result!");
        }
        return n;
    }

    private void aaa(man man2, agt agt2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            return;
        }
        feg feg2 = agt2.dew;
        if (noo2.lrj() != 0) {
            this.aaa(agt2.dew, "Mute request for player " + feg2.dqb + " failed, due to database error!");
            return;
        }
        long l = (long)feg2.agzz * 60000L;
        this.ddr.put(agt2.dex, new Date(Calendar.getInstance().getTimeInMillis() + l));
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nmc("The player " + feg2.dqb + " has successfully been muted from all channels for " + new nlm(feg2.agzz * 60).fjh())};
        this.MessageDelegator.abc(euj2);
        this.aaa(feg2);
    }

    private void aaa(feg feg2) {
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 == null) {
            return;
        }
        if (feg2.ahab) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_MUTED_SILENT);
            euj2.agbe = new nlg[]{new nmc(new nlm(feg2.agzz * 60).fjh())};
            this.MessageDelegator.abc(euj2);
        } else {
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_MUTED_NON_SILENT);
            euj3.agbe = new nlg[]{new nmc(new nlm(feg2.agzz * 60).fjh()), new nmc(feg2.agzy)};
            this.MessageDelegator.abc(euj3);
        }
    }

    private void aaa(man man2, ags ags2) {
        noo noo2;
        int n = man2.qqw();
        if (ags2.cdti == n) {
            ags2.cdti = 0;
        }
        if ((noo2 = man2.qrc()) == null || noo2.lrj() != 0) {
            nhv.aav(5, "SFChatManager handleNewPlayerLookupResponse()", "Playtime query failed for account " + ags2.aol + " (context " + n + ")" + (ags2.cefm ? "; giving up the seat" : "; retrying once"));
            if (!ags2.cefm && this.acd(ags2.dem) == ags2) {
                ags2.cefm = true;
                this.aaa(ags2, true);
                return;
            }
            ags2.cefn = true;
            ags2.cefo = System.currentTimeMillis() + 60000L;
            this.aag(ags2);
            return;
        }
        long l = 0L;
        nop[] nopArray = noo2.sql();
        if (nopArray != null && nopArray.length > 0) {
            noj[] nojArray = nopArray[0].sqn();
            if (nojArray == null || nojArray.length != 1) {
                nhv.aav(5, "SFChatManager handleNewPlayerLookupResponse() ", "Unexpected result fields. Context :" + n);
                this.aag(ags2);
                return;
            }
            try {
                l = Long.parseLong(nojArray[0].toString());
            }
            catch (NumberFormatException numberFormatException) {
                nhv.aav(5, "SFChatManager handleNewPlayerLookupResponse()", "Unparsable total_seconds '" + nojArray[0].toString() + "' for account " + ags2.aol + ", treating as 0");
                l = 0L;
            }
        }
        if (l >= 43200L) {
            this.aag(ags2);
            return;
        }
        this.aah(ags2);
    }

    private void aag(ags ags2) {
        if (ags2.cdtc && this.acd(ags2.dem) == ags2) {
            this.aan(ags2);
        }
    }

    private void aah(ags ags2) {
        ags ags3 = this.acd(ags2.dem);
        if (ags3 == null || ags3 != ags2) {
            return;
        }
        ags3.cdtc = false;
        if (this.ddp.contains(ags3.dbz)) {
            if (ags3.cdtb) {
                ags3.cdtb = false;
                this.ccmg.remove(ags3.aol);
                this.aaa(ags3, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_CONVERTED, null);
                this.aaa(ags3, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_LEFT_GM);
            }
            return;
        }
        this.ddp.add(ags3.dbz);
        this.aaa(ags3, SFChatConstants$ChatNotificationType.NOTIFICATION_WELCOME_TO_NEWPLAYER_CHANNEL, null);
        this.aaj(ags3);
    }

    private boolean aai(ags ags2) {
        return this.ccdk.contains(ags2.aol) && !this.aad(ags2);
    }

    private void aaj(ags ags2) {
        if (!this.aai(ags2)) {
            return;
        }
        String string = (String)this.ccgu.get(ags2.aol);
        if (string == null) {
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_MUTED_BY_GM, null);
        } else {
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_MUTED_BY_GM_REASON, new nlg[]{new nly(string)});
        }
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 260: {
                this.aad((man)sFMiddlewareMessage);
                break;
            }
            case 270: {
                this.aaa((lzy)sFMiddlewareMessage);
                return;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    @Override
    public void receiveResponse(SFResponseBase sFResponseBase) {
        switch (sFResponseBase.roa()) {
            case 4867: {
                this.aaa((mrr)sFResponseBase);
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2316: {
                this.aaa((evg)sFMessageBase);
                break;
            }
            case 2317: {
                this.aaa((eup)sFMessageBase);
                break;
            }
            case 2318: {
                this.aaa((euq)sFMessageBase);
                break;
            }
            case 12548: {
                this.aaa((fme)sFMessageBase);
                break;
            }
            case 2324: {
                this.aaa((etz)sFMessageBase);
                break;
            }
            case 2325: {
                this.aaa((eve)sFMessageBase);
                break;
            }
            case 5639: {
                this.aaa((gdz)sFMessageBase);
                break;
            }
            case 2330: {
                this.aaa((euv)sFMessageBase);
                break;
            }
            case 2331: {
                this.aaa((euw)sFMessageBase);
                break;
            }
            case 2332: {
                this.aaa((etw)sFMessageBase);
                break;
            }
            case 2333: {
                this.aaa((etn)sFMessageBase);
                break;
            }
            case 2335: {
                this.aaa((euy)sFMessageBase);
                break;
            }
            case 2346: {
                this.aaa((eva)sFMessageBase);
                break;
            }
            case 2345: {
                this.aaa((evd)sFMessageBase);
                break;
            }
            case 2347: {
                this.aaa((eud)sFMessageBase);
                break;
            }
            case 12813: {
                this.aaa((erz)sFMessageBase);
                break;
            }
            case 2348: {
                this.aaa((eto)sFMessageBase);
                break;
            }
            case 2349: {
                this.aaa((eus)sFMessageBase);
                break;
            }
            case 16645: {
                this.aab((feg)sFMessageBase);
                break;
            }
            case 16646: {
                this.aac((fek)sFMessageBase);
                break;
            }
            case 29698: {
                this.aab((env)sFMessageBase);
                break;
            }
            case 29697: {
                this.aaa((enw)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aab(feg feg2) {
        switch (feg2.rjq) {
            case 50: {
                this.aac(feg2);
                break;
            }
            case 53: {
                this.aad(feg2);
                break;
            }
            case 54: {
                this.aag(feg2);
                break;
            }
            case 66: {
                this.aah(feg2);
                break;
            }
            case 64: {
                this.aae(feg2);
                break;
            }
            case 65: {
                this.aaf(feg2);
                break;
            }
            case 77: {
                this.abj(feg2);
                break;
            }
            case 134: 
            case 135: {
                this.abl(feg2);
                break;
            }
            default: {
                super.receiveMessage(feg2);
            }
        }
    }

    private void aac(fek fek2) {
        switch (fek2.rjq) {
            case 8: {
                this.aad(fek2);
                break;
            }
            case 9: {
                this.aae(fek2);
                break;
            }
            default: {
                super.receiveMessage(fek2);
            }
        }
    }

    private void aab(env env2) {
        for (afh afh2 : this.ddy) {
            if (env2.bgp != afh2.bgp) continue;
            return;
        }
        afh afh3 = new afh();
        afh3.bgp = env2.bgp;
        afh3.bgq = env2.bgq;
        afh3.ahu = env2.ahu;
        this.ddy.add(afh3);
        Collections.sort(this.ddy);
        if (this.ddy.size() > 5) {
            this.ddy.remove(this.ddy.size() - 1);
        }
        this.aab(afh3);
    }

    private void aaa(enw enw2) {
        this.ddy.clear();
        if (enw2.afrq != null) {
            for (int i = 0; i < enw2.afrq.length; ++i) {
                afh afh2 = enw2.afrq[i];
                if (afh2 == null) continue;
                this.ddy.add(afh2);
            }
        }
        Collections.sort(this.ddy);
        if (this.ddy.size() > 5) {
            this.ddy.subList(5, this.ddy.size()).clear();
        }
    }

    private void aab(afh afh2) {
        for (SFGUID sFGUID : this.ddq) {
            env env2 = (env)this.MessageDelegator.aap(29698, this.GUID, sFGUID);
            env2.bgp = afh2.bgp;
            env2.bgq = afh2.bgq;
            env2.ahu = afh2.ahu;
            this.MessageDelegator.abd(env2);
        }
    }

    private void aco(SFGUID sFGUID) {
        for (afh afh2 : this.ddy) {
            env env2 = (env)this.MessageDelegator.aap(29698, this.GUID, sFGUID);
            env2.bgp = afh2.bgp;
            env2.bgq = afh2.bgq;
            env2.ahu = afh2.ahu;
            this.MessageDelegator.abd(env2);
        }
    }

    private void aac(feg feg2) {
        if (feg2.dqb == null) {
            nhv.acy("SFChatManager", "handleMutePlayerMessage() Player name is null.");
            return;
        }
        if (feg2.agzz == 0) {
            nhv.acy("SFChatManager", "handleMutePlayerMessage() Duration is zero.");
            return;
        }
        int n = this.ddz++;
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 != null) {
            this.aaa(feg2, ags2.aol, n);
        } else {
            this.aaa(feg2, n);
        }
    }

    private void aaa(feg feg2, int n) {
        String[] stringArray = feg2.dqb.split(" ");
        if (stringArray.length != 2) {
            this.aaa(feg2, "Invalid name (1)");
            return;
        }
        String string = stringArray[0].replaceAll("[^a-zA-Z]", "").trim();
        if (string.length() == 0) {
            this.aaa(feg2, "Invalid name (2)");
            return;
        }
        String string2 = stringArray[1].replaceAll("[^a-zA-Z]", "").trim();
        if (string2.length() == 0) {
            this.aaa(feg2, "Invalid name (3)");
            return;
        }
        this.byxb.put(n, feg2);
        this.aab(string, string2, n);
    }

    private void aab(String string, String string2, int n) {
        String string3 = "SELECT AccountId FROM login_characters WHERE Enabled = 1 AND FirstName = '" + dzm.atb(string) + "' AND LastName = '" + dzm.atb(string2) + "' AND GameID = " + SFDarkfallConfig.abkw + " AND WorldId = " + SFDarkfallConfig.abkx;
        this.aaa(string3, n, "Darkfall_Read");
    }

    private void aaa(feg feg2, int n, int n2) {
        this.dds.put(n2, new agt(this, feg2, n));
        String string = "REPLACE INTO muteduser(created, AccountID, expire, reason) values(NOW(), " + n + ", FROM_UNIXTIME(UNIX_TIMESTAMP() + (" + feg2.agzz * 60 + ")), " + ebq.aoj(feg2.agzy) + ")";
        this.aaa(string, n2, "Accounts");
    }

    private void aaa(feg feg2, String string) {
        this.aaa(feg2, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR, string);
    }

    private void aaa(feg feg2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.agbe = new nlg[]{new nmc(string)};
        this.MessageDelegator.abc(euj2);
    }

    private void aad(feg feg2) {
        if (feg2.dqb == null) {
            return;
        }
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 == null) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj2.agbe = new nlg[]{new nmc("Player " + feg2.dqb + " is not online or doesn't exist.")};
            this.MessageDelegator.abc(euj2);
            return;
        }
        if (!this.ddr.containsKey(ags2.aol)) {
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj3.agbe = new nlg[]{new nmc("Player " + feg2.dqb + " is not muted.")};
            this.MessageDelegator.abc(euj3);
            return;
        }
        String string = "UPDATE muteduser SET manualExpire =  1 WHERE AccountID = " + ags2.aol + " ORDER BY created DESC LIMIT 1";
        int n = this.ddz++;
        this.aaa(string, n, "Accounts");
        this.ddr.remove(ags2.aol);
        euj euj4 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
        euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_MUTE_EXPIRED);
        this.MessageDelegator.abc(euj4);
    }

    private void aae(feg feg2) {
        if (feg2.dqb == null) {
            return;
        }
        if (feg2.agzz == 0) {
            return;
        }
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 == null) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj2.agbe = new nlg[]{new nmc("Player is not online or doesn't exist.")};
            this.MessageDelegator.abc(euj2);
            return;
        }
        String string = feg2.agzy == null ? "" : feg2.agzy;
        String string2 = feg2.agzz < 0 ? ddx : "FROM_UNIXTIME(UNIX_TIMESTAMP() + (" + feg2.agzz * 60 + "))";
        String string3 = "INSERT INTO voicemuteduser(created, AccountID, expire, reason) values(NOW(), " + ags2.aol + ", " + string2 + ", " + ebq.aoj(string) + ")";
        int n = this.ddz++;
        this.ddv.put(n, feg2);
        this.aaa(string3, n, "Accounts");
    }

    private void aab(man man2, feg feg2) {
        noo noo2 = man2.qrc();
        if (noo2 == null) {
            return;
        }
        if (noo2.lrj() != 0) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj2.agbe = new nlg[]{new nmc("Voice mute request for player " + feg2.dqb + " failed, due to database error!")};
            this.MessageDelegator.abc(euj2);
            return;
        }
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 == null) {
            return;
        }
        boolean bl = feg2.agzz < 0;
        Date date = bl ? new Date(4070908800000L) : new Date(Calendar.getInstance().getTimeInMillis() + (long)feg2.agzz * 60000L);
        this.ddu.put(ags2.aol, date);
        this.acp(ags2.dbz);
        String string = bl ? "permanently" : "for " + new nlm(feg2.agzz * 60).fjh();
        euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
        euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj3.agbe = new nlg[]{new nmc("The player " + feg2.dqb + " has been muted from voice chat " + string)};
        this.MessageDelegator.abc(euj3);
        String string2 = feg2.agzy == null ? "" : feg2.agzy.trim();
        String string3 = "You have been muted from voice chat " + string;
        if (string2.length() > 0) {
            string3 = string3 + ". Reason: " + string2;
        }
        euj euj4 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
        euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj4.agbe = new nlg[]{new nmc(string3)};
        this.MessageDelegator.abc(euj4);
    }

    private void aaf(feg feg2) {
        if (feg2.dqb == null) {
            return;
        }
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 == null) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj2.agbe = new nlg[]{new nmc("Player " + feg2.dqb + " is not online or doesn't exist.")};
            this.MessageDelegator.abc(euj2);
            return;
        }
        if (!this.ddu.containsKey(ags2.aol)) {
            euj euj3 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj3.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj3.agbe = new nlg[]{new nmc("Player " + feg2.dqb + " is not voice muted.")};
            this.MessageDelegator.abc(euj3);
            return;
        }
        String string = "UPDATE voicemuteduser SET manualExpire = 1 WHERE AccountID = " + ags2.aol + " ORDER BY id DESC LIMIT 1";
        int n = this.ddz++;
        this.aaa(string, n, "Accounts");
        this.ddu.remove(ags2.aol);
        this.acp(ags2.dbz);
        euj euj4 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
        euj4.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj4.agbe = new nlg[]{new nmc("The player " + feg2.dqb + " has been unmuted from voice chat.")};
        this.MessageDelegator.abc(euj4);
        euj euj5 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
        euj5.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj5.agbe = new nlg[]{new nmc("You have been unmuted from voice chat.")};
        this.MessageDelegator.abc(euj5);
    }

    private void aag(feg feg2) {
        nhv.aav(5, "SFChatManager", "handleWarnPlayerMessage() DO THE THING 1.");
        if (feg2.dqb == null) {
            return;
        }
        nhv.aav(5, "SFChatManager", "handleWarnPlayerMessage() DO THE THING 2.");
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 == null) {
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
            euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC_ERROR);
            euj2.agbe = new nlg[]{new nmc("Player is not online or doesn't exist.")};
            this.MessageDelegator.abc(euj2);
            return;
        }
        nhv.aav(5, "SFChatManager", "handleWarnPlayerMessage() DO THE THING 3.");
        String string = "INSERT INTO warneduser (AccountID, CharacterID, message) VALUES (" + ags2.aol + ", " + feg2.aej().getObjectSpaceGUID() + ", " + ebq.aoj(feg2.agzy) + ")";
        int n = this.ddz++;
        this.aaa(string, n, "Accounts");
        nhv.aav(5, "SFChatManager", "handleWarnPlayerMessage() DO THE THING 4.");
    }

    private void aah(feg feg2) {
        ags ags2 = this.acf(feg2.aej());
        if (ags2 == null) {
            return;
        }
        ags2.dev = feg2.ahab;
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), feg2.aej());
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nmc(ags2.dev ? "NOTIFICATION_GM_HIDE_ENABLED" : "NOTIFICATION_GM_HIDE_DISABLED")};
        this.MessageDelegator.abc(euj2);
    }

    private void aad(fek fek2) {
        ags ags2 = this.aaa(fek2, "handleNewPlayerHelperJoinMessage");
        if (ags2 == null) {
            return;
        }
        if (this.aal(ags2)) {
            if (!ags2.cdtc) {
                this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_PENDING, null);
            }
            ags2.cdtc = true;
            return;
        }
        this.aan(ags2);
    }

    private ags aaa(fek fek2, String string) {
        ags ags2 = this.acf(fek2.aej());
        if (ags2 == null) {
            // empty if block
        }
        return ags2;
    }

    private boolean aak(ags ags2) {
        if (System.currentTimeMillis() < ags2.cefo) {
            return false;
        }
        return ags2.cefn || ags2.cdti != 0 && !this.aal(ags2);
    }

    private boolean aal(ags ags2) {
        return ags2.cdti != 0 && System.currentTimeMillis() - ags2.cefl < 10000L;
    }

    private void aam(ags ags2) {
        if (ags2.cdti != 0) {
            this.ddd.remove(ags2.cdti);
        }
        ags2.cdti = 0;
    }

    private void aan(ags ags2) {
        ags2.cdtc = false;
        if (this.ddp.contains(ags2.dbz)) {
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_ALREADY_MEMBER, null);
            return;
        }
        this.aah(ags2);
    }

    private void aae(fek fek2) {
        boolean bl;
        ags ags2 = this.aaa(fek2, "handleNewPlayerHelperLeaveMessage");
        if (ags2 == null) {
            return;
        }
        boolean bl2 = ags2.cdtb;
        boolean bl3 = bl = bl2 || !this.aad(ags2) && this.ddp.contains(ags2.dbz);
        if (!bl) {
            ags2.cdtc = false;
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_NOT_MEMBER, null);
            return;
        }
        this.aao(ags2);
        this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_LEFT, null);
        if (bl2) {
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_LEFT_GM);
        }
    }

    private void aaa(ags ags2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType) {
        long l = System.currentTimeMillis();
        if (ags2.cefr == sFChatConstants$ChatNotificationType) {
            this.ccsv.remove(ags2);
            return;
        }
        if (ags2.cefp != 0L && l - ags2.cefp < 60000L) {
            this.ccsv.add(ags2);
            return;
        }
        this.ccsv.remove(ags2);
        ags2.cefr = sFChatConstants$ChatNotificationType;
        ags2.cefp = l;
        this.abc(sFChatConstants$ChatNotificationType, new nlg[]{new nly(ags2.deo)});
    }

    private void gxl() {
        if (this.ccsv.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator iterator = this.ccsv.iterator();
        while (iterator.hasNext()) {
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType;
            ags ags2 = (ags)iterator.next();
            if (l - ags2.cefp < 60000L) continue;
            iterator.remove();
            SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType2 = sFChatConstants$ChatNotificationType = ags2.cdtb ? SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_JOINED_GM : SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_LEFT_GM;
            if (ags2.cefr == sFChatConstants$ChatNotificationType) continue;
            ags2.cefr = sFChatConstants$ChatNotificationType;
            ags2.cefp = l;
            this.abc(sFChatConstants$ChatNotificationType, new nlg[]{new nly(ags2.deo)});
        }
    }

    private void aao(ags ags2) {
        if (!this.aad(ags2)) {
            this.ddp.remove(ags2.dbz);
        }
        ags2.cdtb = false;
        ags2.cdtc = false;
    }

    private void abl(feg feg2) {
        if (feg2.dqb == null) {
            nhv.acy("SFChatManager", "handleNewPlayerMuteOrUnmuteMessage() Player name is null.");
            return;
        }
        ags ags2 = this.acl(feg2.dqb);
        if (ags2 != null) {
            this.aaa(feg2, ags2.aol, ags2);
            return;
        }
        this.aaa(feg2, this.ddz++);
    }

    private void aaf(man man2, feg feg2) {
        boolean bl = feg2.rjq == 134;
        int n = this.aaa(man2.qrc(), feg2, bl ? "Mute" : "Unmute");
        if (n < 0) {
            return;
        }
        this.aaa(feg2, n, null);
    }

    private void aaa(feg feg2, int n, ags ags2) {
        if (feg2.rjq == 134) {
            this.aab(feg2, n, ags2);
        } else if (feg2.rjq == 135) {
            this.aab(feg2, n);
        } else {
            nhv.aav(5, "SFChatManager", "applyNewPlayerMuteOrUnmute() Not a New Player mute operation: " + feg2.rjq);
        }
    }

    private void aab(feg feg2, int n, ags ags2) {
        if (this.ccdk.contains(n)) {
            this.aaa(feg2, "Player " + feg2.dqb + " is already muted in Help chat.");
            return;
        }
        if (ags2 == null) {
            ags2 = this.eln(n);
        }
        if (ags2 != null && this.aad(ags2)) {
            this.aaa(feg2, "Player " + ags2.deo + " is staff and cannot be muted in Help chat.");
            return;
        }
        String string = feg2.agzy == null ? "" : feg2.agzy.trim();
        this.aaa(feg2, n, string, "INSERT INTO newplayer_muteduser (created, AccountID, mutedBy, reason, removed) SELECT NOW(), " + n + ", " + ebq.aoj(this.abm(feg2)) + ", " + ebq.aoj(string) + ", 0 FROM DUAL WHERE NOT EXISTS (SELECT 1 FROM newplayer_muteduser WHERE AccountID = " + n + " AND removed = 0)");
    }

    private void aab(feg feg2, int n) {
        this.aaa(feg2, n, "", "UPDATE newplayer_muteduser SET removed = 1 WHERE AccountID = " + n + " AND removed = 0");
    }

    private void aaa(feg feg2, int n, String string, String string2) {
        int n2 = this.ddz++;
        this.ccxi.put(n2, new iix(feg2, n, string));
        this.aaa(string2, n2, "Accounts");
    }

    private void aaa(man man2, iix iix2) {
        String string;
        feg feg2 = iix2.ceft;
        boolean bl = feg2.rjq == 134;
        noo noo2 = man2.qrc();
        if (noo2 == null || noo2.lrj() != 0) {
            this.aaa(feg2, (bl ? "Mute" : "Unmute") + " request for player " + feg2.dqb + " failed, due to database error!");
            return;
        }
        boolean bl2 = this.ccdk.contains(iix2.cezo);
        if (bl && bl2) {
            this.aaa(feg2, "Player " + feg2.dqb + " is already muted in Help chat.");
            return;
        }
        if (!bl && !bl2) {
            this.aab(feg2, "Player " + feg2.dqb + " was not muted in Help chat; any leftover mute rows have been cleared.");
            return;
        }
        ags ags2 = this.eln(iix2.cezo);
        String string2 = this.abm(feg2);
        String string3 = string = ags2 != null ? ags2.deo : feg2.dqb;
        if (bl) {
            String string4 = iix2.fnw;
            this.ccdk.add(iix2.cezo);
            if (string4.isEmpty()) {
                this.ccgu.remove(iix2.cezo);
            } else {
                this.ccgu.put(iix2.cezo, string4);
            }
            if (ags2 != null && this.aad(ags2)) {
                this.aab(feg2, "Mute for player " + string + " recorded, but they are staff and are never muted in Help chat while they hold staff access.");
            } else {
                if (ags2 != null) {
                    if (this.ddp.contains(ags2.dbz)) {
                        this.aaj(ags2);
                    } else {
                        this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_MUTED, null);
                    }
                }
                this.aab(feg2, "Player " + string + " has been muted in Help chat" + (ags2 == null ? " (offline)." : "."));
            }
            if (string4.isEmpty()) {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_MUTED_GM, new nlg[]{new nly(string), new nly(string2)}, feg2);
            } else {
                this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_MUTED_GM_REASON, new nlg[]{new nly(string), new nly(string2), new nly(string4)}, feg2);
            }
        } else {
            this.ccdk.remove(iix2.cezo);
            this.ccgu.remove(iix2.cezo);
            if (ags2 != null) {
                this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_UNMUTED, null);
            }
            this.aab(feg2, "Player " + string + " has been unmuted in Help chat.");
            this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_UNMUTED_GM, new nlg[]{new nly(string), new nly(string2)}, feg2);
        }
    }

    private String abm(feg feg2) {
        ags ags2 = this.acf(feg2.aej());
        return ags2 != null ? ags2.deo : "external";
    }

    private void aab(feg feg2, String string) {
        this.aaa(feg2, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, string);
    }

    private void aaa(ags ags2, SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        euj euj2 = this.aaa(sFChatConstants$ChatNotificationType, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), nlgArray, ags2.dem);
        this.MessageDelegator.abc(euj2);
    }

    private void abc(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray) {
        this.aaa(this.aaa(sFChatConstants$ChatNotificationType, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), nlgArray, null));
    }

    private void aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, nlg[] nlgArray, feg feg2) {
        ags ags2 = this.acf(feg2.aej());
        this.aaa((eun)this.aaa(sFChatConstants$ChatNotificationType, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), nlgArray, null), ags2 != null ? ags2.dbz : null);
    }

    private long aaa(Map map2, ags ags2) {
        if (map2 == null || this.aae(ags2)) {
            return 0L;
        }
        Long l = (Long)map2.get(ags2.aol);
        if (l == null) {
            return 0L;
        }
        return Math.max(0L, l - System.currentTimeMillis());
    }

    private boolean aab(Map map2, ags ags2) {
        long l = this.aaa(map2, ags2);
        if (l <= 0L) {
            return false;
        }
        this.aaa(ags2, l);
        return true;
    }

    private void aaa(Map map2, ags ags2, double d) {
        if (map2 == null || this.aae(ags2)) {
            return;
        }
        map2.put(ags2.aol, System.currentTimeMillis() + (long)d);
    }

    private void aaa(ags ags2, long l) {
        long l2 = Math.max(1L, (l + 999L) / 1000L);
        if (l2 >= 60L) {
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_COOLDOWN_MINUTES, new nlg[]{new nls((int)(l2 / 60L)), new nls((int)(l2 % 60L))});
        } else {
            this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_COOLDOWN_SECONDS, new nlg[]{new nls((int)l2)});
        }
    }

    private ags eln(int n) {
        return (ags)this.bywz.get(n);
    }

    private void aaa(eud eud2) {
        if (eud2.SphereRadius > 1000.0f) {
            nhv.aav(5, "SFChatManager", "handleChatLogAreaNotificationMessage(): Clamping sphere radius from " + eud2.SphereRadius + " to 1000");
            eud2.SphereRadius = 1000.0f;
        }
        mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
        mhu2.afs = this.GUID;
        mhu2.ajnu = false;
        mhu2.bkqx = 0;
        mhu2.agbk = eud2.agbk;
        mhu2.SphereRadius = eud2.SphereRadius;
        mhu2.nkn = false;
        mhu2.bkta = 10;
        mhu2.bktb = false;
        mhu2.ObjectType = 0;
        this.ddc.put(mhu2.getGUID(), eud2);
        this.MessageDelegator.aaa(mhu2);
    }

    private void abj(feg feg2) {
        if (feg2.Position == null) {
            nhv.aav(5, "SFChatManager", "handleListNearbyPlayersMessage() Null position");
            return;
        }
        float f = feg2.ahaa;
        if (Float.isNaN(f) || f <= 0.0f) {
            f = 50.0f;
        }
        if (f > 1000.0f) {
            f = 1000.0f;
        }
        mhu mhu2 = (mhu)this.MessageDelegator.aae(2819);
        mhu2.afs = this.GUID;
        mhu2.ajnu = false;
        mhu2.bkqx = 0;
        mhu2.agbk = feg2.Position;
        mhu2.SphereRadius = f * 1.0f;
        mhu2.nkn = false;
        mhu2.bkta = 10;
        mhu2.bktb = false;
        mhu2.ObjectType = 0;
        qrz qrz2 = new qrz();
        qrz2.aojv = net.acu(net.bpct, feg2.agzz);
        qrz2.aokj = feg2.aej();
        qrz2.Center = feg2.Position;
        qrz2.aokk = (int)f;
        this.deh.put(mhu2.getGUID(), qrz2);
        this.MessageDelegator.aaa(mhu2);
    }

    private void aaa(mrr mrr2, qrz qrz2) {
        int n;
        ArrayList<qrx> arrayList = new ArrayList<qrx>();
        if (mrr2.ResourceTypes != null) {
            for (n = 0; n < mrr2.ResourceTypes.length; ++n) {
                ags ags2;
                int n2;
                SFGUID sFGUID;
                if (!SFResourceConstants.buq(mrr2.ResourceTypes[n]) || mrr2.bncs == null || n >= mrr2.bncs.length || mrr2.bncs[n] == null || (sFGUID = net.dwn(n2 = mrr2.bncs[n].getObjectSpaceGUID())).equals(qrz2.aokj) || (ags2 = this.acf(sFGUID)) == null || ags2.deo == null) continue;
                int n3 = 0;
                if (mrr2.aghs != null && n < mrr2.aghs.length && mrr2.aghs[n] != null && qrz2.Center != null) {
                    n3 = (int)(SFVector3.distance(qrz2.Center, mrr2.aghs[n]) / 1.0f);
                }
                arrayList.add(new qrx(ags2.deo, n3));
            }
        }
        Collections.sort(arrayList, new agr(this));
        n = Math.min(arrayList.size(), 200);
        qsa qsa2 = (qsa)this.MessageDelegator.aap(32776, this.getGUID(), qrz2.aojv);
        qsa2.chix = arrayList.subList(0, n).toArray(new qrx[n]);
        qsa2.aokk = qrz2.aokk;
        this.MessageDelegator.abc(qsa2);
    }

    private void aaa(mrr mrr2) {
        qrz qrz2 = (qrz)this.deh.remove(mrr2.qvs());
        if (qrz2 != null) {
            this.aaa(mrr2, qrz2);
            return;
        }
        eud eud2 = (eud)this.ddc.remove(mrr2.qvs());
        if (eud2 == null) {
            nhv.aav(5, "SFChatManager", "handleSphereContainmentResponse(): No Message mapped to request " + String.valueOf(mrr2.qvs()));
            return;
        }
        if (mrr2.ResourceTypes == null || mrr2.ResourceTypes.length == 0) {
            return;
        }
        for (int i = 0; i < mrr2.ResourceTypes.length; ++i) {
            if (!SFResourceConstants.buq(mrr2.ResourceTypes[i])) continue;
            int n = mrr2.bncs[i].getObjectSpaceGUID();
            ags ags2 = this.acf(net.dwn(n));
            if (ags2 == null) {
                nhv.aav(5, "SFChatManager", "handleSphereContainmentResponse(): Character " + n + " not registered");
                continue;
            }
            euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
            euj2.agbe = eud2.agbe;
            euj2.aaf(eud2.ehp());
            euj2.jth = eud2.jth;
            this.MessageDelegator.abc(euj2);
        }
    }

    private void aaa(euw euw2) {
        this.acn(euw2.dem);
    }

    private void aaa(euv euv2) {
        if (this.aaa(euv2.dem, euv2.aom, euv2.aai, euv2.fne, euv2.aol, euv2.agbz)) {
            this.aab(euv2);
        }
    }

    private void aab(euv euv2) {
        ags ags2 = this.acd(euv2.dem);
        if (ags2 == null || this.aad(ags2)) {
            return;
        }
        this.aah(ags2);
    }

    private void aap(ags ags2) {
        this.aaa(ags2, false);
    }

    private void aaa(ags ags2, boolean bl) {
        if (this.aal(ags2)) {
            return;
        }
        this.aam(ags2);
        if (!bl) {
            ags2.cefm = false;
        }
        ags2.cefn = false;
        int n = this.ddz++;
        this.ddd.put(n, ags2);
        ags2.cdti = n;
        ags2.cefl = System.currentTimeMillis();
        String string = "SELECT total_seconds FROM account_playtime WHERE account_id = " + ags2.aol;
        this.aaa(string, n, "Darkfall");
    }

    private void aaa(String string, int n, String string2) {
        mam mam2 = (mam)this.MessageDelegator.aaq(259, this.getGUID(), ebq.abdb);
        mam2.blg(string2);
        mam2.dmf(n);
        mam2.blh(string);
        this.MessageDelegator.aab(mam2);
    }

    private void aaa(etw etw2) {
        euj euj2 = this.aaa(etw2.ehp(), etw2.jth, etw2.agbe, null);
        this.aad(euj2);
    }

    private void aaa(euy euy2) {
        Set set2;
        if (euy2.cdqq != null) {
            this.adt(euy2.cdqq, euy2.cdqr);
            return;
        }
        if (euy2.cqqy != null) {
            this.aaa(euy2.cqqy, euy2.cqqz, euy2.cdqr);
            return;
        }
        Set set3 = set2 = euy2.cdqp ? this.arsl : this.ddi;
        if (euy2.agcd) {
            if (!set2.contains(euy2.aej())) {
                set2.add(euy2.aej());
            }
        } else if (set2.contains(euy2.aej())) {
            set2.remove(euy2.aej());
        }
    }

    public void adt(String string, String string2) {
        ags ags2 = this.acl(string);
        if (ags2 == null) {
            this.aab("System", null, "[not delivered: " + string + " is not online]");
            return;
        }
        euk euk2 = (euk)this.MessageDelegator.aap(2315, this.getGUID(), ags2.dbz);
        euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
        euk2.agbp = arsm;
        euk2.agbq = ags2.deo;
        euk2.agbr = string2;
        this.aaa(null, (eun)euk2, ags2.den);
    }

    private void aab(String string, SFGUID sFGUID, String string2) {
        this.aaa(this.arsl, string, sFGUID, SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal(), arsm, string2);
    }

    private void aaa(Set set2, String string, SFGUID sFGUID, int n, String string2, String string3) {
        for (SFGUID sFGUID2 : set2) {
            eux eux2 = (eux)this.MessageDelegator.aap(2336, this.getGUID(), sFGUID2);
            eux2.agbr = string3;
            eux2.agbp = string;
            eux2.agca = sFGUID;
            eux2.agcb = n;
            eux2.agcc = string2;
            this.MessageDelegator.abd(eux2);
        }
    }

    public void aaa(SFChatConstants$GMChannelSendType sFChatConstants$GMChannelSendType, SFChatConstants$GMRaceChannel$GMRace sFChatConstants$GMRaceChannel$GMRace, String string) {
        if (sFChatConstants$GMChannelSendType == null || string == null) {
            return;
        }
        if (sFChatConstants$GMRaceChannel$GMRace == null && sFChatConstants$GMChannelSendType.requiresRace()) {
            return;
        }
        euk euk2 = (euk)this.MessageDelegator.aap(2315, this.getGUID(), null);
        euk2.agbp = arsm;
        euk2.agbr = string;
        int n = sFChatConstants$GMChannelSendType.requestedTarget().ordinal();
        if (sFChatConstants$GMChannelSendType == SFChatConstants$GMChannelSendType.CHAOS) {
            if (!SFChatConstants.RestrictRedsChatAccess) {
                nhv.aav(4, "SFChatManager", "injectGMChannelMessage(): chaos channel is disabled (RestrictRedsChatAccess off) - line dropped");
                return;
            }
            euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS.ordinal();
            this.aaa(null, this.emb(sFChatConstants$GMRaceChannel$GMRace.resourceType()), euk2);
            this.aac(sFChatConstants$GMRaceChannel$GMRace.resourceType(), euk2);
        } else if (sFChatConstants$GMChannelSendType == SFChatConstants$GMChannelSendType.NEWPLAYERS) {
            euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_NEWPLAYERS.ordinal();
            this.aaa(null, this.ddp, euk2);
            ++this.cdel;
            this.aaa("Help", euk2);
            this.aad(0, euk2);
        } else if (sFChatConstants$GMChannelSendType == SFChatConstants$GMChannelSendType.TRADE) {
            SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel = SFChatConstants$GMRaceChannel.forAlliance(sFChatConstants$GMRaceChannel$GMRace.resourceType());
            if (sFChatConstants$GMRaceChannel == null) {
                nhv.aav(4, "SFChatManager", "injectGMChannelMessage(): no GMRaceChannel row for type " + String.valueOf((Object)sFChatConstants$GMChannelSendType) + " race " + String.valueOf((Object)sFChatConstants$GMRaceChannel$GMRace) + " - line dropped");
                return;
            }
            euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal();
            for (int n2 : sFChatConstants$GMRaceChannel.raceResourceTypes()) {
                this.aaa(null, this.emb(n2), euk2);
            }
            this.aab(sFChatConstants$GMRaceChannel$GMRace.resourceType(), euk2);
            this.aad(sFChatConstants$GMRaceChannel.Races[0].resourceType(), euk2);
        } else {
            SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel;
            SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel2 = sFChatConstants$GMRaceChannel = sFChatConstants$GMChannelSendType == SFChatConstants$GMChannelSendType.RACE_ALLIANCE ? SFChatConstants$GMRaceChannel.forAlliance(sFChatConstants$GMRaceChannel$GMRace.resourceType()) : SFChatConstants$GMRaceChannel.forRace(sFChatConstants$GMRaceChannel$GMRace.resourceType());
            if (sFChatConstants$GMRaceChannel == null) {
                nhv.aav(4, "SFChatManager", "injectGMChannelMessage(): no GMRaceChannel row for type " + String.valueOf((Object)sFChatConstants$GMChannelSendType) + " race " + String.valueOf((Object)sFChatConstants$GMRaceChannel$GMRace) + " - line dropped");
                return;
            }
            if (!sFChatConstants$GMRaceChannel.isAvailable()) {
                nhv.aav(4, "SFChatManager", "injectGMChannelMessage(): race chat is disabled (RaceChatEnabled off) - line dropped");
                return;
            }
            this.aab(null, sFChatConstants$GMRaceChannel, euk2);
        }
        this.aaa(this.ddi, arsm, null, n, sFChatConstants$GMRaceChannel$GMRace != null ? this.afh(sFChatConstants$GMRaceChannel$GMRace.resourceType()) : null, string);
    }

    private void aaa(evd evd2) {
        String string = evd2.agdj;
        String string2 = evd2.agdk;
        SFGUID sFGUID = evd2.aom;
        SFGUID sFGUID2 = evd2.dem;
        if (sFGUID2 == null) {
            return;
        }
        if (string == null || string2 == null) {
            return;
        }
        if (sFGUID == null) {
            return;
        }
        SFGUID sFGUID3 = net.aal(net.bowd, sFGUID2.getNodeID(), sFGUID.getObjectSpaceGUID());
        SFGUID sFGUID4 = net.ajp(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID());
        if (!this.aby(sFGUID3)) {
            return;
        }
        if (!this.abz(sFGUID2)) {
            return;
        }
        if (!this.aca(sFGUID)) {
            return;
        }
        if (!this.acb(sFGUID4)) {
            return;
        }
        if (!this.ack(string)) {
            return;
        }
        ags ags2 = (ags)this.dcv.get(sFGUID);
        if (ags2 == null) {
            nhv.aav(5, "SFChatManager", "handleChatUpdateClientInfoMessage() ChatClient for PSOGUID " + String.valueOf(sFGUID) + " not found.");
            assert (false);
            return;
        }
        ags2.deo = string2;
        ags ags3 = (ags)this.dcx.remove(string.toLowerCase());
        if (ags3 == null) {
            nhv.aav(5, "SFChatManager", "handleChatUpdateClientInfoMessage() There is not ClientInfo for CharacterName " + string.toLowerCase());
            assert (false);
            return;
        }
        this.dcx.put(string2.toLowerCase(), ags2);
    }

    private void aaa(etn etn2) {
        ags ags2 = this.acf(etn2.aej());
        ags ags3 = this.acf(etn2.nsy);
        if (ags3 != null || !etn2.afsn) {
            // empty if block
        }
        if (ags2 == null) {
            if (!etn2.afsn) {
                return;
            }
            return;
        }
        if (etn2.cqqx) {
            this.aaa(ags2, ags3, etn2);
            return;
        }
        boolean bl = ags2.des.contains(etn2.nsy);
        if (!bl && etn2.afsn) {
            ags2.des.add(etn2.nsy);
            if (ags3 != null) {
                ags3.det.add(ags2.dbz);
            }
        } else if (bl && !etn2.afsn) {
            ags2.des.remove(etn2.nsy);
            if (ags3 != null) {
                ags3.det.remove(ags2.dbz);
            }
        } else {
            return;
        }
        this.acp(ags2.dbz);
        this.acp(etn2.nsy);
    }

    private void aaa(ags ags2, ags ags3, etn etn2) {
        boolean bl;
        ags2.cder = true;
        if (etn2.afsn) {
            bl = ags2.cdem.add(etn2.nsy);
            if (ags3 != null) {
                ags3.cden.add(ags2.dbz);
            }
        } else {
            bl = ags2.cdem.remove(etn2.nsy);
            if (ags3 != null) {
                ags3.cden.remove(ags2.dbz);
            }
        }
        if (!bl) {
            return;
        }
        this.acp(ags2.dbz);
        this.acp(etn2.nsy);
    }

    private void aaa(ags ags2) {
        if (ags2 == null || ags2.dbz == null) {
            return;
        }
        SFGUID sFGUID = ags2.dbz;
        for (Map.Entry entry : this.dcw.entrySet()) {
            ags ags3 = (ags)entry.getValue();
            if (ags3 == ags2 || ags3 == null || ags3.dbz == null) continue;
            if (ags3.cdem.contains(sFGUID)) {
                ags2.cden.add(ags3.dbz);
                this.acp(ags3.dbz);
            }
            if (ags3.des == null || !ags3.des.contains(sFGUID)) continue;
            ags2.det.add(ags3.dbz);
            this.acp(ags3.dbz);
        }
    }

    private void btr(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        for (ags ags2 : this.dcw.values()) {
            if (ags2 == null) continue;
            boolean bl = ags2.cdem.remove(sFGUID);
            bl |= ags2.cden.remove(sFGUID);
            bl |= ags2.des.remove(sFGUID);
            if (!(bl |= ags2.det.remove(sFGUID))) continue;
            this.acp(ags2.dbz);
        }
    }

    private void acp(SFGUID sFGUID) {
        if (sFGUID == null) {
            return;
        }
        SFObject sFObject = this.MessageDelegator.kbw().kbs().aad(net.bozc);
        if (sFObject instanceof akz) {
            ((akz)sFObject).afw(sFGUID);
        }
    }

    private void aab(ags ags2) {
        ety ety2 = (ety)this.MessageDelegator.aap(2323, this.getGUID(), ags2.dbz);
        ety2.aft = 1;
        ety2.agbh = ags2.deu.values().toArray(new bil[ags2.deu.size()]);
        this.MessageDelegator.abd(ety2);
    }

    private void aaa(ags ags2, String string) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
        euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        euj2.agbe = new nlg[]{new nmc(string)};
        this.MessageDelegator.abc(euj2);
    }

    private String aaa(bil bil2, SFGUID sFGUID) {
        if (bil2 != null && bil2.deo != null) {
            return bil2.deo;
        }
        String string = (String)this.dcy.get(sFGUID);
        return string != null ? string : "that player";
    }

    private void aaa(eup eup2) {
    }

    private void aaa(euq euq2) {
    }

    private void aaa(SFGUID sFGUID, agv agv2) {
        Set set2 = (Set)this.dda.get(sFGUID);
        if (set2 == null) {
            set2 = ner.rzl();
            this.dda.put(sFGUID, set2);
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.getGUID(), net.aagg);
            gdz2.dbz = sFGUID;
            this.MessageDelegator.abd(gdz2);
        }
        if (agv2 != null) {
            assert (!set2.contains(agv2));
            set2.add(agv2);
            agv2.dfb.add(sFGUID);
        }
    }

    private void aaa(String string, agv agv2) {
        Set set2 = (Set)this.ddb.get(string);
        if (set2 == null) {
            set2 = ner.rzl();
            this.ddb.put(string, set2);
            gdz gdz2 = (gdz)this.MessageDelegator.aap(5639, this.getGUID(), net.acu(net.aagg, 101));
            gdz2.aai = string;
            this.MessageDelegator.abd(gdz2);
        }
        if (agv2 != null) {
            assert (!set2.contains(agv2));
            set2.add(agv2);
            agv2.dfa.add(string);
        }
    }

    private void aaa(ags ags2, String string, euk euk2) {
        bil bil2;
        boolean bl;
        if (string != null && string.equalsIgnoreCase(arsm)) {
            if (ags2 != null) {
                String string2 = euk2.agbp;
                euk2.agbp = "<self>";
                this.aaa(ags2, (eun)euk2, ags2.den);
                euk2.agbp = string2;
                this.aab(ags2.deo, ags2.dbz, euk2.agbr);
            }
            return;
        }
        ags ags3 = this.acl(string);
        boolean bl2 = bl = ags2 != null && this.ddf.contains(ags2.dbz);
        if (ags3 == null && this.aab(ags2, string, euk2)) {
            return;
        }
        if (ags3 == null || ags3.dev && !bl) {
            nlg[] nlgArray = new nlg[]{new nly(string)};
            euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_NICK_NOT_FOUND, 0, nlgArray, null);
            this.aaa(ags2, euj2, ags2.den);
            return;
        }
        String string3 = euk2.agbp;
        euk2.agbp = "<self>";
        this.aaa(ags2, (eun)euk2, ags2.den);
        euk2.agbp = string3;
        bil bil3 = bil2 = ags2.deu != null ? (bil)ags2.deu.get(ags3.dbz) : null;
        if (bil2 == null && ags2.deu != null && ags3.deo != null) {
            for (bil bil4 : ags2.deu.values()) {
                if (bil4 == null || bil4.deo == null || !bil4.deo.equalsIgnoreCase(ags3.deo)) continue;
                bil2 = bil4;
                break;
            }
        }
        if (bil2 != null && (bil2.jrc & 1) != 0) {
            euk euk3 = (euk)this.MessageDelegator.aap(2315, this.getGUID(), ags2.dbz);
            euk3.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
            euk3.agbp = "<self>";
            euk3.agbq = ags3.deo;
            euk3.agbr = "You have blocked " + ags3.deo + " and can't send messages.";
            this.aaa(ags2, (eun)euk3, ags2.den);
            return;
        }
        this.aaa(ags2, (eun)euk2, ags3.den);
    }

    private void aaa(ags ags2, eun eun2) {
        for (SFGUID sFGUID : ags2.des) {
            ags ags3 = this.acf(sFGUID);
            if (ags3 == null) continue;
            this.aaa(ags2, eun2, ags3.den);
        }
    }

    private void aaa(gdz gdz2) {
        agv agv2;
        Iterator iterator;
        Object object;
        assert (gdz2.aai != null || gdz2.dbz != null);
        if (gdz2.aai == null) {
            this.dcy.put(gdz2.dbz, "");
        } else if (gdz2.dbz == null) {
            this.dde.add(gdz2.aai);
        } else {
            this.dcz.put(gdz2.aai, gdz2.dbz);
            this.dcy.put(gdz2.dbz, gdz2.aai);
        }
        Serializable serializable = new StringBuilder();
        if (gdz2.aai == null) {
            ((StringBuilder)serializable).append("CharacterName = null, ");
        } else {
            ((StringBuilder)serializable).append("CharacterName = " + gdz2.aai + ", ");
        }
        if (gdz2.dbz == null) {
            ((StringBuilder)serializable).append("PSOGUID = null");
        } else {
            ((StringBuilder)serializable).append("PSOGUID = " + String.valueOf(gdz2.dbz));
        }
        serializable = ner.rzo();
        if (gdz2.aai != null && (object = (Set)this.ddb.get(gdz2.aai)) != null) {
            iterator = object.iterator();
            while (iterator.hasNext()) {
                agv2 = (agv)iterator.next();
                assert (agv2.dfa.contains(gdz2.aai));
                agv2.dfa.remove(gdz2.aai);
                if (agv2.dfa.size() != 0 || agv2.dfb.size() != 0) continue;
                serializable.add(agv2.dfc);
            }
            this.ddb.remove(gdz2.aai);
        }
        if (gdz2.dbz != null && (object = (Set)this.dda.get(gdz2.dbz)) != null) {
            iterator = object.iterator();
            while (iterator.hasNext()) {
                agv2 = (agv)iterator.next();
                assert (agv2.dfb.contains(gdz2.dbz));
                agv2.dfb.remove(gdz2.dbz);
                if (agv2.dfa.size() != 0 || agv2.dfb.size() != 0) continue;
                serializable.add(agv2.dfc);
            }
            this.dda.remove(gdz2.dbz);
        }
        object = serializable.iterator();
        while (object.hasNext()) {
            iterator = (SFMessageBase)object.next();
            this.receiveMessage((SFMessageBase)((Object)iterator));
        }
        this.dde.clear();
    }

    private void aaa(eve eve2) {
        SFGUID sFGUID = net.acu(net.bpdb, eve2.aej().getNodeID());
        ags ags2 = this.acd(sFGUID);
        if (ags2 == null) {
            return;
        }
        switch (eve2.aft) {
            case 0: {
                evf evf2 = (evf)this.MessageDelegator.aap(2326, this.getGUID(), eve2.aej());
                evf2.ago = 0;
                evf2.agbh = ags2.deu.values().toArray(new bil[ags2.deu.size()]);
                this.MessageDelegator.abc(evf2);
                break;
            }
            case 1: {
                if (eve2.agdq == null) {
                    return;
                }
                SFGUID sFGUID2 = eve2.agdq.dbz;
                if (sFGUID2 == null) {
                    sFGUID2 = (SFGUID)this.dcz.get(eve2.agdq.deo);
                }
                if (sFGUID2 == null) {
                    this.aaa(eve2, ags2);
                    return;
                }
                if (eve2.agdq.deo != null && !this.dcz.containsKey(eve2.agdq.deo)) {
                    this.dcz.put(eve2.agdq.deo, sFGUID2);
                    this.dcy.put(sFGUID2, eve2.agdq.deo);
                }
                evf evf3 = (evf)this.MessageDelegator.aap(2326, this.getGUID(), eve2.aej());
                evf3.agbh = new bil[]{new bil()};
                evf3.agbh[0].deo = eve2.agdq.deo;
                evf3.agbh[0].jrc = eve2.agdq.jrc;
                evf3.agbh[0].fnw = eve2.agdq.fnw;
                if (ags2.deu != null && ags2.deu.size() >= 25 && !ags2.deu.containsKey(sFGUID2)) {
                    evf3.ago = 4;
                    this.MessageDelegator.abd(evf3);
                    return;
                }
                bil bil2 = (bil)ags2.deu.get(sFGUID2);
                if (bil2 == null) {
                    bil2 = new bil();
                    bil2.deo = eve2.agdq.deo;
                    bil2.dbz = sFGUID2;
                    ags2.deu.put(sFGUID2, bil2);
                    evf3.ago = 2;
                } else {
                    evf3.ago = 1;
                }
                bil2.fnw = eve2.agdq.fnw;
                evf3.agbh[0].jrc = bil2.jrc = eve2.agdq.jrc | bil2.jrc & 0x10;
                if (evf3.ago == 2) {
                    // empty if block
                }
                ety ety2 = (ety)this.MessageDelegator.aap(2323, this.getGUID(), ags2.dbz);
                ety2.aft = 1;
                ety2.agbh = ags2.deu.values().toArray(new bil[ags2.deu.size()]);
                this.MessageDelegator.abd(ety2);
                this.MessageDelegator.abd(evf3);
                break;
            }
            case 2: {
                if (eve2.agdq == null) {
                    return;
                }
                SFGUID sFGUID3 = eve2.agdq.dbz;
                if (sFGUID3 == null) {
                    sFGUID3 = (SFGUID)this.dcz.get(eve2.agdq.deo);
                }
                if (sFGUID3 == null) {
                    this.aaa(eve2, ags2);
                    return;
                }
                evf evf4 = (evf)this.MessageDelegator.aap(2326, this.getGUID(), eve2.aej());
                evf4.agbh = new bil[]{new bil()};
                evf4.agbh[0].deo = eve2.agdq.deo;
                if (ags2.deu == null || !ags2.deu.containsKey(sFGUID3)) {
                    evf4.ago = 5;
                    this.MessageDelegator.abd(evf4);
                    return;
                }
                evf4.agbh[0].fnw = ((bil)ags2.deu.get((Object)sFGUID3)).fnw;
                evf4.agbh[0].jrc = ((bil)ags2.deu.get((Object)sFGUID3)).jrc;
                bil bil3 = (bil)ags2.deu.get(sFGUID3);
                if ((bil3.jrc & 0x10) != 0) {
                    bil3.jrc = 16;
                    this.aaa(ags2, "Your voice mute of " + this.aaa(bil3, sFGUID3) + " is kept; /voiceunmute to lift it.");
                } else {
                    ags2.deu.remove(sFGUID3);
                }
                esn esn2 = (esn)this.MessageDelegator.aap(12827, this.getGUID(), ags2.dbz);
                if (esn2 != null) {
                    esn2.afyn = new SFGUID[]{sFGUID3};
                    esn2.afym = new String[]{eve2.agdq.deo == null ? "" : eve2.agdq.deo};
                    esn2.aft = 1;
                    esn2.acom = true;
                    this.MessageDelegator.abd(esn2);
                }
                ety ety3 = (ety)this.MessageDelegator.aap(2323, this.getGUID(), ags2.dbz);
                ety3.aft = 1;
                ety3.agbh = ags2.deu.values().toArray(new bil[ags2.deu.size()]);
                this.MessageDelegator.abd(ety3);
                evf4.ago = 3;
                this.MessageDelegator.abd(evf4);
                break;
            }
            case 3: {
                if (eve2.agdq == null) {
                    return;
                }
                SFGUID sFGUID4 = eve2.agdq.dbz;
                if (sFGUID4 == null) {
                    sFGUID4 = (SFGUID)this.dcz.get(eve2.agdq.deo);
                }
                if (sFGUID4 == null) {
                    this.aaa(eve2, ags2);
                    return;
                }
                if (sFGUID4.equals(ags2.dbz)) {
                    this.aaa(ags2, "You cannot voice mute yourself.");
                    return;
                }
                bil bil4 = (bil)ags2.deu.get(sFGUID4);
                if (bil4 == null) {
                    if (ags2.deu.size() >= 25) {
                        this.aaa(ags2, "Ignore list is full");
                        return;
                    }
                    bil4 = new bil();
                    bil4.deo = eve2.agdq.deo != null ? eve2.agdq.deo : (String)this.dcy.get(sFGUID4);
                    bil4.dbz = sFGUID4;
                    bil4.fnw = "";
                    ags2.deu.put(sFGUID4, bil4);
                    if (bil4.deo == null) {
                        this.aaa(sFGUID4, (agv)null);
                    }
                }
                bil4.jrc |= 0x10;
                this.aab(ags2);
                this.acp(sFGUID4);
                this.aaa(ags2, "Voice muted: " + this.aaa(bil4, sFGUID4));
                break;
            }
            case 4: {
                boolean bl;
                if (eve2.agdq == null) {
                    return;
                }
                SFGUID sFGUID5 = eve2.agdq.dbz;
                if (sFGUID5 == null) {
                    sFGUID5 = (SFGUID)this.dcz.get(eve2.agdq.deo);
                }
                if (sFGUID5 == null) {
                    this.aaa(eve2, ags2);
                    return;
                }
                bil bil5 = (bil)ags2.deu.get(sFGUID5);
                if (bil5 == null || (bil5.jrc & 0x10) == 0) {
                    if (bil5 != null && (bil5.jrc & 2) != 0) {
                        this.aaa(ags2, "That player is fully ignored; /unignore to hear them.");
                    } else {
                        this.aaa(ags2, "That player is not voice muted.");
                    }
                    return;
                }
                bil5.jrc &= 0xFFFFFFEF;
                String string = this.aaa(bil5, sFGUID5);
                boolean bl2 = bl = (bil5.jrc & 2) != 0;
                if (bil5.jrc == 0) {
                    ags2.deu.remove(sFGUID5);
                }
                this.aab(ags2);
                this.acp(sFGUID5);
                if (bl) {
                    this.aaa(ags2, "Voice unmuted: " + string + " (still fully ignored; /unignore to hear them)");
                    break;
                }
                this.aaa(ags2, "Voice unmuted: " + string);
                break;
            }
        }
    }

    private void aaa(eve eve2, ags ags2) {
        if (this.dde.contains(eve2.agdq.deo)) {
            evf evf2 = (evf)this.MessageDelegator.aap(2326, this.getGUID(), eve2.aej());
            evf2.agbh = new bil[]{new bil()};
            evf2.agbh[0].deo = eve2.agdq.deo;
            evf2.agbh[0].jrc = eve2.agdq.jrc;
            evf2.agbh[0].fnw = eve2.agdq.fnw;
            evf2.ago = 6;
            this.MessageDelegator.abd(evf2);
        } else {
            agv agv2 = new agv(this);
            agv2.dfc = eve2;
            this.aaa(eve2.agdq.deo, agv2);
        }
    }

    private void aaa(etz etz2) {
        ags ags2 = this.acf(etz2.aej());
        if (ags2 == null) {
            assert (false);
            return;
        }
        switch (etz2.agbi) {
            case 0: {
                ags2.deu.clear();
                if (etz2.agbh == null || etz2.agbh.length <= 0) break;
                int n = etz2.agbh.length;
                for (int i = 0; i < n; ++i) {
                    ags2.deu.put(etz2.agbh[i].dbz, etz2.agbh[i]);
                    if (this.dcy.containsKey(etz2.agbh[i].dbz)) continue;
                    this.aaa(etz2.agbh[i].dbz, (agv)null);
                }
                break;
            }
        }
    }

    private void aaa(ags ags2, euk euk2) {
        eul eul2 = (eul)this.MessageDelegator.aap(2334, euk2.aej(), ags2.dbz);
        eul2.agbv = euk2.agbo;
        this.aaa(euk2, eul2);
        this.MessageDelegator.abc(eul2);
    }

    private void aaa(euk euk2, eul eul2) {
        eul2.agbo = euk2.agbo;
        eul2.dbz = euk2.dbz;
        eul2.agbp = euk2.agbp;
        eul2.agbq = euk2.agbq;
        eul2.agbr = euk2.agbr;
        eul2.agbs = euk2.agbs;
        eul2.agbt = euk2.agbt;
        eul2.agbu = euk2.agbu;
    }

    private void aab(ags ags2, euk euk2) {
        eul eul2 = (eul)this.MessageDelegator.aap(2334, euk2.aej(), ags2.dbz);
        eul2.agbv = SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal();
        this.aaa(euk2, eul2);
        this.MessageDelegator.abc(eul2);
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        this.gxl();
        this.adp(System.currentTimeMillis());
        if (!nju.cyjz) {
            return;
        }
        if (this.cdeh == null) {
            this.cdeh = new idv(this);
        }
        this.cdeh.adf(System.currentTimeMillis());
    }

    private void adp(long l) {
        if (this.cdek == 0L) {
            this.cdek = l + 600000L;
            return;
        }
        if (l < this.cdek || this.cdel < 20) {
            return;
        }
        this.cdek = l + 600000L;
        this.cdel = 0;
        for (SFGUID sFGUID : this.ddp) {
            ags ags2 = this.acf(sFGUID);
            if (ags2 == null || ags2.dem == null) continue;
            euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_CHANNEL_REMINDER, SFChatConstants$ChatMessageTarget.CHATTARGET_NEWPLAYERS.ordinal(), null, ags2.dem);
            this.MessageDelegator.abc(euj2);
        }
    }

    private void aak(ags ags2, euk euk2) {
        if (ags2 == null) {
            return;
        }
        this.aad(ags2.deq, euk2);
    }

    private void aad(int n, euk euk2) {
        if (this.cdeh == null || euk2 == null) {
            return;
        }
        this.cdeh.aaa(euk2.agbo, n, euk2.agbp, euk2.agbt, euk2.agbu, euk2.agbr);
    }

    private boolean aab(ags ags2, String string, euk euk2) {
        if (this.cdeh == null || ags2 == null || euk2 == null) {
            return false;
        }
        return this.cdeh.aaa(ags2.dbz, euk2.clone(), euk2.agbo, ags2.deq, euk2.agbp, string, euk2.agbt, euk2.agbu, euk2.agbr);
    }

    @Override
    public void aba(String string, int n) {
        this.aaa(string, n, "Darkfall");
    }

    private euk aac(idx idx2) {
        euk euk2 = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
        euk2.agbp = idx2.agbp;
        euk2.agbr = idx2.agbr;
        euk2.agbo = idx2.agbo;
        euk2.agbt = idx2.agbt;
        euk2.agbu = idx2.agbu;
        return euk2;
    }

    private boolean aac(SFGUID sFGUID, String string, int n) {
        ags ags2 = this.acf(sFGUID);
        if (ags2 == null || ags2.deu == null || string == null) {
            return false;
        }
        for (bil bil2 : ags2.deu.values()) {
            if (bil2 == null || bil2.deo == null || !bil2.deo.equalsIgnoreCase(string) || (bil2.jrc & n) == 0) continue;
            return true;
        }
        return false;
    }

    private void aaa(Set set2, idx idx2, euk euk2) {
        for (SFGUID sFGUID : set2) {
            if (this.aac(sFGUID, idx2.agbp, 2) || this.aaf(sFGUID, euk2.agbo)) continue;
            euk euk3 = (euk)euk2.clone();
            euk3.bfa(sFGUID);
            this.MessageDelegator.abc(euk3);
        }
    }

    private Set emb(int n) {
        if (n == SFResourceConstants.uen) {
            return this.ddj;
        }
        if (n == SFResourceConstants.ueq) {
            return this.ddk;
        }
        if (n == SFResourceConstants.uem) {
            return this.ddl;
        }
        if (n == SFResourceConstants.ueo) {
            return this.ddm;
        }
        if (n == SFResourceConstants.uep) {
            return this.ddn;
        }
        if (n == SFResourceConstants.uel) {
            return this.ddo;
        }
        return null;
    }

    @Override
    public void aaa(idx idx2) {
        euk euk2 = this.aac(idx2);
        int n = idx2.agbo;
        int n2 = idx2.bslb;
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_GM_EVENTS.ordinal()) {
            this.aad(euk2);
        } else if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal()) {
            if (!SFChatConstants.RaceChatEnabled) {
                if (n2 == SFResourceConstants.uel) {
                    euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal();
                    this.aaa(this.ddo, idx2, euk2);
                    this.aab(n2, euk2);
                }
                return;
            }
            Set set2 = this.emb(n2);
            if (set2 != null) {
                this.aaa(set2, idx2, euk2);
            }
            this.aaa(n2, euk2);
        } else if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE_EVIL.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal()) {
            if (n2 == SFResourceConstants.uen || n2 == SFResourceConstants.uem || n2 == SFResourceConstants.uep) {
                this.aaa(this.ddj, idx2, euk2);
                this.aaa(this.ddl, idx2, euk2);
                this.aaa(this.ddn, idx2, euk2);
            } else if (n2 == SFResourceConstants.ueq || n2 == SFResourceConstants.ueo) {
                this.aaa(this.ddk, idx2, euk2);
                this.aaa(this.ddm, idx2, euk2);
            } else if (n2 == SFResourceConstants.uel) {
                this.aaa(this.ddo, idx2, euk2);
            }
            this.aab(n2, euk2);
        } else if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_NEWPLAYERS.ordinal()) {
            this.aaa(this.ddp, idx2, euk2);
            ++this.cdel;
            this.aaa("Help", euk2);
        } else {
            nhv.aav(4, "SFChatManager", "relayDeliverLine() channel " + n + " is not bridged - dropped line from " + idx2.bqan);
        }
    }

    @Override
    public boolean aab(idx idx2) {
        ags ags2 = this.acl(idx2.agbq);
        if (ags2 == null || ags2.dev) {
            return false;
        }
        if (this.aac(ags2.dbz, idx2.agbp, 1)) {
            return true;
        }
        euk euk2 = this.aac(idx2);
        euk2.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal();
        euk2.agbq = ags2.deo;
        this.aaa(null, (eun)euk2, ags2.den);
        return true;
    }

    @Override
    public void aaa(iiw iiw2) {
        ags ags2;
        ags ags3 = ags2 = iiw2.bsls instanceof SFGUID ? this.acf((SFGUID)iiw2.bsls) : null;
        if (ags2 == null || !(iiw2.bslu instanceof euk)) {
            return;
        }
        euk euk2 = (euk)iiw2.bslu;
        euk2.agbp = "<self>";
        this.aaa(ags2, (eun)euk2, ags2.den);
    }

    @Override
    public void aab(iiw iiw2) {
        ags ags2;
        ags ags3 = ags2 = iiw2.bsls instanceof SFGUID ? this.acf((SFGUID)iiw2.bsls) : null;
        if (ags2 == null) {
            return;
        }
        nlg[] nlgArray = new nlg[]{new nly(iiw2.agbq)};
        euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_NICK_NOT_FOUND, 0, nlgArray, null);
        this.aaa(ags2, euj2, ags2.den);
    }

    private void aaa(SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel, euk euk2, boolean bl) {
        this.aaa(sFChatConstants$GMRaceChannel, euk2, bl ? "Trade " : null);
    }

    private void aaa(SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel, euk euk2, String string) {
        if (sFChatConstants$GMRaceChannel == null) {
            return;
        }
        euk euk3 = (euk)euk2.clone();
        euk3.agbo = sFChatConstants$GMRaceChannel.Target.ordinal();
        this.aaa((eun)euk3);
        String string2 = string != null ? string : (sFChatConstants$GMRaceChannel.isAlliance() ? "Race Alliance " : "Race ");
        euk euk4 = (euk)euk2.clone();
        euk4.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
        euk4.agbr = "<" + string2 + sFChatConstants$GMRaceChannel.Label + "> " + euk4.agbr;
        this.aaa((eun)euk4);
    }

    private void aaa(int n, euk euk2) {
        this.aaa(SFChatConstants$GMRaceChannel.forRace(n), euk2, false);
    }

    private void aab(int n, euk euk2) {
        boolean bl = euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal() || euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE_EVIL.ordinal();
        this.aaa(SFChatConstants$GMRaceChannel.forAlliance(n), euk2, bl ? "Trade " : (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_RECRUITMENT.ordinal() ? "Recruitment " : null));
    }

    private void aaa(ags ags2, SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel, euk euk2) {
        euk2.agbo = sFChatConstants$GMRaceChannel.deliverTarget().ordinal();
        for (int n : sFChatConstants$GMRaceChannel.raceResourceTypes()) {
            this.aaa(ags2, this.emb(n), euk2);
        }
    }

    private void aab(ags ags2, SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel, euk euk2) {
        this.aaa(ags2, sFChatConstants$GMRaceChannel, euk2);
        this.aaa(sFChatConstants$GMRaceChannel, euk2, false);
        this.aad(sFChatConstants$GMRaceChannel.Races[0].resourceType(), euk2);
    }

    private void aal(ags ags2, euk euk2) {
        Set set2 = this.emb(ags2.deq);
        if (set2 != null) {
            this.aaa(ags2, set2, euk2);
        }
    }

    private void aaa(ags ags2, Set set2, euk euk2) {
        if (set2 == null) {
            return;
        }
        for (SFGUID sFGUID : set2) {
            if (ags2 != null && this.aaa(ags2, sFGUID) || this.aaf(sFGUID, euk2.agbo)) continue;
            euk euk3 = (euk)euk2.clone();
            euk3.bfa(sFGUID);
            this.MessageDelegator.abc(euk3);
        }
    }

    private void aaa(String string, euk euk2) {
        euk euk3 = (euk)euk2.clone();
        euk3.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
        euk3.agbr = "<" + string + "> " + euk3.agbr;
        this.aaa((eun)euk3);
    }

    private void aac(int n, euk euk2) {
        euk euk3 = (euk)euk2.clone();
        euk3.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal();
        euk3.agbr = "<Chaos " + this.afh(n) + "> " + euk3.agbr;
        this.aaa((eun)euk3);
    }

    private boolean aaf(SFGUID sFGUID, int n) {
        if (agq.ejh(n)) {
            ags ags2 = this.acf(sFGUID);
            return ags2 != null && ags2.der == 1;
        }
        if (!SFChatConstants.RestrictRedsChatAccess) {
            return false;
        }
        ags ags3 = this.acf(sFGUID);
        if (ags3 == null) {
            return false;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_CHAOS.ordinal()) {
            return SFChatConstants.OnlyRedCanReadChaos && ags3.der == 2;
        }
        if (n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal() || n == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal()) {
            return ags3.der == 1;
        }
        return false;
    }

    private boolean aaa(ags ags2, SFGUID sFGUID) {
        ags ags3 = this.acf(sFGUID);
        if (ags3 == null || ags3.deu == null) {
            return false;
        }
        bil bil2 = (bil)ags3.deu.get(ags2.dbz);
        if (bil2 == null) {
            return false;
        }
        return (bil2.jrc & 2) != 0;
    }

    private void aaa(eun eun2) {
        this.aaa(eun2, null);
    }

    private void aaa(eun eun2, SFGUID sFGUID) {
        for (SFGUID sFGUID2 : this.ddf) {
            if (sFGUID2.equals(sFGUID)) continue;
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(sFGUID2);
            this.MessageDelegator.abc(eun3);
        }
    }

    private void aab(eun eun2) {
        for (SFGUID sFGUID : this.ddg) {
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(sFGUID);
            this.MessageDelegator.abc(eun3);
        }
    }

    private void aac(eun eun2) {
        for (SFGUID sFGUID : this.ddh) {
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(sFGUID);
            this.MessageDelegator.abc(eun3);
        }
    }

    private void aac(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddj, euk2);
    }

    private void aad(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddk, euk2);
    }

    private void aae(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddl, euk2);
    }

    private void aaf(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddm, euk2);
    }

    private void aag(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddn, euk2);
    }

    private void aah(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddo, euk2);
    }

    private void aad(eun eun2) {
        Iterator iterator = this.dcu.keySet().iterator();
        SFGUID sFGUID = null;
        while (iterator.hasNext()) {
            sFGUID = (SFGUID)iterator.next();
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(sFGUID);
            this.MessageDelegator.abc(eun3);
        }
    }

    private void aaa(eun eun2, int n) {
        for (SFGUID sFGUID : this.dcw.keySet()) {
            if (sFGUID.getNodeID() != n) continue;
            eun eun3 = (eun)eun2.clone();
            eun3.bfa(sFGUID);
            this.MessageDelegator.abc(eun3);
        }
    }

    private void aai(ags ags2, euk euk2) {
        this.aaa(ags2, this.ddp, euk2);
        ++this.cdel;
    }

    private void aaa(ags ags2, eun eun2, SFGUID sFGUID) {
        ags ags3 = this.ace(sFGUID);
        if (ags3 != null) {
            Object object;
            if (ags2 != null && !ags2.den.equals(ags3.den) && eun2 instanceof euk && (object = (bil)ags3.deu.get(ags2.dbz)) != null) {
                boolean bl = false;
                euk euk2 = (euk)eun2;
                if (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_AREA.ordinal()) {
                    boolean bl2 = bl = (((bil)object).jrc & 2) != 0;
                }
                if (euk2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_USER.ordinal()) {
                    boolean bl3 = bl = (((bil)object).jrc & 1) != 0;
                }
                if (bl) {
                    return;
                }
            }
            object = (eun)eun2.clone();
            ((SFMessageBase)object).bfa(ags3.dbz);
            this.MessageDelegator.abc((SFMessageBase)object);
        }
    }

    private String afh(int n) {
        SFChatConstants$GMRaceChannel sFChatConstants$GMRaceChannel = SFChatConstants$GMRaceChannel.forRace(n);
        return sFChatConstants$GMRaceChannel != null ? sFChatConstants$GMRaceChannel.Label : "<Unknown Race>";
    }

    private void aaa(ags ags2, evg evg2) {
        Object object;
        SFMiddlewareLogMessage sFMiddlewareLogMessage = (SFMiddlewareLogMessage)this.MessageDelegator.aaq(278, this.getGUID(), net.bovn);
        sFMiddlewareLogMessage.aol = ags2.aol;
        sFMiddlewareLogMessage.dfe = ags2.den.getObjectSpaceGUID();
        sFMiddlewareLogMessage.ajra = evg2.agbs;
        sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventType.Chat);
        sFMiddlewareLogMessage.gnq = evg2.agbr;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("From '");
        stringBuilder.append(ags2.deo);
        stringBuilder.append(" (");
        stringBuilder.append(ags2.dbz);
        stringBuilder.append(") to ");
        switch (evg2.ksn()) {
            case CHATTARGET_ADMIN: {
                stringBuilder.append(" Admins");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Admin);
                break;
            }
            case CHATTARGET_AREA: {
                stringBuilder.append(" Area");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Area);
                break;
            }
            case CHATTARGET_CLAN: {
                stringBuilder.append(" Clan");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Clan);
                break;
            }
            case CHATTARGET_CLAN_OFFICERS: {
                stringBuilder.append(" Clan Officers");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_ClanOfficers);
                break;
            }
            case CHATTARGET_GLOBAL: {
                stringBuilder.append(" Global");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Global);
                break;
            }
            case CHATTARGET_GM: {
                stringBuilder.append(" GMs");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_GM);
                break;
            }
            case CHATTARGET_GM_HELP: {
                stringBuilder.append(" GM Help");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_GM);
                sFMiddlewareLogMessage.biur = "Help Request";
                break;
            }
            case CHATTARGET_GM_REPORT: {
                stringBuilder.append(" GM Report");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_GM);
                sFMiddlewareLogMessage.biur = "Report";
                break;
            }
            case CHATTARGET_MGM: {
                stringBuilder.append(" Master GMs");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_MGM);
                break;
            }
            case CHATTARGET_NODE: {
                stringBuilder.append(" Node " + evg2.agbq);
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Node);
                sFMiddlewareLogMessage.biur = evg2.agbq;
                break;
            }
            case CHATTARGET_PARTY: {
                stringBuilder.append(" Party");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Party);
                break;
            }
            case CHATTARGET_USER: {
                stringBuilder.append(" User '");
                stringBuilder.append(evg2.agbq);
                stringBuilder.append("'");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_User);
                sFMiddlewareLogMessage.biur = evg2.agbq;
                break;
            }
            case CHATTARGET_RACE: {
                stringBuilder.append(" Race ");
                stringBuilder.append(this.afh(ags2.deq));
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Race);
                sFMiddlewareLogMessage.biur = "Race " + this.afh(ags2.deq);
                break;
            }
            case CHATTARGET_RACE_ALLIANCE: {
                stringBuilder.append(" Race Alliance ");
                stringBuilder.append(this.afh(ags2.deq));
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Race_Alliance);
                sFMiddlewareLogMessage.biur = "Race Alliance " + this.afh(ags2.deq);
                break;
            }
            case CHATTARGET_CLAN_ALLIANCE: {
                stringBuilder.append(" Clan Alliance");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Clan_Alliance);
                break;
            }
            case CHATTARGET_NEWPLAYERS: {
                stringBuilder.append(" New Players");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_NewPlayers);
                break;
            }
            case CHATTARGET_TRADE: {
                stringBuilder.append(" Trade");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Trade);
                break;
            }
            case CHATTARGET_RECRUITMENT: {
                stringBuilder.append(" Recruitment");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Race_Alliance);
                break;
            }
            case CHATTARGET_GM_EVENTS: {
                stringBuilder.append(" GM Events");
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Global);
                break;
            }
            case CHATTARGET_CHAOS: {
                stringBuilder.append(" Chaos ");
                stringBuilder.append(this.afh(ags2.deq));
                sFMiddlewareLogMessage.aaa(SFMiddlewareLogMessage$LogEventSubType.Chat_Race);
                sFMiddlewareLogMessage.biur = "Chaos " + this.afh(ags2.deq);
                break;
            }
            case CHATTARGET_RACE_HUMAN: 
            case CHATTARGET_RACE_DWARF: 
            case CHATTARGET_RACE_MIRDAIN: 
            case CHATTARGET_RACE_ORK: 
            case CHATTARGET_RACE_MAHIRIM: 
            case CHATTARGET_RACE_ALFAR: 
            case CHATTARGET_RACE_ALLIANCE_MDH: 
            case CHATTARGET_RACE_ALLIANCE_MO: 
            case CHATTARGET_RACE_ALLIANCE_ARA: {
                object = SFChatConstants$GMRaceChannel.forTarget(evg2.agbo);
                String string = object != null ? object.displayTarget() : "Race <unknown>";
                stringBuilder.append(" ");
                stringBuilder.append(string);
                stringBuilder.append(" (staff)");
                sFMiddlewareLogMessage.aaa(object != null && object.isAlliance() ? SFMiddlewareLogMessage$LogEventSubType.Chat_Race_Alliance : SFMiddlewareLogMessage$LogEventSubType.Chat_Race);
                sFMiddlewareLogMessage.biur = string;
                break;
            }
        }
        stringBuilder.append(" :'");
        stringBuilder.append(evg2.agbr);
        stringBuilder.append("'");
        this.MessageDelegator.aab(sFMiddlewareLogMessage);
        object = evg2.ksn().carriesSenderRace() && !agq.aab(ags2, evg2.agbo) && !this.aaa(ags2, evg2.agbo) && !this.aac(ags2, evg2.agbo) ? this.afh(ags2.deq) : evg2.agbq;
        this.aaa(this.ddi, ags2.deo, ags2.dbz, evg2.agbo, (String)object, evg2.agbr);
    }

    private void aaa(eva eva2) {
        euk euk2 = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
        euk2.agbp = "System";
        euk2.agbr = eva2.agbr;
        euk2.agbo = eva2.agbo;
        switch (eva2.ksn()) {
            case CHATTARGET_GM: 
            case CHATTARGET_GM_HELP: 
            case CHATTARGET_GM_REPORT: {
                this.aaa((eun)euk2);
                break;
            }
            case CHATTARGET_MGM: {
                this.aab(euk2);
                break;
            }
            case CHATTARGET_ADMIN: {
                this.aac(euk2);
                break;
            }
            case CHATTARGET_GLOBAL: {
                euk2.agbp = "TRS";
                this.aad(euk2);
            }
        }
    }

    private void aaa(evg evg2) {
        Object object;
        ags ags2 = null;
        if (evg2.aej().getNodeID() < 1023) {
            ags2 = this.ace(evg2.aej());
            if (ags2 == null) {
                ags2 = this.acf(evg2.aej());
            }
        } else {
            object = net.acu(net.bpdb, evg2.aej().getNodeID());
            ags2 = this.acd((SFGUID)object);
        }
        if (ags2 == null) {
            return;
        }
        if (!evg2.kso()) {
            return;
        }
        if (this.aaa(evg2.ksn()) && this.aac(ags2)) {
            return;
        }
        this.aaa(ags2, evg2);
        evg2.agbu = rgw.aaa(evg2.agbu, ags2.dep);
        switch (evg2.ksn()) {
            case CHATTARGET_AREA: {
                object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                ((euk)object).agbp = ags2.deo;
                ((euk)object).agbr = evg2.agbr;
                ((euk)object).agbo = ags2.der == 1 ? SFChatConstants$ChatMessageTarget.CHATTARGET_AREA_EVIL.ordinal() : evg2.agbo;
                ((euk)object).agbt = evg2.agbt;
                ((euk)object).agbu = evg2.agbu;
                ((euk)object).agbs = evg2.agbs;
                ((euk)object).citi = ags2.den;
                this.aaa(ags2, (eun)object);
                if (!SFChatConstants.MirrorPublicChatToGMGlobal) break;
                this.aaa("Public", (euk)object);
                break;
            }
            case CHATTARGET_GM: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aaa((eun)object);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, evg2.agbo, null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_GM_HELP: {
                object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                ((euk)object).agbp = ags2.deo;
                ((euk)object).agbr = evg2.agbr;
                ((euk)object).agbo = evg2.agbo;
                ((euk)object).agbt = evg2.agbt;
                ((euk)object).agbu = evg2.agbu;
                ((euk)object).agbs = evg2.agbs;
                this.aaa((eun)object);
                euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_HELP_REQUEST_RECEIVED, 0, null, ags2.dem);
                this.MessageDelegator.abc(euj2);
                break;
            }
            case CHATTARGET_GM_REPORT: {
                object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                ((euk)object).agbp = ags2.deo;
                ((euk)object).agbr = evg2.agbr;
                ((euk)object).agbo = evg2.agbo;
                ((euk)object).agbt = evg2.agbt;
                ((euk)object).agbu = evg2.agbu;
                ((euk)object).agbs = evg2.agbs;
                this.aaa((eun)object);
                euj euj3 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_REPORT_RECEIVED, 0, null, ags2.dem);
                this.MessageDelegator.abc(euj3);
                break;
            }
            case CHATTARGET_MGM: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aab((eun)object);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, evg2.agbo, null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_ADMIN: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.ADMIN.ordinal()) {
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aac((eun)object);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, evg2.agbo, null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_CLAN: {
                object = (eul)this.MessageDelegator.aap(2334, this.GUID, ags2.dbz);
                ((eul)object).dbz = ags2.dbz;
                ((eul)object).agbp = ags2.deo;
                ((eul)object).agbr = evg2.agbr;
                ((eul)object).agbo = ags2.der == 1 ? SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_EVIL.ordinal() : evg2.agbo;
                ((eul)object).agbt = evg2.agbt;
                ((eul)object).agbu = evg2.agbu;
                ((eul)object).agbs = evg2.agbs;
                ((eul)object).agbv = evg2.agbo;
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_CLAN_OFFICERS: {
                object = (eul)this.MessageDelegator.aap(2334, this.GUID, ags2.dbz);
                ((eul)object).dbz = ags2.dbz;
                ((eul)object).agbp = ags2.deo;
                ((eul)object).agbr = evg2.agbr;
                ((eul)object).agbo = ags2.der == 1 ? SFChatConstants$ChatMessageTarget.CHATTARGET_CLAN_OFFICERS_EVIL.ordinal() : evg2.agbo;
                ((eul)object).agbt = evg2.agbt;
                ((eul)object).agbu = evg2.agbu;
                ((eul)object).agbs = evg2.agbs;
                ((eul)object).agbv = evg2.agbo;
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_CLAN_ALLIANCE: {
                object = (eul)this.MessageDelegator.aap(2334, this.GUID, ags2.dbz);
                ((eul)object).dbz = ags2.dbz;
                ((eul)object).agbp = ags2.deo;
                ((eul)object).agbr = evg2.agbr;
                ((eul)object).agbo = evg2.agbo;
                ((eul)object).agbt = evg2.agbt;
                ((eul)object).agbu = evg2.agbu;
                ((eul)object).agbs = evg2.agbs;
                ((eul)object).agbv = evg2.agbo;
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_PARTY: {
                object = (eul)this.MessageDelegator.aap(2334, this.GUID, ags2.dbz);
                ((eul)object).agbp = ags2.deo;
                ((eul)object).agbr = evg2.agbr;
                ((eul)object).agbo = evg2.agbo;
                ((eul)object).agbt = evg2.agbt;
                ((eul)object).agbu = evg2.agbu;
                ((eul)object).agbs = evg2.agbs;
                ((eul)object).agbv = SFChatConstants$ChatMessageTarget.CHATTARGET_PARTY.ordinal();
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_GLOBAL: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aad((eun)object);
                    this.aak(ags2, (euk)object);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_RACE: {
                if (!SFChatConstants.RaceChatEnabled) {
                    object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                    this.MessageDelegator.abc((SFMessageBase)object);
                    break;
                }
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    if (this.aaa(ags2, evg2.agbo)) {
                        object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_FOR_REDS, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                        this.MessageDelegator.abc((SFMessageBase)object);
                        return;
                    }
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aal(ags2, (euk)object);
                    this.aaa(ags2.deq, (euk)object);
                    this.aak(ags2, (euk)object);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_RACE_ALLIANCE: 
            case CHATTARGET_TRADE: 
            case CHATTARGET_RECRUITMENT: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    if (this.aaa(ags2, evg2.agbo)) {
                        object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_FOR_REDS, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                        this.MessageDelegator.abc((SFMessageBase)object);
                        return;
                    }
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = ags2.der == 1 && evg2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE.ordinal() ? SFChatConstants$ChatMessageTarget.CHATTARGET_TRADE_EVIL.ordinal() : evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    Map map2 = this.ejr(evg2.agbo);
                    if (agq.aab(ags2, evg2.agbo)) {
                        if (this.aab(map2, ags2)) break;
                        this.aaj(ags2, (euk)object);
                        this.aaa(map2, ags2, this.elm(evg2.agbo));
                        break;
                    }
                    if (this.aab(map2, ags2)) break;
                    if (ags2.deq == SFResourceConstants.uen || ags2.deq == SFResourceConstants.uem || ags2.deq == SFResourceConstants.uep) {
                        this.aac(ags2, (euk)object);
                        this.aae(ags2, (euk)object);
                        this.aag(ags2, (euk)object);
                    } else if (ags2.deq == SFResourceConstants.ueq || ags2.deq == SFResourceConstants.ueo) {
                        this.aad(ags2, (euk)object);
                        this.aaf(ags2, (euk)object);
                    } else if (ags2.deq == SFResourceConstants.uel) {
                        if (SFChatConstants.RaceChatEnabled && evg2.agbo == SFChatConstants$ChatMessageTarget.CHATTARGET_RACE_ALLIANCE.ordinal()) {
                            ((euk)object).agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_RACE.ordinal();
                        }
                        this.aah(ags2, (euk)object);
                    }
                    this.aab(ags2.deq, (euk)object);
                    this.aak(ags2, (euk)object);
                    this.aaa(map2, ags2, this.elm(evg2.agbo));
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_NODE: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_15.ordinal()) {
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    int n = ags2.dbz.getNodeID();
                    if (evg2.agbq != null && !evg2.agbq.isEmpty()) {
                        try {
                            n = Integer.decode(evg2.agbq);
                        }
                        catch (NumberFormatException numberFormatException) {
                            // empty catch block
                        }
                    }
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aaa((eun)object, n);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_NODE.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_USER: {
                object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                ((euk)object).agbp = ags2.deo;
                ((euk)object).agbq = evg2.agbq;
                ((euk)object).agbr = evg2.agbr;
                ((euk)object).agbo = evg2.agbo;
                ((euk)object).agbt = evg2.agbt;
                ((euk)object).agbu = evg2.agbu;
                ((euk)object).agbs = evg2.agbs;
                this.aaa(ags2, evg2.agbq, (euk)object);
                break;
            }
            case CHATTARGET_NEWPLAYERS: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.PLAYER.ordinal()) {
                    if (this.ddp.contains(ags2.dbz)) {
                        if (this.aai(ags2)) {
                            this.aaj(ags2);
                            break;
                        }
                        if (ags2.cdtb && this.aab(this.ccmg, ags2)) break;
                        object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                        ((euk)object).agbp = ags2.deo;
                        ((euk)object).agbr = evg2.agbr;
                        ((euk)object).agbo = evg2.agbo;
                        ((euk)object).agbt = evg2.agbt;
                        ((euk)object).agbu = evg2.agbu;
                        ((euk)object).agbs = evg2.agbs;
                        this.aai(ags2, (euk)object);
                        this.aaa("Help", (euk)object);
                        this.aak(ags2, (euk)object);
                        if (!ags2.cdtb) break;
                        this.aaa(this.ccmg, ags2, 30000.0);
                        break;
                    }
                    if (this.aak(ags2)) {
                        this.aap(ags2);
                        this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_PENDING, null);
                        break;
                    }
                    if (ags2.cefn || this.aal(ags2)) {
                        this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_HELPER_PENDING, null);
                        break;
                    }
                    if (!this.aad(ags2)) {
                        this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_NEWPLAYER_LEFT_REJOIN, null);
                        break;
                    }
                    this.aaa(ags2, SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_NEWPLAYERS, null);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_CHAOS: {
                if (!SFChatConstants.RestrictRedsChatAccess) break;
                if (this.aaa(ags2, evg2.agbo)) {
                    object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED_FOR_NON_REDS, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                    this.MessageDelegator.abc((SFMessageBase)object);
                    return;
                }
                object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                ((euk)object).agbp = ags2.deo;
                ((euk)object).agbr = evg2.agbr;
                ((euk)object).agbo = evg2.agbo;
                ((euk)object).agbt = evg2.agbt;
                ((euk)object).agbu = evg2.agbu;
                ((euk)object).agbs = evg2.agbs;
                this.aal(ags2, (euk)object);
                this.aac(ags2.deq, (euk)object);
                break;
            }
            case CHATTARGET_GM_EVENTS: {
                if (ags2.dep.ordinal() >= SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    object = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                    ((euk)object).agbp = ags2.deo;
                    ((euk)object).agbr = evg2.agbr;
                    ((euk)object).agbo = evg2.agbo;
                    ((euk)object).agbt = evg2.agbt;
                    ((euk)object).agbu = evg2.agbu;
                    ((euk)object).agbs = evg2.agbs;
                    this.aad((eun)object);
                    this.aak(ags2, (euk)object);
                    break;
                }
                object = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc((SFMessageBase)object);
                break;
            }
            case CHATTARGET_RACE_HUMAN: 
            case CHATTARGET_RACE_DWARF: 
            case CHATTARGET_RACE_MIRDAIN: 
            case CHATTARGET_RACE_ORK: 
            case CHATTARGET_RACE_MAHIRIM: 
            case CHATTARGET_RACE_ALFAR: 
            case CHATTARGET_RACE_ALLIANCE_MDH: 
            case CHATTARGET_RACE_ALLIANCE_MO: 
            case CHATTARGET_RACE_ALLIANCE_ARA: {
                object = SFChatConstants$GMRaceChannel.forTarget(evg2.agbo);
                if (object == null || !((SFChatConstants$GMRaceChannel)((Object)object)).isAvailable() || ags2.dep.ordinal() < SFPlayerAccessLevelType.GAME_MASTER_01.ordinal()) {
                    euj euj4 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_ACCESS_DENIED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                    this.MessageDelegator.abc(euj4);
                    break;
                }
                euk euk2 = (euk)this.MessageDelegator.aap(2315, this.GUID, null);
                euk2.agbp = ags2.deo;
                euk2.agbr = evg2.agbr;
                euk2.agbo = evg2.agbo;
                euk2.agbt = evg2.agbt;
                euk2.agbu = evg2.agbu;
                euk2.agbs = evg2.agbs;
                this.aab(ags2, (SFChatConstants$GMRaceChannel)((Object)object), euk2);
                break;
            }
        }
    }

    private boolean aaa(SFChatConstants$ChatMessageTarget sFChatConstants$ChatMessageTarget) {
        switch (sFChatConstants$ChatMessageTarget) {
            case CHATTARGET_AREA: 
            case CHATTARGET_GLOBAL: 
            case CHATTARGET_USER: 
            case CHATTARGET_RACE: 
            case CHATTARGET_RACE_ALLIANCE: 
            case CHATTARGET_NEWPLAYERS: 
            case CHATTARGET_TRADE: 
            case CHATTARGET_RECRUITMENT: 
            case CHATTARGET_CHAOS: 
            case CHATTARGET_RACE_HUMAN: 
            case CHATTARGET_RACE_DWARF: 
            case CHATTARGET_RACE_MIRDAIN: 
            case CHATTARGET_RACE_ORK: 
            case CHATTARGET_RACE_MAHIRIM: 
            case CHATTARGET_RACE_ALFAR: 
            case CHATTARGET_RACE_ALLIANCE_MDH: 
            case CHATTARGET_RACE_ALLIANCE_MO: 
            case CHATTARGET_RACE_ALLIANCE_ARA: 
            case CHATTARGET_TRADE_EVIL: 
            case CHATTARGET_AREA_EVIL: {
                return true;
            }
        }
        return false;
    }

    private boolean aac(ags ags2) {
        Date date = (Date)this.ddr.get(ags2.aol);
        if (date != null) {
            Date date2 = new Date(Calendar.getInstance().getTimeInMillis());
            if (date.before(date2)) {
                this.ddr.remove(ags2.aol);
                euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), ags2.dem);
                euj2.aaf(SFChatConstants$ChatNotificationType.NOTIFICATION_PLAYER_MUTE_EXPIRED);
                this.MessageDelegator.abc(euj2);
            } else {
                return true;
            }
        }
        return false;
    }

    private void aaa(euk euk2) {
        assert (false);
    }

    private void aaa(fme fme2) {
        if (fme2.ahsd == null) {
            return;
        }
        ags ags2 = this.ace(fme2.aej());
        if (ags2 == null) {
            return;
        }
        bse bse2 = fme2.ahsd;
    }

    private nlg[] acm(String string) {
        nlg[] nlgArray = new nlg[]{new nly(string)};
        return nlgArray;
    }

    private nlg[] aaf(String string, String string2) {
        nlg[] nlgArray = new nlg[]{new nly(string), new nly(string2)};
        return nlgArray;
    }

    private euj aaa(SFChatConstants$ChatNotificationType sFChatConstants$ChatNotificationType, int n, nlg[] nlgArray, SFGUID sFGUID) {
        euj euj2 = (euj)this.MessageDelegator.aap(2305, this.getGUID(), sFGUID);
        euj2.aaf(sFChatConstants$ChatNotificationType);
        euj2.jth = n;
        euj2.agbe = nlgArray;
        return euj2;
    }

    private void aaa(erz erz2) {
        ags ags2 = (ags)this.deb.remove(erz2.hqo());
        if (ags2 != null) {
            ags2.der = erz2.isLawful() ? 2 : 1;
            ags2.dak = erz2.aqf();
            if (ags2.der == 1 && SFChatConstants.RestrictRedsChatAccess) {
                euj euj2 = this.aaa(SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RED_RESTRICTIONS_ENABLED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
                this.MessageDelegator.abc(euj2);
            }
        } else {
            nhv.aav(5, "SFChatManager", "handleCharacterNamedPropertiesResponseMessage() : No pending character named properties look-up found for received message tag!!! Message Tag: " + erz2.hqo());
            assert (false);
        }
    }

    private void aaa(eto eto2) {
        ags ags2 = this.acd(eto2.aek());
        if (ags2 == null) {
            return;
        }
        ags2.dak = eto2.aqf();
    }

    private void aaa(eus eus2) {
        ags ags2 = this.acd(eus2.aek());
        if (ags2 == null) {
            return;
        }
        int n = ags2.der = eus2.dks().isLawful() ? 2 : 1;
        if (SFChatConstants.RestrictRedsChatAccess) {
            euj euj2 = this.aaa(ags2.der == 1 ? SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RED_RESTRICTIONS_ENABLED : SFChatConstants$ChatNotificationType.NOTIFICATION_CHAT_RED_RESTRICTIONS_DISABLED, SFChatConstants$ChatMessageTarget.CHATTARGET_GLOBAL.ordinal(), null, ags2.dem);
            this.MessageDelegator.abc(euj2);
        }
    }
}

