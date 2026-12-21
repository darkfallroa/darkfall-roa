import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gamelogic.framework.object.skill.util.SFSkillExtension$ExtensionType;
import spenefett.util.SFGUID;
import spenefett.util.SFGamelogicInfo;
import spenefett.util.SFVector3;

/** Draw the owner's released projectile immediately; never report a local collision. */
public final class LocalArrowVisual {
    private static final int MAX_PENDING = 4;
    private static final long ACK_NS = 1_100_000_000L;
    private static final long FLIGHT_NS = 4_000_000_000L;
    private static final LocalArrowVisual[] pending = new LocalArrowVisual[MAX_PENDING];
    private static int diagnostics;
    private final ckx visual;
    private final SFGUID shooter;
    private final dxg space;
    private final long started;
    private ckx confirmed;

    private LocalArrowVisual(ckx visual, SFGUID shooter, dxg space, long started) {
        this.visual = visual; this.shooter = shooter; this.space = space; this.started = started;
    }

    static int missileType(String name) {
        if ("s_Archery".equalsIgnoreCase(name)) return 1;
        if ("s_Antitank Archery".equalsIgnoreCase(name)) return 90;
        if ("s_Disabling Shot".equalsIgnoreCase(name)) return 92;
        return LocalSpellMissiles.type(name);
    }

    static void release(ekm delegator, gri event, String skill) {
        int type = missileType(skill);
        if (type == 0 || SFGuiManagerDarkfall.aoff == null || event.aej() == null || net.bpfw == null) return;
        try {
            long now = System.nanoTime();
            expire(now);
            for (int i = 0; i < pending.length; i++) {
                if (pending[i] != null) continue;
                cku info = (cku)SFGamelogicInfo.sci().get(type);
                dxg space = delegator.kbw().kbs().beo(net.bpfw);
                if (space == null || info == null || !info.bet(3)) return;
                ckx arrow = new ckx();
                SFGUID guid = space.azx(net.bpfw);
                if (guid == null) return;
                arrow.setGUID(guid);
                arrow.bev(type);
                arrow.aec(new SFVector3(event.Position));
                arrow.aaq(new nir(event.Rotation));
                arrow.aed(new SFVector3(0, 0, 1));
                arrow.aei(delegator.fcs().TotalTime);
                float range = LocalSpellMissiles.range(type, info.ghl());
                float speed = LocalSpellMissiles.speed(type, info.ghi() ? info.ghm() : info.ghj());
                if (LocalSpellMissiles.bolt(type)) {
                    SFGuiManagerDarkfall gui = SFGuiManagerDarkfall.aoff;
                    if (gui.aofz != null && gui.aofz.aumn != null
                            && delegator.kbw().kbs().aad(gui.aofz.aumn) instanceof cuv caster && caster.had() != null) {
                        diz skills = caster.had();
                        if (skills.aae(event.SkillType, SFSkillExtension$ExtensionType.FASTER_MISSILE)) speed *= 1.4f;
                        if (skills.aae(event.SkillType, SFSkillExtension$ExtensionType.LONGER_MAX_TRAVEL)) range *= 2f;
                    }
                }
                arrow.aiq(range);
                arrow.ais(speed);
                space.aaa(arrow);
                if (space.aad(guid) == arrow) {
                    pending[i] = new LocalArrowVisual(arrow, event.aej(), space, now);
                    trace("local launch type=" + type);
                } else space.bel(guid);
                return;
            }
        } catch (RuntimeException | LinkageError error) {
            trace("using server visual: " + error.getClass().getSimpleName());
        }
    }

    public static boolean replaces(ckx serverArrow) {
        if (serverArrow.gib() == null) return false;
        long now = System.nanoTime();
        for (int i = 0; i < pending.length; i++) {
            LocalArrowVisual shot = pending[i];
            if (shot == null || shot.confirmed != null || now - shot.started > ACK_NS
                    || shot.visual.ghu() != serverArrow.ghu() || shot.space.aad(shot.visual.getGUID()) != shot.visual) continue;
            boolean sameOwner = false;
            for (SFGUID body : serverArrow.gib()) if (body != null
                    && body.getObjectSpaceGUID() == shot.shooter.getObjectSpaceGUID()) sameOwner = true;
            if (!sameOwner || !sameLaunch(shot.visual, serverArrow)) continue;
            if (!isBow(serverArrow.ghu()) && !sameFlight(shot.visual, serverArrow)) {
                discard(i, shot);
                return false;
            }
            shot.confirmed = serverArrow;
            // Keep the server object for its normal remove event, without starting a second timer.
            serverArrow.pwk = true;
            trace("matched server launch after " + (now - shot.started) / 1_000_000L + "ms");
            return true;
        }
        return false;
    }

    private static boolean isBow(int type) { return type == 1 || type == 90 || type == 92; }

    public static void predictedImpact(cky missile, int state) {
        // The server already plays the bolt's outcome, even when the local probe disagrees.
        if (!useServerOutcome(missile.ghu(), state)) missile.bew(state);
    }

    static boolean useServerOutcome(int type, int state) {
        return (state == 1 || state == 2) && LocalSpellMissiles.bolt(type);
    }

    static boolean sameFlight(ckx predicted, ckx server) {
        return Math.abs(predicted.gia() - server.gia()) <= .01f
                && Math.abs(predicted.ghy() - server.ghy()) <= .01f;
    }

    static boolean sameLaunch(ckx predicted, ckx serverArrow) {
        SFVector3 start = predicted.ghv(), real = serverArrow.ghv();
        nir a = predicted.ghw(), b = serverArrow.ghw();
        if (start == null || real == null || a == null || b == null) return false;
        float dx = start.getX() - real.getX(), dy = start.getY() - real.getY(), dz = start.getZ() - real.getZ();
        if (!(dx*dx + dy*dy + dz*dz <= .25f)) return false;
        SFVector3 local = a.akc(new SFVector3(0, 0, 1));
        SFVector3 remote = b.akc(new SFVector3(0, 0, 1));
        return local.getX()*remote.getX() + local.getY()*remote.getY() + local.getZ()*remote.getZ() > .999f;
    }

    public static void removed(ckx missile) {
        for (int i = 0; i < pending.length; i++) {
            LocalArrowVisual shot = pending[i];
            if (shot == null) continue;
            if (shot.visual == missile) pending[i] = null;
            else if (shot.confirmed == missile) discard(i, shot);
        }
    }

    static void expire(long now) {
        for (int i = 0; i < pending.length; i++) {
            LocalArrowVisual shot = pending[i];
            if (shot != null && now - shot.started >= (shot.confirmed == null ? ACK_NS : FLIGHT_NS)) discard(i, shot);
        }
    }

    private static void discard(int index, LocalArrowVisual shot) {
        pending[index] = null;
        if (shot.space.aad(shot.visual.getGUID()) == shot.visual) shot.space.aoi(shot.visual.getGUID());
    }

    private static void trace(String message) {
        if (diagnostics++ < 24) System.out.println("Arrow visual: " + message);
    }
}
