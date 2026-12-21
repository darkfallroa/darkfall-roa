package dfhost;

import java.io.FileDescriptor;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.io.PrintStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.atomic.AtomicInteger;
















public final class AsyncLogStream extends OutputStream {
    private static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.log.async", "true"));
    private static final long DRAIN_MS = Long.getLong("dfhost.log.drainMs", 3000L);
    private static final int QUEUE_CHUNKS = Integer.getInteger("dfhost.log.queue", 16384);
    private static final List<AsyncLogStream> ALL = new ArrayList<AsyncLogStream>();
    private static boolean hookInstalled;

    private final OutputStream target;
    private final String name;
    private final LinkedBlockingQueue<byte[]> queue = new LinkedBlockingQueue<byte[]>(QUEUE_CHUNKS);
    private final Thread writer;
    private byte[] buf = new byte[512];
    private int len;
    private final AtomicInteger pending = new AtomicInteger();
    private volatile long written, chunks, waits;
    private volatile IOException lastError;

    public static boolean enabled() {
        return ENABLED;
    }


    public static PrintStream printStream(OutputStream out, String name, String encoding) throws IOException {
        if (!ENABLED) return new PrintStream(out, true, encoding);
        return new PrintStream(new AsyncLogStream(out, name), true, encoding);
    }


    public static PrintStream printStream(OutputStream out, String name) {
        if (!ENABLED) return new PrintStream(out, true);
        return new PrintStream(new AsyncLogStream(out, name), true);
    }






    public static synchronized void installStdout() {
        if (!ENABLED || "false".equalsIgnoreCase(System.getProperty("dfhost.log.asyncStdout", "true"))) return;
        if (System.out != null && System.out.getClass() == AsyncPrintStream.class) return;
        System.out.flush();
        String enc = System.getProperty("sun.stdout.encoding");
        PrintStream ps;
        try {
            ps = enc != null ? new AsyncPrintStream(new AsyncLogStream(new FileOutputStream(FileDescriptor.out), "stdout"), enc)
                    : new AsyncPrintStream(new AsyncLogStream(new FileOutputStream(FileDescriptor.out), "stdout"));
        } catch (java.io.UnsupportedEncodingException e) {
            ps = new AsyncPrintStream(new AsyncLogStream(new FileOutputStream(FileDescriptor.out), "stdout"));
        }
        System.setOut(ps);
    }


    static final class AsyncPrintStream extends PrintStream {
        AsyncPrintStream(OutputStream o) { super(o, true); }
        AsyncPrintStream(OutputStream o, String enc) throws java.io.UnsupportedEncodingException { super(o, true, enc); }
    }

    public AsyncLogStream(OutputStream target, String name) {
        this.target = new java.io.BufferedOutputStream(target, 65536);
        this.name = name;
        this.writer = new Thread("dfhost-log-" + name) {
            public void run() { writeLoop(); }
        };
        writer.setDaemon(true);
        writer.start();
        synchronized (AsyncLogStream.class) {
            ALL.add(this);
            if (!hookInstalled) {
                hookInstalled = true;
                Runtime.getRuntime().addShutdownHook(new Thread("dfhost-log-drain") {
                    public void run() { drainAll(DRAIN_MS); }
                });
            }
        }
    }



    public synchronized void write(int b) {
        if (len == buf.length) grow(1);
        buf[len++] = (byte) b;
    }

    public synchronized void write(byte[] b, int off, int n) {
        if (len + n > buf.length) grow(n);
        System.arraycopy(b, off, buf, len, n);
        len += n;
    }

    private void grow(int extra) {
        int cap = buf.length;
        while (cap < len + extra) cap *= 2;
        byte[] nb = new byte[cap];
        System.arraycopy(buf, 0, nb, 0, len);
        buf = nb;
    }


    public synchronized void flush() {
        if (len == 0) return;
        byte[] chunk = new byte[len];
        System.arraycopy(buf, 0, chunk, 0, len);
        len = 0;
        if (buf.length > 65536) buf = new byte[512];
        pending.incrementAndGet();
        if (!queue.offer(chunk)) {
            waits++;
            try {
                queue.put(chunk);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
                pending.decrementAndGet();
                writeDirect(chunk);
            }
        }
    }

    public void close() {
        flush();
        drain(DRAIN_MS);
    }

    private void writeDirect(byte[] chunk) {
        synchronized (target) {
            try { target.write(chunk); target.flush(); } catch (IOException e) { lastError = e; }
        }
    }



    private void writeLoop() {
        byte[][] batch = new byte[256][];
        while (true) {
            byte[] first;
            try {
                first = queue.take();
            } catch (InterruptedException e) {
                continue;
            }
            int n = 0;
            try {
                batch[n++] = first;
                byte[] c;
                while (n < batch.length && (c = queue.poll()) != null) batch[n++] = c;
                synchronized (target) {
                    for (int i = 0; i < n; i++) {
                        target.write(batch[i]);
                        written += batch[i].length;
                        batch[i] = null;
                    }
                    if (queue.isEmpty()) target.flush();
                }
                chunks += n;
            } catch (IOException e) {
                lastError = e;
            } catch (Throwable t) {

            } finally {
                for (int i = 0; i < n; i++) batch[i] = null;
                pending.addAndGet(-n);
            }
        }
    }


    public boolean drain(long ms) {
        flush();
        long end = System.currentTimeMillis() + ms;
        while (pending.get() > 0 && System.currentTimeMillis() < end) {
            try { Thread.sleep(2); } catch (InterruptedException e) { break; }
        }
        synchronized (target) {
            try { target.flush(); } catch (IOException ignored) { }
        }
        return pending.get() == 0;
    }

    public static void drainAll(long ms) {
        try { if (System.out != null) System.out.flush(); } catch (Throwable ignored) { }
        List<AsyncLogStream> copy;
        synchronized (AsyncLogStream.class) { copy = new ArrayList<AsyncLogStream>(ALL); }
        long end = System.currentTimeMillis() + ms;
        for (AsyncLogStream s : copy) s.drain(Math.max(1, end - System.currentTimeMillis()));
    }


    public static String report() {
        StringBuilder sb = new StringBuilder("async log:");
        synchronized (AsyncLogStream.class) {
            if (ALL.isEmpty()) return "async log: off";
            for (AsyncLogStream s : ALL) {
                sb.append(' ').append(s.name).append(' ').append(s.written / 1024).append(" KB/").append(s.chunks)
                        .append(" lines q=").append(s.queue.size()).append(" waits=").append(s.waits);
                if (s.lastError != null) sb.append(" err=").append(s.lastError);
            }
        }
        return sb.toString();
    }
}
