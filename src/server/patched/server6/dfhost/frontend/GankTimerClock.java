package dfhost.frontend;












final class GankTimerClock {
    static final String PROPERTY = "dfhost.gankTimers.clientClock";
    static final String RELEASE_PROPERTY = "dfhost.gankTimers.releaseSeconds";
    static final String GL_RELEASE_PROPERTY = "dfhost.gank.releaseSeconds";
    static final double DEFAULT_RELEASE_SECONDS = 3.0;
    static final double RELEASE_DELAY = releaseSecondsFromProperties();
    static boolean enabled() { return Boolean.getBoolean(PROPERTY); }


    static double releaseSecondsFromProperties() {
        String v = System.getProperty(RELEASE_PROPERTY);
        if (v == null || v.trim().length() == 0) v = System.getProperty(GL_RELEASE_PROPERTY);
        double d = DEFAULT_RELEASE_SECONDS;
        if (v != null && v.trim().length() > 0) {
            try { d = Double.parseDouble(v.trim()); } catch (NumberFormatException e) { d = DEFAULT_RELEASE_SECONDS; }
        }
        if (Double.isNaN(d) || d < 0.0) d = 0.0;
        if (d > 3600.0) d = 3600.0;
        return d;
    }






    static double publishedDelay(double wanted, double gap) {
        double d = wanted < 0.1 ? 0.1 : wanted;
        if (gap < 0.5) d = Math.max(gap, 0.1);
        return d;
    }

    static double[] map(double expiry, double release, double clientNow) { return map(expiry, release, clientNow, RELEASE_DELAY); }

    static double[] map(double expiry, double release, double clientNow, double releaseSeconds) {
        if (!finite(expiry) || !finite(release) || !finite(clientNow) || !finite(releaseSeconds)
                || expiry <= 0 || release <= 0 || clientNow < 0) return null;
        double delay = publishedDelay(releaseSeconds, expiry - release);
        double publishedAt = release - delay;
        double duration = expiry - publishedAt;


        if (publishedAt < 0 || duration <= 0 || expiry <= release) return null;
        return new double[] {clientNow + duration, clientNow + delay};
    }
    private static boolean finite(double value) { return !Double.isNaN(value) && !Double.isInfinite(value); }
}
