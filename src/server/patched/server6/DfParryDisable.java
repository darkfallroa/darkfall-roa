import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

import spenefett.util.SFGUID;

















public final class DfParryDisable {
    static final boolean ON = !"false".equalsIgnoreCase(System.getProperty("dfhost.parryDisabled", "true"));
    static final float DEFAULT_SECONDS = parse(System.getProperty("dfhost.parryDisabled.seconds", "4.5"), 4.5f);

    static final java.io.File FILE = new java.io.File(System.getProperty("dfhost.parryDisabled.file", "../parry_disabled.properties"));
    private static float seconds = DEFAULT_SECONDS;
    private static long fileChecked = 0, fileStamp = -1;

    static float seconds() {
        long now = System.currentTimeMillis();
        if (now - fileChecked < 10000) return seconds;
        fileChecked = now;
        long st = FILE.isFile() ? FILE.lastModified() : 0;
        if (st == fileStamp) return seconds;
        fileStamp = st;
        float s = DEFAULT_SECONDS;
        if (st != 0) {
            java.util.Properties p = new java.util.Properties();
            java.io.FileInputStream in = null;
            try {
                in = new java.io.FileInputStream(FILE);
                p.load(in);
                s = parse(p.getProperty("seconds", String.valueOf(DEFAULT_SECONDS)), DEFAULT_SECONDS);
            } catch (Throwable e) {
            } finally {
                try { if (in != null) in.close(); } catch (Throwable e) { }
            }
        }
        if (s != seconds) log("duration " + seconds + " s -> " + s + " s (" + (st != 0 ? FILE.getPath() : "default") + ")");
        seconds = s;
        return seconds;
    }
    static final int ENABLE_PARRY = 10448;

    static float parse(String s, float d) {
        try {
            float f = Float.parseFloat(s.trim());
            return f > 0.1f && f <= 60f ? f : d;
        } catch (Throwable e) {
            return d;
        }
    }

    private static final Map<SFGUID, Long> until = new HashMap<SFGUID, Long>();
    private static int effectType = -1;
    private static long lastLog = 0;


    static boolean isDisablingBlow(int skillType) {
        if (!ON || skillType <= 0) return false;
        try {
            String n = hsj.bvK().getName(skillType);
            return n != null && n.startsWith("s_Disabling Blow_") && !n.endsWith("_1") && !n.endsWith("_2");
        } catch (Throwable e) {
            return false;
        }
    }

    static int effectType() {
        if (effectType < 0) {
            try {
                effectType = hsj.bvG().getType("Parry Disabled");
            } catch (Throwable e) {
                effectType = 0;
            }
            log("effect 'Parry Disabled' type " + effectType + ", " + seconds() + " s");
        }
        return effectType;
    }


    static void onHit(epa fo, gsx msg, gcu target) {
        if (!ON || target == null || msg == null) return;
        if (msg.IW != null && msg.IW.equals(target.getGUID())) return;
        try {
            boolean wasUp = stopParry(target);
            float sec = seconds();
            int et = effectType();
            if (et > 0) {
                cfs m = new cfs();
                m.setGUID(fo.MessageDelegator.DT());
                m.bm(sec);
                m.Cb(1);
                m.fU(ENABLE_PARRY);
                m.Cc(0);
                m.jU(msg.IW);
                m.Cd(msg.NG);
                m.Ce(msg.IY);
                m.ab(et);
                m.lR(msg.hQ);
                m.g(fo.GUID);
                m.es(false);
                knr k = (knr) fo.MessageDelegator.a(5377, fo.GUID, target.getGUID());
                k.hXf = true;
                k.kCX = new igd[]{m};
                fo.MessageDelegator.w(k);
            }
            long now = System.currentTimeMillis();
            until.put(target.getGUID(), Long.valueOf(now + (long) (sec * 1000f)));
            prune(now);
            log("hit " + name(target) + " by " + hsj.bvK().getName(msg.IY) + ": parry disabled " + sec + " s"
                    + (wasUp ? ", parry stopped" : ""));
        } catch (Throwable e) {
            log("onHit failed: " + e);
        }
    }


    static boolean blocked(gcu target) {
        if (!ON || target == null || until.isEmpty()) return false;
        Long t = until.get(target.getGUID());
        if (t == null) return false;
        if (System.currentTimeMillis() >= t.longValue()) {
            until.remove(target.getGUID());
            return false;
        }
        boolean stopped = stopParry(target);
        log("hit on " + name(target) + " under Parry Disabled: no parry reduction" + (stopped ? ", parry stopped" : "")
                + ", Enable Parry now " + enableParry(target));
        return true;
    }


    static String enableParry(gcu target) {
        try {
            Object a = target.aup().pq(ENABLE_PARRY);
            return a instanceof kmt ? String.valueOf(((kmt) a).getBooleanValue()) : "-";
        } catch (Throwable e) {
            return "?";
        }
    }

    static boolean stopParry(gcu target) {
        if (!(target instanceof drx)) return false;
        try {
            kcf sm = ((drx) target).aty();
            if (sm == null || !sm.Gq(arc.aST)) return false;
            sm.a(arc.aST, (aow) null);
            return true;
        } catch (Throwable e) {
            log("stop parry failed: " + e);
            return false;
        }
    }

    static void prune(long now) {
        if (until.size() < 64) return;
        for (Iterator<Long> it = until.values().iterator(); it.hasNext();) if (it.next().longValue() <= now) it.remove();
    }

    static String name(gcu g) {
        try {
            if (g instanceof beo) return ((beo) g).Kw() != null ? ((beo) g).Kw().kQ() : String.valueOf(g.getGUID());
        } catch (Throwable e) {
        }
        return String.valueOf(g.getGUID());
    }

    static void log(String s) {
        try {
            dfhost.HostBridge.hostLog("[parrydisable] " + s);
        } catch (Throwable e) {
        }
    }
}
