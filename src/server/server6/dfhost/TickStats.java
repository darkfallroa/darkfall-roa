package dfhost;

import java.util.concurrent.locks.LockSupport;















final class TickStats {
    static final boolean ENABLED = !"false".equalsIgnoreCase(System.getProperty("dfhost.tickStats", "true"));
    static final boolean FIXED = "fixed".equalsIgnoreCase(System.getProperty("dfhost.tick.pacing", "sleep"));


    private static final int FINE = 1000, COARSE = 1900, N = FINE + COARSE + 1;
    private final int[] work = new int[N], cycle = new int[N];
    private long workSum, cycleSum, workMax, cycleMax, count, late, windowStart;
    private long lastStart, deadline;
    private final long periodNanos;

    TickStats(int hz) {
        periodNanos = 1000000000L / Math.max(1, hz);
        windowStart = System.nanoTime();
    }

    long periodNanos() { return periodNanos; }

    private static int bucket(long nanos) {
        long us100 = nanos / 100000L;
        if (us100 < FINE) return (int) Math.max(0, us100);
        long ms = nanos / 1000000L;
        if (ms < 100 + COARSE) return FINE + (int) (ms - 100);
        return N - 1;
    }

    private static double bucketMs(int b) {
        if (b < FINE) return b / 10.0;
        return 100 + (b - FINE);
    }


    long startTick() {
        long now = System.nanoTime();
        if (lastStart != 0) {
            long c = now - lastStart;
            cycle[bucket(c)]++;
            cycleSum += c;
            if (c > cycleMax) cycleMax = c;
            if (c > 2 * periodNanos) late++;
        }
        lastStart = now;
        return now;
    }

    void endWork(long start) {
        long w = System.nanoTime() - start;
        work[bucket(w)]++;
        workSum += w;
        if (w > workMax) workMax = w;
        count++;
    }


    void sleepFixed(long tickStart) {
        long target = deadline == 0 ? tickStart + periodNanos : deadline + periodNanos;
        long now = System.nanoTime();
        if (target < now - periodNanos) target = now;
        deadline = target;
        long left = target - now;
        while (left > 0) {
            LockSupport.parkNanos(left);
            left = target - System.nanoTime();
        }
    }

    private static double pct(int[] h, long total, double q) {
        if (total == 0) return 0;
        long want = (long) Math.ceil(total * q), seen = 0;
        for (int i = 0; i < h.length; i++) {
            seen += h[i];
            if (seen >= want) return bucketMs(i);
        }
        return bucketMs(h.length - 1);
    }


    String reportAndReset() {
        long now = System.nanoTime();
        double secs = (now - windowStart) / 1e9;
        long cycles = 0;
        for (int v : cycle) cycles += v;
        String s = String.format("tick: %.1f Hz%s work avg %.2f p50 %.1f p99 %.1f max %.1f ms | cycle avg %.2f p99 %.1f max %.1f ms late %d",
                secs > 0 ? count / secs : 0.0, FIXED ? " (fixed)" : "",
                count == 0 ? 0.0 : workSum / 1e6 / count, pct(work, count, 0.5), pct(work, count, 0.99), workMax / 1e6,
                cycles == 0 ? 0.0 : cycleSum / 1e6 / cycles, pct(cycle, cycles, 0.99), cycleMax / 1e6, late);
        java.util.Arrays.fill(work, 0);
        java.util.Arrays.fill(cycle, 0);
        workSum = cycleSum = workMax = cycleMax = count = late = 0;
        windowStart = now;
        return s;
    }
}
