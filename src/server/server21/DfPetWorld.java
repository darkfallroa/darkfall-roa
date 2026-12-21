import dfhost.HostBridge;
import dfhost.pets.PetWorldFrame;
import dfhost.proxy.Roa64PetCollection;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;
import spenefett.gamelogic.framework.object.ai.util.SFAINavMeshGenerator$SFAINavMeshType;
import spenefett.gamelogic.framework.objectspace.SFSystemObjectSpace$States;
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;


public final class DfPetWorld {
    private static final AtomicLong serial=new AtomicLong(System.currentTimeMillis()*1024);
    private static final Map<Integer,GamePet> game=new HashMap<Integer,GamePet>();
    private static final Map<Long,AiPet> ai=new HashMap<Long,AiPet>();
    private static final Map<Long,Long> retired=new HashMap<Long,Long>();
    private static boolean probed;
    private static long probeStarted;
    private static final class GamePet {
        jis owner; String pet,nickname; long generation,nextHeartbeat,requested; boolean instance,confirmed,stowed;
    }
    private static final class AiPet {
        long owner,generation,seen,nextTry,created; String pet,nickname; SFVector3 position; float yaw;
        DfPetSpawnpoint point; boolean announced;
    }
    private static int node(){return Integer.getInteger("dfhost.nodeId",300);}
    private static int aiNode(){return Integer.getInteger("dfhost.pets.aiNode",400);}
    private static boolean enabled(){return "roa64".equals(System.getProperty("dfhost.clientProfile"));}
    public static String active(jis owner){GamePet p=game.get(owner.getGUID().getObjectSpaceGUID());return p!=null&&p.owner==owner&&p.confirmed?p.pet:"";}
    public static String summon(jis owner,String pet,String nickname){
        if(!enabled()||owner==null||owner.bQR()==null)return "pet_error_retry";
        try{Roa64PetCollection.reply(Collections.singletonMap(pet,nickname),pet,"");}
        catch(Exception invalid){return "pet_error_retry";}
        int type=hsj.bvJ().getType(pet),root=hsj.bvJ().getType("r_Pets");

        if(root<=0||type<=0||!hsj.bvJ().isDescendant(type,root))return "pet_error_retry";
        int character=owner.getGUID().getObjectSpaceGUID();GamePet prior=game.get(character);
        if(prior!=null&&prior.owner==owner&&prior.pet.equals(pet)){dismiss(owner);return "";}
        dismiss(owner);
        GamePet p=new GamePet();p.owner=owner;p.pet=pet;p.nickname=nickname;p.generation=serial.incrementAndGet();
        p.requested=System.currentTimeMillis();game.put(character,p);
        tick(p,p.requested);return game.get(character)==p?"":"pet_error_retry";
    }
    public static void nickname(jis owner,String pet,String nickname){
        GamePet p=game.get(owner.getGUID().getObjectSpaceGUID());
        if(p!=null&&p.owner==owner&&p.pet.equals(pet)){p.nickname=nickname;p.nextHeartbeat=0;}
    }
    public static void dismiss(jis owner){
        if(owner==null||owner.getGUID()==null)return;
        GamePet p=game.get(owner.getGUID().getObjectSpaceGUID());
        if(p==null||p.owner!=owner)return;
        game.remove(owner.getGUID().getObjectSpaceGUID());send(p,PetWorldFrame.DISMISS,null);
    }
    private static boolean send(GamePet p,int action,SFVector3 at){
        SFVector3 where=at==null?new SFVector3():at;
        PetWorldFrame message=new PetWorldFrame(action,p.generation,p.pet,p.nickname,where.x,where.y,where.z,0,0);
        return HostBridge.routerIfAny()!=null&&HostBridge.routerIfAny().sendFrame(PetWorldFrame.TYPE,
            p.owner.getGUID().getGUID(),PetWorldFrame.service(aiNode()),message.encode());
    }
    private static void changed(jis owner){DfPetCollections.worldChanged(owner);}
    private static void tick(GamePet p,long now){
        beo body=p.owner.bQR();keb state=body==null||body.iH()==null?null:body.iH().LI();
        if(jej.gcl.br(p.owner.getGUID())!=p.owner||state==null||!state.isAlive()||p.owner.uD()<1024){dismiss(p.owner);changed(p.owner);return;}
        boolean combat=body.aup()!=null&&body.aup().getAttributeMap().containsKey(Integer.valueOf(4102))&&body.aup().pr(4102);
        boolean stow=state.bXY()||combat;
        if(stow){if(!p.stowed){send(p,PetWorldFrame.DISMISS,null);p.stowed=true;p.instance=false;}return;}
        if(p.stowed){p.stowed=false;p.generation=serial.incrementAndGet();p.requested=now;p.nextHeartbeat=0;}
        if(!p.instance&&now-p.requested>12000){dismiss(p.owner);changed(p.owner);HostBridge.hostLog("pets: summon timed out; no toy consumed");return;}
        if(now<p.nextHeartbeat)return;p.nextHeartbeat=now+1000;
        SFVector3 at=body.bu()==null?null:body.bu().getPosition();if(at==null)return;
        if(!send(p,p.instance?PetWorldFrame.HEARTBEAT:PetWorldFrame.SUMMON,at)&&!p.confirmed){dismiss(p.owner);changed(p.owner);}
    }
    public static void tickGame(){
        if(!enabled())return;long now=System.currentTimeMillis();
        for(GamePet p:new ArrayList<GamePet>(game.values()))tick(p,now);
        if(Boolean.getBoolean("dfhost.pets.probe")&&!probed){
            int character=Integer.getInteger("dfhost.pets.probeCharacter",50000);
            kof object=jej.gcl.br(new SFGUID(node(),character,50));
            if(object instanceof jis&&((jis)object).bQR()!=null&&((jis)object).uD()>=1024){
                jis owner=(jis)object;
                if(probeStarted==0){String result=summon(owner,"r_Pet Goblin Scout","Scout");
                    if(result.isEmpty()){probeStarted=now;HostBridge.hostLog("pets-probe: requested temporary owner-bound Goblin Scout");}
                }else if(now-probeStarted>45000){dismiss(owner);probed=true;HostBridge.hostLog("pets-probe: temporary pet retired; account collection/inventory unchanged");}
            }
        }
    }
    public static void handle(long source,long target,byte[] bytes)throws Exception{
        PetWorldFrame message=PetWorldFrame.decode(bytes);
        if(message.action==PetWorldFrame.STATUS){
            SFGUID dst=new SFGUID(target);GamePet p=game.get(dst.getObjectSpaceGUID());
            if(p==null||p.generation!=message.generation||p.owner.getGUID().getGUID()!=target)return;
            if(p.stowed)return;
            if(message.status==0){p.instance=true;p.confirmed=true;changed(p.owner);}
            else{dismiss(p.owner);changed(p.owner);}
            return;
        }
        Long seen=retired.get(source);AiPet p=ai.get(source);
        if(message.action==PetWorldFrame.DISMISS){
            if(p!=null&&message.generation>=p.generation)remove(p,"Dismissed by owning game node");
            if(seen==null||message.generation>seen)retired.put(source,message.generation);
            return;
        }
        if(seen!=null&&message.generation<=seen||p!=null&&message.generation<p.generation)return;
        if(p==null||message.generation>p.generation){
            if(message.action!=PetWorldFrame.SUMMON)return;
            if(p!=null)remove(p,"Replaced by a new summon");
            if(ai.size()>=128)return;
            p=new AiPet();p.owner=source;p.generation=message.generation;p.pet=message.pet;p.nickname=message.nickname;ai.put(source,p);
        }
        if(!p.pet.equals(message.pet))return;
        p.nickname=message.nickname;p.position=new SFVector3(message.x,message.y,message.z);p.yaw=message.yaw;p.seen=System.currentTimeMillis();
        if(p.point!=null)p.point.ownerPosition(p.position,p.nickname);
    }
    private static void acknowledge(AiPet p,int status){
        PetWorldFrame message=new PetWorldFrame(PetWorldFrame.STATUS,p.generation,"","",0,0,0,0,status);
        HostBridge.routerIfAny().sendFrame(PetWorldFrame.TYPE,PetWorldFrame.service(node()),p.owner,message.encode());
    }
    private static void remove(AiPet p,String reason){
        ai.remove(p.owner);retired.put(p.owner,p.generation);if(p.point!=null)p.point.retire(reason);
    }
    public static void tickAi(){
        if(!enabled())return;long now=System.currentTimeMillis();
        for(AiPet p:new ArrayList<AiPet>(ai.values())){
            if(now-p.seen>15000){remove(p,"Owner heartbeat expired");continue;}
            if(p.point==null&&now>=p.nextTry){p.nextTry=now+1000;
                try{p.point=create(p);if(p.point!=null)p.created=now;}
                catch(dfhost.terrain.WorldEditNavigation.Preparing pending){continue;}
                catch(Exception error){acknowledge(p,1);remove(p,"Creation refused: "+error);HostBridge.hostLog("pets: creation refused "+error);continue;}
            }
            if(p.point!=null){
                if(p.point.retired()||p.announced&&jej.gcl.br(p.point.getGUID())!=p.point){acknowledge(p,1);remove(p,"Pet world object was removed");}


                else if(p.point.spawned()&&!p.announced){p.announced=true;acknowledge(p,0);}
                else if(!p.point.ready()&&now-p.created>30000){acknowledge(p,1);remove(p,"Pet body did not initialize within 30 seconds");}
            }
        }

        if(retired.size()>4096){long before=(now-3600000)*1024;for(Iterator<Long> it=retired.values().iterator();it.hasNext();)if(it.next()<before)it.remove();}
    }
    private static DfPetSpawnpoint create(AiPet p)throws Exception{
        Object system=jej.gcl.bx(bvd.cUN);
        if(!(system instanceof ipe)||((ipe)system).kxp!=SFSystemObjectSpace$States.STATE_SYNCHRONIZING)
            return null;
        int type=hsj.bvJ().getType(p.pet),root=hsj.bvJ().getType("r_Pets");
        if(type<=0||root<=0||!hsj.bvJ().isDescendant(type,root))throw new IllegalArgumentException("Ground pet identity required");
        if(!hsj.bwl().containsKey(type))keo.qg(p.pet);
        auo info=(auo)hsj.bwl().get(type);
        if(info==null||!info.isValid()||!info.EH().isEmpty())throw new IllegalStateException("Missing/passive pet definition required");
        SFVector3 at=p.position.createCopy();
        dfhost.services.GmSpawnSupport.prepareAuthoring(at.x,at.y,at.z,60,new float[][]{{at.x,at.y,at.z}});
        String[] ground=dfhost.services.GmSpawnSupport.authoringGround(at.x,at.y,at.z);
        if(ground==null)throw new IllegalStateException("No safe owner ground for pet");
        DfPetSpawnpoint point=new DfPetSpawnpoint(new SFGUID(p.owner),at,p.nickname);
        fro ids=jej.gcl.bt(bvd.cVt);SFGUID guid=ids.DT();ids.ho(guid);point.setGUID(guid);
        point.setName("personal_pet_"+new SFGUID(p.owner).getObjectSpaceGUID());point.setObjectDescriptionFilename("personal_pet");
        point.setPosition(at);point.setRadius(60);point.fr(1440);point.fq(1440);point.an(.1);point.pI(1);point.pH(1);
        Map<String,Integer> resources=new HashMap<String,Integer>();resources.put(p.pet,100);point.k(resources);
        point.hI(ground[0]);point.b(SFAINavMeshGenerator$SFAINavMeshType.NORMAL);
        jej.gcl.bx(bvd.cVt).a(point);return point;
    }
    private DfPetWorld(){}
}
