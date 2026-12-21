import java.lang.ref.WeakReference;
import java.util.Map;
import java.util.WeakHashMap;
import spenefett.util.SFGUID;
import spenefett.util.SFVector2;
import spenefett.util.SFVector3;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import dfhost.services.MeleeContact;


public final class DfAiMeleeAim {
    private static final boolean ENABLED = Boolean.getBoolean("dfhost.ai.meleeReleaseAim");
    private static final boolean WAYPOINTS = Boolean.getBoolean("dfhost.ai.cornerWaypoints");
    private static final boolean CONTACT = Boolean.getBoolean("dfhost.ai.meleeContact");
    private static final boolean PROJECTILE = Boolean.getBoolean("dfhost.ai.projectileReleaseAim");
    private static final Map<SFGUID, WeakReference<lzi>> ACTORS = new WeakHashMap<SFGUID, WeakReference<lzi>>();
    private static int trace = 32;
    private static int contactTrace = 12, projectileTrace = 12;

    public static void remember(lzi actor) {
        if (!ENABLED || actor == null || actor.ctj() == null) return;
        synchronized (ACTORS) { ACTORS.put(actor.ctj(), new WeakReference<lzi>(actor)); }
    }

    public static boolean selectedMelee(loa selected, SFAICombatController$SFAIAttackInfo$AttackInfoType type, int skill) {
        return selected != null && selected.gQ() == skill && type == SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE;
    }

    public static boolean inRange(boolean nativeResult, lzi actor, kfz target) {
        if (!CONTACT || nativeResult || actor == null || actor.lDf == null || target == null
                || target.bZV() || !target.bbg() || actor.cts() == null) return nativeResult;
        loa skill = actor.dfMeleeSkill();
        if (skill == null || !actor.dfSelectedMelee(skill.gQ())) return nativeResult;
        SFVector3 feet=actor.getPosition();
        SFVector3 origin=new SFVector3(feet.x,feet.y+actor.cts().bZG(),feet.z);
        boolean contact = MeleeContact.aim(target.cp(),target.DI(),origin,actor.dfMeleeReach()) != null;
        if (contact && contactTrace > 0) {
            contactTrace--;
            System.out.println("[melee-contact-start] actor="+actor.ctj()+" distance="+SFVector3.distance(feet,target.getPosition())
                    +" reach="+actor.dfMeleeReach()+" oldRange=false bodyRange=true");
        }
        return contact;
    }

    public static jei releaseRotation(SFGUID id, SFVector3 origin, int skill) {
        jei previous = len.mB(id);
        if (!ENABLED || id == null || origin == null) return previous;
        WeakReference<lzi> reference;
        synchronized (ACTORS) { reference = ACTORS.get(id); }
        lzi actor = reference == null ? null : reference.get();
        if (actor == null || actor.ctl() == null) return previous;
        DfMobAim.released(actor,skill);
        kfz target = actor.ctl().py();
        if (target == null || !target.bbg() || target.bZV()) return previous;
        loa selected = actor.dfMeleeSkill();
        if(selected!=null && selected.gQ()==skill)DfMobProjectileLock.note(actor,target,selected);
        DfMobAim.Profile profile = selected != null && selected.gQ()==skill ? DfMobAim.profile(actor) : null;
        if (profile != null && profile.locks()) {
            jei locked=DfMobAim.locked(actor,skill,profile);
            if(locked!=null)return locked;
            jei adjusted=DfMobAim.apply(previous,profile,origin,target);
            return adjusted==null?previous:adjusted;
        }
        boolean facing=inFront(actor.getPosition(), target.getPosition(), actor.bZC());
        if(!facing&&(actor.dfSelectedMelee(skill)||!castFacing(origin,target.getPosition(),previous)))return previous;
        if (!actor.dfSelectedMelee(skill)) {
            jei current=projectileRotation(actor,target,skill,origin,previous);
            jei adjusted=DfMobAim.apply(current,profile,origin,target);
            return adjusted==null?current:adjusted;
        }
        if (actor.lDf == null) return previous;
        SFVector3 p = target.getPosition();


        SFVector3 contact = CONTACT ? MeleeContact.aim(target.cp(),target.DI(),origin,12f) : null;
        jei current = contact == null ? aimAt(origin, p, .85f * target.bZG()) : aimAt(origin,contact,0);
        if (current == null) return previous;
        if (trace > 0) {
            trace--;
            System.out.println("[melee-release-aim] wall=" + System.currentTimeMillis() + " actor=" + id + " origin=" + origin
                + " target=" + target.getPosition() + " old=" + previous + " refreshed=" + current);
        }
        jei adjusted=DfMobAim.apply(current,profile,origin,target);
        return adjusted==null?current:adjusted;
    }

    public static SFVector3 releaseOrigin(SFVector3 original, SFGUID id, int skill) {
        if (!PROJECTILE || original == null || id == null) return original;
        WeakReference<lzi> reference;
        synchronized (ACTORS) { reference = ACTORS.get(id); }
        lzi actor = reference == null ? null : reference.get();
        if (actor == null || actor.cts() == null || actor.dfMeleeSkill() == null
                || actor.dfMeleeSkill().gQ() != skill
                || actor.dfAttackType() != SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC) return original;
        SFVector3 feet = actor.getPosition();
        return magicOrigin(original, feet, actor.cts().bZG());
    }

    static SFVector3 magicOrigin(SFVector3 original, SFVector3 feet, float eyeHeight) {
        if (feet == null || !(eyeHeight > 0 && eyeHeight < 20)) return original;
        SFVector3 current = new SFVector3(feet.x, feet.y+eyeHeight, feet.z);
        return SFVector3.distance(original, current) <= 3f ? current : original;
    }

    public static SFVector3 leadVelocity(SFVector3 velocity) {
        if (!PROJECTILE || velocity == null) return velocity;
        double speed = Math.hypot(velocity.x, velocity.z);

        return speed <= 16 && Math.abs(velocity.y) <= 12 ? velocity : new SFVector3();
    }

    static boolean castFacing(SFVector3 origin,SFVector3 target,jei rotation) {
        if(origin==null||target==null||rotation==null)return false;

        SFVector3 direction=jei.a(rotation,new SFVector3(0,0,1));
        double along=Math.hypot(direction.x,direction.z);
        double x=target.x-origin.x,z=target.z-origin.z,to=Math.hypot(x,z);

        return along>.001&&to>.001&&(x*direction.x+z*direction.z)/(along*to)>=Math.cos(Math.PI/4);
    }

    public static float leadTime(float original,SFVector3 origin,SFVector3 target,SFVector3 movement,float speed) {
        if(!PROJECTILE||origin==null||target==null||movement==null||!Float.isFinite(speed)||speed<=0
                ||!Float.isFinite(original)||original<=0)return original;
        double x=target.x-origin.x,y=target.y-origin.y,z=target.z-origin.z;
        double u=movement.x,v=movement.y,w=movement.z;
        double a=(double)speed*speed-u*u-v*v-w*w;
        double b=x*u+y*v+z*w,c=x*x+y*y+z*z;
        if(!(a>1e-4&&c>1e-6))return original;

        double t=(b+Math.sqrt(b*b+a*c))/a;
        return Double.isFinite(t)&&t<=Math.min(3.0,original*2.0)?(float)t:original;
    }

    private static jei projectileRotation(lzi actor, kfz target, int skill, SFVector3 origin, jei previous) {
        if (!PROJECTILE) return previous;
        loa selected=actor.dfMeleeSkill();
        if (selected == null || selected.gQ()!=skill) return previous;
        SFAICombatController$SFAIAttackInfo$AttackInfoType type=actor.dfAttackType();


        if (type == SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC) actor.csE();
        else if (type == SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE) actor.csG();
        else return previous;
        jei refreshed=len.mB(actor.ctj());
        if (refreshed == null) return previous;
        SFVector3 destination = actor.dfProjectileAimPoint();
        jei paired = projectileAim(origin, destination);
        if (paired != null) refreshed = paired;
        if (projectileTrace > 0) {
            projectileTrace--;
            System.out.println("[projectile-release-aim] actor="+actor.ctj()+" skill="+skill+" type="+type
                    +" target="+target.getPosition()+" velocity="+target.getVelocity()+" old="+previous+" refreshed="+refreshed);
        }
        return refreshed;
    }

    static jei projectileAim(SFVector3 origin, SFVector3 destination) {
        if (origin == null || destination == null) return null;
        SFVector3 direction = SFVector3.subtract(destination, origin);
        float length = direction.length();
        if (!(length > .01f && length <= 1000f)) return null;
        direction.multiply(1f/length);
        return jei.cy(direction);
    }

    static jei aimAt(SFVector3 origin, SFVector3 target, float height) {
        SFVector3 direction = new SFVector3(target.x-origin.x, target.y+height-origin.y, target.z-origin.z);
        double length = Math.sqrt((double)direction.x*direction.x + (double)direction.y*direction.y + (double)direction.z*direction.z);
        if (!Double.isFinite(length) || length < 1e-4 || length > 12) return null;
        direction.multiply((float)(1/length));
        return jei.cy(direction);
    }

    public static SFVector2 waypoint(lzi actor, fns route) {
        SFVector2 point = route.aRr();
        int limit = WAYPOINTS && actor.lDf != null ? 8 : 1;


        for (int i=0; i<limit && point!=null && actor.j(point); i++) {
            route.next();
            point=route.aRr();
        }
        return point;
    }

    static boolean inFront(SFVector3 from, SFVector3 to, float yaw) {
        if (from == null || to == null || !Float.isFinite(yaw)) return false;
        double x = to.x - from.x, z = to.z - from.z, distance = Math.hypot(x, z);
        if (!Double.isFinite(distance)) return false;
        if (distance < .001) return true;

        return (x * -Math.sin(yaw) + z * -Math.cos(yaw)) / distance >= Math.cos(Math.PI / 4);
    }
}
