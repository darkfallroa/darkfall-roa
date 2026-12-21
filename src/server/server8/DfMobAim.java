import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.ThreadLocalRandom;
import dfhost.services.TestMobProjectileLock;
import spenefett.util.SFVector3;
import spenefett.gamelogic.framework.object.ai.monster.controller.SFAICombatController$SFAIAttackInfo$AttackInfoType;
import spenefett.gamelogic.framework.object.skill.SFActiveSkill$SkillStates;
import spenefett.gamelogic.framework.object.skill.SFSkillConstants$MagicSkillCategoryTypes;


final class DfMobAim {
    enum Kind { MELEE, MISSILE, SPELL, RAY }
    static final class Profile {
        final Float lead,spread,height;
        final Boolean track;
        Profile(Integer lead,Integer spread,Integer height,Integer track) {
            if(!bounded(lead,0,150)||!bounded(spread,0,20)||!bounded(height,-50,50)||!bounded(track,0,1))
                throw new IllegalArgumentException("Invalid Test aim profile");
            this.lead=lead==null?null:lead/100f;
            this.spread=spread==null?null:spread.floatValue();
            this.height=height==null?null:height/100f;
            this.track=track==null?null:track==1;
        }
        private static boolean bounded(Integer value,int min,int max) { return value==null||(value>=min&&value<=max); }
        boolean locks() { return Boolean.FALSE.equals(track); }
    }
    private static final class Windup {
        final int skill;
        final SFVector3 direction;
        final float distance,height;
        final long time;
        Windup(int skill,SFVector3 direction,float distance,float height,long time) {
            this.skill=skill;this.direction=direction;this.distance=distance;this.height=height;this.time=time;
        }
    }
    private static final Map<Integer,Map<Kind,Profile>> PROFILES=load();
    private static final Map<lzi,Windup> PENDING=new WeakHashMap<>(), LOCKED=new WeakHashMap<>();
    private static final class CastTime {
        final int skill;
        final long start=System.nanoTime();
        long ready, acknowledged;
        final int previousSession;
        final kfz target;
        CastTime(int skill,int previousSession,kfz target) { this.skill=skill;this.previousSession=previousSession;this.target=target; }
    }
    private static final Map<lzi,CastTime> STARTING=new WeakHashMap<>(), CASTS=new WeakHashMap<>();
    private static int traceBudget=48;
    private static final Profile PROJECTILE_DEFAULT=new Profile(100,0,null,1);
    private static final Map<lzi,CastAttempt> ATTEMPTS=new WeakHashMap<>();

    static final class CastAttempt {
        private static final long ACK_WINDOW=300_000_000L;
        final kfz target;
        final int skill, oldSession;
        final long requested;
        long stopRequested;
        boolean stopSent;
        CastAttempt(kfz target,int skill,int oldSession,long requested) {
            this.target=target;this.skill=skill;this.oldSession=oldSession;this.requested=requested;
        }
        boolean waitingForStart(int session,long now) {
            return session==oldSession && now-requested<ACK_WINDOW;
        }
        boolean mayRelease(int session,long now) {
            return session!=oldSession && (!stopSent || now-stopRequested>=ACK_WINDOW);
        }
        void sentStop(long now) { stopRequested=now;stopSent=true; }
    }

    private static Map<Integer,Map<Kind,Profile>> load() {
        Map<Integer,Map<Kind,Profile>> profiles=new HashMap<>();
        String path=System.getProperty("dfhost.testMobAim");
        if(path==null||!Files.isRegularFile(Paths.get(path)))return profiles;
        try {
            for(String row:Files.readAllLines(Paths.get(path),StandardCharsets.US_ASCII)) {
                if(row.isEmpty()||row.startsWith("#"))continue;
                String[] f=row.split("\t",-1);
                if(f.length!=6)throw new IllegalArgumentException("Invalid aim row");
                int id=Integer.parseInt(f[0]);Kind kind=Kind.valueOf(f[1]);
                Integer lead=option(f[2]);
                if(!travels(kind)&&Integer.valueOf(100).equals(lead))lead=null;
                Profile p=new Profile(lead,option(f[3]),option(f[4]),option(f[5]));
                if(id<=0||(!travels(kind)&&p.lead!=null)||profiles.computeIfAbsent(id,k->new HashMap<>()).put(kind,p)!=null)
                    throw new IllegalArgumentException("Invalid Test aim profile");
            }
            System.out.println("[mob-aim] loaded "+profiles.size()+" Test mobs");
        } catch(IOException|IllegalArgumentException error) {
            profiles.clear();
            System.err.println("[mob-aim] ignoring invalid Test profiles: "+error);
        }
        return profiles;
    }
    private static Integer option(String value) { return value.equals("-")?null:Integer.valueOf(value); }

    static Kind kind(SFAICombatController$SFAIAttackInfo$AttackInfoType type,SFSkillConstants$MagicSkillCategoryTypes magic) {
        if(type==SFAICombatController$SFAIAttackInfo$AttackInfoType.MELEE)return Kind.MELEE;
        if(type==SFAICombatController$SFAIAttackInfo$AttackInfoType.RANGE)return Kind.MISSILE;
        if(type!=SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC||magic==null)return null;
        switch(magic) {
            case CATEGORY_FRONT_SINGLEHIT: case CATEGORY_FRONT_MULTIHIT: return Kind.RAY;
            case CATEGORY_MISSILE_SINGLEHIT: case CATEGORY_MISSILE_AREA_OF_EFFECT: return Kind.SPELL;
            default: return null;
        }
    }
    static boolean travels(Kind kind) { return kind==Kind.SPELL||kind==Kind.MISSILE; }
    static Profile forMob(int id,Kind type) {
        Map<Kind,Profile> p=PROFILES.get(id);
        Profile authored=p==null||type==null?null:p.get(type);
        return authored!=null?authored:id>0 && type==Kind.SPELL && TestMobProjectileLock.allCasters()?PROJECTILE_DEFAULT:null;
    }
    private static Kind selected(lzi actor) {
        SFAICombatController$SFAIAttackInfo$AttackInfoType attack=actor.dfAttackType();
        return kind(attack,attack==SFAICombatController$SFAIAttackInfo$AttackInfoType.MAGIC?actor.csJ():null);
    }
    static Profile profile(lzi actor) {
        if(actor.cts()==null || (PROFILES.isEmpty() && !TestMobProjectileLock.allCasters()))return null;
        return forMob(actor.cts().br(),selected(actor));
    }



    static boolean useGameNodeLead(Profile p) {
        return p==null || !p.locks() && (p.lead==null||p.lead==1f)
            && (p.spread!=null&&p.spread==0f) && (p.height==null||p.height==0f);
    }

    public static SFVector3 velocity(SFVector3 velocity,lzi actor) {
        Profile p=profile(actor);
        return p==null?velocity:scaleVelocity(velocity,p,selected(actor));
    }
    static SFVector3 scaleVelocity(SFVector3 velocity,Profile p,Kind kind) {
        if(p==null||p.lead==null||p.lead==1f||velocity==null||!travels(kind))return velocity;
        SFVector3 scaled=new SFVector3(velocity);
        scaled.multiply(p.lead);
        return scaled;
    }
    public static double nativeOffset(double zero,double spread,lzi actor) {
        Profile p=profile(actor);
        return p==null||p.spread==null?hpf.g(zero,spread):0.0;
    }

    public static synchronized void beforeStart(lzi actor) {
        Profile p=profile(actor);
        if(prompt(actor) || (traceBudget>0 && p!=null && Boolean.TRUE.equals(p.track) && selected(actor)==Kind.SPELL)) {
            loa skill=actor.dfMeleeSkill();
            if(skill!=null && skill.cnO()==SFActiveSkill$SkillStates.IDLE)
                STARTING.put(actor,new CastTime(skill.gQ(),skill.BO(),actor.ctl()==null?null:actor.ctl().py()));
        }
        if(p==null||!p.locks())return;
        loa skill=actor.dfMeleeSkill();
        if(skill==null||skill.cnO()!=SFActiveSkill$SkillStates.IDLE)return;
        PENDING.remove(actor);
        kfz target=actor.ctl()==null?null:actor.ctl().py();
        if(target==null||actor.ctj()==null)return;
        DfAiMeleeAim.remember(actor);
        jei rotation=len.mB(actor.ctj());
        if(rotation==null)return;
        PENDING.put(actor,new Windup(skill.gQ(),forward(rotation),SFVector3.distance(actor.getPosition(),target.getPosition()),
                                   target.bZG(),System.nanoTime()));
    }
    public static synchronized boolean afterStart(boolean accepted,lzi actor) {
        CastTime start=STARTING.remove(actor);
        if(accepted && start!=null && traceBudget>0) { CASTS.put(actor,start); traceBudget--; }
        if(accepted && start!=null && prompt(actor))
            ATTEMPTS.put(actor,new CastAttempt(start.target,start.skill,start.previousSession,start.start));
        Windup pose=PENDING.remove(actor);
        if(accepted&&pose!=null)LOCKED.put(actor,pose);
        return accepted;
    }

    private static boolean prompt(lzi actor) {
        if(actor.cts()==null || !TestMobProjectileLock.casterEnabled(actor.cts().br()) || selected(actor)!=Kind.SPELL)return false;
        Profile p=forMob(actor.cts().br(),Kind.SPELL);
        return p==null || !p.locks();
    }

    private static boolean ready(loa skill) {
        SFActiveSkill$SkillStates state=skill.cnO();
        if(state!=SFActiveSkill$SkillStates.CHARGING && state!=SFActiveSkill$SkillStates.AWAITING_STOP_MESSAGE)return false;
        return skill.cnU() instanceof jvp && !((jvp)skill.cnU()).jSO && skill.cnY()>=((jvp)skill.cnU()).jSM;
    }

    public static synchronized boolean holdCast(lzi actor) {
        if(!prompt(actor))return false;
        CastAttempt attempt=ATTEMPTS.get(actor);
        loa skill=actor.dfMeleeSkill();
        if(attempt==null || skill==null || attempt.skill!=skill.gQ())return false;
        long now=System.nanoTime();

        if(skill.cnO()==SFActiveSkill$SkillStates.IDLE)return attempt.waitingForStart(skill.BO(),now);
        if(!ready(skill))return false;
        if(!attempt.mayRelease(skill.BO(),now))return true;
        attempt.sentStop(now);
        return false;
    }

    public static synchronized void sampleCharge(lzi actor) {
        CastTime cast=CASTS.get(actor);
        if(cast==null && !ATTEMPTS.containsKey(actor))return;
        loa skill=actor.dfMeleeSkill();
        if(skill==null)return;
        boolean ready=ready(skill);
        long now=System.nanoTime();
        if(cast!=null && cast.skill==skill.gQ() && skill.BO()!=cast.previousSession) {
            if(cast.acknowledged==0)cast.acknowledged=now;
            if(cast.ready==0 && ready)cast.ready=now;
        }
        if(!ready || !prompt(actor))return;
        CastAttempt attempt=ATTEMPTS.get(actor);
        if(attempt==null || attempt.skill!=skill.gQ() || !attempt.mayRelease(skill.BO(),now))return;
        kfz target=actor.ctl()==null?null:actor.ctl().py();
        if(target==null || attempt.target!=target || target.bZV() || !target.bbg())return;
        float range=actor.ctv();
        if(!(range>0))range=100;
        if(!(SFVector3.distance(actor.getPosition(),target.getPosition())<=.9f*range)
                || !actor.ctB() || !actor.ctl().pu())return;
        actor.csE();
        actor.m(true,false);
    }

    static synchronized void released(lzi actor,int skill) {
        CastTime cast=CASTS.get(actor);
        if(cast==null || cast.skill!=skill)return;
        CASTS.remove(actor);
        long end=System.nanoTime();
        System.out.println("[mob-spell-timing] actor="+actor.ctj()+" skill="+skill
                +" startToReleaseMs="+(end-cast.start)/1000000
                +" observedStartAckMs="+(cast.acknowledged==0?"unobserved":Long.toString((cast.acknowledged-cast.start)/1000000))
                +" observedReadyToReleaseMs="+(cast.ready==0?"unobserved":Long.toString((end-cast.ready)/1000000)));
    }

    static synchronized jei locked(lzi actor,int skill,Profile profile) {
        Windup pose=LOCKED.remove(actor);
        if(pose==null||pose.skill!=skill||System.nanoTime()-pose.time>30_000_000_000L)return null;
        return adjusted(pose.direction,profile,pose.distance,pose.height);
    }
    static SFVector3 forward(jei rotation) { return jei.a(rotation,new SFVector3(0,0,1)); }
    static jei apply(jei direction,Profile profile,SFVector3 origin,kfz target) {
        if(direction==null||profile==null||((profile.height==null||profile.height==0)
                &&(profile.spread==null||profile.spread==0)))return direction;
        return adjusted(forward(direction),profile,SFVector3.distance(origin,target.getPosition()),target.bZG());
    }
    private static jei adjusted(SFVector3 direction,Profile p,float distance,float height) {
        ThreadLocalRandom random=ThreadLocalRandom.current();
        SFVector3 vector=biased(direction,p,distance,height,random.nextDouble(),random.nextDouble());
        return vector==null?null:jei.cy(vector);
    }

    static SFVector3 biased(SFVector3 d,Profile p,float distance,float height,double u,double v) {
        if(d==null||!Float.isFinite(distance)||!Float.isFinite(height))return null;
        double length=Math.max(.75,distance);
        double x=d.x,y=d.y+(p.height==null?0:p.height*height/length),z=d.z;
        double size=Math.sqrt(x*x+y*y+z*z);
        if(!(size>1e-5)||!Double.isFinite(size))return null;
        x/=size;y/=size;z/=size;
        double horizontal=Math.hypot(x,z);
        double ax=horizontal>1e-6?-z/horizontal:1,az=horizontal>1e-6?x/horizontal:0;
        double c=p.spread==null?1:1-u*(1-Math.cos(Math.toRadians(p.spread))),s=Math.sqrt(Math.max(0,1-c*c));
        double a=s*Math.cos(v*2*Math.PI),b=s*Math.sin(v*2*Math.PI);
        return new SFVector3((float)(x*c+ax*a+y*az*b),(float)(y*c+(z*ax-x*az)*b),(float)(z*c+az*a-y*ax*b));
    }
}
