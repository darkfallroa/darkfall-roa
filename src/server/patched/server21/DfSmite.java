import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import spenefett.gamelogic.framework.objectspace.SFObjectSpaceManager;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class DfSmite {
    private static final Map<Long, Long> lastUse = new HashMap<Long, Long>();
    static boolean allowed(int level) { return level >= 15; }
    static boolean within(SFVector3 a, SFVector3 b, double radius) {
        if (a == null || b == null) return false;
        double x = (double)a.x-b.x, y = (double)a.y-b.y, z = (double)a.z-b.z;
        double distance = x*x+y*y+z*z;
        return !Double.isNaN(distance) && !Double.isInfinite(distance) && distance <= radius*radius;
    }
    public static void register() {
        DfChatCommands.register("smite", "", "Kill the monster under your crosshair.",
            new String[]{"Aim at a monster within 100 metres. Players, pets and mounts are excluded."},
            DfChatCommands.GM, new DfChatCommands.Handler() {
                public void run(DfChatCommands.Ctx c) throws Exception { execute(c, false); }
            });
        DfChatCommands.register("smite_all", "", "Kill monsters within 20 metres.",
            new String[]{"Uses your server position; no target is required. Players, pets and mounts are excluded."},
            DfChatCommands.GM, new DfChatCommands.Handler() {
                public void run(DfChatCommands.Ctx c) throws Exception { execute(c, true); }
            });
        DfChatCommands.register("heal", "", "Restore your health, stamina and mana to full.",
            new String[]{"GM only. Does not alter attributes, skills or other characters."},
            DfChatCommands.GM, new DfChatCommands.Handler() {
                public void run(DfChatCommands.Ctx c) {
                    if(c.pso==null || !allowed(c.level) || !allowed(DfChatCommands.level(c.pso))){c.error("GM access required.");return;}
                    if(c.args.length!=0){c.error("Usage: /heal");return;}
                    beo body=DfChatCommands.body(c.pso);
                    if(body==null || !body.atE()){c.error("Enter the world first.");return;}
                    DfMaxOut.heal(body);
                    DfChatCommands.audit("heal by "+c.pso.kQ());
                    c.say("Health, stamina and mana restored.");
                }
            });
    }
    static List<kls> sessions() throws Exception {
        Field spaces = SFObjectSpaceManager.class.getDeclaredField("aFw"); spaces.setAccessible(true);
        Field objects = guv.class.getDeclaredField("hJm"); objects.setAccessible(true);
        List<kls> result = new ArrayList<kls>();
        for (Object space : ((List<?>)spaces.get(jej.gcl)).toArray()) {
            if (!(space instanceof guv)) continue;
            Object[] values;
            synchronized (space) { values = ((Map<?,?>)objects.get(space)).values().toArray(); }
            for (Object value : values) if (value instanceof kls) result.add((kls)value);
        }
        return result;
    }
    static boolean sameObject(SFGUID a, long raw) {
        if (a == null || raw == 0) return false;

        SFGUID b = new SFGUID(raw);
        return a.equalsWithoutNodeID(b);
    }
    static boolean eligible(kls session, drx monster) {
        return monster instanceof cgv && !(monster instanceof beo) && monster.yg() == session
            && monster.isServerObject() && monster.bu() != null && monster.atE()
            && hsj.bvJ().isDescendant(monster.br(), lft.kYd)
            && monster.aup().q(352) > 0;
    }
    static void execute(DfChatCommands.Ctx c, boolean all) throws Exception {

        if (c.pso == null || !allowed(c.level) || !allowed(DfChatCommands.level(c.pso))) {
            c.error("GM access required."); return;
        }
        long target = 0;
        if (all ? c.args.length != 0 : c.args.length != 1) {
            c.error(all ? "Usage: /smite_all" : "Aim at a monster and use /smite."); return;
        }
        if (!all) {
            try { target = Long.parseLong(c.args[0]); }
            catch (NumberFormatException invalid) { c.error("Invalid target."); return; }
            if (target == 0) { c.error("Aim at a monster first."); return; }
        }
        beo body = DfChatCommands.body(c.pso);
        if (body == null || body.bu() == null || !body.atE()) { c.error("Enter the world first."); return; }
        long key = c.pso.getGUID().getGUID(), now = System.currentTimeMillis();
        Long prior = lastUse.get(key);
        if (prior != null && now-prior < 500) { c.error("Please wait a moment."); return; }
        if (lastUse.size() > 1024) lastUse.clear();
        lastUse.put(key, now);
        SFVector3 position = body.bu().getPosition();
        int count = 0;
        for (kls session : sessions()) {
            drx monster = session.dfMonster();
            if (!eligible(session, monster) || !within(position, monster.bu().getPosition(), all ? 20 : 100)) continue;
            if (!all && !sameObject(monster.getGUID(), target) && !sameObject(monster.bu().getGUID(), target)) continue;
            float hp = monster.aup().q(352);

            fsm hit = new fsm();
            hit.Type = 2; hit.kjk = monster.getMessageDelegator().yx().TotalTime;
            hit.IW = body.getGUID(); hit.TargetObjectGUID = monster.getGUID();
            hit.NG = body.br(); hit.TargetResourceType = monster.br();
            hit.AttributeType = 352; hit.IY = arc.aRB; hit.EffectType = mk.uA;
            hit.Magnitude = -(hp + 1f);
            ((cgv)monster).dDQ.a(hit.Type, hit);
            monster.aup().j(352, hit.Magnitude);
            DfChatCommands.audit("smite by " + c.pso.kQ() + " monster=" + monster.getGUID()
                + " resource=" + monster.getResourceName() + " hp=" + hp + " all=" + all);
            count++;
            if (!all) break;
        }
        if (count == 0) c.error(all ? "No living monsters within 20 metres." : "No living current or last target within 100 metres.");
        else c.say("Smote " + count + (count == 1 ? " monster." : " monsters."));
    }
}
