package dfhost.frontend;

import java.util.concurrent.atomic.AtomicLong;

import dfhost.net.ServerSideHandshake;
import dfhost.webgate.AccountWeb;














final class LoginGuard implements ServerSideHandshake.AuthGuard {
    private final int ipMax = Integer.getInteger("dfhost.auth.ipFailures", 10).intValue();
    private final long ipWindow = Long.getLong("dfhost.auth.ipWindowMs", 600000L).longValue();
    private final int nameMax = Integer.getInteger("dfhost.auth.nameFailures", 30).intValue();
    private final long nameWindow = Long.getLong("dfhost.auth.nameWindowMs", 900000L).longValue();
    private final long failDelay = Long.getLong("dfhost.auth.failDelayMs", 1000L).longValue();
    private final AccountWeb.RateLimiter byIp = new AccountWeb.RateLimiter(ipMax, ipWindow);
    private final AccountWeb.RateLimiter byName = new AccountWeb.RateLimiter(nameMax, nameWindow);
    final AtomicLong failures = new AtomicLong(), refusedIp = new AtomicLong(), refusedName = new AtomicLong();

    private static String key(String name) {
        return name == null ? "" : name.trim().toLowerCase(java.util.Locale.ROOT);
    }

    public String beforeAuth(String ip, String name) {
        long now = System.currentTimeMillis();
        if (ip != null && byIp.blocked(ip, now)) {
            refusedIp.incrementAndGet();
            return "Too many failed logins from your address. Try again in a few minutes.";
        }
        if (byName.blocked(key(name), now)) {
            refusedName.incrementAndGet();
            return "Too many failed logins for this account. Try again in a few minutes.";
        }
        return null;
    }

    public long failed(String ip, String name) {
        long now = System.currentTimeMillis();
        failures.incrementAndGet();
        if (ip != null && ipMax > 0) byIp.record(ip, now);
        if (nameMax > 0) byName.record(key(name), now);
        return failDelay;
    }

    public boolean ipBlocked(String ip) {
        return ip != null && byIp.blocked(ip, System.currentTimeMillis());
    }

    String describe() {
        return "login back-off: " + (ipMax > 0 ? ipMax + " failures per IP in " + ipWindow / 1000 + " s" : "no IP limit") + ", "
                + (nameMax > 0 ? nameMax + " per account name in " + nameWindow / 1000 + " s" : "no name limit") + ", failure answered after "
                + failDelay + " ms (dfhost.auth.*)";
    }

    String report() {
        return "auth failures " + failures.get() + " (refused: ip " + refusedIp.get() + ", name " + refusedName.get() + ")";
    }
}
