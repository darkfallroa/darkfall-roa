// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import dfhost.HostBridge;
import dfhost.world.PortalCrossings;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.SFSessionObjectPlayer;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFVector3;

public final class DfWorldPortalTravel {
    private static final PortalCrossings crossings = new PortalCrossings();
    private static Map<String, dqt> portals = Collections.emptyMap();
    private static long next;
    private static long nextLabels;
    private static final Map<Integer, String> labelSnapshots;
    private static long labelHeartbeat;
    private static boolean initialized;

    public static void configure(Map<String, dqt> map) {
        SFVector3 sFVector3;
        portals = new TreeMap<String, dqt>(map);
        ArrayList<PortalCrossings.Gate> arrayList = new ArrayList<PortalCrossings.Gate>();
        for (Map.Entry<String, dqt> entry : portals.entrySet()) {
            sFVector3 = entry.getValue().bu().getPosition();
            arrayList.add(new PortalCrossings.Gate(entry.getKey(), sFVector3.x, sFVector3.y, sFVector3.z));
        }
        for (Map.Entry<String, Object> entry : DfEditorPortalRules.all().entrySet()) {
            sFVector3 = (DfEditorPortalRules.Rule)entry.getValue();
            if (!sFVector3.walk) continue;
            arrayList.add(new PortalCrossings.Gate(entry.getKey(), sFVector3.gate.x, sFVector3.gate.y, sFVector3.gate.z));
        }
        crossings.configure(arrayList);
        initialized = true;
    }

    static void refresh(Map<String, dqt> map) {
        TreeMap<String, dqt> treeMap = new TreeMap<String, dqt>(map);
        treeMap.putAll(DfPortalGem.portals());
        treeMap.putAll(Collections.emptyMap());
        DfWorldPortalTravel.configure(treeMap);
    }

    public static void tick() {
        long l = System.currentTimeMillis();
        if (l < next) {
            return;
        }
        next = l + 100L;
        if (!initialized) {
            DfWorldPortalTravel.configure(portals);
        }
        if (l >= nextLabels) {
            nextLabels = l + 1000L;
            DfWorldPortalTravel.sendLabels(l);
        }
        if (portals.isEmpty() && DfEditorPortalRules.all().isEmpty()) {
            return;
        }
        for (beo beo2 : DfSkillExt.onlineBodies()) {
            DfPortal.Channel channel;
            arw arw2;
            dqt dqt2;
            keb keb2;
            boolean bl;
            if (beo2.Kw() == null || beo2.bu() == null) continue;
            SFVector3 sFVector3 = beo2.bu().getPosition();
            int n = beo2.Kw().getGUID().getObjectSpaceGUID();
            String string = crossings.select(n, sFVector3.x, sFVector3.y, sFVector3.z, l, bl = (keb2 = beo2.iH() == null ? null : beo2.iH().LI()) != null && keb2.isAlive() && !keb2.bXY() && beo2.yg() != null);
            if (string == null) continue;
            DfEditorPortalRules.Rule rule = (DfEditorPortalRules.Rule)DfEditorPortalRules.all().get(string);
            if (rule != null) {
                dqt2 = (DfRecall.Channel)DfRecall.channels.get(n);
                if (dqt2 != null) {
                    DfRecall.cancel((DfRecall.Channel)dqt2, (String)"portal", (String)"you entered a gateway");
                }
                DfPortal.walk((beo)beo2, (DfEditorPortalRules.Rule)rule);
                continue;
            }
            dqt2 = portals.get(string);
            if (dqt2 == null || dqt2.asQ() == null || dqt2.asQ().isEmpty() || (arw2 = beo2.yg()) == null) continue;
            SFVector3 sFVector32 = ((SFVector3)dqt2.asQ().get(0)).createCopy();
            DfRecall.Channel channel2 = (DfRecall.Channel)DfRecall.channels.get(n);
            if (channel2 != null) {
                DfRecall.cancel((DfRecall.Channel)channel2, (String)"portal", (String)"you entered a gateway");
            }
            if ((channel = (DfPortal.Channel)DfPortal.channels.get(n)) != null) {
                DfPortal.cancel((DfPortal.Channel)channel, (String)"moved");
            }
            crossings.teleported(n, l);
            bts bts2 = (bts)beo2.getMessageDelegator().a(11052, beo2.getGUID(), arw2.getGUID());
            bts2.a(SFSessionObjectPlayer.LimboStates.TELEPORTING);
            bts2.Position = sFVector32;
            arw2.receiveMessage((SFMessageBase)bts2);
            HostBridge.hostLog((String)("world-edit: walked through '" + dqt2.bMQ() + "' character=" + n + " -> " + sFVector32));
        }
        crossings.prune(l);
    }

    static void arrived(int n, long l) {
        crossings.teleported(n, l);
    }

    private static void sendLabels(long l) {
        boolean bl;
        boolean bl2 = bl = l >= labelHeartbeat;
        if (bl) {
            labelHeartbeat = l + 5000L;
        }
        HashSet<Integer> hashSet = new HashSet<Integer>();
        for (beo beo2 : DfSkillExt.onlineBodies()) {
            if (beo2.Kw() == null || beo2.bu() == null || beo2.yg() == null) continue;
            int n = beo2.Kw().getGUID().getObjectSpaceGUID();
            hashSet.add(n);
            SFVector3 sFVector3 = beo2.bu().getPosition();
            StringBuilder stringBuilder = new StringBuilder();
            int n2 = 0;
            for (Map.Entry<String, dqt> entry : portals.entrySet()) {
                String string;
                String string2;
                SFVector3 sFVector32 = entry.getValue().bu().getPosition();
                double d = sFVector32.x - sFVector3.x;
                double d2 = sFVector32.y - sFVector3.y;
                double d3 = sFVector32.z - sFVector3.z;
                if (d * d + d2 * d2 + d3 * d3 > 3600.0 || n2 >= 16 || (string2 = entry.getValue().bMQ()) == null) continue;
                try {
                    string = Base64.getUrlEncoder().withoutPadding().encodeToString(string2.getBytes("UTF-8"));
                }
                catch (UnsupportedEncodingException unsupportedEncodingException) {
                    throw new AssertionError((Object)unsupportedEncodingException);
                }
                stringBuilder.append(entry.getKey()).append('|').append(sFVector32.x).append('|').append(sFVector32.y).append('|').append(sFVector32.z).append('|').append(string).append('\n');
                ++n2;
            }
            String string = stringBuilder.toString();
            if (!bl && string.equals(labelSnapshots.get(n))) continue;
            labelSnapshots.put(n, string);
            DfFigurinePlacement.say((Object)beo2, (String)"[portal-label] begin");
            for (String string3 : string.split("\n")) {
                if (string3.length() <= 0) continue;
                DfFigurinePlacement.say((Object)beo2, (String)("[portal-label] " + string3));
            }
            DfFigurinePlacement.say((Object)beo2, (String)"[portal-label] end");
        }
        labelSnapshots.keySet().retainAll(hashSet);
    }

    static {
        labelSnapshots = new HashMap<Integer, String>();
    }
}

