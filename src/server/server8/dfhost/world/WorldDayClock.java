package dfhost.world;

import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;


public final class WorldDayClock {
    private static final String CONFIG = System.getProperty("dfhost.worldClock.file");
    private static final Path FILE = CONFIG == null ? null : Paths.get(CONFIG);
    public static final int DAY = 86400, RATE = 8;
    private static long nextCheck;
    private static volatile Anchor anchor;

    private WorldDayClock() { }

    public static final class Anchor {
        public final long epoch;
        public final int seconds;
        Anchor(long epoch, int seconds) { this.epoch = epoch; this.seconds = seconds; }
        public int at(long now) {
            return (int)((seconds + Math.max(0L, now-epoch)*RATE/1000L)%DAY);
        }
    }

    public static synchronized Anchor snapshot() {
        if (FILE == null) return null;
        long now = System.nanoTime();
        if (nextCheck != 0 && now-nextCheck < 0) return anchor;
        nextCheck = now + 500_000_000L;
        try {
            if (Files.notExists(FILE)) anchor = null;
            else if (Files.size(FILE) <= 64) {
                String[] parts = new String(Files.readAllBytes(FILE), StandardCharsets.US_ASCII).trim().split(" ");
                if (parts.length != 2) return anchor;
                long epoch = Long.parseLong(parts[0]);
                int seconds = Integer.parseInt(parts[1]);
                if (epoch>0 && epoch<=System.currentTimeMillis()+10000L && seconds>=0 && seconds<DAY
                        && (anchor==null || epoch!=anchor.epoch || seconds!=anchor.seconds))
                    anchor = new Anchor(epoch, seconds);
            }
        } catch (java.io.IOException | NumberFormatException error) {

        }
        return anchor;
    }

    public static int phase(int nativePhase) {
        Anchor current = snapshot();
        return current == null ? nativePhase : current.at(System.currentTimeMillis());
    }
}
