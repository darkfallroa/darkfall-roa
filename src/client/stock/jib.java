// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.util.SFGUID;

public final class jib {
    private static final String cfkd = "character_presence";
    private static final int cflh = -7301;
    private static final int cfli = -7302;
    private static final int cflj = -7400;
    private static final int cflk = -7999;
    private static final long cfll = 15000L;
    private static final int cflm = 1146;
    private static final long cfln = 30000L;
    private static long cflo = 0L;
    private static volatile boolean cflp = true;
    private static int cflq = -7400;
    private static final Map cflr = new HashMap();

    private jib() {
    }

    public static String lqj() {
        return jtc.aah(nju.cjmg, nju.cjmo);
    }

    public static void aaa(aiq aiq2, boolean bl) {
        if (!cflp || aiq2 == null || aiq2.getGUID() == null) {
            return;
        }
        ahz ahz2 = ahz.mxm();
        if (ahz2 == null) {
            return;
        }
        int n = aiq2.getGUID().getObjectSpaceGUID();
        String string = bl ? "REPLACE INTO character_presence (CharacterID, CharacterName, Cluster, UpdatedAt) VALUES (" + n + ", '" + jib.cbq(aiq2.awb()) + "', '" + jib.cbq(jib.lqj()) + "', NOW())" : "DELETE FROM character_presence WHERE CharacterID = " + n + " AND Cluster = '" + jib.cbq(jib.lqj()) + "'";
        ahz2.acl(string, -7301);
    }

    public static boolean maq() {
        if (cflo == 0L || System.currentTimeMillis() < cflo) {
            return false;
        }
        cflo = 0L;
        return true;
    }

    public static boolean aab(ahz ahz2) {
        if (!cflp) {
            return true;
        }
        String string = "UpdatedAt < FROM_UNIXTIME(" + ahz2.mra() / 1000L + ")";
        if (nju.cjmg) {
            ahz2.acl("DELETE FROM character_presence WHERE Cluster = '" + jib.cbq(jib.lqj()) + "' AND " + string, -7302);
            return true;
        }
        amp amp2 = ahz2.mxk();
        if (amp2 == null || !amp2.wlt() || amp2.wls() < 0) {
            return false;
        }
        int n = 50000 + amp2.wls() * 10000;
        int n2 = n + 10000;
        ahz2.acl("DELETE FROM character_presence WHERE Cluster = '" + jib.cbq(jib.lqj()) + "' AND CharacterID >= " + n + " AND CharacterID < " + n2 + " AND " + string, -7302);
        return true;
    }

    public static boolean acj(man man2) {
        int n = man2.qqw();
        if (n == -7302) {
            noo noo2 = man2.qrc();
            if (noo2 != null && noo2.lrj() == 1146) {
                if (cflp) {
                    nhv.aav(4, "SFGMInstanceTravel", "handleSQLResult() character_presence does not exist - presence tracking is OFF on this node until it restarts. Apply database/migrations/20260930_character_presence.sql.");
                }
                cflp = false;
            } else if (noo2 == null || noo2.lrj() != 0) {
                cflo = System.currentTimeMillis() + 30000L;
                nhv.aav(4, "SFGMInstanceTravel", "handleSQLResult() the character_presence boot cleanup failed (" + (String)(noo2 == null ? "no result" : "error " + noo2.lrj()) + ") - trying again in 30 s.");
            }
            return true;
        }
        if (n == -7301) {
            noo noo3 = man2.qrc();
            if (noo3 != null && noo3.lrj() == 1146 && cflp) {
                cflp = false;
                nhv.aav(4, "SFGMInstanceTravel", "handleSQLResult() character_presence does not exist - presence tracking is OFF on this node until it restarts; cross-cluster GM teleports cannot find anyone. Apply database/migrations/20260930_character_presence.sql.");
            } else if (noo3 == null || noo3.lrj() != 0) {
                nhv.aav(4, "SFGMInstanceTravel", "handleSQLResult() a character_presence write failed (" + (String)(noo3 == null ? "no result" : "error " + noo3.lrj()) + ").");
            }
            return true;
        }
        if (n > -7400 || n < -7999) {
            return false;
        }
        jry jry2 = (jry)cflr.remove(n);
        if (jry2 != null) {
            jib.aaa(jry2, man2.qrc());
        }
        return true;
    }

    public static void aan(aiq aiq2) {
        qwk[] qwkArray;
        if (aiq2 == null) {
            return;
        }
        ArrayList<String> arrayList = new ArrayList<String>();
        ArrayList<String> arrayList2 = new ArrayList<String>();
        if (nju.cjmg) {
            aiq2.aaa("You are on island " + nju.cjmo + ". Islands are reached from the mainland: /gm_instance_return first.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            arrayList.add("return");
            arrayList2.add("Return to the mainland");
            jib.aaa(aiq2, arrayList, arrayList2);
            return;
        }
        ahz ahz2 = ahz.mxm();
        qwk[] qwkArray2 = qwkArray = ahz2 == null ? null : jib.aab(ahz2.nhc());
        if (qwkArray == null) {
            if (ahz2 != null) {
                ahz2.mxl();
            }
            aiq2.aaa("Reading the instance registry - try again in a few seconds.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (qwkArray.length == 0) {
            aiq2.aaa("No instances are registered.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        long l = System.currentTimeMillis();
        aiq2.aaa(qwkArray.length + " instance(s) - /gm_instance_goto <number or id>:", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
        for (int i = 0; i < qwkArray.length; ++i) {
            qwk qwk2 = qwkArray[i];
            boolean bl = qwk2.aag(l, nju.cjms);
            boolean bl2 = qwk2.aah(ahz2.peq(), nju.ckjl);
            String string = jib.aab(qwk2);
            aiq2.aaa(i + 1 + ". " + string + (bl ? "" : " [not ready]") + (bl2 ? "" : " [other clock]") + " at " + qwk2.cjlp, SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            if (!bl || !bl2) continue;
            arrayList.add(qwk2.cjak);
            arrayList2.add(string);
        }
        jib.aaa(aiq2, arrayList, arrayList2);
    }

    public static void aaa(aiq aiq2, String string, String string2) {
        String string3;
        int n;
        qwk[] qwkArray;
        if (aiq2 == null) {
            return;
        }
        if (nju.cjmg) {
            aiq2.aaa("You are on an island - return to the mainland first (/gm_instance_return).", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (string == null || string.trim().length() == 0) {
            aiq2.aaa("Usage: /gm_instance_goto <number or id> - /gm_instances lists them.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (!jib.aao(aiq2)) {
            return;
        }
        ahz ahz2 = ahz.mxm();
        qwk[] qwkArray2 = qwkArray = ahz2 == null ? null : jib.aab(ahz2.nhc());
        if (qwkArray == null) {
            if (ahz2 != null) {
                ahz2.mxl();
            }
            aiq2.aaa("Reading the instance registry - try again in a few seconds.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        String[] stringArray = new String[qwkArray.length];
        for (n = 0; n < qwkArray.length; ++n) {
            stringArray[n] = qwkArray[n].cjak;
        }
        n = jtc.aab(stringArray, string);
        if (n < 0) {
            aiq2.aaa("No instance '" + string + "'. /gm_instances lists them.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        qwk qwk2 = qwkArray[n];
        long l = System.currentTimeMillis();
        if (!qwk2.aag(l, nju.cjms)) {
            aiq2.aaa(qwk2.cjak + " is not ready (stale heartbeat or still booting).", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (!qwk2.aah(ahz2.peq(), nju.ckjl)) {
            aiq2.aaa(qwk2.cjak + " runs on another clock - a transfer there would step the client. Recycle it first.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        String string4 = string3 = qwk2.cjlp == null ? "" : qwk2.cjlp.trim();
        if (string3.length() == 0) {
            aiq2.aaa(qwk2.cjak + " has no address in the registry.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        String string5 = jtc.chr(string2);
        boolean bl = aiq2.aaa(string3, qwk2.cjak, string5, -1);
        nhv.aav(3, "SFGMInstanceTravel", "gotoInstance() " + aiq2.awb() + " -> " + qwk2.cjak + " at " + string3 + " (" + string5 + "): " + (bl ? "started" : "refused"));
        aiq2.aaa((String)(bl ? "Travelling to " + qwk2.cjak + (String)(string2 == null ? "." : " to find " + string2 + ".") : "Could not start the trip - a transfer may already be in progress."), SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    public static void aaa(aiq aiq2, String string) {
        if (aiq2 == null) {
            return;
        }
        if (!nju.cjmg) {
            aiq2.aaa("You are already on the mainland.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (!jib.aao(aiq2)) {
            return;
        }
        String string2 = jtc.chr(string);
        aiq2.chw(string2);
        boolean bl = aiq2.cey(nju.cjmn);
        if (!bl) {
            aiq2.chw(null);
        }
        nhv.aav(3, "SFGMInstanceTravel", "returnToLive() " + aiq2.awb() + " -> " + nju.cjmn + " (" + string2 + "): " + (bl ? "started" : "refused"));
        aiq2.aaa((String)(bl ? "Returning to the mainland" + (String)(string == null ? "." : " to find " + string + ".") : "Could not start the trip - a transfer may already be in progress."), SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    public static void aab(aiq aiq2, String string) {
        if (aiq2 == null || string == null || string.trim().length() == 0) {
            return;
        }
        ahz ahz2 = ahz.mxm();
        if (ahz2 == null || !cflp) {
            aiq2.aaa("Player '" + string + "' is not online on this cluster (presence tracking is off here).", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        jib.mpt();
        if (!nju.cjmg && ahz2.nhc() == null) {
            ahz2.mxl();
        }
        int n = cflq;
        cflq = cflq <= -7999 ? -7400 : cflq - 1;
        jry jry2 = new jry();
        jry2.aokj = aiq2.getGUID();
        jry2.oal = string.trim();
        jry2.cizi = System.currentTimeMillis() + 15000L;
        cflr.put(n, jry2);
        ahz2.acl("SELECT Cluster FROM character_presence WHERE CharacterName = '" + jib.cbq(jry2.oal) + "' ORDER BY UpdatedAt DESC LIMIT 1", n);
        aiq2.aaa("'" + jry2.oal + "' is not on this cluster - looking for them on the others.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    private static void aaa(jry jry2, noo noo2) {
        nop[] nopArray;
        aiq aiq2;
        ahz ahz2 = ahz.mxm();
        aiq aiq3 = aiq2 = ahz2 == null ? null : ahz2.bts(jry2.aokj);
        if (aiq2 == null) {
            return;
        }
        String string = "";
        if (noo2 != null && noo2.lrj() == 0 && (nopArray = noo2.sql()) != null && nopArray.length > 0 && nopArray[0].sqn() != null && nopArray[0].sqn().length > 0) {
            string = jib.aal(nopArray[0].sqn()[0]).trim();
        }
        nopArray = jry2.oal;
        if (string.length() == 0) {
            aiq2.aaa("Player '" + (String)nopArray + "' is not online on any cluster.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        if (string.equals(jib.lqj())) {
            aiq2.aaa("Player '" + (String)nopArray + "' is on this cluster but could not be reached - try again.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return;
        }
        String string2 = jtc.cht(string);
        if (!nju.cjmg) {
            if (string2 == null) {
                aiq2.aaa("Player '" + (String)nopArray + "' is on '" + string + "', which is not an island this cluster knows.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
                return;
            }
            jib.aaa(aiq2, string2, (String)nopArray);
            return;
        }
        if ("live".equals(string)) {
            jib.aaa(aiq2, (String)nopArray);
            return;
        }
        aiq2.aaa("Player '" + (String)nopArray + "' is on another island (" + (string2 == null ? string : string2) + "). Return to the mainland first (/gm_instance_return).", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
    }

    private static void mpt() {
        long l = System.currentTimeMillis();
        Iterator iterator = cflr.entrySet().iterator();
        while (iterator.hasNext()) {
            if (l <= ((jry)iterator.next().getValue()).cizi) continue;
            iterator.remove();
        }
    }

    public static void aaa(aiq aiq2, qwj qwj2) {
        if (aiq2 == null || qwj2 == null || !jtc.chq(qwj2.cjlq)) {
            return;
        }
        String string = jtc.chs(qwj2.cjlq);
        nhv.aav(3, "SFGMInstanceTravel", "onArrival() GM trip " + qwj2.cjlq + " for " + aiq2.awb() + (String)(string == null ? "" : " - teleporting to " + string + " once in the world"));
        if (string != null) {
            aiq2.chx(string);
            qwj2.cjlq = "gm-visit";
        }
    }

    private static boolean aao(aiq aiq2) {
        cux cux2 = aiq2.axi();
        if (cux2 == null || cux2.hfk() == null || !(cux2.has() instanceof SFSessionObjectPlayer) || !((SFSessionObjectPlayer)cux2.has()).wkr()) {
            aiq2.aaa("You are not in the world yet - try again in a moment.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return false;
        }
        if (!cux2.hfk().goy().fnf()) {
            aiq2.aaa("You cannot travel while dead.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return false;
        }
        if (cux2.hfk().goy().gob()) {
            aiq2.aaa("You cannot travel during a teleport or respawn - try again in a moment.", SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC);
            return false;
        }
        return true;
    }

    private static void aaa(aiq aiq2, List list, List list2) {
        ahz ahz2 = ahz.mxm();
        if (ahz2 == null) {
            return;
        }
        SFGUID sFGUID = net.aal(net.bpct, aiq2.axt(), aiq2.getGUID().getObjectSpaceGUID());
        feg feg2 = ahz2.adn(aiq2.getGUID(), sFGUID);
        if (feg2 == null) {
            return;
        }
        feg2.rjq = 140;
        feg2.agzy = jtc.aah(list, list2);
        feg2.agzz = nju.cjmg ? 1 : 0;
        ahz2.ach(feg2);
    }

    private static String aab(qwk qwk2) {
        return qwk2.cjak + " (" + (qwk2.eyr == null ? "?" : qwk2.eyr) + ") " + qwk2.cjly + "/" + qwk2.cjlz;
    }

    private static qwk[] aab(qwk[] qwkArray) {
        if (qwkArray == null) {
            return null;
        }
        ArrayList<qwk> arrayList = new ArrayList<qwk>();
        for (int i = 0; i < qwkArray.length; ++i) {
            if (qwkArray[i] == null || qwkArray[i].cjak == null) continue;
            arrayList.add(qwkArray[i]);
        }
        qwk[] qwkArray2 = arrayList.toArray(new qwk[arrayList.size()]);
        Arrays.sort(qwkArray2, new jrx());
        return qwkArray2;
    }

    private static String cbq(String string) {
        if (string == null) {
            return "";
        }
        String string2 = dzm.atb(string);
        return string2 == null ? "" : string2;
    }

    private static String aal(noj noj2) {
        if (noj2 == null || noj2.sqi()) {
            return "";
        }
        String string = noj2.toString();
        return string == null || string.equalsIgnoreCase("null") ? "" : string;
    }
}

