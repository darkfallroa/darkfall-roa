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
import spenefett.gamelogic.framework.objectspace.SFClientStateInfo;
import spenefett.util.SFGamelogicInfo;

public class bkw {
    public static final boolean ktc = false;
    public cuv ktd = null;
    public String dqb = null;
    public String kte = null;
    public String ktf = null;
    private Map ktg = ner.rzt();
    private Map kth = ner.rzt();
    private LinkedList kti = ner.rzo();

    public static String aja(String string) {
        if (string == null) {
            return null;
        }
        int n = (string = string.trim()).indexOf(32);
        if (n < 0) {
            return string;
        }
        return string.substring(0, n);
    }

    public static String ajb(String string) {
        if (string == null) {
            return null;
        }
        int n = (string = string.trim()).indexOf(32);
        if (n < 0) {
            return "";
        }
        return string.substring(n + 1).trim();
    }

    public bkw() {
        this.aaa(SFChatFilterPropertyID.PrimaryTableName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.CurrentTableName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.OwnName, SFChatFilterPropertyType.String, true, false, this.dqb);
        this.aaa(SFChatFilterPropertyID.OwnFirstName, SFChatFilterPropertyType.String, true, false, this.dqb);
        this.aaa(SFChatFilterPropertyID.OwnLastName, SFChatFilterPropertyType.String, true, false, this.dqb);
        this.aaa(SFChatFilterPropertyID.QueryTabCount, SFChatFilterPropertyType.Integer, true, false, 0);
        this.aaa(SFChatFilterPropertyID.OwnRace, SFChatFilterPropertyType.String, true, false, this.kte);
        this.aaa(SFChatFilterPropertyID.OwnGender, SFChatFilterPropertyType.String, true, false, this.ktf);
        this.aaa(SFChatFilterPropertyID.SystemNotificationType, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.NotificationSubType, SFChatFilterPropertyType.Integer, true, true, null);
        this.aaa(SFChatFilterPropertyID.NotificationParam1, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.NotificationParam2, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.NotificationParam3, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.FromName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.FromFirstName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.FromLastName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.ToName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.ToFirstName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.ToLastName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.ChatTarget, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.TimeStamp, SFChatFilterPropertyType.Integer, true, false, 0);
        this.aaa(SFChatFilterPropertyID.SenderClanAccessLevel, SFChatFilterPropertyType.Integer, true, true, 0);
        this.aaa(SFChatFilterPropertyID.SenderClanName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.SenderClanRank, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.SenderLocationName, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.DistanceToSender, SFChatFilterPropertyType.Integer, true, true, 0);
        this.aaa(SFChatFilterPropertyID.ChatBucket, SFChatFilterPropertyType.String, true, false, "Default");
        this.aaa(SFChatFilterPropertyID.OriginTabName, SFChatFilterPropertyType.String, true, false, null);
        this.aaa(SFChatFilterPropertyID.Market, SFChatFilterPropertyType.String, true, true, null);
        this.aaa(SFChatFilterPropertyID.Text, SFChatFilterPropertyType.String, false, false, "");
        this.aaa(SFChatFilterPropertyID.DisplayTargets, SFChatFilterPropertyType.StringSet, false, false, "System");
        this.aaa(SFChatFilterPropertyID.DefaultWindow, SFChatFilterPropertyType.String, false, false, "System");
        this.aaa(SFChatFilterPropertyID.HighlightLevel, SFChatFilterPropertyType.Integer, false, false, 1);
        this.aaa(SFChatFilterPropertyID.BaseColor, SFChatFilterPropertyType.String, false, false, "FFFFFF");
        this.aaa(SFChatFilterPropertyID.StripColors, SFChatFilterPropertyType.Boolean, false, false, false);
        this.aaa(SFChatFilterPropertyID.StripControlCodes, SFChatFilterPropertyType.Boolean, false, false, false);
        this.aaa(SFChatFilterPropertyID.DisplayText, SFChatFilterPropertyType.String, false, false, "$(Text)");
        this.aaa(SFChatFilterPropertyID.UserString1, SFChatFilterPropertyType.String, false, true, null);
        this.aaa(SFChatFilterPropertyID.UserString2, SFChatFilterPropertyType.String, false, true, null);
        this.aaa(SFChatFilterPropertyID.UserString3, SFChatFilterPropertyType.String, false, true, null);
    }

    public void dwl() {
        njb njb2;
        this.dqb = SFClientStateInfo.kaj().awb();
        ((ble)this.ktg.get((Object)((Object)SFChatFilterPropertyID.OwnName))).kug = this.dqb;
        ((ble)this.ktg.get((Object)((Object)SFChatFilterPropertyID.OwnFirstName))).kug = bkw.aja(this.dqb);
        ((ble)this.ktg.get((Object)((Object)SFChatFilterPropertyID.OwnLastName))).kug = bkw.ajb(this.dqb);
        int n = SFClientStateInfo.kaj().axs();
        if (n > 0 && (njb2 = (njb)SFGamelogicInfo.sby().dxj(n)) != null) {
            this.kte = njb2.getName().substring(2);
            this.ktf = this.kte.substring(this.kte.indexOf(32) + 1);
            this.kte = this.kte.substring(0, this.kte.indexOf(32));
            ((ble)this.ktg.get((Object)((Object)SFChatFilterPropertyID.OwnRace))).kug = this.kte;
            ((ble)this.ktg.get((Object)((Object)SFChatFilterPropertyID.OwnGender))).kug = this.ktf;
        }
    }

    public void aaa(blk blk2) {
        if (!this.kth.containsKey(blk2.kuu)) {
            this.kth.put(blk2.kuu, blk2);
        }
    }

    public ble aaa(SFChatFilterPropertyID sFChatFilterPropertyID) {
        return (ble)this.ktg.get((Object)sFChatFilterPropertyID);
    }

    public String[] dwm() {
        TreeSet<String> treeSet = new TreeSet<String>();
        for (blk blk2 : this.kth.values()) {
            for (blj blj2 : blk2.kuz) {
                for (bkt bkt2 : blj2.kur.ksz) {
                    if (bkt2.kst == null || !bkt2.kst.kuc.equals((Object)SFChatFilterPropertyID.DefaultWindow) || bkt2.ksu == null) continue;
                    treeSet.add(bkt2.ksu);
                }
            }
        }
        return treeSet.toArray(new String[treeSet.size()]);
    }

    public void aab(bla bla2) {
        this.aab(bla2, "GLOBAL");
        bla2.dwr();
        bla2.dwq();
    }

    public bla aaa(bla bla2, String string) {
        bla bla3 = bla2.dwp();
        this.aab(bla3, string);
        bla3.dwr();
        bla3.dwq();
        return bla3;
    }

    private void aab(bla bla2, String string) {
        blk blk2 = (blk)this.kth.get(string);
        int n = 0;
        while (blk2 != null) {
            SFChatFilterRuleOption sFChatFilterRuleOption = blk2.aae(bla2);
            if (sFChatFilterRuleOption != SFChatFilterRuleOption.RestartAll) {
                return;
            }
            if (++n <= 10) continue;
            break;
        }
    }

    Map dwn() {
        if (this.dqb == null) {
            this.dwl();
        }
        TreeMap treeMap = ner.rzt();
        for (ble ble2 : this.ktg.values()) {
            switch (ble2.kud) {
                case Boolean: {
                    treeMap.put(ble2.kuc, new bld(ble2, (Boolean)ble2.kug));
                    break;
                }
                case Integer: {
                    treeMap.put(ble2.kuc, new blg(ble2, (Integer)ble2.kug));
                    break;
                }
                case String: {
                    treeMap.put(ble2.kuc, new blh(ble2, (String)ble2.kug));
                    break;
                }
                case StringSet: {
                    treeMap.put(ble2.kuc, new bli(ble2, (String)ble2.kug));
                }
            }
        }
        return treeMap;
    }

    SFChatFilterRuleOption aac(bla bla2, String string) {
        blk blk2 = (blk)this.kth.get(string);
        if (blk2 == null) {
            return SFChatFilterRuleOption.Continue;
        }
        SFChatFilterRuleOption sFChatFilterRuleOption = blk2.aae(bla2);
        return sFChatFilterRuleOption;
    }

    private void aaa(SFChatFilterPropertyID sFChatFilterPropertyID, SFChatFilterPropertyType sFChatFilterPropertyType, boolean bl, boolean bl2, Object object) {
        assert (!this.ktg.containsKey((Object)sFChatFilterPropertyID));
        this.ktg.put(sFChatFilterPropertyID, new ble(this, sFChatFilterPropertyID, sFChatFilterPropertyType, bl, bl2, object));
    }

    void aab(blk blk2) {
        assert (!this.aad(blk2));
        this.kti.add(blk2.kuu);
    }

    void aac(blk blk2) {
        assert (!this.kti.isEmpty());
        assert (((String)this.kti.getLast()).equals(blk2.kuu));
        this.kti.removeLast();
    }

    boolean aad(blk blk2) {
        return this.kti.contains(blk2.kuu);
    }
}

