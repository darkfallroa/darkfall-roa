















import java.util.ArrayList;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.util.SFGUID;

public final class DfBowDraw {
    static final boolean ON = !"false".equalsIgnoreCase(System.getProperty("dfhost.bowDraw", "true"));
    static final double TOLERANCE_S = ms(System.getProperty("dfhost.bowDraw.toleranceMs", "100")) / 1000.0;
    static final long MAX_HOLD_MS = 10000L;
    static final int MAX_QUEUE = 256;
    private static final int TEST_CASTER=Integer.getInteger("dfhost.testPromptProjectileCaster",0);
    private static final boolean ALL_CASTERS=Boolean.getBoolean("dfhost.ai.casterRelease");

    private static final ArrayList held = new ArrayList();
    private static boolean delivering;
    private static int logged;

    private static final class Held {
        final loa skill;
        final es msg;
        final long since = System.currentTimeMillis();

        Held(loa l, es e) {
            this.skill = l;
            this.msg = e;
        }
    }

    private DfBowDraw() {
    }

    private static double ms(String s) {
        try {
            return Math.max(0.0, Double.parseDouble(s.trim()));
        } catch (Throwable e) {
            return 100.0;
        }
    }


    static double remaining(loa l) {
        try {
            nu n = l.HM.bWR();
            if (n == null || n.kK() <= 0.0) return 0.0;
            float need = l.cnU() instanceof jvp ? ((jvp) l.cnU()).jSM : 1.0f;
            return Math.max(0.0, (need - n.kL()) * n.kK());
        } catch (Throwable e) {
            return 0.0;
        }
    }

    private static boolean queuedFor(loa l) {
        for (int i = 0; i < held.size(); i++) if (((Held) held.get(i)).skill == l) return true;
        return false;
    }


    static boolean early(boolean server, boolean charging, int state, double remainingS, double toleranceS) {
        if (!server || !charging) return false;
        if (state != SFActiveSkill$SkillStates.PRE_ATTACK.ordinal() && state != SFActiveSkill$SkillStates.PERFORMING.ordinal()) return false;
        return remainingS > toleranceS;
    }

    static boolean trustedMobRelease(int configured,int resource,SFGUID source,SFGUID skill) {
        return trustedMobRelease(configured,resource,source,skill,false);
    }

    static boolean trustedMobRelease(int configured,int resource,SFGUID source,SFGUID skill,boolean allCasters) {
        return resource>0 && (allCasters||resource==configured) && source!=null && skill!=null
                && source.getNodeID()==400 && source.getObjectSpaceGUID()>=1100000
                && source.getObjectSpaceGUID()<1200000 && source.equalsWithoutNodeID(skill);
    }

    static boolean trustedMobEvent(int configured,int resource,es event,SFGUID skill) {
        return trustedMobRelease(configured,resource,event.cC(),skill);
    }


    public static boolean defer(loa l, es e) {
        if (!ON || delivering || l == null || e == null) return false;
        try {
            if (!l.cdE()) return false;

            if ((ALL_CASTERS||TEST_CASTER>0) && l instanceof bhl && l.HM!=null && l.HM.bWI()!=null
                    && trustedMobRelease(TEST_CASTER,l.HM.bWI().br(),e.cC(),l.getGUID(),ALL_CASTERS)) return false;
            boolean charging = l.cnO() == SFActiveSkill$SkillStates.CHARGING;
            boolean hold = queuedFor(l) && l.coc()
                    || early(true, charging, e.hR, remaining(l), TOLERANCE_S);
            if (!hold) return false;
            if (held.size() >= MAX_QUEUE) held.remove(0);
            held.add(new Held(l, e));
            if (logged < 200) {
                logged++;
                log("held " + l.getName() + " state " + e.hR + " session " + e.hQ + ": " + Math.round(remaining(l) * 1000.0)
                        + " ms of the draw left (tolerance " + Math.round(TOLERANCE_S * 1000.0) + " ms)");
            }
            return true;
        } catch (Throwable t) {
            log("defer failed: " + t);
            return false;
        }
    }


    public static void tick() {
        if (held.isEmpty() || delivering) return;
        delivering = true;
        try {
            long now = System.currentTimeMillis();
            ArrayList waiting = new ArrayList();
            for (int i = 0; i < held.size(); ) {
                Held h = (Held) held.get(i);
                loa l = h.skill;
                if (waiting.contains(l)) { i++; continue; }
                boolean gone = !l.coc() || l.BO() != h.msg.hQ || now - h.since > MAX_HOLD_MS;
                if (gone) {
                    held.remove(i);
                    log("dropped held " + l.getName() + " state " + h.msg.hR + " (skill " + (l.coc() ? "session changed / too old" : "idle") + ")");
                    continue;
                }
                if (l.cnO() == SFActiveSkill$SkillStates.CHARGING && remaining(l) > TOLERANCE_S) {
                    waiting.add(l);
                    i++;
                    continue;
                }
                held.remove(i);
                if (logged < 400) {
                    logged++;
                    log("delivered " + l.getName() + " state " + h.msg.hR + " after " + (now - h.since) + " ms held (draw done)");
                }
                try {
                    l.b(h.msg);
                } catch (Throwable t) {
                    log("deliver failed: " + t);
                }
            }
        } finally {
            delivering = false;
        }
    }

    static void log(String s) {
        try {
            dfhost.HostBridge.hostLog("[bowdraw] " + s);
        } catch (Throwable e) {
        }
    }
}
