






























import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import spenefett.util.SFGUID;

public final class DfTradeSave {
    private DfTradeSave() { }

    public static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.trade.saveBoth", "true"));
    public static final boolean MOVES = !"false".equalsIgnoreCase(System.getProperty("dfhost.move.saveBoth", "true"));
    private static final long MIN_MS = Math.max(0L, Long.getLong("dfhost.trade.saveMinMs", 1000L).longValue());
    private static final int PER_SEC = Math.max(1, Integer.getInteger("dfhost.trade.savePerSec", 20).intValue());


    private static final Map<Integer, Long> lastSave = new LinkedHashMap<Integer, Long>();
    private static final Map<Integer, Boolean> pending = new LinkedHashMap<Integer, Boolean>();
    private static final Map<Object, Long> clanLast = new java.util.WeakHashMap<Object, Long>();
    private static final Map<Object, Boolean> clanPending = new java.util.WeakHashMap<Object, Boolean>();
    private static final Map<Object, Integer> corpseVictim = new java.util.WeakHashMap<Object, Integer>();
    private static long moves = 0L, clanSaves = 0L;
    private static boolean announcedMoves = false;
    private static long windowStart = 0L;
    private static int windowCount = 0;
    private static long trades = 0L, saves = 0L, deferred = 0L;
    private static boolean announced = false;

    private static boolean isCharacter(int m) {
        return m >= 50000 && m < 0x100000;
    }


    public static void tradeCompleted(exv md, SFGUID from, SFGUID hostInv, SFGUID partInv) {
        if (!ENABLED || md == null || from == null) return;
        try {
            if (!announced) {
                announced = true;
                dkh.c(4, "DfTradeSave", "[tradesave] save both characters on trade completion: ON (minMs " + MIN_MS + ", perSec " + PER_SEC + ")");
            }
            if (!hip.bqD()) return;
            trades++;
            long now = System.currentTimeMillis();
            flushPending(md, from, now);
            int a = hostInv == null ? -1 : hostInv.getObjectSpaceGUID();
            int b = partInv == null ? -1 : partInv.getObjectSpaceGUID();
            String ra = request(md, from, a, now), rb = b == a ? "same" : request(md, from, b, now);
            dkh.c(4, "DfTradeSave", "[tradesave] trade completed: M=" + a + " " + ra + ", M=" + b + " " + rb
                    + " (trades " + trades + ", saves " + saves + ", deferred " + deferred + ", pending " + pending.size() + ")");
        } catch (Throwable t) {
            dkh.c(5, "DfTradeSave", "[tradesave] save request failed: " + t);
        }
    }

    private static String request(exv md, SFGUID from, int m, long now) {
        if (!isCharacter(m)) return "not a character";
        Long last = lastSave.get(m);
        if ((last != null && now - last.longValue() < MIN_MS) || !budget(now)) {
            if (pending.put(m, Boolean.TRUE) == null) deferred++;
            return "deferred";
        }
        send(md, from, m, now);
        return "save requested";
    }

    private static void flushPending(exv md, SFGUID from, long now) {
        for (Iterator<Integer> it = pending.keySet().iterator(); it.hasNext();) {
            int m = it.next().intValue();
            Long last = lastSave.get(m);
            if (last != null && now - last.longValue() < MIN_MS) continue;
            if (!budget(now)) return;
            it.remove();
            send(md, from, m, now);
            dkh.c(4, "DfTradeSave", "[tradesave] deferred save of M=" + m + " requested");
        }
        for (Iterator<Object> it = clanPending.keySet().iterator(); it.hasNext();) {
            Object clan = it.next();
            Long last = clanLast.get(clan);
            if (last != null && now - last.longValue() < MIN_MS) continue;
            if (!budget(now)) return;
            it.remove();
            sendClan(md, from, clan, now);
            dkh.c(4, "DfTradeSave", "[tradesave] deferred clan save requested");
        }
    }




    public static void corpseCreated(Object corpse, int m) {
        if (corpse != null && isCharacter(m)) corpseVictim.put(corpse, Integer.valueOf(m));
    }

    private static Object owner(exv md, SFGUID inv) {
        if (inv == null) return null;
        try {
            Object k = md.aKm().bkz().br(inv);
            return k instanceof kna ? ((kna) k).aKg() : null;
        } catch (Throwable t) {
            return null;
        }
    }


    public static void itemMoved(exv md, SFGUID from, SFGUID src, SFGUID dst) {
        if (!MOVES || md == null || from == null || src == null || dst == null || src.equals(dst)) return;
        try {
            Object so = owner(md, src), dO = owner(md, dst);
            Object special = so instanceof duc || so instanceof bfv ? so : dO instanceof duc || dO instanceof bfv ? dO : null;
            if (special == null || !hip.bqD()) return;
            SFGUID charInv = special == so ? dst : src;
            int m = charInv.getObjectSpaceGUID();
            long now = System.currentTimeMillis();
            if (!announcedMoves) {
                announcedMoves = true;
                dkh.c(4, "DfTradeSave", "[tradesave] save both owners on corpse loot / clan bank moves: ON");
            }
            moves++;
            flushPending(md, from, now);
            if (special instanceof duc) {
                Integer v = corpseVictim.get(special);
                if (v == null) return;
                String rv = request(md, from, v.intValue(), now), rm = m == v.intValue() ? "same" : request(md, from, m, now);
                dkh.c(4, "DfTradeSave", "[tradesave] corpse loot: victim M=" + v + " " + rv + ", M=" + m + " " + rm + " (moves " + moves + ", saves " + saves + ")");
            } else {
                Object clan = ((bfv) special).Lz();
                String rm = request(md, from, m, now), rc;
                if (clan == null) rc = "no clan";
                else {
                    Long last = clanLast.get(clan);
                    if ((last != null && now - last.longValue() < MIN_MS) || !budget(now)) { clanPending.put(clan, Boolean.TRUE); deferred++; rc = "deferred"; }
                    else { sendClan(md, from, clan, now); rc = "save requested"; }
                }
                dkh.c(4, "DfTradeSave", "[tradesave] clan bank move: M=" + m + " " + rm + ", clan " + (clan == null ? "-" : ((asd) clan).getGUID()) + " " + rc + " (moves " + moves + ", clan saves " + clanSaves + ")");
            }
        } catch (Throwable t) {
            dkh.c(5, "DfTradeSave", "[tradesave] move save failed: " + t);
        }
    }

    private static void sendClan(exv md, SFGUID from, Object clan, long now) {
        windowCount++;
        clanSaves++;
        clanLast.put(clan, now);
        gpq g = (gpq) md.a(7193, from, ((asd) clan).getGUID());
        g.hxu = false;
        md.y(g);
    }

    private static boolean budget(long now) {
        if (now - windowStart >= 1000L) { windowStart = now; windowCount = 0; }
        return windowCount < PER_SEC;
    }

    private static void send(exv md, SFGUID from, int m, long now) {
        windowCount++;
        saves++;
        lastSave.remove(m);
        lastSave.put(m, now);
        if (lastSave.size() > 4096) {
            Iterator<Integer> it = lastSave.keySet().iterator();
            for (int i = 0; i < 1024 && it.hasNext(); i++) { it.next(); it.remove(); }
        }
        hib h = (hib) md.a(7185, from, bvd.cEh);
        h.M = m;
        h.ibR = true;
        h.ibS = false;
        md.d(h);
    }
}
