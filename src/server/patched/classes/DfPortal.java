// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ThreadLocalRandom;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfPortal {
    static final double CHANNEL = DfPortal.dbl("dfhost.portal.channelSeconds", 20.0);
    static final double MOVE_TOLERANCE = DfPortal.dbl("dfhost.portal.moveTolerance", 1.5);
    static final Map channels = new HashMap();
    static int started = 0;
    static int done = 0;
    static int cancelled = 0;
    static int refused = 0;

    private DfPortal() {
    }

    static double dbl(String string, double d) {
        try {
            return Double.parseDouble(System.getProperty(string, String.valueOf(d)));
        }
        catch (NumberFormatException numberFormatException) {
            return d;
        }
    }

    public static boolean channel(SFGUID sFGUID, Object object, SFVector3 sFVector3) {
        Object object2;
        double d;
        DfEditorPortalRules.Rule rule = DfEditorPortalRules.forPortal(object);
        if (rule != null && rule.walk) {
            return true;
        }
        double d2 = d = rule == null || rule.seconds < 0 ? CHANNEL : (double)rule.seconds;
        if (d <= 0.0) {
            return false;
        }
        kof kof2 = object2 = jej.gcl == null || sFGUID == null ? null : jej.gcl.br(sFGUID);
        if (object2 instanceof jis) {
            object2 = ((jis)((Object)object2)).bQR();
        }
        if (!(object2 instanceof beo)) {
            dkh.c((int)5, (String)"DfPortal", (String)("channel: source " + sFGUID + " is not a player - no teleport"));
            return true;
        }
        beo beo2 = (beo)((Object)object2);
        String string = object instanceof izr && ((izr)object).bMQ() != null ? ((izr)object).bMQ() : "the portal";
        return DfPortal.start(beo2, object instanceof gcu ? ((gcu)((Object)object)).getGUID() : null, string, sFVector3, d, false);
    }

    static boolean walk(beo beo2, DfEditorPortalRules.Rule rule) {
        SFVector3 sFVector3 = rule.targets[ThreadLocalRandom.current().nextInt(rule.targets.length)];
        return DfPortal.start(beo2, null, rule.name, sFVector3, Math.max(0, rule.seconds), true);
    }

    private static boolean start(beo beo2, SFGUID sFGUID, String string, SFVector3 sFVector3, double d, boolean bl) {
        String string2;
        int n = DfPortal.m(beo2);
        String string3 = string2 = bl && d == 0.0 ? null : DfPortal.blocker(beo2);
        if (string2 != null) {
            ++refused;
            DfPortal.say(beo2, "You cannot use the portal: " + DfPortal.words(string2) + ".", "cancel " + string2);
            dkh.c((int)3, (String)"DfPortal", (String)("portal: " + n + " refused at '" + string + "': " + string2));
            return true;
        }
        Integer n2 = new Integer(n);
        Channel channel = (Channel)channels.get(n2);
        if (channel != null && sFGUID != null && sFGUID.equals((Object)channel.portal)) {
            dkh.c((int)3, (String)"DfPortal", (String)("portal: " + n + " pressed F again at '" + string + "' - channel continues"));
            return true;
        }
        Channel channel2 = new Channel();
        channel2.player = beo2;
        channel2.m = n;
        channel2.name = string;
        if (channel != null) {
            DfPortal.cancel(channel, "moved");
        }
        channel2.portal = sFGUID;
        channel2.dest = DfPortal.arrival(sFVector3);
        channel2.from = new SFVector3(beo2.bu().getPosition());
        channel2.health = DfPortal.health(beo2);
        channel2.start = System.currentTimeMillis();
        channel2.duration = Math.round(d * 1000.0);
        channel2.walk = bl;
        if (channel2.duration <= 0L) {
            DfPortal.teleport(channel2);
            return true;
        }
        channels.put(n2, channel2);
        ++started;
        int n3 = (int)Math.round(d);
        DfPortal.say(beo2, (channel2.dest.y < -1000.0f ? "Entering " : "Leaving ") + string + " in " + n3 + " s - stand still, a hit interrupts.", "start " + n3 + (channel2.dest.y < -1000.0f ? " in " : " out ") + string);
        dkh.c((int)3, (String)"DfPortal", (String)("portal: " + n + " channels '" + string + "' " + channel2.portal + " for " + n3 + " s from " + channel2.from + " (health " + channel2.health + ") -> " + channel2.dest));
        return true;
    }

    public static SFVector3 arrival(SFVector3 sFVector3) {
        float[][] fArray = DfPortalArrivals.FIX;
        for (int i = 0; i < fArray.length; ++i) {
            if (!(Math.abs(fArray[i][0] - sFVector3.x) < 0.05f) || !(Math.abs(fArray[i][1] - sFVector3.y) < 0.05f) || !(Math.abs(fArray[i][2] - sFVector3.z) < 0.05f)) continue;
            SFVector3 sFVector32 = new SFVector3(fArray[i][3], fArray[i][4], fArray[i][5]);
            dkh.c((int)3, (String)"DfPortal", (String)("portal: arrival " + sFVector3 + " is under the floor - using " + sFVector32));
            return sFVector32;
        }
        return new SFVector3(sFVector3);
    }

    public static void action(SFGUID sFGUID, int n) {
        Object object;
        if (channels.isEmpty() || sFGUID == null) {
            return;
        }
        kof kof2 = object = jej.gcl == null ? null : jej.gcl.br(sFGUID);
        if (object instanceof jis) {
            object = ((jis)((Object)object)).bQR();
        }
        if (!(object instanceof beo)) {
            return;
        }
        Channel channel = (Channel)channels.get(new Integer(DfPortal.m((beo)((Object)object))));
        if (channel == null || DfRecall.movementSkill(n) || DfPortal.isSheathe(n) || n == arc.aQL) {
            return;
        }
        if (System.currentTimeMillis() - channel.start < 1000L) {
            return;
        }
        DfPortal.cancel(channel, "skill");
    }

    static boolean isSheathe(int n) {
        try {
            String string = hsj.bvK().getName(n);
            return string != null && string.toLowerCase().equals("s_sheathe object");
        }
        catch (Throwable throwable) {
            return false;
        }
    }

    public static void tick() {
        if (channels.isEmpty()) {
            return;
        }
        long l = System.currentTimeMillis();
        Iterator iterator = channels.values().iterator();
        while (iterator.hasNext()) {
            String string;
            Channel channel = (Channel)iterator.next();
            String string2 = string = channel.player.bu() == null || channel.player.Kw() == null ? "gone" : DfPortal.blocker(channel.player);
            if (string == null) {
                SFVector3 sFVector3 = channel.player.bu().getPosition();
                float f = sFVector3.x - channel.from.x;
                float f2 = sFVector3.y - channel.from.y;
                float f3 = sFVector3.z - channel.from.z;
                if (Math.sqrt(f * f + f2 * f2 + f3 * f3) > MOVE_TOLERANCE) {
                    string = "moved";
                }
            }
            if (string == null) {
                float f = DfPortal.health(channel.player);
                if (f < channel.health - 0.01f) {
                    string = "damage";
                } else if (f > channel.health) {
                    channel.health = f;
                }
            }
            if (string != null) {
                iterator.remove();
                ++cancelled;
                DfPortal.say(channel.player, "Portal interrupted: " + DfPortal.words(string) + ".", "cancel " + string);
                dkh.c((int)3, (String)"DfPortal", (String)("portal: " + channel.m + " channel at '" + channel.name + "' interrupted: " + string));
                continue;
            }
            if (l - channel.start < channel.duration) continue;
            iterator.remove();
            DfPortal.teleport(channel);
        }
    }

    static void cancel(Channel channel, String string) {
        if (channels.remove(new Integer(channel.m)) == null) {
            return;
        }
        ++cancelled;
        DfPortal.say(channel.player, "Portal interrupted: " + DfPortal.words(string) + ".", "cancel " + string);
        dkh.c((int)3, (String)"DfPortal", (String)("portal: " + channel.m + " channel at '" + channel.name + "' interrupted: " + string));
    }

    static void teleport(Channel channel) {
        arw arw2 = channel.player.yg();
        if (arw2 == null) {
            DfPortal.say(channel.player, "Portal failed: no session.", "cancel gone");
            return;
        }
        bts bts2 = (bts)channel.player.getMessageDelegator().a(11052, channel.player.getGUID(), arw2.getGUID());
        bts2.a(SFSessionObjectPlayer.LimboStates.TELEPORTING);
        bts2.Position = channel.dest;
        if (channel.walk) {
            DfWorldPortalTravel.arrived(channel.m, System.currentTimeMillis());
        }
        ++done;
        DfPortal.say(channel.player, (channel.dest.y < -1000.0f ? "Entering " : "Leaving ") + channel.name + ".", "done " + channel.name);
        dkh.c((int)3, (String)"DfPortal", (String)("portal: " + channel.m + " through '" + channel.name + "' " + channel.portal + " to " + channel.dest + " after " + (double)(System.currentTimeMillis() - channel.start) / 1000.0 + " s"));
        arw2.receiveMessage((SFMessageBase)bts2);
    }

    static String blocker(beo beo2) {
        if (beo2.bu() == null || beo2.iH() == null || beo2.iH().LI() == null) {
            return "gone";
        }
        keb keb2 = beo2.iH().LI();
        if (!keb2.isAlive()) {
            return "dead";
        }
        if (keb2.bXY()) {
            return "mounted";
        }
        if (keb2.aYH() == 7 || keb2.bYc()) {
            return "swimming";
        }
        if (keb2.bXK() == 2 || keb2.bXK() == 3) {
            return "armed";
        }
        return null;
    }

    static String words(String string) {
        if (string.equals("damage")) {
            return "you were hit";
        }
        if (string.equals("moved")) {
            return "you moved";
        }
        if (string.equals("armed")) {
            return "weapon or spell drawn";
        }
        if (string.equals("dead")) {
            return "you are down";
        }
        if (string.equals("mounted")) {
            return "dismount first";
        }
        if (string.equals("swimming")) {
            return "not while swimming";
        }
        if (string.equals("skill")) {
            return "you used a skill";
        }
        if (string.equals("gone")) {
            return "your character left the world";
        }
        return string;
    }

    static float health(beo beo2) {
        try {
            return beo2.aup().q(352);
        }
        catch (Throwable throwable) {
            return Float.NaN;
        }
    }

    static int m(beo beo2) {
        jis jis2 = beo2.Kw();
        return jis2 == null ? -1 : jis2.getGUID().getObjectSpaceGUID();
    }

    static void say(beo beo2, String string, String string2) {
        try {
            jis jis2 = beo2.Kw();
            if (jis2 == null) {
                return;
            }
            if (string != null) {
                jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(string)});
            }
            jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns("[portal] " + string2)});
        }
        catch (Throwable throwable) {
            dkh.c((int)5, (String)"DfPortal", (String)("say: " + throwable));
        }
    }

    public static String report() {
        return "portal: channel=" + CHANNEL + " s started=" + started + " done=" + done + " cancelled=" + cancelled + " refused=" + refused + " channelling=" + channels.size();
    }

    static final class Channel {
        beo player;
        int m;
        String name;
        SFGUID portal;
        SFVector3 dest;
        SFVector3 from;
        float health;
        long start;
        long duration;
        boolean walk;

        Channel() {
        }
    }
}

