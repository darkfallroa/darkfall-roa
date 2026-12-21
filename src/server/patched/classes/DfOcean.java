// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.OceanWaves;
import java.util.ArrayList;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;

public final class DfOcean {
    static final String[] DETAILS = new String[]{"The ocean of this server: normal = flat water (every client), modern = real waves (64-bit clients only;", "ships heave, pitch and roll, swimmers ride the swell, arrows and spells hit the wave surface).", "!ocean = what this server runs. The 64-bit client asks '!ocean hello' by itself after login."};
    static boolean registered = false;
    static long nextFileCheck = 0L;
    static int hellos = 0;
    static int pushes = 0;
    static long nextSeaCheck = 0L;
    static final IdentityHashMap<jis, Long> listeners = new IdentityHashMap();

    private DfOcean() {
    }

    public static synchronized void register() {
        if (registered) {
            return;
        }
        registered = true;
        OceanWaves.onChange(new Runnable(){

            @Override
            public void run() {
                DfOcean.push();
            }
        });
        DfChatCommands.register("ocean", "[hello | clearships [radius] | weather calm|rain|storm|auto|0..1|file]", "this server's ocean (normal = flat, modern = real waves); GM: !ocean clearships, !ocean weather", DETAILS, 0, new DfChatCommands.Handler(){

            @Override
            public void run(DfChatCommands.Ctx ctx) throws Exception {
                DfOcean.command(ctx);
            }
        });
    }

    public static void tick() {
        long l = System.currentTimeMillis();
        if (l >= nextSeaCheck) {
            nextSeaCheck = l + 1000L;
            try {
                if (OceanWaves.modern()) {
                    OceanWaves.updateSeaState();
                }
            }
            catch (Throwable throwable) {
                DfOcean.log("sea state: " + throwable);
            }
        }
        if (l < nextFileCheck) {
            return;
        }
        nextFileCheck = l + 10000L;
        try {
            OceanWaves.readConfig();
        }
        catch (Throwable throwable) {
            DfOcean.log("tick: " + throwable);
        }
    }

    public static void tickFast() {
        try {
            DfOceanShips.tick();
        }
        catch (Throwable throwable) {
            // empty catch block
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void command(DfChatCommands.Ctx ctx) {
        boolean bl;
        boolean bl2 = bl = ctx.args.length > 0 && ctx.args[0].equalsIgnoreCase("hello");
        if (ctx.args.length > 0 && ctx.args[0].equalsIgnoreCase("clearships")) {
            if (ctx.level < 2) {
                DfChatCommands.say(ctx.pso, "clearships is a GM command.", true);
                return;
            }
            float f = 600.0f;
            try {
                if (ctx.args.length > 1) {
                    f = Float.parseFloat(ctx.args[1]);
                }
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
            int n = DfOceanShips.clearShips(ctx.pso, f);
            DfChatCommands.say(ctx.pso, "clearships: " + n + " ship(s) within " + (int)f + " m queued for the game's removal (figurines are returned where they float).", false);
            return;
        }
        if (ctx.args.length > 0 && ctx.args[0].equalsIgnoreCase("weather")) {
            if (ctx.args.length < 2) {
                DfChatCommands.say(ctx.pso, "Sea weather: " + OceanWaves.weather() + ", storm " + Math.round(OceanWaves.stormAt(System.currentTimeMillis()) * 100.0f) + "%, wave scale " + String.format(Locale.ROOT, "%.2f", Float.valueOf(OceanWaves.scaleNow())) + ". GM: !ocean weather calm|rain|storm|auto|0..1|file", false);
                return;
            }
            if (ctx.level < 2) {
                DfChatCommands.say(ctx.pso, "!ocean weather <...> is a GM command.", true);
                return;
            }
            if (!OceanWaves.modern()) {
                DfChatCommands.say(ctx.pso, "This server runs the normal ocean (flat water): no sea weather.", true);
                return;
            }
            if (!OceanWaves.setWeatherOverride(ctx.args[1])) {
                DfChatCommands.say(ctx.pso, "weather: calm, rain, storm, auto, a number 0..1, or file.", true);
                return;
            }
            DfOcean.log("weather " + ctx.args[1] + " by a GM");
            DfChatCommands.say(ctx.pso, "Sea weather now " + OceanWaves.weather() + ": the swell changes over the next ramp (all clients follow).", false);
            return;
        }
        if (bl) {
            ++hellos;
            IdentityHashMap<jis, Long> identityHashMap = listeners;
            synchronized (identityHashMap) {
                listeners.put(ctx.pso, System.currentTimeMillis());
            }
            DfOcean.machine(ctx.pso, OceanWaves.line());
            return;
        }
        if (OceanWaves.modern()) {
            DfChatCommands.say(ctx.pso, "This server runs the MODERN ocean: real waves (seed " + ((long)OceanWaves.seed() & 0xFFFFFFFFL) + ", scale " + String.format(Locale.ROOT, "%.2f", Float.valueOf(OceanWaves.scaleNow())) + ", sea weather " + OceanWaves.weather() + "). 64-bit clients only.", false);
        } else {
            DfChatCommands.say(ctx.pso, "This server runs the normal ocean (flat water).", false);
        }
    }

    static void machine(jis jis2, String string) {
        try {
            jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[ocean] " + string)});
        }
        catch (Throwable throwable) {
            DfOcean.log("send failed: " + throwable);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    static void push() {
        String string = OceanWaves.line();
        ArrayList<jis> arrayList = new ArrayList<jis>();
        long l = System.currentTimeMillis();
        IdentityHashMap<jis, Long> identityHashMap = listeners;
        synchronized (identityHashMap) {
            Iterator<Map.Entry<jis, Long>> object = listeners.entrySet().iterator();
            while (object.hasNext()) {
                Map.Entry<jis, Long> entry = object.next();
                if (l - entry.getValue() > 180000L) {
                    object.remove();
                    continue;
                }
                arrayList.add(entry.getKey());
            }
        }
        for (jis jis2 : arrayList) {
            try {
                jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[ocean] " + string)});
                ++pushes;
            }
            catch (Throwable throwable) {
                IdentityHashMap<jis, Long> identityHashMap2 = listeners;
                synchronized (identityHashMap2) {
                    listeners.remove((Object)jis2);
                }
            }
        }
        DfOcean.log("sea state pushed to " + arrayList.size() + " client(s): " + string);
    }

    public static String report() {
        return "ocean: " + OceanWaves.mode() + " hellos=" + hellos + " pushes=" + pushes + " weather=" + OceanWaves.weather() + " | " + DfOceanShips.report();
    }

    static void log(String string) {
        HostBridge.hostLog("ocean: " + string);
    }
}

