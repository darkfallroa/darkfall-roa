// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.quests;

import dfhost.Home;
import dfhost.cluster.NodeLink;
import dfhost.frontend.Guid;
import dfhost.frontend.Msgs;
import dfhost.frontend.NodeLinks;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import java.io.File;
import java.io.RandomAccessFile;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import spenefett.util.SFVector3;

public final class QuestChainWalk
implements NodeLinks.Sink {
    static final int P_IBS = 411;
    static final int P_FXC = 414;
    static final int P_DFU = 50;
    static final int P_FFX = 416;
    static final int P_DLT = 894;
    static final int P_LHI = 895;
    static final int P_BIF = 480;
    static final int P_HO = 482;
    static final int P_BRV = 368;
    static final int P_EXX = 799;
    static final int P_MQ = 125;
    static final int P_JEQ = 680;
    static final int P_EC = 460;
    static final int P_ZQ = 1204;
    static final int P_CQB = 1205;
    static final int P_CSY = 453;
    private final LinkedBlockingQueue<Object[]> inbox = new LinkedBlockingQueue();
    private Msgs msgs;
    private NodeLinks links;
    private long clientOs;
    private long sessionGuid;
    private long psoGuid;
    private long charObj;
    private int sessionNode;
    private int clientNode;
    private int character;
    private boolean sentFfx;
    private int tag = 100;
    private final List<Object[]> offers = new ArrayList<Object[]>();
    private final LinkedHashSet<Long> vendorObjects = new LinkedHashSet();
    private final LinkedHashSet<Long> usedVendors = new LinkedHashSet();
    private File glLog;
    private long glPos;
    private final List<String> summary = new ArrayList<String>();
    private Boolean lastDropAnswer;
    private int refusedAs = -1;
    private int extraKills;
    private final List<String> rewardLines = new ArrayList<String>();
    static final int S_USE_OBJECT = 203527855;
    private final List<long[]> qtargets = new ArrayList<long[]>();
    private final List<float[]> qtargetPos = new ArrayList<float[]>();
    private int hq = 1;
    private static final Pattern KV = Pattern.compile("(\\w+)=('[^']*'|\\S+)");

    public static void main(String[] stringArray) throws Exception {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        for (String string : stringArray) {
            int n = string.indexOf(61);
            if (n <= 0) continue;
            hashMap.put(string.substring(0, n), string.substring(n + 1));
        }
        System.exit(new QuestChainWalk().run(hashMap));
    }

    private static String opt(Map<String, String> map2, String string, String string2) {
        return map2.containsKey(string) ? map2.get(string) : string2;
    }

    @Override
    public void onNodeFrame(int n, NodeLink nodeLink, NodeLink.Frame frame) {
        Integer n2 = this.links == null ? null : this.links.nodeOf(nodeLink);
        this.inbox.offer(new Object[]{n2 == null ? n : n2, frame});
    }

    @Override
    public void log(String string) {
        System.out.println(new SimpleDateFormat("HH:mm:ss.SSS", Locale.ROOT).format(new Date()) + " chain-walk: " + string);
        System.out.flush();
    }

    private int run(Map<String, String> map2) throws Exception {
        String[] stringArray;
        int n;
        this.msgs = new Msgs(new ProxyCodec(ProxyTable.loadDefault()));
        int n2 = Integer.parseInt(QuestChainWalk.opt(map2, "account", "1"));
        String string = QuestChainWalk.opt(map2, "name", "tester");
        this.character = Integer.parseInt(QuestChainWalk.opt(map2, "character", "50000"));
        this.clientNode = Integer.parseInt(QuestChainWalk.opt(map2, "clientNode", "1024"));
        File file = new File(QuestChainWalk.opt(map2, "gldLog", Home.path("data/dfhost_gld_chaintest.log")));
        this.glLog = new File(QuestChainWalk.opt(map2, "glLog", Home.path("data/dfhost_gl300_chaintest.log")));
        long l = Guid.make(101, 8, 8);
        long l2 = Guid.make(1, 1800, 1);
        long l3 = System.currentTimeMillis() + Long.parseLong(QuestChainWalk.opt(map2, "wait", "300")) * 1000L;
        while (System.currentTimeMillis() < l3 && !QuestChainWalk.tail(file, 0L).contains("Load Completed: true")) {
            Thread.sleep(1000L);
        }
        Thread.sleep(3000L);
        this.links = new NodeLinks(1, "101=" + QuestChainWalk.opt(map2, "gld", "127.0.0.1:48101"), QuestChainWalk.opt(map2, "listen", "300@48001,102@48002"), this);
        if (!this.links.awaitConnected(101, 20000L)) {
            this.log("no link to the gld");
            return 2;
        }
        Thread.sleep(2500L);
        Object object = this.msgs.create(329, l2, l);
        this.msgs.set(object, "gP", n2);
        this.msgs.set(object, "M", this.character);
        this.msgs.set(object, "NodeID", this.clientNode);
        this.msgs.set(object, "lf", 0);
        this.send(101, object);
        Object object2 = this.await(329, 15000L);
        int n3 = n = object2 == null ? -1 : this.msgs.getInt(object2, "lf");
        if (n <= 0) {
            n = Guid.homeNode(this.character);
        }
        this.clientOs = Guid.make(this.clientNode, 50 + Guid.osOffset(n), 0);
        this.send(101, this.cmq(l2, l, n2, string, this.character, this.clientNode, true));
        long l4 = System.currentTimeMillis() + 60000L;
        boolean bl = false;
        while (System.currentTimeMillis() < l4 && !bl) {
            Object[] objectArray = this.inbox.poll(200L, TimeUnit.MILLISECONDS);
            if (objectArray == null) continue;
            bl = this.handle(objectArray);
        }
        if (!bl) {
            this.log("NO 11035 ibs: cannot continue");
            this.links.close();
            return 3;
        }
        this.drain(Long.parseLong(QuestChainWalk.opt(map2, "drain", "8")) * 1000L);
        this.log("world entry done: PSO " + Guid.str(this.psoGuid) + " character object " + Guid.str(this.charObj));
        if ("false".equals(QuestChainWalk.opt(map2, "reqs", "true"))) {
            this.questInfo(6, "false", "requirement checks off (quest_set_quest_reqs_check false)");
        }
        this.extraKills = Integer.parseInt(QuestChainWalk.opt(map2, "extraKills", "0"));
        this.readQuestTargets();
        for (String string2 : QuestChainWalk.opt(map2, "staticTargets", "").split(";")) {
            if (string2.trim().isEmpty()) continue;
            String[] object3 = string2.split("@");
            stringArray = object3[1].split(",");
            this.qtargets.add(new long[]{Long.parseLong(object3[0].trim()), -1L, Guid.make(1024, 1, 123)});
            this.qtargetPos.add(new float[]{Float.parseFloat(stringArray[0]), Float.parseFloat(stringArray[1]), Float.parseFloat(stringArray[2])});
            this.log("static quest target " + object3[0] + " at " + object3[1] + " (used with TargetObjectGUID RESERVED)");
        }
        int n4 = 0;
        for (String string2 : QuestChainWalk.opt(map2, "chains", "791@-10550,238,-3672").split(";")) {
            boolean bl2;
            if (string2.trim().isEmpty() || (bl2 = this.walk(Integer.parseInt((stringArray = string2.split("@"))[0].trim()), stringArray[1], Long.parseLong(QuestChainWalk.opt(map2, "chainTimeout", "150")) * 1000L))) continue;
            ++n4;
        }
        this.log("SUMMARY");
        for (String string3 : this.summary) {
            this.log("  " + string3);
        }
        this.send(101, this.cmq(l2, l, n2, string, this.character, this.clientNode, false));
        Thread.sleep(1500L);
        this.links.close();
        return n4 == 0 ? 0 : 1;
    }

    private boolean walk(int n, String string, long l) throws Exception {
        Object object2;
        this.log("=============== quest " + n + " at [" + string + "]");
        long l2 = Guid.make(0, 0, n);
        this.moveTo(string);
        Object[] objectArray = null;
        for (int i = 0; i < 3 && objectArray == null; ++i) {
            this.refusedAs = -1;
            this.useVendors(i > 0);
            objectArray = this.findOffer(l2, n);
            if (objectArray == null && this.refusedAs == 7) {
                this.cancel(n);
            }
            if (objectArray != null || i >= 2) continue;
            this.moveAwayAndBack(string);
        }
        if (objectArray == null) {
            this.summary.add(n + ": FAIL - not offered (see the bif lines above for its verify result)");
            return false;
        }
        NodeLink.Frame frame = (NodeLink.Frame)objectArray[0];
        void var9_8 = objectArray[1];
        String string2 = QuestChainWalk.plain(QuestChainWalk.str(QuestChainWalk.call(objectArray[2], "aOu")));
        long l3 = Guid.os(frame.src) >= 15000 ? frame.src : (Guid.os(frame.dst) >= 15000 && Guid.os(frame.dst) < 50000 ? Guid.make(Guid.node(frame.src), Guid.os(frame.dst), Guid.obj(frame.dst)) : frame.src);
        this.questInfo(7, null, "diary before the accept");
        this.glPos = this.glLog.length();
        Object object3 = this.msgs.create(482, Guid.make(this.clientNode, Guid.os(this.clientOs), 9), l3);
        this.msgs.set(object3, "mt", l2);
        this.msgs.set(object3, "mu", this.msgs.getGuid(var9_8, "mu"));
        this.msgs.set(object3, "mv", this.clientOs);
        this.msgs.set(object3, "mw", Boolean.FALSE);
        this.msgs.set(object3, "mx", Boolean.FALSE);
        this.msgs.set(object3, "mz", -1);
        this.rewardLines.clear();
        this.log("ACCEPT '" + string2 + "' (" + n + ") at quest server " + Guid.str(l3));
        this.send(Guid.node(frame.src), object3);
        long l4 = 0L;
        Object object4 = "";
        Object object5 = "";
        String string3 = "";
        HashMap<Integer, Integer> hashMap = new HashMap<Integer, Integer>();
        HashMap<Integer, Integer> hashMap2 = new HashMap<Integer, Integer>();
        HashMap<Integer, Long> hashMap3 = new HashMap<Integer, Long>();
        HashSet<Integer> hashSet = new HashSet<Integer>();
        int n2 = 0;
        int n3 = 0;
        int n4 = 0;
        ArrayList<String> arrayList = new ArrayList<String>();
        long l5 = System.currentTimeMillis() + l;
        long l6 = System.currentTimeMillis();
        boolean bl = false;
        String string4 = Guid.str(this.psoGuid);
        while (System.currentTimeMillis() < l5 && !bl) {
            String string5;
            int n5;
            int n6;
            String[] stringArray;
            Map.Entry<String, String> entry2;
            this.drain(400L);
            object2 = null;
            for (String string6 : this.newTapLines()) {
                if (string6.contains("quest-state: pso=" + string4 + " ")) {
                    object2 = string6.substring(string6.indexOf("quest-state:"));
                    continue;
                }
                if (!string6.contains("quest-tap: out 7964") && !string6.contains("quest-tap: out 10247") && !string6.contains("quest-tap: out 10267")) continue;
                ++n3;
                arrayList.add("reward " + string6.substring(string6.indexOf("quest-tap:") + 11, Math.min(string6.length(), string6.indexOf("quest-tap:") + 260)));
            }
            if (object2 == null) {
                object2 = object4;
            }
            if (!((String)object2).equals(object4)) {
                arrayList.add("state " + ((String)object2).substring(13));
                object4 = object2;
                l6 = System.currentTimeMillis();
            }
            Map<String, String> map2 = QuestChainWalk.section((String)object2, "active");
            Map<String, String> map3 = QuestChainWalk.section((String)object2, "talk");
            Map<String, String> map4 = QuestChainWalk.section((String)object2, "kill");
            Map<String, String> map5 = QuestChainWalk.section((String)object2, "skill");
            if (l4 == 0L) {
                for (Map.Entry<String, String> entry2 : map2.entrySet()) {
                    if (!entry2.getValue().equals(String.valueOf(n))) continue;
                    l4 = Guid.parse((String)entry2.getKey());
                }
                if (l4 != 0L) {
                    arrayList.add("accepted: active complex quest GUID " + Guid.str(l4));
                }
            } else if (!map2.containsKey(Guid.str(l4))) {
                bl = true;
                arrayList.add("quest left the active list");
                break;
            }
            if (l4 == 0L) continue;
            String string7 = Guid.str(l4);
            entry2 = "";
            String string8 = "";
            for (Map.Entry<String, String> entry3 : map3.entrySet()) {
                if (!entry3.getValue().startsWith((String)string7 + "@")) continue;
                entry2 = (String)((Object)entry2) + entry3.getKey() + "=" + entry3.getValue() + " ";
            }
            for (Map.Entry<String, String> entry4 : map4.entrySet()) {
                if (!entry4.getValue().contains((String)string7 + "@")) continue;
                string8 = string8 + entry4.getKey() + "=" + entry4.getValue() + " ";
            }
            if (!((String)((Object)entry2)).equals(object5)) {
                if (((String)((Object)entry2)).length() > 0) {
                    ++n2;
                }
                object5 = entry2;
                n4 = 0;
            }
            if (!string8.equals(string3)) {
                if (string8.length() > 0) {
                    ++n2;
                }
                string3 = string8;
            }
            for (Map.Entry<String, String> entry5 : map4.entrySet()) {
                stringArray = entry5.getValue();
                n6 = stringArray.indexOf((String)string7 + "@");
                if (n6 < 0) continue;
                n5 = Integer.parseInt(entry5.getKey());
                string5 = stringArray.substring(n6 + string7.length() + 1).split("\\|")[0];
                Integer n7 = (Integer)hashMap.get(n5);
                if (n7 == null) {
                    n7 = 0;
                }
                if (n7 >= 40) continue;
                this.kill(l4, Guid.parse(string5), n5);
                hashMap.put(n5, n7 + 1);
                hashMap3.put(n5, Guid.parse(string5));
            }
            for (Map.Entry<String, String> entry6 : map5.entrySet()) {
                stringArray = entry6.getValue().split("\\|");
                n6 = stringArray.length;
                for (n5 = 0; n5 < n6; ++n5) {
                    string5 = stringArray[n5];
                    int n8 = string5.indexOf("@" + (String)string7);
                    if (n8 < 0) continue;
                    int n9 = Integer.parseInt(entry6.getKey());
                    int n10 = Integer.parseInt(string5.substring(0, n8));
                    Integer n11 = (Integer)hashMap2.get(n10);
                    if (n11 == null) {
                        n11 = 0;
                    }
                    if (n11 >= 3) continue;
                    hashMap2.put(n10, n11 + 1);
                    if (n9 != 203527855) {
                        arrayList.add("use-skill step with skill " + n9 + " (not s_Use Object): not walkable headless");
                        hashMap2.put(n10, 99);
                        continue;
                    }
                    int n12 = this.findTarget(n10);
                    if (n12 < 0) {
                        arrayList.add("use-skill step for resource " + n10 + ": no placed quest target object of that type");
                        hashMap2.put(n10, 99);
                        continue;
                    }
                    long[] lArray = this.qtargets.get(n12);
                    float[] fArray = this.qtargetPos.get(n12);
                    if (n11 == 0) {
                        this.moveTo(fArray[0] + 1.5f + "," + fArray[1] + "," + fArray[2]);
                    }
                    this.useObject(lArray[1], lArray[2], n10, fArray);
                    arrayList.add("USE s_Use Object on quest target " + Guid.str(lArray[1]) + " (resource " + n10 + ") at " + fArray[0] + "," + fArray[1] + "," + fArray[2]);
                    this.drain(3000L);
                }
            }
            for (Integer n13 : hashMap.keySet()) {
                if (map4.containsKey(String.valueOf(n13)) || hashSet.contains(n13) || this.extraKills <= 0) continue;
                hashSet.add(n13);
                long l7 = hashMap3.containsKey(n13) ? (Long)hashMap3.get(n13) : 0L;
                this.log("EXTRA: kill step for type " + n13 + " is done; " + this.extraKills + " more kill report(s) in flight (AoE case)");
                for (n5 = 0; n5 < this.extraKills; ++n5) {
                    this.kill(l4, l7, n13);
                }
                arrayList.add("extra kills sent for type " + n13 + " after the step completed");
            }
            Object object = "";
            for (Map.Entry<String, String> entry7 : map5.entrySet()) {
                if (!entry7.getValue().contains("@" + (String)string7)) continue;
                object = (String)object + entry7.getKey() + "=" + entry7.getValue() + " ";
            }
            if (string8.length() == 0 && ((String)object).length() == 0 && ((String)((Object)entry2)).length() > 0 && n4 < 3) {
                String[] stringArray2 = ((String)((Object)entry2)).trim().split(" ")[0].split("=");
                long l8 = Guid.parse(stringArray2[0]);
                long l9 = Guid.parse(stringArray2[1].substring(stringArray2[1].indexOf(64) + 1));
                this.drop(l8);
                this.drain(1500L);
                if (!Boolean.TRUE.equals(this.lastDropAnswer)) {
                    this.talkCsy(l4, l9, l8);
                }
                ++n4;
            }
            if (System.currentTimeMillis() - l6 <= 25000L) continue;
            this.log("no quest progress for 25 s: stalled (open registrations: talk=" + (String)((Object)entry2) + " kill=" + string8 + ")");
            break;
        }
        for (String string9 : arrayList) {
            this.log("  event: " + string9);
        }
        this.questInfo(2, null, "active after the walk");
        object2 = this.questInfo(1, null, "solved after the walk");
        this.questInfo(7, null, "diary after the walk");
        boolean bl2 = object2 != null && String.valueOf(this.msgs.describe(object2)).contains(string2);
        String string10 = n + " '" + string2 + "': " + (bl && bl2 ? "OK" : "FAIL") + " - accepted" + (l4 != 0L ? "" : " (never active)") + ", " + n2 + " step registration(s) played, left the active list " + bl + ", in solved list " + bl2 + ", rewards received " + this.rewardLines;
        this.summary.add(string10);
        this.log(string10);
        return bl && bl2;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void moveAwayAndBack(String string) throws Exception {
        String[] stringArray = string.split(",");
        this.moveTo(Float.parseFloat(stringArray[0]) + 600.0f + "," + stringArray[1] + "," + (Float.parseFloat(stringArray[2]) + 600.0f));
        LinkedHashSet<Long> linkedHashSet = this.vendorObjects;
        synchronized (linkedHashSet) {
            this.vendorObjects.clear();
        }
        this.usedVendors.clear();
        this.moveTo(string);
    }

    private void cancel(int n) throws Exception {
        Object object = this.msgs.create(448, Guid.make(this.clientNode, Guid.os(this.clientOs), 7), this.psoGuid);
        this.msgs.set(object, "jse", Boolean.FALSE);
        this.msgs.set(object, "eat", 3);
        this.msgs.set(object, "rk", n);
        this.msgs.set(object, "eav", 0);
        this.log("CANCEL: quest " + n + " is already active for this character - 10244 cuu{type 3} (Journal cancel) to the PSO");
        this.send(this.sessionNode, object);
        this.drain(3000L);
        this.offers.clear();
    }

    private static Map<String, String> section(String string, String string2) {
        LinkedHashMap<String, String> linkedHashMap = new LinkedHashMap<String, String>();
        int n = string.indexOf(" " + string2 + "={");
        if (n < 0) {
            return linkedHashMap;
        }
        int n2 = string.indexOf(125, n);
        String string3 = string.substring(n + string2.length() + 3, n2);
        if (string3.isEmpty()) {
            return linkedHashMap;
        }
        for (String string4 : string3.split(";")) {
            int n3 = string4.indexOf(61);
            if (n3 <= 0) continue;
            linkedHashMap.put(string4.substring(0, n3), string4.substring(n3 + 1));
        }
        return linkedHashMap;
    }

    private void kill(long l, long l2, int n) throws Exception {
        Object object = this.msgs.create(460, this.psoGuid, l2);
        this.msgs.set(object, "jse", Boolean.FALSE);
        this.msgs.set(object, "gQ", this.charObj);
        this.msgs.set(object, "csy", l);
        this.msgs.set(object, "TargetResourceType", n);
        this.send(Guid.node(l2), object);
    }

    private void readQuestTargets() {
        Pattern pattern = Pattern.compile("quest-target: res=(\\d+) guid=(-?\\d+) mesh=(-?\\d+) at=([-0-9.E]+),([-0-9.E]+),([-0-9.E]+)");
        for (String string : QuestChainWalk.tail(this.glLog, 0L).split("\n")) {
            Matcher matcher = pattern.matcher(string);
            if (!matcher.find()) continue;
            this.qtargets.add(new long[]{Long.parseLong(matcher.group(1)), Long.parseLong(matcher.group(2)), Long.parseLong(matcher.group(3))});
            this.qtargetPos.add(new float[]{Float.parseFloat(matcher.group(4)), Float.parseFloat(matcher.group(5)), Float.parseFloat(matcher.group(6))});
        }
        this.log("quest targets placed on the GL (from its log): " + this.qtargets.size());
    }

    private int findTarget(int n) {
        for (int i = 0; i < this.qtargets.size(); ++i) {
            if (this.qtargets.get(i)[0] != (long)n) continue;
            return i;
        }
        return -1;
    }

    private void useObject(long l, long l2, int n, float[] fArray) throws Exception {
        Object object = this.msgs.create(471, Guid.make(this.clientNode, Guid.os(this.clientOs), 12), this.charObj);
        this.msgs.set(object, "jse", Boolean.FALSE);
        this.msgs.set(object, "ConfigType", 44);
        this.msgs.set(object, "hQ", ++this.hq);
        this.msgs.set(object, "SkillType", 203527855);
        this.msgs.set(object, "TargetObjectGUID", l);
        this.msgs.set(object, "IU", l2);
        this.msgs.set(object, "TargetResourceType", n);
        this.msgs.set(object, "TargetPosition", new SFVector3(fArray[0], fArray[1] + 1.0f, fArray[2]));
        this.msgs.set(object, "Position", new SFVector3(fArray[0] + 1.5f, fArray[1] + 1.7f, fArray[2]));
        this.msgs.set(object, "Rotation", QuestChainWalk.rot(1.5707964f));
        this.msgs.set(object, "hT", 0.5);
        this.log("USE: 4617 cgs{s_Use Object, ConfigType 0x2C, target " + Guid.str(l) + ", IU " + Guid.str(l2) + ", res " + n + "} to the player object");
        this.send(Guid.node(this.charObj), object);
    }

    static Object rot(float f) throws Exception {
        Constructor<?> constructor = Class.forName("jei").getDeclaredConstructor(Float.TYPE, Float.TYPE, Float.TYPE, Float.TYPE);
        constructor.setAccessible(true);
        return constructor.newInstance(Float.valueOf(0.0f), Float.valueOf((float)Math.sin(f / 2.0f)), Float.valueOf(0.0f), Float.valueOf((float)Math.cos(f / 2.0f)));
    }

    private void drop(long l) throws Exception {
        this.lastDropAnswer = null;
        Object object = this.msgs.create(1204, Guid.make(this.clientNode, Guid.os(this.clientOs), 11), this.charObj);
        this.msgs.set(object, "jse", Boolean.FALSE);
        this.msgs.set(object, "bu", this.tag++);
        this.msgs.set(object, "aaC", l);
        this.log("TALK: 9222 zq (drop on target " + Guid.str(l) + ") to the player object");
        this.send(Guid.node(this.charObj), object);
    }

    private void talkCsy(long l, long l2, long l3) throws Exception {
        Object object = this.msgs.create(453, this.psoGuid, l2);
        this.msgs.set(object, "jse", Boolean.FALSE);
        this.msgs.set(object, "gQ", this.charObj);
        this.msgs.set(object, "csy", l);
        this.msgs.set(object, "aaC", l3);
        this.log("TALK: no zq answer, 10246 csy from the PSO (what jis.kX sends) to " + Guid.str(l2));
        this.send(Guid.node(l2), object);
    }

    private void moveTo(String string) throws Exception {
        String[] stringArray = string.split(",");
        float f = Float.parseFloat(stringArray[0]);
        float f2 = Float.parseFloat(stringArray[1]);
        float f3 = Float.parseFloat(stringArray[2]);
        long l = this.charObj != 0L ? this.charObj : Guid.make(this.sessionNode, this.character, 10023);
        for (int i = 0; i < 3; ++i) {
            Object object = this.msgs.codec().table().byId(125).newInstance();
            this.msgs.set(object, "vT", i == 2);
            this.msgs.set(object, "vS", i + 1);
            this.msgs.set(object, "vU", (int)(f * 65536.0f));
            this.msgs.set(object, "vV", (int)(f2 * 65536.0f));
            this.msgs.set(object, "vW", (int)(f3 * 65536.0f));
            this.msgs.set(object, "vX", Float.valueOf(0.0f));
            this.msgs.set(object, "vY", Float.valueOf(0.0f));
            this.msgs.set(object, "vZ", Float.valueOf(0.0f));
            this.msgs.set(object, "wa", Float.valueOf(1.0f));
            Object object2 = this.msgs.create(799, this.clientOs, l);
            this.msgs.set(object2, "jse", Boolean.FALSE);
            this.msgs.set(object2, "aQa", object);
            this.send(this.sessionNode, object2);
            Thread.sleep(400L);
        }
        this.log("moved to [" + string + "]; waiting for the area of interest");
        this.drain(15000L);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void useVendors(boolean bl) throws Exception {
        ArrayList<Long> arrayList;
        LinkedHashSet<Long> linkedHashSet = this.vendorObjects;
        synchronized (linkedHashSet) {
            arrayList = new ArrayList<Long>(this.vendorObjects);
        }
        long l = this.sessionGuid != 0L ? this.sessionGuid : Guid.make(this.sessionNode, this.character, 51);
        int n = 0;
        for (Long l2 : arrayList) {
            if (!bl && this.usedVendors.contains(l2)) continue;
            this.usedVendors.add(l2);
            long l3 = Guid.make(this.sessionNode, Guid.os(l2), Guid.obj(l2));
            Object object = this.msgs.create(680, l, l3);
            this.msgs.set(object, "jse", Boolean.FALSE);
            this.msgs.set(object, "ano", this.clientNode);
            this.send(this.sessionNode, object);
            ++n;
        }
        this.log("USE: 11777 jeq to " + n + " vendor object(s)");
        this.drain(12000L);
    }

    private Object[] findOffer(long l, int n) throws Exception {
        int n2;
        Object object;
        for (int i = this.offers.size() - 1; i >= 0; --i) {
            Object[] objectArray = this.offers.get(i);
            object = this.msgs.get(objectArray[1], "ctV");
            if (object == null) continue;
            Object[] objectArray2 = (Object[])object;
            n2 = objectArray2.length;
            for (int j = 0; j < n2; ++j) {
                Object object2 = objectArray2[j];
                if (object2 == null || this.msgs.codec().table().guidValue(QuestChainWalk.call(object2, "getGUID")) != l) continue;
                return new Object[]{objectArray[0], objectArray[1], object2};
            }
        }
        for (Object[] objectArray : this.offers) {
            object = (int[])this.msgs.get(objectArray[1], "ctT");
            int[] nArray = (int[])this.msgs.get(objectArray[1], "ctU");
            if (object == null) continue;
            for (n2 = 0; n2 < ((Object)object).length; ++n2) {
                if (object[n2] != n) continue;
                this.refusedAs = nArray != null && n2 < nArray.length ? nArray[n2] : -1;
                this.log("quest " + n + " is known to the vendor but refused: verify result " + this.refusedAs);
            }
        }
        return null;
    }

    private List<String> newTapLines() {
        ArrayList<String> arrayList = new ArrayList<String>();
        String string = QuestChainWalk.tail(this.glLog, this.glPos);
        int n = string.lastIndexOf(10);
        if (n < 0) {
            return arrayList;
        }
        this.glPos += (long)QuestChainWalk.utf8Len(string.substring(0, n + 1));
        for (String string2 : string.substring(0, n + 1).split("\n")) {
            if (!string2.contains("quest-tap: out ") && !string2.contains("quest-state: ")) continue;
            arrayList.add(string2.trim());
        }
        return arrayList;
    }

    private static Map<String, String> fields(String string) {
        HashMap<String, String> hashMap = new HashMap<String, String>();
        int n = string.indexOf("quest-tap: out ");
        String string2 = string.substring(n + 15);
        String[] stringArray = string2.split(" ", 3);
        hashMap.put("#id", stringArray[0]);
        Matcher matcher = KV.matcher(stringArray.length > 2 ? stringArray[2] : "");
        while (matcher.find()) {
            hashMap.put(matcher.group(1), matcher.group(2));
        }
        return hashMap;
    }

    private static String brief(Map<String, String> map2, String ... stringArray) {
        StringBuilder stringBuilder = new StringBuilder();
        for (String string : stringArray) {
            if (!map2.containsKey(string)) continue;
            stringBuilder.append(string).append('=').append(map2.get(string)).append(' ');
        }
        return stringBuilder.toString().trim();
    }

    private static int utf8Len(String string) {
        try {
            return string.getBytes("UTF-8").length;
        }
        catch (Exception exception) {
            return string.length();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static String tail(File file, long l) {
        String string;
        if (!file.isFile()) {
            return "";
        }
        RandomAccessFile randomAccessFile = new RandomAccessFile(file, "r");
        try {
            long l2 = randomAccessFile.length();
            if (l > l2) {
                l = 0L;
            }
            byte[] byArray = new byte[(int)(l2 - l)];
            randomAccessFile.seek(l);
            randomAccessFile.readFully(byArray);
            string = new String(byArray, "UTF-8");
        }
        catch (Throwable throwable) {
            try {
                randomAccessFile.close();
                throw throwable;
            }
            catch (Exception exception) {
                return "";
            }
        }
        randomAccessFile.close();
        return string;
    }

    private Object cmq(long l, long l2, int n, String string, int n2, int n3, boolean bl) throws Exception {
        Object object = this.msgs.create(66, l, l2);
        this.msgs.set(object, "gP", n);
        this.msgs.set(object, "gS", string);
        this.msgs.set(object, "dMT", "");
        this.msgs.set(object, "dMS", Boolean.FALSE);
        this.msgs.set(object, "M", n2);
        this.msgs.set(object, "OO", "");
        this.msgs.set(object, "dMP", bl);
        this.msgs.set(object, "dMQ", 0);
        this.msgs.set(object, "NodeID", n3);
        this.msgs.set(object, "dMR", 0);
        return object;
    }

    private Object questInfo(int n, String string, String string2) throws Exception {
        int n2 = this.tag++;
        Object object = this.msgs.create(894, Guid.make(Guid.node(this.clientOs), Guid.os(this.clientOs), 7), this.psoGuid);
        this.msgs.set(object, "evw", n);
        this.msgs.set(object, "bu", n2);
        this.msgs.set(object, "evx", string == null ? "" : string);
        this.send(this.sessionNode, object);
        long l = System.currentTimeMillis() + 8000L;
        while (System.currentTimeMillis() < l) {
            Object[] objectArray = this.inbox.poll(200L, TimeUnit.MILLISECONDS);
            if (objectArray == null) continue;
            Object object2 = this.handleQuiet(objectArray);
            NodeLink.Frame frame = (NodeLink.Frame)objectArray[1];
            if (frame.proxyId != 895 || object2 == null || this.msgs.getInt(object2, "bu") != n2) continue;
            this.log("JOURNAL evw=" + n + " (" + string2 + "): " + this.msgs.describe(object2));
            return object2;
        }
        this.log("JOURNAL evw=" + n + " (" + string2 + "): no answer within 8 s");
        return null;
    }

    private void drain(long l) throws Exception {
        long l2 = System.currentTimeMillis() + l;
        while (System.currentTimeMillis() < l2) {
            Object[] objectArray = this.inbox.poll(100L, TimeUnit.MILLISECONDS);
            if (objectArray == null) continue;
            this.handle(objectArray);
        }
    }

    private boolean handle(Object[] objectArray) throws Exception {
        NodeLink.Frame frame = (NodeLink.Frame)objectArray[1];
        Object object = this.handleQuiet(objectArray);
        if (object == null) {
            return false;
        }
        if (frame.proxyId == 411) {
            this.sessionGuid = this.msgs.getGuid(object, "acH");
            this.psoGuid = this.msgs.getGuid(object, "kT");
            this.sessionNode = Guid.node(frame.src);
            Object object2 = this.msgs.create(414, frame.dst, this.sessionGuid);
            this.msgs.set(object2, "jse", Boolean.TRUE);
            this.send(this.sessionNode, object2);
            return true;
        }
        if (frame.proxyId == 50 && !this.sentFfx) {
            try {
                this.charObj = this.msgs.getGuid(object, "epV");
            }
            catch (Exception exception) {
                this.log("dfu without epV: " + exception);
            }
            Object object3 = this.msgs.create(416, frame.dst, this.sessionGuid != 0L ? this.sessionGuid : frame.src);
            this.msgs.set(object3, "jse", Boolean.TRUE);
            this.send(this.sessionNode != 0 ? this.sessionNode : Guid.node(frame.src), object3);
            this.sentFfx = true;
        }
        return false;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private Object handleQuiet(Object[] objectArray) {
        Object object;
        block13: {
            NodeLink.Frame frame = (NodeLink.Frame)objectArray[1];
            try {
                object = this.msgs.decode(frame.proxyId, frame.payload, frame.src, frame.dst);
            }
            catch (Exception exception) {
                return null;
            }
            try {
                if (frame.proxyId == 480) {
                    this.offers.add(new Object[]{frame, object});
                    this.log("<< 11788 bif from " + Guid.str(frame.src) + ": ctT(ids)=" + QuestChainWalk.ints(this.msgs.get(object, "ctT")) + " ctU(results)=" + QuestChainWalk.ints(this.msgs.get(object, "ctU")) + " acceptable=" + this.offerNames(object));
                    break block13;
                }
                if (frame.proxyId == 368) {
                    if (this.msgs.getInt(object, "ObjectType") != 96) break block13;
                    LinkedHashSet<Long> linkedHashSet = this.vendorObjects;
                    synchronized (linkedHashSet) {
                        this.vendorObjects.add(this.msgs.getGuid(object, "bT"));
                        break block13;
                    }
                }
                if (frame.proxyId == 1205) {
                    this.lastDropAnswer = Boolean.valueOf(String.valueOf(this.msgs.get(object, "dTg")));
                    this.log("<< 9223 cqb drop answer: is quest target = " + this.lastDropAnswer);
                } else if (frame.proxyId == 356) {
                    String string = this.msgs.describe(object);
                    if (string.contains("aKN=138,")) {
                        this.rewardLines.add(string.substring(string.indexOf("aKO=")));
                    }
                    this.log("<< chat " + (string.length() > 300 ? string.substring(0, 300) + ".." : string));
                }
            }
            catch (Exception exception) {
                this.log("decode detail failed: " + exception);
            }
        }
        return object;
    }

    private String offerNames(Object object) throws Exception {
        Object object2 = this.msgs.get(object, "ctV");
        if (object2 == null) {
            return "[]";
        }
        StringBuilder stringBuilder = new StringBuilder("[");
        for (Object object3 : (Object[])object2) {
            if (object3 == null) continue;
            stringBuilder.append(Guid.obj(this.msgs.codec().table().guidValue(QuestChainWalk.call(object3, "getGUID")))).append(" '").append(QuestChainWalk.call(object3, "aOu")).append("' ");
        }
        return stringBuilder.append(']').toString();
    }

    private void send(int n, Object object) throws Exception {
        if (!this.links.send(n, this.msgs.toFrame(object))) {
            this.log(">> node" + n + " NO LINK for " + this.msgs.name(this.msgs.toFrame((Object)object).proxyId));
        }
    }

    private Object await(int n, long l) throws Exception {
        long l2 = System.currentTimeMillis() + l;
        while (System.currentTimeMillis() < l2) {
            Object[] objectArray = this.inbox.poll(200L, TimeUnit.MILLISECONDS);
            if (objectArray == null) continue;
            Object object = this.handleQuiet(objectArray);
            if (((NodeLink.Frame)objectArray[1]).proxyId != n) continue;
            return object;
        }
        return null;
    }

    private static Object call(Object object, String string) throws Exception {
        Method method = object.getClass().getMethod(string, new Class[0]);
        method.setAccessible(true);
        return method.invoke(object, new Object[0]);
    }

    private static String str(Object object) {
        return object == null ? "null" : String.valueOf(object);
    }

    private static String plain(String string) {
        int n = string.indexOf(": '");
        return n >= 0 && string.endsWith("'") ? string.substring(n + 3, string.length() - 1) : string;
    }

    private static String ints(Object object) {
        if (object == null) {
            return "null";
        }
        int[] nArray = (int[])object;
        StringBuilder stringBuilder = new StringBuilder("[");
        for (int i = 0; i < nArray.length; ++i) {
            stringBuilder.append(i == 0 ? "" : ",").append(nArray[i]);
        }
        return stringBuilder.append(']').toString();
    }
}

