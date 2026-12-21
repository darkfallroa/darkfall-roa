package dfhost.services;

import spenefett.util.SFGUID;


public final class GroundMobStability {
    private static final boolean ENABLED=Boolean.getBoolean("dfhost.ai.groundMobStability");
    private static final boolean PATROL=Boolean.getBoolean("dfhost.ai.patrolIdleRecovery");
    private static final boolean MELEE_BRAKE=Boolean.getBoolean("dfhost.ai.meleeRecoveryBrake");
    private static final long PROBE_NS=120_000_000L, SAMPLE_NS=420_000_000L, RETRY_NS=650_000_000L;

    static final class State {
        int direction=-1, blocked=-1;
        long since, retry, probe;
        float x,z;

        boolean permits(int requested,float x,float z,long now) {
            if(requested==blocked && now<retry)return false;
            if(direction!=requested || now-since>2*SAMPLE_NS) {
                resetSample(requested,x,z,now);
                return true;
            }
            if(now-since<SAMPLE_NS)return true;
            if(Math.hypot(this.x-x,this.z-z)<.13) {
                block(requested,now);
                return false;
            }
            resetSample(requested,x,z,now);
            return true;
        }

        private void resetSample(int requested,float x,float z,long now) {
            direction=requested;this.x=x;this.z=z;since=now;
        }

        void block(int requested,long now) {
            blocked=requested;retry=now+RETRY_NS;
            direction=-1;
        }

        void stopped() { direction=-1; }
    }

    static boolean enabled() { return ENABLED; }

    private static int meleeBrakes;

    public static void meleeFinished(SFGUID owner,int resource) {
        if(!MELEE_BRAKE || resource<=0 || owner==null || NativeServices.OWN_NODE!=400
            || owner.getNodeID()!=NativeServices.OWN_NODE || owner.getObjectSpaceGUID()<1100000
            || owner.getObjectSpaceGUID()>=1200000)return;
        NativeServices service=NativeServices.instance();
        if(service!=null && groundMonster(service.data,resource) && service.walk.brakeForward(owner) && meleeBrakes++<16)
            NativeServices.log("mob movement: cleared forward carry after melee "+owner+" type="+resource);
    }

    static boolean groundMonster(DataFiles data,int resource) {
        DataFiles.TreeEntry ground=data.treeEntry("r_Grounded Monsters");
        return ground!=null && resource!=ground.type && data.treeDescends(resource,ground.type);
    }

    static final class Patrol {
        long observed, since=-1, retry, lastStop=-1, motionSince=-1;
        float x,z,attempted,anchorX,anchorZ;

        boolean record(float x,float z,float step,long now) {
            if(now<retry || step<=0f)return false;
            if(since<0) { this.x=x;this.z=z;since=now; }
            attempted+=step;
            if(Math.hypot(this.x-x,this.z-z)>=.17) { reset();return false; }
            if(now-since<650_000_000L || attempted<.32f)return false;
            retry=now+850_000_000L;
            reset();
            return true;
        }

        void reset() { since=-1;attempted=0f; }
        void observeSkill(boolean movingSkill,float x,float z,long now) {

            if(!movingSkill || waiting(now)) { motionSince=-1;return; }
            if(motionSince<0 || Math.hypot(x-anchorX,z-anchorZ)>=.20) {
                motionSince=now;anchorX=x;anchorZ=z;
            } else if(now-motionSince>=700_000_000L) {
                retry=now+850_000_000L;
                motionSince=-1;
                reset();
            }
        }
        boolean waiting(long now) { return now<retry; }
        boolean signalStop(long now) {
            if(!waiting(now) || lastStop>=0 && now-lastStop<200_000_000L)return false;
            lastStop=now;
            return true;
        }
    }

    public static boolean patrol(SFGUID engine,boolean idle,boolean movingSkill,long now) {
        if(!PATROL)return false;
        NativeServices service=NativeServices.instance();
        return service!=null && service.sensors.patrol(engine,idle,movingSkill,now);
    }

    public static boolean allowPatrol(SFGUID engine) {
        if(!PATROL)return true;
        NativeServices service=NativeServices.instance();
        return service==null || service.sensors.allowPatrol(engine,System.nanoTime());
    }

    static boolean patrolEnabled() { return PATROL; }

    public static boolean allow(SFGUID engine,int direction) {
        if(!ENABLED || direction<0 || direction>3)return true;
        NativeServices service=NativeServices.instance();
        return service==null || service.sensors.groundOrder(engine,direction,System.nanoTime());
    }

    public static void stopped(SFGUID engine) {
        if(!ENABLED)return;
        NativeServices service=NativeServices.instance();
        if(service!=null)service.sensors.groundStopped(engine);
    }

    static boolean probeDue(State state,long now) {
        if(now-state.probe<0)return false;
        state.probe=now+PROBE_NS;
        return true;
    }

    static float[] heading(int command,double yaw) {
        float x=command==2?-1f:command==3?1f:0f,z=command==0?-1f:command==1?1f:0f;
        float c=(float)Math.cos(yaw),s=(float)Math.sin(yaw);
        return new float[]{c*x+s*z,-s*x+c*z};
    }

    private GroundMobStability() {}
}
