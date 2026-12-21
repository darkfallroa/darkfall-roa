package dfhost.proxy;


public final class Roa64RecallTiming {
    private Roa64RecallTiming() { }
    public static float duration(float level) {
        return adjusted(84f, level);
    }

    public static float cooldown(float level) {
        return adjusted(180f, level);
    }
    private static float adjusted(float base, float level) {
        if (Float.isNaN(level) || Float.isInfinite(level)) throw new IllegalArgumentException("Invalid recall level");
        return base * (level < 20 ? .90f : level < 40 ? .92f : level < 60 ? .94f : level < 80 ? .96f : level < 100 ? .98f : 1f);
    }
}
