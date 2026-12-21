// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost;

import java.io.File;
import java.io.FileInputStream;
import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.Inet4Address;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Properties;

public final class VoiceHub
implements Runnable {
    public static final int MAX_PAYLOAD = 600;
    static final long CLIENT_TIMEOUT = 45000L;
    static final long NAME_EVERY = 10000L;
    private final SecureRandom rnd = new SecureRandom();
    private final Map<Integer, Client> clients = new HashMap<Integer, Client>();
    private volatile Map<Integer, Pos> positions = new HashMap<Integer, Pos>();
    private final Map<Long, Long> nameSent = new HashMap<Long, Long>();
    private DatagramSocket socket;
    private Thread thread;
    public volatile double range = 35.0;
    public volatile boolean enabled = true;
    public volatile int maxFps = 30;
    public final int port;
    public volatile long framesIn;
    public volatile long framesOut;
    public volatile long dropAuth;
    public volatile long dropRate;
    public volatile long dropRange;
    public volatile long hellos;
    public volatile long bytesOut;
    static int fails = 0;

    public VoiceHub(int n) {
        this.port = n;
    }

    public synchronized void start(String string) throws Exception {
        if (this.socket != null) {
            return;
        }
        InetAddress inetAddress = string == null || string.length() == 0 ? null : InetAddress.getByName(string);
        this.socket = new DatagramSocket(new InetSocketAddress(inetAddress, this.port));
        this.socket.setReceiveBufferSize(262144);
        this.socket.setSendBufferSize(262144);
        this.thread = new Thread((Runnable)this, "dfhost-voice-" + this.port);
        this.thread.setDaemon(true);
        this.thread.start();
    }

    public synchronized void stop() {
        if (this.socket != null) {
            this.socket.close();
        }
        this.socket = null;
    }

    public int localPort() {
        DatagramSocket datagramSocket = this.socket;
        return datagramSocket == null ? -1 : datagramSocket.getLocalPort();
    }

    public static int defaultPort() {
        String string = System.getProperty("dfhost.voice.port");
        if (string != null) {
            try {
                return Integer.parseInt(string.trim());
            }
            catch (NumberFormatException numberFormatException) {
                // empty catch block
            }
        }
        int n = 0;
        String string2 = System.getProperty("dfhost.stackId", "");
        if (string2.startsWith("dfi")) {
            int n2 = string2.indexOf(58);
            try {
                n = Integer.parseInt(string2.substring(3, n2 < 0 ? string2.length() : n2));
            }
            catch (Exception exception) {
                n = 0;
            }
        }
        return 21050 + n;
    }

    public static String publicHost() {
        String string = System.getProperty("dfhost.voice.publicHost");
        if (string != null && string.trim().length() > 0) {
            return string.trim();
        }
        try {
            Enumeration<NetworkInterface> enumeration = NetworkInterface.getNetworkInterfaces();
            while (enumeration != null && enumeration.hasMoreElements()) {
                NetworkInterface networkInterface = enumeration.nextElement();
                if (!networkInterface.isUp() || networkInterface.isLoopback()) continue;
                Enumeration<InetAddress> enumeration2 = networkInterface.getInetAddresses();
                while (enumeration2.hasMoreElements()) {
                    InetAddress inetAddress = enumeration2.nextElement();
                    if (!(inetAddress instanceof Inet4Address) || inetAddress.isLoopbackAddress() || inetAddress.isLinkLocalAddress()) continue;
                    return inetAddress.getHostAddress();
                }
            }
        }
        catch (Throwable throwable) {
            // empty catch block
        }
        return "-";
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void readConfig(File file) {
        double d = Double.parseDouble(System.getProperty("dfhost.voice.range", "35"));
        boolean bl = !"false".equalsIgnoreCase(System.getProperty("dfhost.voice", "true"));
        int n = Integer.parseInt(System.getProperty("dfhost.voice.maxFps", "30"));
        if (file != null && file.isFile()) {
            Properties properties = new Properties();
            try {
                FileInputStream fileInputStream = new FileInputStream(file);
                try {
                    properties.load(fileInputStream);
                }
                finally {
                    fileInputStream.close();
                }
                d = Double.parseDouble(properties.getProperty("range", String.valueOf(d)).trim());
                bl = !"false".equalsIgnoreCase(properties.getProperty("enabled", String.valueOf(bl)).trim());
                n = Integer.parseInt(properties.getProperty("maxFps", String.valueOf(n)).trim());
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        this.range = Math.max(2.0, Math.min(200.0, d));
        this.enabled = bl;
        this.maxFps = Math.max(5, Math.min(100, n));
    }

    public synchronized long issue(int n) {
        Client client = this.clients.get(n);
        if (client == null) {
            long l;
            while ((l = this.rnd.nextLong()) == 0L) {
            }
            client = new Client(n, l);
            this.clients.put(n, client);
        }
        return client.token;
    }

    public synchronized boolean hasToken(int n) {
        return this.clients.containsKey(n);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public void positions(List<Pos> list) {
        HashMap<Integer, Pos> hashMap = new HashMap<Integer, Pos>();
        for (Pos object : list) {
            hashMap.put(object.m, object);
        }
        this.positions = hashMap;
        VoiceHub voiceHub = this;
        synchronized (voiceHub) {
            Iterator<Integer> iterator = this.clients.keySet().iterator();
            while (iterator.hasNext()) {
                if (hashMap.containsKey(iterator.next())) continue;
                iterator.remove();
            }
            if (this.nameSent.size() > 20000) {
                this.nameSent.clear();
            }
        }
    }

    public synchronized void forget(int n) {
        this.clients.remove(n);
    }

    public synchronized int connected() {
        int n = 0;
        for (Client client : this.clients.values()) {
            if (client.addr == null) continue;
            ++n;
        }
        return n;
    }

    public synchronized int issued() {
        return this.clients.size();
    }

    @Override
    public void run() {
        byte[] byArray = new byte[2048];
        DatagramPacket datagramPacket = new DatagramPacket(byArray, byArray.length);
        DatagramSocket datagramSocket;
        while ((datagramSocket = this.socket) != null && !datagramSocket.isClosed()) {
            try {
                datagramPacket.setLength(byArray.length);
                datagramSocket.receive(datagramPacket);
                this.packet(datagramSocket, byArray, datagramPacket.getLength(), datagramPacket.getSocketAddress());
                continue;
            }
            catch (SocketException socketException) {
                if (this.socket != null && !datagramSocket.isClosed()) continue;
                return;
            }
            catch (Throwable throwable) {
                continue;
            }
            break;
        }
        return;
    }

    static int i32(byte[] byArray, int n) {
        return (byArray[n] & 0xFF) << 24 | (byArray[n + 1] & 0xFF) << 16 | (byArray[n + 2] & 0xFF) << 8 | byArray[n + 3] & 0xFF;
    }

    static long i64(byte[] byArray, int n) {
        return (long)VoiceHub.i32(byArray, n) << 32 | (long)VoiceHub.i32(byArray, n + 4) & 0xFFFFFFFFL;
    }

    static void put32(byte[] byArray, int n, int n2) {
        byArray[n] = (byte)(n2 >>> 24);
        byArray[n + 1] = (byte)(n2 >>> 16);
        byArray[n + 2] = (byte)(n2 >>> 8);
        byArray[n + 3] = (byte)n2;
    }

    static void put16(byte[] byArray, int n, int n2) {
        byArray[n] = (byte)(n2 >>> 8);
        byArray[n + 1] = (byte)n2;
    }

    private Client auth(byte[] byArray, int n) {
        int n2 = VoiceHub.i32(byArray, n);
        long l = VoiceHub.i64(byArray, n + 4);
        Client client = this.clients.get(n2);
        return client != null && client.token == l ? client : null;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - void declaration
     */
    void packet(DatagramSocket datagramSocket, byte[] byArray, int n, SocketAddress socketAddress) throws Exception {
        Client client;
        if (n < 1) {
            return;
        }
        long l = System.currentTimeMillis();
        byte by = byArray[0];
        if (by == 72) {
            Client client2;
            if (n < 14) {
                return;
            }
            Object object2 = this;
            synchronized (object2) {
                client2 = this.auth(byArray, 2);
                if (client2 == null) {
                    ++this.dropAuth;
                    return;
                }
                client2.addr = socketAddress;
                client2.lastHeard = l;
                client2.listening = true;
            }
            ++this.hellos;
            object2 = new byte[7];
            object2[0] = 87;
            VoiceHub.put32((byte[])object2, 1, client2.m);
            VoiceHub.put16((byte[])object2, 5, (int)Math.round(this.range * 10.0));
            datagramSocket.send(new DatagramPacket((byte[])object2, ((Object)object2).length, socketAddress));
            return;
        }
        if (by == 66) {
            if (n < 13) {
                return;
            }
            VoiceHub voiceHub = this;
            synchronized (voiceHub) {
                Client client3 = this.auth(byArray, 1);
                if (client3 == null) {
                    ++this.dropAuth;
                    return;
                }
                client3.listening = false;
                client3.lastHeard = l;
            }
            return;
        }
        if (by != 86 || n < 16 || n - 16 > 600) {
            return;
        }
        ++this.framesIn;
        if (!this.enabled) {
            return;
        }
        ArrayList<Client> arrayList = new ArrayList<Client>();
        Map<Integer, Pos> map2 = this.positions;
        Object object3 = this;
        synchronized (object3) {
            client = this.auth(byArray, 1);
            if (client == null || client.addr == null || !client.addr.equals(socketAddress)) {
                ++this.dropAuth;
                return;
            }
            client.lastHeard = l;
            client.bucket = Math.min(10.0, client.bucket + (double)((l - client.bucketAt) * (long)this.maxFps) / 1000.0);
            client.bucketAt = l;
            if (client.bucket < 1.0) {
                ++this.dropRate;
                return;
            }
            client.bucket -= 1.0;
            for (Client object4 : this.clients.values()) {
                if (object4 == client || object4.addr == null || !object4.listening) continue;
                if (l - object4.lastHeard > 45000L) {
                    object4.addr = null;
                    continue;
                }
                arrayList.add(object4);
            }
        }
        object3 = map2.get(client.m);
        if (object3 == null) {
            ++this.dropRange;
            return;
        }
        int n2 = n - 16;
        Object var13_20 = null;
        double d = this.range;
        for (Client client2 : arrayList) {
            void var13_21;
            Pos pos = map2.get(client2.m);
            if (pos == null) continue;
            double d2 = ((Pos)object3).x - pos.x;
            double d3 = ((Pos)object3).y - pos.y;
            double d4 = ((Pos)object3).z - pos.z;
            double d5 = Math.sqrt(d2 * d2 + d3 * d3 + d4 * d4);
            if (d5 > d) {
                ++this.dropRange;
                continue;
            }
            if (var13_21 == null) {
                byte[] byArray2 = new byte[13 + n2];
                byArray2[0] = 118;
                VoiceHub.put32(byArray2, 1, client.m);
                System.arraycopy(byArray, 13, byArray2, 5, 3);
                System.arraycopy(byArray, 16, byArray2, 13, n2);
            }
            var13_21[8] = (byte)VoiceHub.gain(d5, d);
            VoiceHub.put16((byte[])var13_21, 9, VoiceHub.clamp16(Math.round(d2 * 10.0)));
            VoiceHub.put16((byte[])var13_21, 11, VoiceHub.clamp16(Math.round(d4 * 10.0)));
            this.name(datagramSocket, client2, (Pos)object3, l);
            datagramSocket.send(new DatagramPacket((byte[])var13_21, ((void)var13_21).length, client2.addr));
            ++this.framesOut;
            this.bytesOut += (long)((void)var13_21).length;
        }
    }

    static int clamp16(long l) {
        return (int)Math.max(-32768L, Math.min(32767L, l));
    }

    public static int gain(double d, double d2) {
        if (d <= 3.0) {
            return 255;
        }
        if (d >= d2) {
            return 0;
        }
        double d3 = 1.0 - (d - 3.0) / Math.max(0.1, d2 - 3.0);
        return (int)Math.round(255.0 * Math.max(0.08, d3));
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private void name(DatagramSocket datagramSocket, Client client, Pos pos, long l) throws Exception {
        Long l2 = (long)client.m << 32 | (long)pos.m & 0xFFFFFFFFL;
        Object object = this;
        synchronized (object) {
            Long l3 = this.nameSent.get(l2);
            if (l3 != null && l - l3 < 10000L) {
                return;
            }
            this.nameSent.put(l2, l);
        }
        object = (pos.name == null ? "" : pos.name).getBytes("UTF-8");
        int n = Math.min(((Object)object).length, 120);
        byte[] byArray = new byte[6 + n];
        byArray[0] = 110;
        VoiceHub.put32(byArray, 1, pos.m);
        byArray[5] = (byte)n;
        System.arraycopy(object, 0, byArray, 6, n);
        datagramSocket.send(new DatagramPacket(byArray, byArray.length, client.addr));
    }

    public String report() {
        return "voice: port=" + this.localPort() + " range=" + this.range + " on=" + this.enabled + " issued=" + this.issued() + " connected=" + this.connected() + " in=" + this.framesIn + " out=" + this.framesOut + " outKB=" + this.bytesOut / 1024L + " hellos=" + this.hellos + " dropAuth=" + this.dropAuth + " dropRate=" + this.dropRate + " dropRange=" + this.dropRange;
    }

    static void check(String string, boolean bl) {
        System.out.println((bl ? "PASS " : "FAIL ") + string);
        if (!bl) {
            ++fails;
        }
    }

    public static void main(String[] stringArray) throws Exception {
        int n;
        TestClient[] testClientArray;
        VoiceHub voiceHub = new VoiceHub(0 + (stringArray.length > 0 ? Integer.parseInt(stringArray[0]) : 39050));
        voiceHub.start("127.0.0.1");
        int n2 = voiceHub.localPort();
        ArrayList<Pos> arrayList = new ArrayList<Pos>();
        arrayList.add(new Pos(1, "Ann Alpha", 0.0f, 0.0f, 0.0f));
        arrayList.add(new Pos(2, "Bob Beta", 10.0f, 0.0f, 0.0f));
        arrayList.add(new Pos(3, "Cid Gamma", 200.0f, 0.0f, 0.0f));
        arrayList.add(new Pos(4, "Dan Delta", 0.0f, 0.0f, 34.0f));
        voiceHub.positions(arrayList);
        TestClient testClient = new TestClient("127.0.0.1", n2, 1, voiceHub.issue(1));
        TestClient testClient2 = new TestClient("127.0.0.1", n2, 2, voiceHub.issue(2));
        TestClient testClient3 = new TestClient("127.0.0.1", n2, 3, voiceHub.issue(3));
        TestClient testClient4 = new TestClient("127.0.0.1", n2, 4, voiceHub.issue(4));
        for (TestClient testClient5 : testClientArray = new TestClient[]{testClient, testClient2, testClient3, testClient4}) {
            testClient5.hello();
        }
        for (TestClient testClient5 : testClientArray) {
            testClient5.drain(100L);
        }
        TestClient[] testClientArray2 = testClientArray;
        int n3 = testClientArray2.length;
        for (int i = 0; i < n3; ++i) {
            TestClient testClient5;
            testClient5 = testClientArray2[i];
            VoiceHub.check("hello answered (W) for M=" + testClient5.m, testClient5.count('W') == 1);
        }
        byte[] byArray = new byte[163];
        for (n3 = 0; n3 < 5; ++n3) {
            testClient.frame(n3, byArray);
            Thread.sleep(40L);
        }
        for (TestClient testClient6 : testClientArray) {
            testClient6.drain(150L);
        }
        VoiceHub.check("Bob (10 m) hears Ann: " + Arrays.toString(testClient2.heard(1)), testClient2.heard(1)[0] == 5 && testClient2.heard(1)[1] > 100 && testClient2.heard(1)[1] < 255);
        VoiceHub.check("Bob's frames say Ann is 10 m to his -x (dx=-100 dm)", testClient2.heard(1)[2] == -100);
        VoiceHub.check("Bob got Ann's name: " + testClient2.nameOf(1), "Ann Alpha".equals(testClient2.nameOf(1)));
        VoiceHub.check("Dan (34 m) hears Ann faintly: " + Arrays.toString(testClient4.heard(1)), testClient4.heard(1)[0] == 5 && testClient4.heard(1)[1] < 40);
        VoiceHub.check("Cid (200 m) hears nothing", testClient3.heard(1)[0] == 0 && testClient3.count('v') == 0 && testClient3.count('n') == 0);
        VoiceHub.check("Ann does not hear herself", testClient.count('v') == 0);
        for (TestClient testClient6 : testClientArray) {
            testClient6.got.clear();
        }
        testClient3.frameAs(1, testClient.token, 9, byArray);
        testClient3.frameAs(1, 12345L, 9, byArray);
        TestClient testClient7 = new TestClient("127.0.0.1", n2, 9, 777L);
        testClient7.hello();
        testClient7.frame(1, byArray);
        for (TestClient testClient8 : testClientArray) {
            testClient8.drain(150L);
        }
        testClient7.drain(100L);
        VoiceHub.check("forged / unauthenticated frames reach nobody (dropAuth=" + voiceHub.dropAuth + ")", testClient2.count('v') == 0 && testClient4.count('v') == 0 && voiceHub.dropAuth >= 4L);
        VoiceHub.check("a stranger's hello is not answered", testClient7.count('W') == 0);
        arrayList.set(2, new Pos(3, "Cid Gamma", 5.0f, 0.0f, 5.0f));
        voiceHub.positions(arrayList);
        testClient.frame(10, byArray);
        TestClient[] testClientArray3 = testClientArray;
        int n4 = testClientArray3.length;
        for (n = 0; n < n4; ++n) {
            TestClient testClient8;
            testClient8 = testClientArray3[n];
            testClient8.drain(120L);
        }
        VoiceHub.check("Cid next to Ann now hears her", testClient3.heard(1)[0] == 1);
        testClient2.bye();
        testClient2.drain(50L);
        testClient2.got.clear();
        testClient.frame(11, byArray);
        testClient2.drain(120L);
        VoiceHub.check("Bob switched voice off: nothing forwarded to him", testClient2.count('v') == 0);
        arrayList.remove(1);
        voiceHub.positions(arrayList);
        testClient2.got.clear();
        testClient2.frame(1, byArray);
        testClient.drain(120L);
        VoiceHub.check("Bob logged out: his token is dead", testClient.heard(2)[0] == 0);
        testClient.got.clear();
        testClient3.got.clear();
        long l = voiceHub.dropRate;
        for (n = 0; n < 60; ++n) {
            testClient.frame(100 + n, byArray);
        }
        testClient3.drain(200L);
        VoiceHub.check("flood of 60 frames at once is cut to the burst (" + testClient3.heard(1)[0] + " forwarded, dropRate +" + (voiceHub.dropRate - l) + ")", testClient3.heard(1)[0] <= 12 && voiceHub.dropRate > l);
        VoiceHub.check("gain curve: 3 m 255, 34 m low, 35 m 0", VoiceHub.gain(3.0, 35.0) == 255 && VoiceHub.gain(34.0, 35.0) < 40 && VoiceHub.gain(35.0, 35.0) == 0);
        System.out.println(voiceHub.report());
        voiceHub.stop();
        for (TestClient testClient9 : testClientArray) {
            testClient9.close();
        }
        testClient7.close();
        System.out.println(fails == 0 ? "ALL PASS" : fails + " FAILED");
        System.exit(fails == 0 ? 0 : 1);
    }

    public static final class TestClient {
        public final DatagramSocket s;
        public final int m;
        public long token;
        final InetSocketAddress server;
        public final List<byte[]> got = new ArrayList<byte[]>();

        public TestClient(String string, int n, int n2, long l) throws Exception {
            this.s = new DatagramSocket();
            this.s.setSoTimeout(50);
            this.m = n2;
            this.token = l;
            this.server = new InetSocketAddress(string, n);
        }

        public void hello() throws Exception {
            byte[] byArray = new byte[14];
            byArray[0] = 72;
            byArray[1] = 1;
            VoiceHub.put32(byArray, 2, this.m);
            VoiceHub.put32(byArray, 6, (int)(this.token >>> 32));
            VoiceHub.put32(byArray, 10, (int)this.token);
            this.s.send(new DatagramPacket(byArray, byArray.length, this.server));
        }

        public void bye() throws Exception {
            byte[] byArray = new byte[13];
            byArray[0] = 66;
            VoiceHub.put32(byArray, 1, this.m);
            VoiceHub.put32(byArray, 5, (int)(this.token >>> 32));
            VoiceHub.put32(byArray, 9, (int)this.token);
            this.s.send(new DatagramPacket(byArray, byArray.length, this.server));
        }

        public void frame(int n, byte[] byArray) throws Exception {
            this.frameAs(this.m, this.token, n, byArray);
        }

        public void frameAs(int n, long l, int n2, byte[] byArray) throws Exception {
            byte[] byArray2 = new byte[16 + byArray.length];
            byArray2[0] = 86;
            VoiceHub.put32(byArray2, 1, n);
            VoiceHub.put32(byArray2, 5, (int)(l >>> 32));
            VoiceHub.put32(byArray2, 9, (int)l);
            VoiceHub.put16(byArray2, 13, n2);
            byArray2[15] = 0;
            System.arraycopy(byArray, 0, byArray2, 16, byArray.length);
            this.s.send(new DatagramPacket(byArray2, byArray2.length, this.server));
        }

        public void drain(long l) throws Exception {
            long l2 = System.currentTimeMillis() + l;
            byte[] byArray = new byte[2048];
            while (System.currentTimeMillis() < l2) {
                DatagramPacket datagramPacket = new DatagramPacket(byArray, byArray.length);
                try {
                    this.s.receive(datagramPacket);
                }
                catch (SocketTimeoutException socketTimeoutException) {
                    continue;
                }
                byte[] byArray2 = new byte[datagramPacket.getLength()];
                System.arraycopy(byArray, 0, byArray2, 0, byArray2.length);
                this.got.add(byArray2);
            }
        }

        public int count(char c) {
            int n = 0;
            for (byte[] byArray : this.got) {
                if (byArray.length <= 0 || byArray[0] != c) continue;
                ++n;
            }
            return n;
        }

        public int[] heard(int n) {
            int n2 = 0;
            int n3 = -1;
            int n4 = 0;
            for (byte[] byArray : this.got) {
                if (byArray.length < 13 || byArray[0] != 118 || VoiceHub.i32(byArray, 1) != n) continue;
                ++n2;
                n3 = byArray[8] & 0xFF;
                n4 = (short)((byArray[9] & 0xFF) << 8 | byArray[10] & 0xFF);
            }
            return new int[]{n2, n3, n4};
        }

        public String nameOf(int n) throws Exception {
            for (byte[] byArray : this.got) {
                if (byArray.length < 6 || byArray[0] != 110 || VoiceHub.i32(byArray, 1) != n) continue;
                return new String(byArray, 6, byArray[5] & 0xFF, "UTF-8");
            }
            return null;
        }

        public void close() {
            this.s.close();
        }
    }

    static final class Client {
        final int m;
        final long token;
        SocketAddress addr;
        long lastHeard;
        boolean listening = true;
        double bucket = 10.0;
        long bucketAt;

        Client(int n, long l) {
            this.m = n;
            this.token = l;
        }
    }

    public static final class Pos {
        public final int m;
        public final String name;
        public final float x;
        public final float y;
        public final float z;

        public Pos(int n, String string, float f, float f2, float f3) {
            this.m = n;
            this.name = string;
            this.x = f;
            this.y = f2;
            this.z = f3;
        }
    }
}

