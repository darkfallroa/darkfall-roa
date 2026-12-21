// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import spenefett.util.SFDarkfallConfig;

public class idv {
    public static final int bapp = -7001;
    public static final int bapq = -7002;
    public static final int bapr = -7003;
    public static final String baps = "chat_relay";
    private static final int bapt = 0;
    private static final int baup = 1;
    private static final long bauq = 1000L;
    private static final long baur = 10000L;
    private static final long baus = 60000L;
    private static final long baut = 5000L;
    private static final long bauu = 64L;
    private static final int bauv = 1024;
    private static final int bbha = 200;
    private static final int bbhw = 1024;
    private final idw bbhx;
    private final String bbhz;
    private boolean bbib = false;
    private boolean rmt = false;
    private boolean bbic = false;
    private long bbie = 0L;
    private long bbif = 0L;
    private long bbih = 0L;
    private long bbii = 0L;
    private long bbij = 0L;
    private long bbin = 0L;
    private final LinkedHashSet bdjf = new LinkedHashSet();
    private final Map bdyx = new HashMap();

    public idv(idw idw2) {
        this.bbhx = idw2;
        this.bbhz = nju.cjmg ? "sat:" + (nju.cjmo == null ? "" : nju.cjmo.trim()) : "live";
        nhv.aav(3, "SFChatClusterRelay", "cross-cluster chat relay enabled, this cluster is '" + this.bbhz + "'");
    }

    public boolean isActive() {
        return this.bbib && !this.rmt;
    }

    public boolean eir(int n) {
        return n == -7001 || n == -7002 || n == -7003;
    }

    public void aaa(int n, int n2, String string, String string2, int n3, String string3) {
        if (!this.isActive()) {
            return;
        }
        this.bbhx.aba(this.aaa(0, "", n, n2, string, "", string2, n3, string3), -7003);
    }

    public boolean aaa(Object object, Object object2, int n, int n2, String string, String string2, String string3, int n3, String string4) {
        if (!this.isActive() || string2 == null || string2.trim().equals("")) {
            return false;
        }
        iiw iiw2 = new iiw();
        iiw2.bqxc = this.bbhz + "#" + this.bbin + "#" + ++this.bbij;
        iiw2.bsls = object;
        iiw2.bslu = object2;
        iiw2.agbq = string2;
        iiw2.cizi = this.bbin + 5000L;
        this.bdyx.put(iiw2.bqxc, iiw2);
        this.bbhx.aba(this.aaa(0, iiw2.bqxc, n, n2, string, string2, string3, n3, string4), -7003);
        return true;
    }

    private String aaa(int n, String string, int n2, int n3, String string2, String string3, String string4, int n4, String string5) {
        String string6;
        String string7 = string6 = string5 == null ? "" : string5;
        if (string6.length() > 1024) {
            string6 = string6.substring(0, 1024);
        }
        return "INSERT INTO chat_relay (GameID, WorldID, OriginCluster, Kind, RelayToken, ChatTarget, SenderRace, SenderNick, ReceiverNick, SenderClanName, SenderClanAccessLevel, MessageText) VALUES (" + SFDarkfallConfig.abkw + ", " + SFDarkfallConfig.abkx + ", '" + idv.cbq(this.bbhz) + "', " + n + ", '" + idv.cbq(string) + "', " + n2 + ", " + n3 + ", '" + idv.cbq(string2) + "', '" + idv.cbq(string3) + "', '" + idv.cbq(string4) + "', " + n4 + ", '" + idv.cbq(string6) + "')";
    }

    private static String cbq(String string) {
        if (string == null) {
            return "";
        }
        String string2 = dzm.atb(string);
        return string2 == null ? "" : string2;
    }

    public void adf(long l) {
        if (this.rmt) {
            return;
        }
        this.bbin = l;
        if (this.bbic && l - this.bbie > 10000L) {
            nhv.aav(4, "SFChatClusterRelay", "no answer to a relay query for " + (l - this.bbie) + " ms - asking again.");
            this.bbic = false;
        }
        if (!this.bbic && l >= this.bbif) {
            this.bbic = true;
            this.bbie = l;
            this.bbif = l + 1000L;
            if (!this.bbib) {
                this.bbhx.aba("SELECT COALESCE(MAX(RelayID), 0) FROM chat_relay", -7001);
            } else {
                this.bbhx.aba("SELECT RelayID, OriginCluster, Kind, RelayToken, ChatTarget, SenderRace, SenderNick, ReceiverNick, SenderClanName, SenderClanAccessLevel, MessageText FROM chat_relay WHERE RelayID > " + Math.max(0L, this.bbii - 64L) + " AND GameID = " + SFDarkfallConfig.abkw + " AND WorldID = " + SFDarkfallConfig.abkx + " AND OriginCluster <> '" + idv.cbq(this.bbhz) + "' ORDER BY RelayID LIMIT 200", -7002);
            }
        }
        if (this.bbib && l >= this.bbih) {
            this.bbih = l + 60000L;
            this.bbhx.aba("DELETE FROM chat_relay WHERE (OriginCluster = '" + idv.cbq(this.bbhz) + "' AND CreatedAt < (NOW() - INTERVAL 120 SECOND)) OR CreatedAt < (NOW() - INTERVAL 600 SECOND)", -7003);
        }
        if (!this.bdyx.isEmpty()) {
            this.adl(l);
        }
    }

    private void adl(long l) {
        ArrayList<iiw> arrayList = null;
        Iterator<Object> iterator = this.bdyx.values().iterator();
        while (iterator.hasNext()) {
            iiw iiw2 = (iiw)iterator.next();
            if (l < iiw2.cizi) continue;
            if (arrayList == null) {
                arrayList = new ArrayList<iiw>();
            }
            arrayList.add(iiw2);
            iterator.remove();
        }
        if (arrayList != null) {
            for (iiw iiw2 : arrayList) {
                this.bbhx.aab(iiw2);
            }
        }
    }

    public void aab(int n, noo noo2) {
        if (n == -7003) {
            if (noo2 != null && noo2.lrj() != 0) {
                nhv.aav(4, "SFChatClusterRelay", "relay write failed, error code " + noo2.lrj());
            }
            return;
        }
        this.bbic = false;
        if (noo2 == null || noo2.lrj() != 0) {
            if (!this.bbib) {
                this.rmt = true;
                nhv.aav(4, "SFChatClusterRelay", "the chat_relay table could not be read (error code " + (noo2 == null ? "none" : String.valueOf(noo2.lrj())) + ") - cross-cluster chat is OFF on this cluster. Apply the chat_relay migration and restart.");
            } else {
                nhv.aav(4, "SFChatClusterRelay", "relay poll failed, error code " + (noo2 == null ? "none" : String.valueOf(noo2.lrj())));
            }
            return;
        }
        nop[] nopArray = noo2.sql();
        if (n == -7001) {
            if (nopArray != null && nopArray.length > 0 && nopArray[0].sqn().length > 0) {
                this.bbii = idv.aaa(nopArray[0].sqn()[0], 0L);
            }
            this.bbib = true;
            nhv.aav(3, "SFChatClusterRelay", "relay running, starting after row " + this.bbii);
            return;
        }
        if (nopArray == null) {
            return;
        }
        for (nop nop2 : nopArray) {
            long l;
            noj[] nojArray = nop2.sqn();
            if (nojArray == null || nojArray.length < 11 || (l = idv.aaa(nojArray[0], -1L)) < 0L || !this.bdjf.add(l)) continue;
            if (l > this.bbii) {
                this.bbii = l;
            }
            int n2 = (int)idv.aaa(nojArray[2], 0L);
            idx idx2 = new idx();
            idx2.bdyy = l;
            idx2.bqan = idv.aal(nojArray[1]);
            idx2.bqxc = idv.aal(nojArray[3]);
            idx2.agbo = (int)idv.aaa(nojArray[4], -1L);
            idx2.bslb = (int)idv.aaa(nojArray[5], 0L);
            idx2.agbp = idv.aal(nojArray[6]);
            idx2.agbq = idv.aal(nojArray[7]);
            idx2.agbt = idv.aal(nojArray[8]);
            idx2.agbu = (int)idv.aaa(nojArray[9], -1L);
            idx2.agbr = idv.aal(nojArray[10]);
            if (n2 == 1) {
                iiw iiw2 = (iiw)this.bdyx.remove(idx2.bqxc);
                if (iiw2 == null) continue;
                this.bbhx.aaa(iiw2);
                continue;
            }
            if (!idx2.bqxc.equals("")) {
                if (!this.bbhx.aab(idx2)) continue;
                this.bbhx.aba(this.aaa(1, idx2.bqxc, idx2.agbo, 0, "", idx2.agbq, "", -1, ""), -7003);
                continue;
            }
            this.bbhx.aaa(idx2);
        }
        while (this.bdjf.size() > 1024) {
            Iterator iterator = this.bdjf.iterator();
            iterator.next();
            iterator.remove();
        }
    }

    private static String aal(noj noj2) {
        if (noj2 == null || noj2.sqi()) {
            return "";
        }
        String string = noj2.toString();
        return string == null || string.equalsIgnoreCase("null") ? "" : string;
    }

    private static long aaa(noj noj2, long l) {
        String string = idv.aal(noj2).trim();
        if (string.equals("")) {
            return l;
        }
        try {
            return Long.parseLong(string);
        }
        catch (NumberFormatException numberFormatException) {
            try {
                return (long)Double.parseDouble(string);
            }
            catch (NumberFormatException numberFormatException2) {
                return l;
            }
        }
    }
}

