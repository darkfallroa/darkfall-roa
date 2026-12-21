package dfhost.cluster;

import java.nio.ByteBuffer;
import java.util.Map;
import java.util.WeakHashMap;
import dfhost.frontend.ClientSession;


public final class RayContact {
    public static final int RELEASE = 0x7f22;
    public static final String COMMAND = "!roa_ray_contact ";
    public static final boolean ENABLED = Boolean.getBoolean("dfhost.combat.clientRayReports")
            && "roa".equals(System.getProperty("dfhost.df64instance"));
    private static final Map<ClientSession, RayContact> pending = new WeakHashMap<ClientSession, RayContact>();
    public final int session, skill, target, mm;
    private final long received;

    private RayContact(int session, int skill, int target, int mm, long received) {
        if (session <= 0 || skill <= 0 || target < 50000 || target >= 1200000 || mm < 0 || mm > 32000)
            throw new IllegalArgumentException("Invalid ray contact");
        this.session = session; this.skill = skill; this.target = target; this.mm = mm; this.received = received;
    }

    public static synchronized boolean receive(ClientSession source, String text) {
        if (!ENABLED || source.state != ClientSession.State.CONNECTED || text.length() > 100) return false;
        String[] parts = text.substring(COMMAND.length()).split(" ");
        if (parts.length != 4) return false;
        RayContact report = new RayContact(Integer.parseInt(parts[0]), Integer.parseInt(parts[1]),
                Integer.parseInt(parts[2]), Integer.parseInt(parts[3]), System.nanoTime());
        if (report.target == source.characterId) return false;
        pending.put(source, report);
        return true;
    }

    public static synchronized RayContact take(ClientSession source, int session, int skill) {
        RayContact report = pending.get(source);
        if (report == null) return null;
        if (System.nanoTime() - report.received > 200_000_000L) { pending.remove(source); return null; }
        if (report.session != session || report.skill != skill) return null;
        return pending.remove(source);
    }

    public byte[] envelope(byte[] cast) {
        return ByteBuffer.allocate(16 + cast.length).putInt(session).putInt(skill).putInt(target).putInt(mm).put(cast).array();
    }

    public static RayContact read(byte[] body) {
        ByteBuffer data = ByteBuffer.wrap(body);
        return new RayContact(data.getInt(), data.getInt(), data.getInt(), data.getInt(), System.nanoTime());
    }
}
