


















public final class DfGank {
    public static final double SECONDS = dbl("dfhost.gank.seconds", 300.0, 1.0, 3600.0);
    public static final double SHORT_SECONDS = dbl("dfhost.gank.shortSeconds", 15.0, 1.0, 3600.0);
    public static final double RELEASE_SECONDS = dbl("dfhost.gank.releaseSeconds", 3.0, 0.0, 3600.0);
    private static boolean announced;
    public static int released, refused;

    private DfGank() {
    }


    public static float durationSeconds(boolean shortTimer) {
        announce();
        return (float)(shortTimer ? SHORT_SECONDS : SECONDS);
    }


    public static double releaseAt(double now, double duration) {
        return now + releaseDelay(RELEASE_SECONDS, duration);
    }



    public static double releaseDelay(double wanted, double duration) {
        double d = wanted;
        if (duration > 0.0 && d > duration - 0.5) d = Math.max(duration * 0.5, duration - 0.5);
        if (d < 0.1) d = 0.1;
        return d;
    }







    public static String release(beo p) {
        try {
            bga s = p.iH();
            int mode = s == null || s.LI() == null ? -1 : s.LI().bBF();
            jis pso = p.Kw();
            if (mode != 2) {
                refused++;
                if (pso != null) pso.g(spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType.NOTIFICATION_GENERIC,
                        new hbe[]{new lns("You are not knocked down - nothing to release.")});
                return "gank: release refused for " + p.getGUID() + " (LifeMode " + mode + ")";
            }
            boolean timer = field(p, "aEO") != null;
            if (timer) p.KI();
            if (s.LI().bBF() == 2) s.a(spenefett.gamelogic.framework.object.objectstate.SFObjectStateConstants$EventTypes.EVENT_OBJECT_DYING);
            released++;
            return "gank: released " + p.getGUID() + (timer ? " (beo.KI)" : " (no gank timer yet: EVENT_OBJECT_DYING)") + " -> LifeMode " + s.LI().bBF();
        } catch (Throwable t) {
            return "gank: release of " + p.getGUID() + " failed: " + t;
        }
    }

    static Object field(Object o, String name) throws Exception {
        for (Class<?> k = o.getClass(); k != null; k = k.getSuperclass()) {
            try {
                java.lang.reflect.Field f = k.getDeclaredField(name);
                f.setAccessible(true);
                return f.get(o);
            } catch (NoSuchFieldException ignored) {

            }
        }
        return null;
    }

    private static void announce() {
        if (announced) return;
        announced = true;
        try {
            dkh.c(3, "DfGank", "gank mode: down " + SECONDS + " s (short timer " + SHORT_SECONDS + " s), release after "
                + RELEASE_SECONDS + " s (dfhost.gank.*)");
        } catch (Throwable t) {

        }
    }

    static double dbl(String key, double def, double min, double max) {
        String v = System.getProperty(key);
        if (v == null || v.trim().length() == 0) return def;
        try {
            double d = Double.parseDouble(v.trim());
            if (d != d || d < min || d > max) return def;
            return d;
        } catch (NumberFormatException e) {
            return def;
        }
    }
}
