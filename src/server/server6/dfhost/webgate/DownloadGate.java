package dfhost.webgate;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.io.RandomAccessFile;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicLong;

import com.sun.net.httpserver.HttpExchange;

import dfhost.frontend.AccountStore;






















final class DownloadGate {

    static final int CHUNK = 64 * 1024;

    final int maxTotal, maxPerIp;
    final long stallMillis;
    private final Map<String, Integer> perIp = new HashMap<String, Integer>();
    private final List<Ticket> active = new ArrayList<Ticket>();
    private int total;
    final AtomicLong served = new AtomicLong(), busyTotal = new AtomicLong(), busyIp = new AtomicLong(),
            aborted = new AtomicLong(), stalled = new AtomicLong(), bytes = new AtomicLong();
    private final AccountStore.Log log;

    DownloadGate(int maxTotal, int maxPerIp, int stallSeconds, AccountStore.Log log) {
        this.maxTotal = Math.max(1, maxTotal);
        this.maxPerIp = Math.max(1, Math.min(maxPerIp, this.maxTotal));
        this.stallMillis = Math.max(10, stallSeconds) * 1000L;
        this.log = log;
        Thread t = new Thread(new Runnable() {
            public void run() {
                sweep();
            }
        }, "download-sweeper");
        t.setDaemon(true);
        t.start();
    }


    final class Ticket {
        final String ip;
        final HttpExchange x;
        volatile long last = System.currentTimeMillis();
        volatile boolean done;

        Ticket(String ip, HttpExchange x) {
            this.ip = ip;
            this.x = x;
        }

        void release() {
            synchronized (DownloadGate.this) {
                if (done) {
                    return;
                }
                done = true;
                total--;
                Integer n = perIp.get(ip);
                if (n == null || n <= 1) {
                    perIp.remove(ip);
                } else {
                    perIp.put(ip, n - 1);
                }
                active.remove(this);
            }
        }
    }


    synchronized Ticket acquire(String ip, HttpExchange x) {
        if (total >= maxTotal) {
            busyTotal.incrementAndGet();
            return null;
        }
        Integer n = perIp.get(ip);
        if (n != null && n >= maxPerIp) {
            busyIp.incrementAndGet();
            return null;
        }
        total++;
        perIp.put(ip, n == null ? 1 : n + 1);
        Ticket t = new Ticket(ip, x);
        active.add(t);
        return t;
    }

    synchronized int running() {
        return total;
    }

    synchronized int clients() {
        return perIp.size();
    }

    String report() {
        return "downloads: running=" + running() + "/" + maxTotal + " clients=" + clients() + " perIp=" + maxPerIp + " served="
                + served + " busyTotal=" + busyTotal + " busyIp=" + busyIp + " aborted=" + aborted + " stalled=" + stalled
                + " MB=" + (bytes.get() >> 20);
    }


    static void busy(HttpExchange x) throws IOException {
        byte[] b = "busy, retry".getBytes("UTF-8");
        x.getResponseHeaders().set("Retry-After", "3");
        x.getResponseHeaders().set("Content-Type", "text/plain; charset=utf-8");
        x.sendResponseHeaders(503, b.length);
        OutputStream o = x.getResponseBody();
        o.write(b);
        o.close();
    }





    boolean stream(HttpExchange x, File f, long start, long len, Ticket t) {
        OutputStream out = x.getResponseBody();
        RandomAccessFile raf = null;
        boolean ok = false;
        try {
            raf = new RandomAccessFile(f, "r");
            raf.seek(start);
            byte[] buf = new byte[CHUNK];
            long left = len;
            while (left > 0) {
                int n = raf.read(buf, 0, (int) Math.min(buf.length, left));
                if (n < 0) {
                    break;
                }
                out.write(buf, 0, n);
                left -= n;
                bytes.addAndGet(n);
                if (t != null) {
                    t.last = System.currentTimeMillis();
                }
            }
            ok = left == 0;
            if (ok) {
                out.close();
                served.incrementAndGet();
            }
        } catch (IOException e) {
            ok = false;
        } finally {
            if (raf != null) {
                try {
                    raf.close();
                } catch (IOException e) {

                }
            }
        }
        if (!ok) {
            aborted.incrementAndGet();
            abort(x);
        }
        return ok;
    }

    private void sweep() {
        while (true) {
            try {
                Thread.sleep(Math.min(15000L, stallMillis / 2));
            } catch (InterruptedException e) {
                return;
            }
            long now = System.currentTimeMillis();
            List<Ticket> stuck = new ArrayList<Ticket>();
            synchronized (this) {
                for (Ticket t : active) {
                    if (!t.done && now - t.last > stallMillis) {
                        stuck.add(t);
                    }
                }
            }
            for (Ticket t : stuck) {
                stalled.incrementAndGet();
                if (log != null) {
                    log.log("downloads: " + t.ip + " moved no byte for " + ((now - t.last) / 1000) + " s - connection closed");
                }
                abort(t.x);
            }
        }
    }



    private static volatile boolean reflectionBroken;






    static void abort(HttpExchange x) {
        Object impl = field(x, "impl");
        Object conn = impl == null ? null : field(impl, "connection");
        Object server = null;
        if (impl != null) {
            try {
                Method m = impl.getClass().getDeclaredMethod("getServerImpl");
                m.setAccessible(true);
                server = m.invoke(impl);
            } catch (Throwable e) {
                server = null;
            }
        }
        boolean done = false;
        if (server != null && conn != null && !reflectionBroken) {
            try {
                Method cc = server.getClass().getDeclaredMethod("closeConnection", conn.getClass());
                cc.setAccessible(true);
                cc.invoke(server, conn);
                done = true;
            } catch (Throwable e) {
                reflectionBroken = true;
            }
        }
        if (!done) {
            try {
                if (conn != null) {
                    Method c = conn.getClass().getDeclaredMethod("close");
                    c.setAccessible(true);
                    c.invoke(conn);
                }
            } catch (Throwable e) {

            }
            try {
                x.close();
            } catch (Throwable e) {

            }
        }
    }

    static Object field(Object o, String name) {
        for (Class<?> c = o.getClass(); c != null; c = c.getSuperclass()) {
            try {
                Field f = c.getDeclaredField(name);
                f.setAccessible(true);
                return f.get(o);
            } catch (NoSuchFieldException e) {

            } catch (Throwable e) {
                return null;
            }
        }
        return null;
    }


    static int trackedConnections(Object httpServer) {
        Object srv = field(httpServer, "server");
        Object all = srv == null ? null : field(srv, "allConnections");
        return all instanceof java.util.Collection ? ((java.util.Collection<?>) all).size() : -1;
    }
}
