// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.world.WorldDayClock;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.Map;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;

public final class DfWorldClockSync {
    private static final Map<jis, Long> listeners = new IdentityHashMap<jis, Long>();
    private static WorldDayClock.Anchor last;
    private static long next;

    private DfWorldClockSync() {
    }

    public static void register() {
        DfChatCommands.register("worldclock", "sync", "Synchronize the world clock", new String[0], 0, ctx -> {
            if (ctx.args.length != 1 || !ctx.args[0].equals("sync")) {
                return;
            }
            long l = System.currentTimeMillis();
            Long l2 = listeners.get((Object)ctx.pso);
            if (l2 != null && l - l2 < 1500L) {
                return;
            }
            listeners.put(ctx.pso, l);
            DfWorldClockSync.send(ctx.pso, WorldDayClock.snapshot(), l);
        });
    }

    public static void tick() {
        long l = System.currentTimeMillis();
        if (l < next) {
            return;
        }
        next = l + 500L;
        WorldDayClock.Anchor anchor = WorldDayClock.snapshot();
        boolean bl = anchor != last;
        Iterator<Map.Entry<jis, Long>> iterator = listeners.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry<jis, Long> entry = iterator.next();
            if (l - entry.getValue() <= 150000L && (!bl || DfWorldClockSync.send(entry.getKey(), anchor, l))) continue;
            iterator.remove();
        }
        last = anchor;
    }

    private static boolean send(jis jis2, WorldDayClock.Anchor anchor, long l) {
        try {
            jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[world-clock] " + (anchor == null ? -1 : anchor.at(l)))});
            return true;
        }
        catch (RuntimeException runtimeException) {
            return false;
        }
    }
}

