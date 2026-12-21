// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package dfhost.cluster;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;

public final class NodeLink
implements Runnable {
    private final String name;
    private final int listenPort;
    private final String connectHost;
    private final int connectPort;
    private final Listener listener;
    private final LinkedBlockingQueue<Frame> outbox = new LinkedBlockingQueue();
    static final int MAX_FRAMES = Integer.getInteger("dfhost.nodeLink.maxQueueFrames", 1000000);
    static final long MAX_BYTES = Long.getLong("dfhost.nodeLink.maxQueueBytes", 0x10000000L);
    private final AtomicLong queuedBytes = new AtomicLong();
    public volatile long framesDropped = 0L;
    private volatile int warnedLevel = 0;
    private final boolean neverDrop;
    private volatile Socket socket;
    private volatile boolean closed = false;
    public volatile long framesIn = 0L;
    public volatile long framesOut = 0L;
    public volatile long bytesIn = 0L;
    public volatile long bytesOut = 0L;

    public static NodeLink listen(String string, int n, Listener listener) {
        return new NodeLink(string, n, null, 0, listener);
    }

    public static NodeLink connect(String string, String string2, int n, Listener listener) {
        return new NodeLink(string, 0, string2, n, listener);
    }

    private NodeLink(String string, int n, String string2, int n2, Listener listener) {
        this.name = string;
        this.listenPort = n;
        this.connectHost = string2;
        this.connectPort = n2;
        this.listener = listener;
        this.neverDrop = "node103".equals(string) || "node104".equals(string);
        Thread thread = new Thread((Runnable)this, "nodelink-" + string);
        thread.setDaemon(true);
        thread.start();
    }

    public static String bindAddress() {
        String string = System.getProperty("dfhost.bindAddress", "127.0.0.1").trim();
        return string.length() == 0 || string.equals("0.0.0.0") || string.equals("*") ? null : string;
    }

    public String name() {
        return this.name;
    }

    public boolean isConnected() {
        Socket socket = this.socket;
        return socket != null && socket.isConnected() && !socket.isClosed();
    }

    public void send(Frame frame) {
        this.outbox.offer(frame);
        long l = this.queuedBytes.addAndGet(23 + frame.payload.length);
        int n = this.outbox.size();
        if (n >= 10000 || MAX_BYTES > 0L && l > MAX_BYTES || MAX_FRAMES > 0 && n > MAX_FRAMES) {
            this.bound(n, l);
        }
    }

    public int queued() {
        return this.outbox.size();
    }

    public long queuedBytes() {
        return this.queuedBytes.get();
    }

    private void bound(int n, long l) {
        Frame frame;
        int n2;
        int n3 = n >= 1000000 ? 3 : (n >= 100000 ? 2 : (n2 = n >= 10000 || MAX_BYTES > 0L && l > MAX_BYTES || MAX_FRAMES > 0 && n > MAX_FRAMES ? 1 : 0));
        if (n2 > this.warnedLevel) {
            this.warnedLevel = n2;
            this.listener.onState(this, "outbox backlog " + n + " frames / " + (l >> 20) + " MB (peer not reading?)" + (this.neverDrop ? "; DB link, never trimmed" : ""));
        }
        if (this.neverDrop) {
            return;
        }
        long l2 = 0L;
        while ((MAX_FRAMES > 0 && this.outbox.size() > MAX_FRAMES || MAX_BYTES > 0L && this.queuedBytes.get() > MAX_BYTES) && (frame = this.outbox.poll()) != null) {
            this.queuedBytes.addAndGet(-(23 + frame.payload.length));
            ++l2;
        }
        if (l2 > 0L) {
            long l3 = this.framesDropped;
            this.framesDropped = l3 + l2;
            if (l3 == 0L || l3 / 10000L != this.framesDropped / 10000L) {
                this.listener.onState(this, "outbox full: dropped " + this.framesDropped + " oldest frame(s) so far (caps " + MAX_FRAMES + " frames / " + (MAX_BYTES >> 20) + " MB, dfhost.nodeLink.maxQueue*)");
            }
        }
    }

    public void close() {
        this.closed = true;
        try {
            if (this.socket != null) {
                this.socket.close();
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    @Override
    public void run() {
        if (this.listenPort > 0) {
            this.runListener();
        } else {
            this.runConnector();
        }
    }

    private void runConnector() {
        while (!this.closed) {
            try {
                this.listener.onState(this, "connecting to " + this.connectHost + ":" + this.connectPort);
                Socket socket = new Socket(this.connectHost, this.connectPort);
                socket.setTcpNoDelay(true);
                this.socket = socket;
                this.listener.onState(this, "connected " + socket.getRemoteSocketAddress());
                this.startWriter(socket);
                this.readLoop(socket);
            }
            catch (Exception exception) {
                this.listener.onState(this, "link down: " + exception);
                this.socket = null;
                if (this.closed) continue;
                try {
                    Thread.sleep(1000L);
                }
                catch (InterruptedException interruptedException) {}
            }
        }
    }

    private void runListener() {
        ServerSocket serverSocket = null;
        while (!this.closed) {
            try {
                if (serverSocket == null) {
                    serverSocket = new ServerSocket();
                    serverSocket.bind(NodeLink.bindAddress() == null ? new InetSocketAddress(this.listenPort) : new InetSocketAddress(NodeLink.bindAddress(), this.listenPort));
                    this.listener.onState(this, "listening on " + (NodeLink.bindAddress() == null ? "*" : NodeLink.bindAddress()) + ":" + this.listenPort);
                }
                final Socket socket = serverSocket.accept();
                socket.setTcpNoDelay(true);
                Socket socket2 = this.socket;
                this.socket = socket;
                if (socket2 != null) {
                    this.listener.onState(this, "peer reconnected on " + this.listenPort + " from " + socket.getRemoteSocketAddress() + ": replacing the previous connection");
                    try {
                        socket2.close();
                    }
                    catch (IOException iOException) {
                        // empty catch block
                    }
                }
                this.listener.onState(this, "connected " + socket.getRemoteSocketAddress());
                this.startWriter(socket);
                Thread thread = new Thread(new Runnable(){

                    @Override
                    public void run() {
                        block2: {
                            try {
                                NodeLink.this.readLoop(socket);
                            }
                            catch (Exception exception) {
                                if (NodeLink.this.socket != socket) break block2;
                                NodeLink.this.socket = null;
                                NodeLink.this.listener.onState(NodeLink.this, "link down: " + exception);
                            }
                        }
                    }
                }, "nodelink-" + this.name + "-reader");
                thread.setDaemon(true);
                thread.start();
            }
            catch (Exception exception) {
                this.listener.onState(this, "listener error: " + exception);
                try {
                    if (serverSocket != null) {
                        serverSocket.close();
                    }
                }
                catch (IOException iOException) {
                    // empty catch block
                }
                serverSocket = null;
                if (this.closed) continue;
                try {
                    Thread.sleep(1000L);
                }
                catch (InterruptedException interruptedException) {}
            }
        }
        try {
            if (serverSocket != null) {
                serverSocket.close();
            }
        }
        catch (IOException iOException) {
            // empty catch block
        }
    }

    private void startWriter(final Socket socket) throws IOException {
        final DataOutputStream dataOutputStream = new DataOutputStream(new BufferedOutputStream(socket.getOutputStream(), 65536));
        Thread thread = new Thread(new Runnable(){

            @Override
            public void run() {
                block5: {
                    try {
                        while (!NodeLink.this.closed && NodeLink.this.socket == socket && !socket.isClosed()) {
                            Frame frame = (Frame)NodeLink.this.outbox.poll(50L, TimeUnit.MILLISECONDS);
                            if (frame == null) {
                                dataOutputStream.flush();
                                continue;
                            }
                            NodeLink.this.queuedBytes.addAndGet(-(23 + frame.payload.length));
                            if (NodeLink.this.warnedLevel > 0 && NodeLink.this.outbox.size() < 1000) {
                                NodeLink.this.warnedLevel = 0;
                                NodeLink.this.listener.onState(NodeLink.this, "outbox backlog cleared");
                            }
                            dataOutputStream.writeShort(frame.proxyId);
                            dataOutputStream.writeByte(frame.flags);
                            dataOutputStream.writeLong(frame.src);
                            dataOutputStream.writeLong(frame.dst);
                            dataOutputStream.writeInt(frame.payload.length);
                            dataOutputStream.write(frame.payload);
                            ++NodeLink.this.framesOut;
                            NodeLink.this.bytesOut += (long)(23 + frame.payload.length);
                            if (!NodeLink.this.outbox.isEmpty()) continue;
                            dataOutputStream.flush();
                        }
                    }
                    catch (Exception exception) {
                        if (NodeLink.this.socket != socket) break block5;
                        NodeLink.this.listener.onState(NodeLink.this, "writer stopped: " + exception);
                    }
                }
            }
        }, "nodelink-" + this.name + "-writer");
        thread.setDaemon(true);
        thread.start();
    }

    private void readLoop(Socket socket) throws IOException {
        DataInputStream dataInputStream = new DataInputStream(new BufferedInputStream(socket.getInputStream(), 65536));
        while (!this.closed && this.socket == socket) {
            int n = dataInputStream.readUnsignedShort();
            int n2 = dataInputStream.readUnsignedByte();
            long l = dataInputStream.readLong();
            long l2 = dataInputStream.readLong();
            int n3 = dataInputStream.readInt();
            if (n3 < 0 || n3 > 0x4000000) {
                throw new IOException("bad frame length " + n3);
            }
            byte[] byArray = new byte[n3];
            dataInputStream.readFully(byArray);
            ++this.framesIn;
            this.bytesIn += (long)(23 + n3);
            this.listener.onFrame(this, new Frame(n, n2, l, l2, byArray));
        }
        if (this.socket != socket) {
            throw new IOException("replaced by a newer connection");
        }
    }

    public static interface Listener {
        public void onFrame(NodeLink var1, Frame var2);

        public void onState(NodeLink var1, String var2);
    }

    public static final class Frame {
        public final int proxyId;
        public final int flags;
        public final long src;
        public final long dst;
        public final byte[] payload;

        public Frame(int n, int n2, long l, long l2, byte[] byArray) {
            this.proxyId = n;
            this.flags = n2;
            this.src = l;
            this.dst = l2;
            this.payload = byArray;
        }
    }
}

