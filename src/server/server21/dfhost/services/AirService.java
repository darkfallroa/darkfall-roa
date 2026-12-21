package dfhost.services;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;





final class AirService {
    private static final class Point {
        final int id;
        final SFVector3 position, direction;
        final float speed;
        Point(Object value) {
            id=Refl.getInt(value,"kq");
            SFVector3 p=(SFVector3)Refl.getOr(value,"Position",null);
            SFVector3 d=(SFVector3)Refl.getOr(value,"Direction",null);
            speed=Refl.getFloat(value,"Speed");
            if(!finite(p)||!Float.isFinite(speed)||speed<0||speed>300 || (d!=null&&!finite(d)))
                throw new IllegalArgumentException("Invalid flight waypoint");
            position=new SFVector3(p); direction=d==null?null:new SFVector3(d);
        }
    }
    private static final class Controller {
        SFGUID guid, engine, recipient;
        boolean active;
        float speed, acceleration=5f;
        Point[] path=new Point[0];
        int next;
        long moves;
        double nextTrace;
        FlightSegment curve;
        double travelled;
        SFVector3 heading;
    }
    private final NativeServices services;
    private final Map<Long,Controller> controllers=new HashMap<Long,Controller>();
    private final Map<Long,Controller> attached=new HashMap<Long,Controller>();
    private double lastTick=-1;
    private long moves, arrivals;
    private int traceBudget=Boolean.getBoolean("dfhost.air.trace")?64:0;
    private void trace(String text){if(traceBudget>0){traceBudget--;dfhost.HostBridge.hostLog("air-trace: "+text);}}
    AirService(NativeServices services){this.services=services;}
    static boolean finite(SFVector3 p){return p!=null&&Float.isFinite(p.x)&&Float.isFinite(p.y)&&Float.isFinite(p.z);}
    static float approach(float current,float target,float step){return current<target?Math.min(target,current+step):Math.max(target,current-step);}
    static double turn(double current,double target,double limit){
        double difference=Math.atan2(Math.sin(target-current),Math.cos(target-current));
        return current+Math.max(-limit,Math.min(limit,difference));
    }

    synchronized boolean ownsAttachment(Object req){
        SFGUID engine=(SFGUID)Refl.getOr(req,"bT",null),id=(SFGUID)Refl.getOr(req,"iQX",null);
        return (id!=null&&controllers.containsKey(id.getGUID())) || (engine!=null&&attached.containsKey(engine.getGUID()));
    }
    boolean handle(Object req,NativeServices.Stat stat){
        Object response;
        synchronized(this){response=apply(req,stat);}
        if(response!=null)services.sendResponse(response);
        return true;
    }
    private Object apply(Object req,NativeServices.Stat stat){
        SFGUID target=(SFGUID)Refl.getOr(req,"bT",null);
        int result=NativeServices.SF_OK;
        if(Refl.getInt(req,"jsf")==3350){
            int flags=Refl.getInt(req,"dqp");
            Controller c=target==null?null:controllers.get(target.getGUID());
            Point[] points=null;
            try{
                if((flags&8)!=0){
                    Object[] input=(Object[])Refl.getOr(req,"dqq",null);
                    if(input==null||input.length==0||input.length>1024)throw new IllegalArgumentException("Invalid flight path length");
                    points=new Point[input.length];for(int i=0;i<input.length;i++)points[i]=new Point(input[i]);
                }
                if((flags&16)!=0 && (!Float.isFinite(Refl.getFloat(req,"dqr"))||Refl.getFloat(req,"dqr")<=0))
                    throw new IllegalArgumentException("Invalid flight acceleration");
                if((flags&1)!=0&&target!=null){
                    if(c==null){c=new Controller();c.guid=target;controllers.put(target.getGUID(),c);}
                    c.recipient=(SFGUID)Refl.getOr(req,"ada",null);c.active=Refl.getBool(req,"V");
                }
                if(c==null)result=NativeServices.SF_NOT_FOUND;
                else if((flags&2)!=0){controllers.remove(target.getGUID());if(c.engine!=null)attached.remove(c.engine.getGUID());}
                else{
                    if((flags&4)!=0)c.active=Refl.getBool(req,"Active");
                    if((flags&16)!=0)c.acceleration=Refl.getFloat(req,"dqr");
                    if(points!=null){
                        trace("path controller="+c.guid+" engine="+c.engine+" replacesIndex="+c.next
                            +" count="+points.length+" from="+points[0].position+" to="+points[points.length-1].position
                            +" arrivalDirection="+points[points.length-1].direction+" speed="+points[points.length-1].speed);
                        c.path=points;c.next=0;c.curve=null;c.travelled=0;
                    }
                }
            }catch(IllegalArgumentException bad){result=NativeServices.SF_ERROR;}
        }else{
            int flags=Refl.getInt(req,"iQR");Controller c=target==null?null:attached.get(target.getGUID());
            if((flags&8)!=0){
                SFGUID id=(SFGUID)Refl.getOr(req,"iQX",null);c=id==null?null:controllers.get(id.getGUID());
                if(c==null||services.sensors.objectByEngine(target)==null)result=NativeServices.SF_NOT_FOUND;
                else{
                    Controller old=attached.put(target.getGUID(),c);if(old!=null&&old!=c)old.engine=null;
                    if(c.engine!=null&&!c.engine.equals(target))attached.remove(c.engine.getGUID());
                    c.engine=target;
                }
            }
            if((flags&2)!=0&&c==null)result=NativeServices.SF_NOT_FOUND;
        }
        if(!Refl.getBool(req,"awP")&&!(Refl.getBool(req,"jse")&&result!=0)){stat.ignored++;return null;}
        Object reply=Refl.newInstance("cdg");Refl.set(reply,"ada",Refl.getOr(req,"ada",null));
        Refl.set(reply,"pt",Refl.getOr(req,"GUID",null));Refl.set(reply,"ckF",target);Refl.set(reply,"cW",result);
        stat.answered++;if(result!=0)stat.failed++;return reply;
    }
    void tick(double now){
        List<Object> replies=new ArrayList<Object>();
        synchronized(this){
            double dt=lastTick<0?0:Math.max(0,Math.min(.1,now-lastTick));lastTick=now;
            for(Iterator<Controller> it=attached.values().iterator();it.hasNext();){
                Controller c=it.next();SensorService.Obj o=services.sensors.objectByEngine(c.engine);
                if(o==null){it.remove();controllers.remove(c.guid.getGUID());continue;}
                if(!c.active||dt<=0||c.next>=c.path.length||o.remoteReplica||o.remoteDriven)continue;
                Point p=c.path[c.next];float wanted=p.speed;
                if(traceBudget>0 && now>=c.nextTrace){
                    c.nextTrace=now+1;
                    trace("pose controller="+c.guid+" next="+c.next+" position="+o.x+","+o.y+","+o.z
                        +" target="+p.position+" speed="+c.speed+" yaw="+(2*Math.atan2(o.qy,o.qw)));
                }
                c.speed=approach(c.speed,wanted,c.acceleration*(float)dt);
                float remaining=c.speed*(float)dt;
                double turnBudget=Math.toRadians(90)*dt;

                for(int count=0;count<1024&&c.next<c.path.length;count++){
                    p=c.path[c.next];float dx=p.position.x-o.x,dy=p.position.y-o.y,dz=p.position.z-o.z;
                    if(p.direction!=null && FlightSegment.size(p.direction)>1e-6){
                        if(c.curve==null){
                            double yaw=2*Math.atan2(o.qy,o.qw);
                            SFVector3 entry=c.heading==null?new SFVector3((float)-Math.sin(yaw),0,(float)-Math.cos(yaw)):c.heading;
                            c.curve=new FlightSegment(new SFVector3(o.x,o.y,o.z),p.position,entry,p.direction);c.travelled=0;
                        }
                        SFVector3 before=c.curve.direction(c.travelled);
                        double step=c.curve.limitedStep(c.travelled,remaining,turnBudget);
                        c.travelled+=step;
                        SFVector3 at=c.curve.at(c.travelled),heading=c.curve.direction(c.travelled);
                        double yaw=Math.atan2(-heading.x,-heading.z);
                        double pitch=Math.atan2(heading.y,Math.hypot(heading.x,heading.z));
                        double sy=Math.sin(yaw/2),cy=Math.cos(yaw/2),sp=Math.sin(pitch/2),cp=Math.cos(pitch/2);
                        if(step>0){
                            services.sensors.objectMoved(c.engine,at.x,at.y,at.z,(float)(cy*sp),(float)(sy*cp),(float)(-sy*sp),(float)(cy*cp));
                            c.heading=heading;moves++;c.moves++;
                            turnBudget=Math.max(0,turnBudget-FlightSegment.angle(before,heading));
                        }
                        remaining-=step;
                        if(c.travelled+1e-5<c.curve.length)break;
                        c.curve=null;c.travelled=0;replies.add(arrival(c,1,p.id));arrivals++;c.next++;
                        if(c.next==c.path.length){c.speed=0;replies.add(arrival(c,2,p.id));break;}
                        if(remaining<=0)break;
                        continue;
                    }
                    float distance=(float)Math.sqrt(dx*dx+dy*dy+dz*dz);
                    float step=Math.min(remaining,distance);
                    float x=o.x,y=o.y,z=o.z;
                    if(distance>1e-5f){x+=dx/distance*step;y+=dy/distance*step;z+=dz/distance*step;}


                    double yaw=Math.atan2(-dx,-dz);
                    double current=2*Math.atan2(o.qy,o.qw);
                    double actual=turn(current,yaw,turnBudget);
                    if(step>0&&Math.abs(dx)+Math.abs(dz)>1e-5f){
                        turnBudget=Math.max(0,turnBudget-Math.abs(actual-current));
                        yaw=actual;
                        services.sensors.objectMoved(c.engine,x,y,z,0,(float)Math.sin(yaw/2),0,(float)Math.cos(yaw/2));
                    }else services.sensors.objectMoved(c.engine,x,y,z);
                    if(step>0){moves++;c.moves++;}
                    if(step>0)c.heading=FlightSegment.unit(new SFVector3(dx,dy,dz),new SFVector3(0,0,-1));
                    remaining-=step;
                    if(distance>step+1e-4f)break;
                    replies.add(arrival(c,1,p.id));arrivals++;c.next++;
                    if(c.next==c.path.length){c.speed=0;replies.add(arrival(c,2,p.id));break;}
                    if(remaining<=0)break;
                }
            }
        }
        for(Object reply:replies)services.sendResponse(reply);
    }
    private Object arrival(Controller c,int event,int point){
        Object reply=Refl.newInstance("ced");Refl.set(reply,"ada",c.recipient);Refl.set(reply,"ckF",c.guid);
        Refl.set(reply,"cW",0);Refl.set(reply,"dAk",event);Refl.set(reply,"dAl",point);return reply;
    }
    synchronized String report(){return "air: controllers="+controllers.size()+" attached="+attached.size()+" moves="+moves+" arrivals="+arrivals;}
    synchronized long[] progress(int type){
        long[] result=new long[3];
        for(Controller c:attached.values()){
            SensorService.Obj o=services.sensors.objectByEngine(c.engine);
            if(o!=null&&o.type==type){result[0]+=c.moves;result[1]+=c.next;result[2]++;}
        }
        return result;
    }
}
