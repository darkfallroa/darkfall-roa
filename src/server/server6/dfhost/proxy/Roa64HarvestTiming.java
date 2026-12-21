package dfhost.proxy;


public final class Roa64HarvestTiming {
    private static final boolean ROA = dfhost.net.ServerSideHandshake.configuredAppVersion() == 0x29;
    private Roa64HarvestTiming() { }

    public static float base() { return ROA ? 3.0f : 10.0f; }
    public static float masteryScale() { return ROA ? 1.0f : 2.0f; }

    public static float duration(float mastery) {
        return base() - masteryScale() * (mastery / 100.0f);
    }
}
