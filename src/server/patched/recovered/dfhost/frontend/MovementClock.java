package dfhost.frontend;

import dfhost.frontend.PlayerPlaybackClock;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

final class MovementClock {
    private final int receiverStepOffset;
    private final boolean rejectStale;
    private int clientStep;
    private long clientNs;
    private boolean known;
    private long npcNs;
    private int npcAnchor = -1;
    private int observations;
    private int rebases;
    private int snapshots;
    private int stale;
    private final Map<Long, Stream> streams = new HashMap<Long, Stream>();
    private final PlayerPlaybackClock playerPlayback = new PlayerPlaybackClock();
    private final PlayerPlaybackClock mobPlayback = new PlayerPlaybackClock();
    private final int[] flightOffsets = new int[7];
    private int flightOffsetCount;
    private int flightOffsetNext;
    private long flightOffsetTime;

    MovementClock() {
        this(Boolean.getBoolean("dfhost.movementClock.normalizeReceiverStep"), Integer.getInteger("dfhost.movementClock.receiverStepOffset", "roa64".equals(System.getProperty("dfhost.clientProfile")) ? 0 : 100), Boolean.getBoolean("dfhost.movementClock.rejectStale"));
    }

    MovementClock(boolean bl, int n) {
        this(bl, n, false);
    }

    MovementClock(boolean bl, int n, boolean bl2) {
        if (bl && (n < 0 || n > 4096)) {
            throw new IllegalArgumentException("receiver sensor offset");
        }
        this.receiverStepOffset = bl ? n : 0;
        this.rejectStale = bl2;
    }

    private int npcTime(int n, long l) {
        long l2;
        int n2;
        if (this.npcAnchor >= 0 && n < (n2 = this.npcAnchor + (int)((l2 = Math.max(0L, l - this.npcNs)) * 3L / 160000000L))) {
            return n2;
        }
        this.npcNs = l;
        this.npcAnchor = n;
        return n;
    }

    synchronized void observe(int n, long l) {
        if (n < 0) {
            return;
        }
        n = Math.max(0, n - this.receiverStepOffset);
        if (this.known && n <= this.clientStep) {
            return;
        }
        this.clientStep = n;
        this.clientNs = l;
        this.known = true;
        ++this.observations;
    }

    private int estimate(long l) {
        return this.known ? this.clientStep + (int)(Math.max(0L, l - this.clientNs) / 40000000L) : 0;
    }

    synchronized int snapshot(long l, long l2) {
        this.streams.remove(l);
        ++this.snapshots;
        return Math.max(0, this.estimate(l2) - 2);
    }

    synchronized void trackPlayer(long l) {
        this.playerPlayback.track(l);
    }

    synchronized boolean tracksPlayer(long l) {
        return this.playerPlayback.tracks(l);
    }

    synchronized void trackMob(long l) {
        this.mobPlayback.track(l);
    }

    synchronized boolean tracksMob(long l) {
        return this.mobPlayback.tracks(l);
    }

    synchronized int mobSnapshot(long l, long l2, int n, long l3) {
        if ((this.known || n >= 0) && this.mobPlayback.tracks(l)) {
            return this.mobPlayback.snapshot(l, this.known ? this.clientStep : n, this.known ? this.clientNs : l2, l2, this.known ? l3 : l3 / 2L);
        }
        return this.snapshot(l, l2);
    }

    synchronized int mobLive(long l, int n, long l2, int n2, long l3) {
        if ((this.known || n2 >= 0) && this.mobPlayback.tracks(l)) {
            return this.mobPlayback.live(l, n, this.known ? this.clientStep : n2, this.known ? this.clientNs : l2, l2, this.known ? l3 : l3 / 2L);
        }
        return this.live(l, n, l2, n2);
    }

    synchronized void notePlayerFlightOffset(int n, long l, long l2) {
        long l3;
        if (n < 0 || l < 0L || this.flightOffsetCount != 0 && l2 - this.flightOffsetTime < 30000000L) {
            return;
        }
        if (l2 - this.flightOffsetTime > 200000000L) {
            this.flightOffsetNext = 0;
            this.flightOffsetCount = 0;
        }
        if ((l3 = (long)n * 40L - l) < -80L || l3 > 720L) {
            return;
        }
        this.flightOffsets[this.flightOffsetNext] = (int)l3;
        this.flightOffsetNext = (this.flightOffsetNext + 1) % this.flightOffsets.length;
        this.flightOffsetCount = Math.min(this.flightOffsetCount + 1, this.flightOffsets.length);
        this.flightOffsetTime = l2;
    }

    synchronized int playerFlightOffset(long l) {
        if (this.flightOffsetCount < 3 || l - this.flightOffsetTime > 200000000L) {
            return 0;
        }
        int[] nArray = Arrays.copyOf(this.flightOffsets, this.flightOffsetCount);
        Arrays.sort(nArray);
        return Math.max(0, nArray[nArray.length / 2]);
    }

    synchronized int snapshot(long l, long l2, int n, long l3) {
        if ((this.known || n >= 0) && this.playerPlayback.tracks(l)) {
            return this.playerPlayback.snapshot(l, this.known ? this.clientStep : n, this.known ? this.clientNs : l2, l2, this.known ? l3 : l3 / 2L);
        }
        return this.snapshot(l, l2);
    }

    synchronized int live(long l, int n, long l2, int n2, long l3) {
        if ((this.known || n2 >= 0) && this.playerPlayback.tracks(l)) {
            return this.playerPlayback.live(l, n, this.known ? this.clientStep : n2, this.known ? this.clientNs : l2, l2, this.known ? l3 : l3 / 2L);
        }
        return this.live(l, n, l2, n2);
    }

    synchronized int live(long l, int n, long l2) {
        return this.live(l, n, l2, -1);
    }

    synchronized int live(long l, int n, long l2, int n2) {
        int n3;
        if (!this.known && n2 < 0) {
            return 0;
        }
        int n4 = n3 = this.known ? this.estimate(l2) : Math.max(0, n2 - 6);
        if (n2 >= 0) {
            n3 = this.npcTime(n3, l2);
        }
        Stream stream = this.streams.get(l);
        if (this.rejectStale && stream != null && n < stream.last) {
            ++this.stale;
            return -1;
        }
        if (stream == null || n < stream.last || this.known && stream.provisional) {
            Stream stream2 = stream;
            stream = new Stream();
            stream.source = n;
            stream.target = Math.max(0, n3 - 2);
            boolean bl = stream.provisional = !this.known;
            if (stream2 != null) {
                stream.lastMapped = stream2.lastMapped;
            }
            this.streams.put(l, stream);
        }
        int n5 = stream.last;
        stream.last = n;
        int n6 = stream.target + n - stream.source;
        if (n6 > n3 || n6 < n3 - 10) {
            ++this.rebases;
            stream.source = n;
            n6 = stream.target = Math.max(0, n3 - 2);
        }
        if (n != n5 && stream.lastMapped >= 0 && n6 <= stream.lastMapped && stream.lastMapped + 1 <= n3) {
            n6 = stream.lastMapped + 1;
        }
        if (stream.lastMapped >= 0 && n6 < stream.lastMapped) {
            n6 = stream.lastMapped;
        }
        stream.lastMapped = n6;
        return n6;
    }

    synchronized void remove(long l) {
        this.streams.remove(l);
        this.playerPlayback.remove(l);
        this.mobPlayback.remove(l);
    }

    synchronized String diagnostic(long l) {
        return "receiver=" + this.estimate(l) + " observations=" + this.observations + " streams=" + this.streams.size() + " rebases=" + this.rebases + " snapshots=" + this.snapshots + " stale=" + this.stale;
    }

    private static final class Stream {
        int source;
        int target;
        int last;
        int lastMapped = -1;
        boolean provisional;

        private Stream() {
        }
    }
}
