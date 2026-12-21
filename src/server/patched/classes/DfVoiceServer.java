// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.VoiceHub;
import java.io.File;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;
import spenefett.gamelogic.framework.object.chat.SFChatConstants;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

public final class DfVoiceServer {
    static final File FILE = new File(System.getProperty("dfhost.voice.file", "../voice.properties"));
    static final long POS_MS = Long.getLong("dfhost.voice.posMs", 200L);
    static VoiceHub hub;
    static boolean startFailed;
    static String host;
    static long next;
    static long configAt;
    static int commands;
    static int errors;
    static int online;

    private DfVoiceServer() {
    }

    static VoiceHub hub() {
        if (hub != null || startFailed) {
            return hub;
        }
        try {
            VoiceHub voiceHub = new VoiceHub(VoiceHub.defaultPort());
            voiceHub.readConfig(FILE);
            voiceHub.start(System.getProperty("dfhost.voice.bind", "0.0.0.0"));
            host = VoiceHub.publicHost();
            hub = voiceHub;
            configAt = System.currentTimeMillis();
            dkh.c((int)3, (String)"DfVoiceServer", (String)("voice relay on UDP " + voiceHub.localPort() + " (players send to " + host + "), range " + voiceHub.range + " m"));
        }
        catch (Throwable throwable) {
            startFailed = true;
            dkh.c((int)5, (String)"DfVoiceServer", (String)("voice relay could not start (voice off on this server): " + throwable));
        }
        return hub;
    }

    public static void tick() {
        long l = System.currentTimeMillis();
        if (l < next) {
            return;
        }
        VoiceHub voiceHub = DfVoiceServer.hub();
        if (voiceHub == null) {
            next = l + 60000L;
            return;
        }
        next = l + (voiceHub.issued() > 0 ? POS_MS : 2000L);
        if (l - configAt > 30000L) {
            configAt = l;
            voiceHub.readConfig(FILE);
        }
        ArrayList<VoiceHub.Pos> arrayList = new ArrayList<VoiceHub.Pos>();
        DfVoiceServer.scan(arrayList);
        online = arrayList.size();
        voiceHub.positions(arrayList);
    }

    static void scan(List list) {
        block6: {
            if (jej.gcl == null) {
                return;
            }
            try {
                Field field = SFObjectSpaceManager.class.getDeclaredField("aFw");
                field.setAccessible(true);
                Object[] objectArray = ((List)field.get(jej.gcl)).toArray();
                for (int i = 0; i < objectArray.length; ++i) {
                    kof kof2;
                    SFGUID sFGUID;
                    if (!(objectArray[i] instanceof guv) || (sFGUID = ((guv)objectArray[i]).getGUID()) == null || !((kof2 = ((guv)objectArray[i]).br(new SFGUID(sFGUID.getNodeID(), sFGUID.getObjectSpaceGUID(), 50))) instanceof jis)) continue;
                    jis jis2 = (jis)kof2;
                    try {
                        SFVector3 sFVector3;
                        beo beo2 = jis2.bQR();
                        if (beo2 == null || beo2.bu() == null || (sFVector3 = beo2.bu().getPosition()) == null || Float.isNaN(sFVector3.x + sFVector3.y + sFVector3.z)) continue;
                        list.add(new VoiceHub.Pos(sFGUID.getObjectSpaceGUID(), jis2.kQ(), sFVector3.x, sFVector3.y, sFVector3.z));
                        continue;
                    }
                    catch (Throwable throwable) {
                        if (++errors > 10) continue;
                        dkh.c((int)5, (String)"DfVoiceServer", (String)("scan of " + sFGUID.getObjectSpaceGUID() + ": " + throwable));
                    }
                }
            }
            catch (Throwable throwable) {
                if (++errors > 10) break block6;
                dkh.c((int)5, (String)"DfVoiceServer", (String)("player scan failed: " + throwable));
            }
        }
    }

    public static String forward(Object object) {
        return "voice: " + DfMapShare.forward(object);
    }

    public static String handle(Object object) {
        jis jis2;
        kof kof2;
        if (!(object instanceof cmt)) {
            return "voice: unexpected " + object;
        }
        cmt cmt2 = (cmt)object;
        kof kof3 = kof2 = jej.gcl == null || cmt2.alC() == null ? null : jej.gcl.br(cmt2.alC());
        jis jis3 = kof2 instanceof jis ? (jis)kof2 : (jis2 = kof2 instanceof beo ? ((beo)kof2).Kw() : null);
        if (jis2 == null) {
            return "voice: chat line without a player target on this GameLogic: " + cmt2.alC();
        }
        ++commands;
        int n = jis2.getGUID().getObjectSpaceGUID();
        String[] stringArray = (cmt2.dNk == null ? "" : cmt2.dNk.trim()).split("\\s+");
        String string = stringArray.length > 1 ? stringArray[1].toLowerCase() : "hello";
        VoiceHub voiceHub = DfVoiceServer.hub();
        if (voiceHub == null || !voiceHub.enabled) {
            DfVoiceServer.machine(jis2, "off");
            if (string.equals("status")) {
                DfVoiceServer.say(jis2, "Voice chat is not available on this server.");
            }
            return "voice: " + string + " from " + jis2.kQ() + " (" + n + "): voice is off on this server";
        }
        if (string.equals("status")) {
            DfVoiceServer.say(jis2, "Voice chat: on, range " + Math.round(voiceHub.range) + " m, " + voiceHub.connected() + " player(s) connected to voice.");
            return "voice: status for " + jis2.kQ();
        }
        long l = voiceHub.issue(n);
        DfVoiceServer.machine(jis2, "hello " + host + " " + voiceHub.localPort() + " " + n + " " + Long.toHexString(l) + " " + Math.round(voiceHub.range * 10.0));
        return "voice: hello for " + jis2.kQ() + " (" + n + ")";
    }

    static void say(jis jis2, String string) {
        block2: {
            try {
                jis2.g(SFChatConstants.ChatNotificationType.NOTIFICATION_GENERIC, new hbe[]{new lns(string)});
            }
            catch (Throwable throwable) {
                if (++errors > 10) break block2;
                dkh.c((int)5, (String)"DfVoiceServer", (String)("notify: " + throwable));
            }
        }
    }

    static void machine(jis jis2, String string) {
        DfVoiceServer.say(jis2, "[voice] " + string);
    }

    public static String report() {
        return (hub == null ? "voice: relay not started" + (startFailed ? " (FAILED)" : "") : hub.report()) + " online=" + online + " commands=" + commands;
    }

    static {
        startFailed = false;
        next = 0L;
        configAt = 0L;
        commands = 0;
        errors = 0;
        online = 0;
    }
}

