import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatMessageTarget;
import spenefett.response.SFResponseBase;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class LocalRayContact {
    private static final String[] SKILLS = {"s_Impale", "s_Lightning Bolt", "s_Dragonbreath",
            "s_Unholy Caress", "s_Frostbite", "s_Insect Swarm"};
    private static gri pending;
    private static ekm owner;
    private static SFGUID query;
    private static long deadline;
    private static int diagnostics;

    private LocalRayContact() { }

    public static void send(ekm delegator, spenefett.gamelogic.message.SFMessageBase message, dhs skill) {
        if (message instanceof gri projectile && projectile.xoo && projectile.Position != null && projectile.Rotation != null
                && LocalArrowVisual.missileType(skill.getSkillName()) != 0) {
            delegator.abc(message);
            LocalArrowVisual.release(delegator, projectile, skill.getSkillName());
            return;
        }
        if (!(message instanceof gri event) || !event.xoo || event.Position == null || event.Rotation == null
                || SFGuiManagerDarkfall.aoff == null || !ray(skill.getSkillName())) {
            delegator.abc(message);
            return;
        }
        cho targeting = (cho) delegator.kbw().kbs().aad(net.bpbf);
        if (targeting == null || pending != null) {
            delegator.abc(message);
            return;
        }
        mhp request = (mhp) delegator.aae(2818);
        request.blu(targeting.getGUID());
        request.bme(true);
        request.bmf(false);
        request.dpn(2);
        request.dpo(4);
        request.afs(event.Position);
        request.agl(new SFVector3(0, 0, 1));
        request.setRotation(event.Rotation);
        request.setLength(32f);
        request.bjk(true);
        owner = delegator;
        query = request.getGUID();
        pending = event;
        deadline = System.nanoTime() + 30_000_000L;
        trace("query skill=" + event.SkillType + " session=" + event.hjo + " request=" + query);
        delegator.aaa(request);
    }

    public static void tick() {
        LocalArrowVisual.expire(System.nanoTime());
        if (pending != null && System.nanoTime() >= deadline) {
            trace("local collision query expired");
            finish(null, 0);
        }
    }

    public static void receive(SFResponseBase response) {
        if (pending == null || !(response instanceof mrn hit) || query == null || !query.equals(response.qvs())) return;
        SFGUID target = null;
        float distance = Float.POSITIVE_INFINITY;
        if (hit.bldl != null && hit.ajev != null && hit.bncs != null) {
            int count = Math.min(hit.bldl.length, Math.min(hit.ajev.length, hit.bncs.length));
            for (int i = 0; i < count; i++) {
                SFGUID object = hit.ajev[i], body = hit.bncs[i];
                float d = hit.bldl[i];
                if (object == null || body == null || object.getObjectSpaceGUID() == pending.aej().getObjectSpaceGUID()
                        || !(d >= 0f && d < distance)) continue;
                distance = d;
                target = actorSpace(object.getObjectSpaceGUID()) ? object : null;
            }
        }
        trace(target == null ? "local query found no actor contact" : "local actor contact at " + distance + "m");
        finish(target, distance);
    }

    private static void finish(SFGUID target, float distance) {
        gri event = pending;
        ekm delegator = owner;
        pending = null;
        owner = null;
        query = null;
        try {
            if (target != null && SFGuiManagerDarkfall.aoff != null) {

                evg report = (evg) delegator.aap(2316, event.aej(), net.bozb);
                report.agbo = SFChatConstants$ChatMessageTarget.CHATTARGET_NODE.ordinal();
                report.agbr = "!roa_ray_contact " + event.hjo + " " + event.SkillType
                        + " " + target.getObjectSpaceGUID() + " " + Math.round(distance * 1000f);
                report.avf(event.kos());
                delegator.abc(report);
                trace("queued contact before release " + event.hjo);
            }
        } catch (RuntimeException error) {
            trace("contact send failed: " + error.getClass().getSimpleName());
        } finally {
            delegator.abc(event);
        }
    }

    private static void trace(String text) {
        if (diagnostics++ < 60) System.out.println("Ray contact trial: " + text);
    }

    static boolean actorSpace(int space) { return space >= 50000 && space < 1200000; }

    private static boolean ray(String skill) {
        for (String name : SKILLS) if (name.equalsIgnoreCase(skill)) return true;
        return false;
    }
}
