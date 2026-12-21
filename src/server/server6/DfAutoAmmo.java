








































import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;

import spenefett.gamelogic.framework.object.inventory.SFInventoryConstants$WeaponTypes;
import spenefett.gamelogic.framework.object.paperdoll.SFPaperdollConstants$LayerTypes;
import spenefett.util.SFGUID;

public final class DfAutoAmmo {
    private DfAutoAmmo() {
    }

    static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.autoAmmo", "true"));
    static final boolean MERGE = !"false".equalsIgnoreCase(System.getProperty("dfhost.autoAmmo.merge", "true"));
    static final boolean LOG = !"false".equalsIgnoreCase(System.getProperty("dfhost.autoAmmo.log", "true"));
    static final int MAX_MERGE = intProp("dfhost.autoAmmo.maxMerge", 100);

    static final long PENDING_MS = 5000L;

    static final class State {
        int lastType;
        SFGUID pendingConsumed;
        int pendingType;
        boolean pendingKeepDrawn;
        long pendingAt;
    }

    private static final Map<jua, State> STATES = new WeakHashMap<jua, State>();
    private static final ThreadLocal<Boolean> INSIDE = new ThreadLocal<Boolean>();


    public static volatile long fills, refills, keptDrawn, merges, mergedArrows, skippedBusy, failures, auditErrors;

    private static int arrowsType = -2;
    private static Method increase;
    private static Field moveQueue;
    private static Field sessions;
    private static boolean reflectionOk;

    static {
        try {
            increase = gxu.class.getDeclaredMethod("d", buk.class, int.class);
            increase.setAccessible(true);
            moveQueue = fba.class.getDeclaredField("fUg");
            moveQueue.setAccessible(true);
            sessions = iop.class.getDeclaredField("jaP");
            sessions.setAccessible(true);
            reflectionOk = true;
        } catch (Throwable t) {
            reflectionOk = false;
            log("reflection setup failed (" + t + ") - auto ammo is OFF");
        }
    }

    private static int intProp(String k, int d) {
        try { return Integer.parseInt(System.getProperty(k, String.valueOf(d)).trim()); } catch (Exception e) { return d; }
    }

    static void log(String s) {
        if (!LOG) return;
        try { dkh.c(3, "DfAutoAmmo", s); } catch (Throwable ignored) { }
    }

    static boolean on() {
        return ENABLED && reflectionOk;
    }

    private static synchronized State st(jua inv) {
        State s = STATES.get(inv);
        if (s == null) { s = new State(); STATES.put(inv, s); }
        return s;
    }

    static int arrows() {
        if (arrowsType == -2) {
            int t = -1;
            try { t = hsj.bvJ().getType("r_Arrows"); } catch (Throwable ignored) { }
            arrowsType = t > 0 ? t : -1;
        }
        return arrowsType;
    }




    public static void beforeUnsheathe(jua inv, buk weapon) {
        if (!on() || INSIDE.get() != null || weapon == null) return;
        try {
            if (weapon.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON || !isBow(weapon)) return;
            resolveStalePending(inv);
            if (inv.c(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) != null) return;
            fill(inv, "draw", 0, 0);
        } catch (Throwable t) {
            failures++;
            log("beforeUnsheathe failed: " + t);
        }
    }


    public static void afterMove(jua inv, Object msg) {
        if (!on() || INSIDE.get() != null || msg == null) return;
        try {
            SFGUID g = msg instanceof dao ? ((dao) msg).Mb : msg instanceof chw ? ((chw) msg).Mb : null;
            if (g == null || !inv.lZ(g)) return;
            buk it = inv.e(g);
            if (it == null || !it.Xa()) return;
            if (it.zr() == SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) {
                st(inv).lastType = it.br();
                return;
            }
            if (it.zr() != SFPaperdollConstants$LayerTypes.LAYER_WEAPON || !isBow(it)) return;
            resolveStalePending(inv);
            if (inv.c(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) != null) return;
            fill(inv, "bow equipped", 0, msg instanceof dao ? 1 : 0);
        } catch (Throwable t) {
            failures++;
            log("afterMove failed: " + t);
        }
    }





    public static boolean sheatheForAmmoDetach(jua inv, buk bow, boolean a, boolean b, boolean c) {
        DfAutoAmmoHost host = (DfAutoAmmoHost) inv;
        if (!on() || INSIDE.get() != null) return host.dfAutoAmmoSheathe(bow, a, b, c);
        buk ammo = null;
        try {
            ammo = inv.c(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION);
            if (ammo != null && ammo.eo() <= 0) {

                State s = st(inv);
                s.lastType = ammo.br();
                if (!busy(inv, null, 0)) {
                    buk same = pick(inv, ammo.br(), true);
                    if (same != null) {
                        s.pendingConsumed = ammo.getGUID();
                        s.pendingType = ammo.br();
                        s.pendingKeepDrawn = true;
                        s.pendingAt = System.currentTimeMillis();
                        keptDrawn++;
                        log("slot stack " + ammo.getGUID() + " " + name(ammo.br()) + " empty while firing: bow " + bow.getGUID()
                                + " stays drawn, refill from " + same.getGUID() + " x" + same.eo());
                        return true;
                    }
                    if (pick(inv, ammo.br(), false) != null) {
                        s.pendingConsumed = ammo.getGUID();
                        s.pendingType = ammo.br();
                        s.pendingKeepDrawn = false;
                        s.pendingAt = System.currentTimeMillis();
                        log("slot stack " + ammo.getGUID() + " " + name(ammo.br()) + " empty: only another arrow type left - bow sheathed, slot refilled");
                    }
                }
            }
        } catch (Throwable t) {
            failures++;
            log("sheatheForAmmoDetach failed: " + t);
        }
        return host.dfAutoAmmoSheathe(bow, a, b, c);
    }


    public static void afterRemoved(jua inv, SFGUID removed) {
        if (!on() || INSIDE.get() != null || removed == null) return;
        State s;
        synchronized (DfAutoAmmo.class) { s = STATES.get(inv); }
        if (s == null || s.pendingConsumed == null || !same(s.pendingConsumed, removed)) return;
        boolean keep = s.pendingKeepDrawn;
        int type = s.pendingType;
        s.pendingConsumed = null;
        boolean ok = false;
        try {
            if (inv.c(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) == null) {
                ok = fill(inv, keep ? "refill (bow kept drawn)" : "refill", keep ? -type : type, 0) != null;
                if (ok) refills++;
            }
        } catch (Throwable t) {
            failures++;
            log("afterRemoved refill failed: " + t);
        }
        if (!ok && keep) safetySheathe(inv, "refill failed");
    }








    static buk fill(jua inv, String why, int type, int ownSessions) {
        if (busy(inv, why, ownSessions)) return null;
        State s = st(inv);
        buk pick;
        if (type < 0) pick = pick(inv, -type, true);
        else pick = pick(inv, type > 0 ? type : s.lastType, false);
        if (pick == null) {
            log(why + ": no movable arrows for " + inv.getGUID());
            return null;
        }
        long before = countArrows(inv);
        int q0 = pick.eo();
        SFGUID from = pick.rL();
        boolean ok;
        INSIDE.set(Boolean.TRUE);
        try {
            ok = inv.a(pick, 0, true, false);
        } finally {
            INSIDE.remove();
        }
        if (!ok || !pick.Xa() || pick.zr() != SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) {
            failures++;
            log(why + ": attach of " + pick.getGUID() + " " + name(pick.br()) + " x" + q0 + " refused by the inventory");
            return null;
        }
        fills++;
        s.lastType = pick.br();
        int merged = 0, mergedQty = 0;
        if (MERGE) {
            for (buk o : candidates(inv, pick.br())) {
                if (merged >= MAX_MERGE) break;
                if (o == pick) continue;
                int q = o.eo();
                if (q <= 0) continue;
                if (!inv.A(o.getGUID(), q)) continue;
                try {
                    increase.invoke(inv, pick, q);
                } catch (Throwable t) {

                    failures++;
                    auditErrors++;
                    log("MERGE FAILED after removing " + q + " " + name(pick.br()) + " from " + o.getGUID() + ": " + t);
                    break;
                }
                merged++;
                mergedQty += q;
            }
            merges += merged;
            mergedArrows += mergedQty;
        }
        long after = countArrows(inv);
        if (after != before) auditErrors++;
        log(why + ": " + inv.getGUID() + " ammo slot <- " + pick.getGUID() + " " + name(pick.br()) + " x" + q0 + " (from container " + from + ")"
                + (merged > 0 ? " + merged " + merged + " stack(s) x" + mergedQty + " = x" + pick.eo() : "")
                + "; arrows before=" + before + " after=" + after + (after == before ? " conserved" : " AUDIT MISMATCH"));
        return pick;
    }


    static void safetySheathe(jua inv, String why) {
        try {
            buk bow = inv.c(SFPaperdollConstants$LayerTypes.LAYER_WEAPON);
            if (bow != null && isBow(bow) && bow.Xc() && inv.c(SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) == null) {
                ((DfAutoAmmoHost) inv).dfAutoAmmoSheathe(bow, true, false, false);
                log(why + ": bow " + bow.getGUID() + " sheathed (original rule)");
            }
        } catch (Throwable t) {
            failures++;
            log("safety sheathe failed: " + t);
        }
    }


    static void resolveStalePending(jua inv) {
        State s;
        synchronized (DfAutoAmmo.class) { s = STATES.get(inv); }
        if (s == null || s.pendingConsumed == null) return;
        if (System.currentTimeMillis() - s.pendingAt < PENDING_MS && inv.lZ(s.pendingConsumed)) return;
        boolean keep = s.pendingKeepDrawn;
        s.pendingConsumed = null;
        if (keep) safetySheathe(inv, "stale refill");
    }


    static boolean busy(jua inv, String why, int ownSessions) {
        String r = null;
        try {
            if (!inv.isServerObject()) r = "not a server inventory";
            else if (inv.ccX() == null || inv.ccW() == null) r = "not initialised";
            else if (inv.ccX().bnq()) r = "inventory system lock";
            else if (inv.ccW().apg() == null) r = "no paperdoll container";
            else {
                czu owner = inv.fGQ;
                if (!(owner instanceof drx)) r = "owner is not a creature";
                else {
                    exn mgr = ((drx) owner).eR();
                    if (mgr == null) r = "no inventory manager";
                    else if (!mgr.bro) r = "inventory operations disabled";
                    else if (mgr instanceof fba) {
                        Object q = moveQueue.get(mgr);
                        if (q instanceof Collection && !((Collection) q).isEmpty()) r = "move request queued";
                        else {
                            iop t = ((fba) mgr).aLP();
                            Object m = t == null ? null : sessions.get(t);
                            if (m instanceof Map && ((Map) m).size() > ownSessions) r = "transaction in progress";
                        }
                    }
                }
            }
        } catch (Throwable t) {
            r = "check failed: " + t;
        }
        if (r != null) {
            skippedBusy++;
            if (why != null) log(why + ": skipped for " + inv.getGUID() + " (" + r + ")");
            return true;
        }
        return false;
    }


    static buk pick(jua inv, int type, boolean onlyThatType) {
        buk best = null, bestOfType = null;
        for (buk b : candidates(inv, 0)) {
            if (type > 0 && b.br() == type && (bestOfType == null || b.eo() > bestOfType.eo())) bestOfType = b;
            if (best == null || b.eo() > best.eo()) best = b;
        }
        if (bestOfType != null) return bestOfType;
        return onlyThatType ? null : best;
    }


    static List<buk> candidates(jua inv, int type) {
        List<buk> out = new ArrayList<buk>();
        int arrows = arrows();
        if (arrows <= 0) return out;
        har locks = inv.ccX();
        for (Object o : inv.ccW().aoX().values()) {
            aji n = (aji) o;
            if (!(n.xA() instanceof buk)) continue;
            buk b = (buk) n.xA();
            if (type > 0 && b.br() != type) continue;
            if (!compatible(b.br()) || b.zr() != SFPaperdollConstants$LayerTypes.LAYER_AMMUNITION) continue;
            if (b.Xa() || b.Xb() || b.eo() <= 0) continue;
            if (!inBackpack(n)) continue;



            if (b.rL() == null || !locks.ix(b.getGUID())) continue;
            out.add(b);
        }
        return out;
    }

    static boolean compatible(int type) {
        int arrows = arrows();
        if (arrows <= 0 || type <= 0) return false;
        try {
            if (!hsj.bvJ().isDescendant(type, arrows) || type == arrows) return false;
            if (lft.Km(type)) return false;
            int anti = lft.kZY;
            if (anti > 0 && (type == anti || hsj.bvJ().isDescendant(type, anti))) return false;
            return flies(type);
        } catch (Throwable t) {
            return false;
        }
    }

    private static final Map<Integer, Boolean> FLIES = new java.util.HashMap<Integer, Boolean>();
    private static int sheathType = -2;



    static boolean flies(int type) {
        synchronized (FLIES) {
            Boolean known = FLIES.get(Integer.valueOf(type));
            if (known != null) return known.booleanValue();
            if (sheathType == -2) { int t = -1; try { t = hsj.bvJ().getType("r_Arrow_02"); } catch (Throwable ignored) { } sheathType = t > 0 ? t : -1; }
            Map<?, ?> missiles = null;
            try { missiles = hsj.bvT(); } catch (Throwable ignored) { }
            if (missiles == null || missiles.isEmpty()) return type != sheathType;
            boolean f = type != sheathType && hasMissile(missiles.keySet(), type);
            FLIES.put(Integer.valueOf(type), Boolean.valueOf(f));
            if (!f) {
                String name = String.valueOf(type) + (type == sheathType ? " (r_Arrow_02 Sheath Arrow)" : "");
                try { dkh.c(3, "DfAutoAmmo", "ammo type " + name + " has no missile entry (it fires nothing): never auto-loaded"); } catch (Throwable ignored) { }
            }
            return f;
        }
    }


    static boolean hasMissile(Collection<?> keys, int type) {
        for (Object k : keys) if (k instanceof htv && ((htv) k).ResourceType == type) return true;
        return false;
    }


    static boolean inBackpack(aji n) {
        aji p = n.xy();
        int guard = 0;
        while (p != null && guard++ < 16) {
            Object x = p.xA();
            if (x instanceof ewq || x instanceof lnh || x instanceof lbi) return false;
            p = p.xy();
        }
        return true;
    }

    static boolean isBow(buk b) {
        try {
            return SFInventoryConstants$WeaponTypes.getWeaponType(b.br()) == SFInventoryConstants$WeaponTypes.BOW;
        } catch (Throwable t) {
            return false;
        }
    }


    public static long countArrows(jua inv) {
        int arrows = arrows();
        long n = 0;
        if (arrows <= 0) return -1;
        for (Object o : inv.ccW().aoX().values()) {
            aji a = (aji) o;
            if (!(a.xA() instanceof buk)) continue;
            buk b = (buk) a.xA();
            if (hsj.bvJ().isDescendant(b.br(), arrows)) n += b.eo();
        }
        return n;
    }

    static boolean same(SFGUID a, SFGUID b) {
        return a.getObjectSpaceGUID() == b.getObjectSpaceGUID() && a.getObjectGUID() == b.getObjectGUID();
    }

    static String name(int type) {
        try { return hsj.bvJ().getName(type); } catch (Throwable t) { return "res " + type; }
    }

    public static String report() {
        return "autoAmmo: " + (on() ? "on" : "OFF") + " fills=" + fills + " refills=" + refills + " keptDrawn=" + keptDrawn + " merges=" + merges
                + " (x" + mergedArrows + ") skippedBusy=" + skippedBusy + " failures=" + failures + " auditErrors=" + auditErrors;
    }
}
