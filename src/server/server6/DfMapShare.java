
















import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfMapShare {
    static final long INTERVAL = lng("dfhost.mapshare.intervalMs", 2500);
    static final long FULL = lng("dfhost.mapshare.fullMs", 15000);
    static final boolean DEFAULT_ON = !"off".equalsIgnoreCase(System.getProperty("dfhost.mapshare.default", "on"));
    static final File FILE = new File(System.getProperty("dfhost.mapshare.file", "../map_sharing.properties"));

    static final long SETTLE = lng("dfhost.mapshare.settleMs", 8000);
    static final Map firstSeen = new java.util.HashMap();
    static final dfhost.MapShareFeed FEED = new dfhost.MapShareFeed(FULL);

    static final Set flipped = new HashSet();
    static boolean loaded = false;
    static long next = 0;
    static int commands = 0, errors = 0, lastOnline = 0;
    static java.lang.reflect.Method partyHook;
    static boolean partyLooked = false;

    private DfMapShare() {
    }

    static long lng(String k, long d) {
        try {
            return Long.parseLong(System.getProperty(k, String.valueOf(d)));
        } catch (NumberFormatException e) {
            return d;
        }
    }

    public static boolean sharing(int m) {
        load();
        return flipped.contains(new Integer(m)) ? !DEFAULT_ON : DEFAULT_ON;
    }



    public static void tick() {
        long now = System.currentTimeMillis();
        if (now < next) return;
        next = now + INTERVAL;
        load();
        List members = new ArrayList();
        List psos = new ArrayList();
        scan(members, psos);
        refreshIds();
        lastOnline = members.size();
        Set here = new HashSet();
        for (int k = 0; k < members.size(); k++) {
            dfhost.MapShareFeed.Member mb = (dfhost.MapShareFeed.Member) members.get(k);
            Integer key = new Integer(mb.m);
            here.add(key);
            Long t = (Long) firstSeen.get(key);
            if (t == null) firstSeen.put(key, t = new Long(now));
            mb.ready = now - t.longValue() >= SETTLE;
        }
        firstSeen.keySet().retainAll(here);
        List outs = FEED.compute(members, now);
        for (int i = 0; i < outs.size(); i++) {
            dfhost.MapShareFeed.Out o = (dfhost.MapShareFeed.Out) outs.get(i);
            jis pso = null;
            for (int k = 0; k < members.size(); k++) if (((dfhost.MapShareFeed.Member) members.get(k)).m == o.m) pso = (jis) psos.get(k);
            if (pso == null) continue;
            for (int l = 0; l < o.lines.size(); l++) machine(pso, (String) o.lines.get(l));
        }
    }


    static void scan(List members, List psos) {
        if (jej.gcl == null) return;
        try {
            java.lang.reflect.Field f = SFObjectSpaceManager.class.getDeclaredField("aFw");
            f.setAccessible(true);
            Object[] arr = ((List) f.get(jej.gcl)).toArray();
            for (int i = 0; i < arr.length; i++) {
                if (!(arr[i] instanceof guv)) continue;
                SFGUID g = ((guv) arr[i]).getGUID();
                if (g == null) continue;
                kof o = ((guv) arr[i]).br(new SFGUID(g.getNodeID(), g.getObjectSpaceGUID(), 50));
                if (!(o instanceof jis)) continue;
                jis pso = (jis) o;
                try {
                    beo b = pso.bQR();
                    if (b == null || b.bu() == null) continue;
                    SFVector3 p = b.bu().getPosition();
                    if (p == null || Float.isNaN(p.x + p.z)) continue;
                    int m = g.getObjectSpaceGUID();
                    SFGUID clan = pso.nu();
                    Object clanKey = clan == null || clan.equals(bvd.cVR) ? null : clan;
                    members.add(new dfhost.MapShareFeed.Member(m, pso.kQ(), p.x, p.z, clanKey, partyKey(pso), sharing(m)));
                    psos.add(pso);
                } catch (Throwable e) {
                    if (++errors <= 10) dkh.c(5, "DfMapShare", "scan of " + g.getObjectSpaceGUID() + ": " + e);
                }
            }
        } catch (Throwable e) {
            if (++errors <= 10) dkh.c(5, "DfMapShare", "player scan failed: " + e);
        }
    }










    static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.mapshare", "true"));
    static final Map nodeToM = new java.util.HashMap();
    static final Map objToM = new java.util.HashMap();
    static long idsAt = 0;
    static int gateStripped = 0, gateUnknown = 0;


    public static boolean partyPositionAllowed(SFGUID subject, int receiverNode) {
        if (!ENABLED) return true;
        Integer s = idOf(subject), r = (Integer) nodeToM.get(new Integer(receiverNode));
        if (s == null || r == null) {
            long now = System.currentTimeMillis();
            if (now - idsAt >= 1000) {
                refreshIds();
                s = idOf(subject);
                r = (Integer) nodeToM.get(new Integer(receiverNode));
            }
        }
        if (s == null || r == null) {
            if (++gateUnknown <= 10) dkh.c(4, "DfMapShare", "party position gate: unknown " + (s == null ? "member " + subject : "receiver node " + receiverNode) + " - position withheld");
            return false;
        }
        if (s.equals(r)) return true;
        boolean ok = sharing(s.intValue()) && sharing(r.intValue());
        if (!ok && ++gateStripped <= 20) dkh.c(3, "DfMapShare", "party position of " + s + " withheld from " + r + " (sharing off)");
        return ok;
    }

    static Integer idOf(SFGUID g) {
        if (g == null) return null;
        Integer m = (Integer) objToM.get(g);
        return m;
    }


    static void refreshIds() {
        idsAt = System.currentTimeMillis();
        if (jej.gcl == null) return;
        try {
            java.lang.reflect.Field f = SFObjectSpaceManager.class.getDeclaredField("aFw");
            f.setAccessible(true);
            Object[] arr = ((List) f.get(jej.gcl)).toArray();
            Map nodes = new java.util.HashMap(), objs = new java.util.HashMap();
            for (int i = 0; i < arr.length; i++) {
                if (!(arr[i] instanceof guv)) continue;
                SFGUID g = ((guv) arr[i]).getGUID();
                if (g == null) continue;
                kof o = ((guv) arr[i]).br(new SFGUID(g.getNodeID(), g.getObjectSpaceGUID(), 50));
                if (!(o instanceof jis)) continue;
                jis pso = (jis) o;
                Integer m = new Integer(g.getObjectSpaceGUID());
                try {
                    nodes.put(new Integer(pso.uD()), m);
                    objs.put(pso.getGUID(), m);
                    beo b = pso.bQR();
                    if (b != null) {
                        if (b.getGUID() != null) objs.put(b.getGUID(), m);
                        if (b.bu() != null && b.bu().getGUID() != null) objs.put(b.bu().getGUID(), m);
                    }
                } catch (Throwable e) {
                    if (++errors <= 10) dkh.c(5, "DfMapShare", "ids of " + m + ": " + e);
                }
            }
            nodeToM.clear();
            nodeToM.putAll(nodes);
            objToM.clear();
            objToM.putAll(objs);
        } catch (Throwable e) {
            if (++errors <= 10) dkh.c(5, "DfMapShare", "id scan failed: " + e);
        }
    }


    static Object partyKey(jis pso) {
        if (!partyLooked) {
            partyLooked = true;
            try {
                partyHook = Class.forName("DfPartyInfo").getMethod("partyKey", Object.class);
                dkh.c(3, "DfMapShare", "party hook DfPartyInfo.partyKey found: party dots on");
            } catch (Throwable e) {
                partyHook = null;
                dkh.c(3, "DfMapShare", "no DfPartyInfo.partyKey on this server: clan dots only");
            }
        }
        if (partyHook == null) return null;
        try {
            return partyHook.invoke(null, pso);
        } catch (Throwable e) {
            if (++errors <= 10) dkh.c(5, "DfMapShare", "party hook: " + e);
            return null;
        }
    }




    public static String forward(Object message) {
        if (!(message instanceof cmt)) return "mapshare: not a chat line: " + message;
        cmt c = (cmt) message;
        Map clients = DfRecall.chatClients();
        Object f = clients == null || c.cC() == null ? null : clients.get(bvd.i(bvd.cXO, c.cC().getNodeID()));
        if (!(f instanceof ffj) || ((ffj) f).mu == null) return "mapshare: no chat client record for " + c.cC();
        Object ccs = jej.gcl.br(bvd.cWb);
        exv md = ((esw) ccs).getMessageDelegator();
        cmt n = (cmt) md.a(2316, c.cC(), ((ffj) f).mu);
        n.dNi = c.dNi;
        n.dNj = c.dNj;
        n.dNk = c.dNk;
        n.dNl = c.dNl;
        n.dNm = c.dNm;
        n.dNn = c.dNn;
        md.w(n);
        return "mapshare: chat '" + c.dNk.trim() + "' from " + c.cC() + " -> 2316 to " + ((ffj) f).mu;
    }


    public static String handle(Object message) {
        if (!(message instanceof cmt)) return "mapshare: unexpected " + message;
        cmt c = (cmt) message;
        kof o = jej.gcl == null || c.alC() == null ? null : jej.gcl.br(c.alC());
        jis pso = o instanceof jis ? (jis) o : o instanceof beo ? ((beo) o).Kw() : null;
        if (pso == null) return "mapshare: chat line without a player target on this GameLogic: " + c.alC();
        load();
        commands++;
        int m = pso.getGUID().getObjectSpaceGUID();
        String[] w = (c.dNk == null ? "" : c.dNk.trim()).split("\\s+");
        String what = w.length > 1 ? w[1].toLowerCase() : "status";
        boolean was = sharing(m);
        boolean want = what.equals("on") ? true : what.equals("off") ? false : what.equals("toggle") ? !was : was;
        if (!what.equals("on") && !what.equals("off") && !what.equals("toggle") && !what.equals("status")) {
            say(pso, "Usage: !mapshare on | off | status - share your position with your clan and party on the map.");
            machine(pso, "share=" + (was ? 1 : 0));
            return "mapshare: usage from " + pso.kQ();
        }
        if (want != was) {
            Integer k = new Integer(m);
            if (want == DEFAULT_ON) flipped.remove(k);
            else flipped.add(k);
            save();
        }
        if (want) FEED.force(m);
        next = 0;
        if (!what.equals("status") || want != was) {
            say(pso, want ? "Position sharing is ON: your clan and party see you on the map, and you see them."
                    : "Position sharing is OFF: your clan and party no longer see you on the map, and you do not see them.");
        }
        machine(pso, "share=" + (want ? 1 : 0));
        dkh.c(3, "DfMapShare", "!mapshare " + what + " by " + pso.kQ() + " (" + m + "): " + was + " -> " + want);
        return "mapshare: '" + c.dNk.trim() + "' from " + pso.kQ() + " (" + m + ") " + was + " -> " + want;
    }



    static void load() {
        if (loaded) return;
        loaded = true;
        if (!FILE.isFile()) return;
        Properties p = new Properties();
        try {
            FileInputStream in = new FileInputStream(FILE);
            try {
                p.load(in);
            } finally {
                in.close();
            }
        } catch (Exception e) {
            dkh.c(5, "DfMapShare", "load " + FILE + ": " + e);
            return;
        }
        for (Iterator it = p.keySet().iterator(); it.hasNext();) {
            String k = (String) it.next();
            try {
                boolean on = !"0".equals(p.getProperty(k).trim());
                if (on != DEFAULT_ON) flipped.add(new Integer(Integer.parseInt(k.trim())));
            } catch (NumberFormatException ignored) {
            }
        }
        dkh.c(3, "DfMapShare", "loaded " + FILE + ": " + flipped.size() + " characters differ from the default (" + (DEFAULT_ON ? "on" : "off") + ")");
    }

    static void save() {
        Properties p = new Properties();
        for (Iterator it = flipped.iterator(); it.hasNext();) p.setProperty(String.valueOf(it.next()), DEFAULT_ON ? "0" : "1");
        try {
            File tmp = new File(FILE.getPath() + ".tmp");
            FileOutputStream out = new FileOutputStream(tmp);
            try {
                p.store(out, "dfhost map position sharing: <character id> = 1 on / 0 off; characters not listed use the default (DfMapShare)");
            } finally {
                out.close();
            }
            if (FILE.exists() && !FILE.delete()) dkh.c(5, "DfMapShare", "could not replace " + FILE);
            if (!tmp.renameTo(FILE)) dkh.c(5, "DfMapShare", "could not write " + FILE);
        } catch (Exception e) {
            dkh.c(5, "DfMapShare", "save " + FILE + ": " + e);
        }
    }



    static void say(jis pso, String text) {
        try {
            pso.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(text)});
        } catch (Throwable e) {
            dkh.c(5, "DfMapShare", "say: " + e);
        }
    }

    static void machine(jis pso, String line) {
        try {
            pso.g(SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[mapdots] " + line)});
        } catch (Throwable e) {
            if (++errors <= 10) dkh.c(5, "DfMapShare", "send: " + e);
        }
    }

    public static String report() {
        return FEED.report() + " online=" + lastOnline + " commands=" + commands + " off=" + flipped.size() + " errors=" + errors
                + " partyPosWithheld=" + gateStripped + " partyPosUnknown=" + gateUnknown;
    }
}
