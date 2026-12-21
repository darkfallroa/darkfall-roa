// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.LinkedList;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyID;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterPropertyType;
import spenefett.gamelogic.framework.object.chat.filter.SFChatFilterRuleOption;

public class hbw {
    public static final boolean hRI = false;
    public dll hRJ = null;
    public String cV = null;
    public String hRK = null;
    public String hRL = null;
    private Map hRM = kvs.cgJ();
    private Map hRN = kvs.cgJ();
    private LinkedList hRO = kvs.cgD();

    public static String ln(String string) {
        if (string == null) {
            return null;
        }
        int n2 = (string = string.trim()).indexOf(32);
        if (n2 < 0) {
            return string;
        }
        return string.substring(0, n2);
    }

    public static String lo(String string) {
        if (string == null) {
            return null;
        }
        int n2 = (string = string.trim()).indexOf(32);
        if (n2 < 0) {
            return "";
        }
        return string.substring(n2 + 1).trim();
    }

    public hbw() {
        this.a(SFChatFilterPropertyID.PrimaryTableName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.CurrentTableName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.OwnName, SFChatFilterPropertyType.String, true, false, this.cV);
        this.a(SFChatFilterPropertyID.OwnFirstName, SFChatFilterPropertyType.String, true, false, this.cV);
        this.a(SFChatFilterPropertyID.OwnLastName, SFChatFilterPropertyType.String, true, false, this.cV);
        this.a(SFChatFilterPropertyID.QueryTabCount, SFChatFilterPropertyType.Integer, true, false, 0);
        this.a(SFChatFilterPropertyID.OwnRace, SFChatFilterPropertyType.String, true, false, this.hRK);
        this.a(SFChatFilterPropertyID.OwnGender, SFChatFilterPropertyType.String, true, false, this.hRL);
        this.a(SFChatFilterPropertyID.SystemNotificationType, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.NotificationSubType, SFChatFilterPropertyType.Integer, true, true, null);
        this.a(SFChatFilterPropertyID.NotificationParam1, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.NotificationParam2, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.NotificationParam3, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.FromName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.FromFirstName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.FromLastName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.ToName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.ToFirstName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.ToLastName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.ChatTarget, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.TimeStamp, SFChatFilterPropertyType.Integer, true, false, 0);
        this.a(SFChatFilterPropertyID.SenderClanAccessLevel, SFChatFilterPropertyType.Integer, true, true, 0);
        this.a(SFChatFilterPropertyID.SenderClanName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.SenderClanRank, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.SenderLocationName, SFChatFilterPropertyType.String, true, true, null);
        this.a(SFChatFilterPropertyID.DistanceToSender, SFChatFilterPropertyType.Integer, true, true, 0);
        this.a(SFChatFilterPropertyID.ChatBucket, SFChatFilterPropertyType.String, true, false, "Default");
        this.a(SFChatFilterPropertyID.OriginTabName, SFChatFilterPropertyType.String, true, false, null);
        this.a(SFChatFilterPropertyID.Text, SFChatFilterPropertyType.String, false, false, "");
        this.a(SFChatFilterPropertyID.DisplayTargets, SFChatFilterPropertyType.StringSet, false, false, "System");
        this.a(SFChatFilterPropertyID.DefaultWindow, SFChatFilterPropertyType.String, false, false, "System");
        this.a(SFChatFilterPropertyID.HighlightLevel, SFChatFilterPropertyType.Integer, false, false, 1);
        this.a(SFChatFilterPropertyID.BaseColor, SFChatFilterPropertyType.String, false, false, "FFFFFF");
        this.a(SFChatFilterPropertyID.StripColors, SFChatFilterPropertyType.Boolean, false, false, false);
        this.a(SFChatFilterPropertyID.StripControlCodes, SFChatFilterPropertyType.Boolean, false, false, false);
        this.a(SFChatFilterPropertyID.DisplayText, SFChatFilterPropertyType.String, false, false, "$(Text)");
        this.a(SFChatFilterPropertyID.UserString1, SFChatFilterPropertyType.String, false, true, null);
        this.a(SFChatFilterPropertyID.UserString2, SFChatFilterPropertyType.String, false, true, null);
        this.a(SFChatFilterPropertyID.UserString3, SFChatFilterPropertyType.String, false, true, null);
    }

    public void bnR() {
        cex cex2;
        this.cV = ltp.cqN().kQ();
        ((dq)this.hRM.get((Object)((Object)SFChatFilterPropertyID.OwnName))).gc = this.cV;
        ((dq)this.hRM.get((Object)((Object)SFChatFilterPropertyID.OwnFirstName))).gc = hbw.ln(this.cV);
        ((dq)this.hRM.get((Object)((Object)SFChatFilterPropertyID.OwnLastName))).gc = hbw.lo(this.cV);
        int n2 = ltp.cqN().bQU();
        if (n2 > 0 && (cex2 = (cex)hsj.bvJ().pi(n2)) != null) {
            this.hRK = cex2.getName().substring(2);
            this.hRL = this.hRK.substring(this.hRK.indexOf(32) + 1);
            this.hRK = this.hRK.substring(0, this.hRK.indexOf(32));
            ((dq)this.hRM.get((Object)((Object)SFChatFilterPropertyID.OwnRace))).gc = this.hRK;
            ((dq)this.hRM.get((Object)((Object)SFChatFilterPropertyID.OwnGender))).gc = this.hRL;
        }
    }

    public void a(hle hle2) {
        if (!this.hRN.containsKey(hle2.Name)) {
            this.hRN.put(hle2.Name, hle2);
        }
    }

    public dq b(SFChatFilterPropertyID sFChatFilterPropertyID) {
        return (dq)this.hRM.get((Object)sFChatFilterPropertyID);
    }

    public String[] bnS() {
        TreeSet<String> treeSet = new TreeSet<String>();
        for (hle hle2 : this.hRN.values()) {
            for (xa xa2 : hle2.iox) {
                for (adh adh2 : xa2.VT.iIz) {
                    if (adh2.ajy == null || !adh2.ajy.fY.equals((Object)SFChatFilterPropertyID.DefaultWindow) || adh2.ajz == null) continue;
                    treeSet.add(adh2.ajz);
                }
            }
        }
        return treeSet.toArray(new String[treeSet.size()]);
    }

    public void d(gul gul2) {
        this.b(gul2, "GLOBAL");
        gul2.bjS();
        gul2.bjR();
    }

    public gul a(gul gul2, String string) {
        gul gul3 = gul2.bjQ();
        this.b(gul3, string);
        gul3.bjS();
        gul3.bjR();
        return gul3;
    }

    private void b(gul gul2, String string) {
        hle hle2 = (hle)this.hRN.get(string);
        int n2 = 0;
        while (hle2 != null) {
            SFChatFilterRuleOption sFChatFilterRuleOption = hle2.e(gul2);
            if (sFChatFilterRuleOption != SFChatFilterRuleOption.RestartAll) {
                return;
            }
            if (++n2 <= 10) continue;
            break;
        }
    }

    Map bnT() {
        if (this.cV == null) {
            this.bnR();
        }
        TreeMap treeMap = kvs.cgJ();
        for (dq dq2 : this.hRM.values()) {
            switch (dq2.fZ) {
                case Boolean: {
                    treeMap.put(dq2.fY, new jrw(dq2, (Boolean)dq2.gc));
                    break;
                }
                case Integer: {
                    treeMap.put(dq2.fY, new hqq(dq2, (Integer)dq2.gc));
                    break;
                }
                case String: {
                    treeMap.put(dq2.fY, new hmz(dq2, (String)dq2.gc));
                    break;
                }
                case StringSet: {
                    treeMap.put(dq2.fY, new mo(dq2, (String)dq2.gc));
                }
            }
        }
        return treeMap;
    }

    SFChatFilterRuleOption c(gul gul2, String string) {
        hle hle2 = (hle)this.hRN.get(string);
        if (hle2 == null) {
            return SFChatFilterRuleOption.Continue;
        }
        SFChatFilterRuleOption sFChatFilterRuleOption = hle2.e(gul2);
        return sFChatFilterRuleOption;
    }

    private void a(SFChatFilterPropertyID sFChatFilterPropertyID, SFChatFilterPropertyType sFChatFilterPropertyType, boolean bl2, boolean bl3, Object object) {
        assert (!this.hRM.containsKey((Object)sFChatFilterPropertyID));
        this.hRM.put(sFChatFilterPropertyID, new dq(this, sFChatFilterPropertyID, sFChatFilterPropertyType, bl2, bl3, object));
    }

    void b(hle hle2) {
        assert (!this.d(hle2));
        this.hRO.add(hle2.Name);
    }

    void c(hle hle2) {
        assert (!this.hRO.isEmpty());
        assert (((String)this.hRO.getLast()).equals(hle2.Name));
        this.hRO.removeLast();
    }

    boolean d(hle hle2) {
        return this.hRO.contains(hle2.Name);
    }
}

