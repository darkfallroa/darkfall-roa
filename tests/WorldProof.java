package dfhost.frontend;

import dfhost.net.Record;
import dfhost.proxy.ProxyCodec;
import dfhost.proxy.ProxyTable;
import static dfhost.frontend.Simulator.*;

final class WorldProof {
    static final int[] schools={279642380,2740974,207619574,256417439,819948664,54548289,243900648,969839552,788528473,215150587};
    static final int[] spells={785141165,7811097,536495744,1019197053,143567708,365997852,20752836,1214814874,239435128,226019240};
    static final java.util.Map<Integer,Long> objects=new java.util.HashMap<Integer,Long>();
    static final String[] impacts={"se_air_ball_lightning_impact01","se_arc_sacred_missile_impact",
        "se_em_acid_arrow_impact01","se_fm_firebolt_impact01","se_gm_rend_impact",
        "se_lm_mana_missile_impact01","se_nm_cursed_bolt_impact","se_arc_sacred_missile_impact",
        "se_wat_icicle_impact01","se_wc_needles_impact"};
    static final java.util.Set<Integer> confirmed=new java.util.HashSet<Integer>();
    static int released;
    static long actor,inventory,bag,hand;
    static int current;
    static final java.util.Map<Integer,Float> vitals=new java.util.HashMap<Integer,Float>();
    static final java.util.Set<Integer> consumed=new java.util.HashSet<Integer>();
    static boolean requested,spawned;
    static void note(Msgs m,LiveClient lc,Record r){
        if(r.type!=368&&r.type!=758)return;
        try{
            Object data=dec(m,r);
            long guid=m.getGuid(data,"bT");
            if(requested && m.getInt(data,"aJE")==103740 && m.getInt(data,"ObjectType")!=13 && m.getInt(data,"ObjectType")!=37){
                spawned=true;
                trace("Bluetail object received");
            }
            if(Guid.os(guid)!=lc.characterId)return;
            if(actor!=0&&Guid.obj(guid)==Guid.obj(actor)&&m.getInt(data,"aGI")==4){
                Object list=m.get(data,"Li");
                for(int i=0;list!=null&&i<java.lang.reflect.Array.getLength(list);i++){
                    Object entry=java.lang.reflect.Array.get(list,i);
                    if(entry==null)continue;
                    try{
                        int id=m.getInt(entry,"tj");
                        if(id!=384&&id!=400)continue;
                        float value=((Number)m.get(entry,"ake")).floatValue();
                        Float before=vitals.put(id,value);
                        if(current!=0&&before!=null&&value<before-0.1f){
                            trace("Spent "+id+" on "+current+" delta "+(before-value));
                            if(id==384)consumed.add(current);
                        }
                    }catch(Exception unrelated){}
                }
            }
            if(m.getInt(data,"ObjectType")==114)actor=Guid.make(lc.login.resp.value34,lc.characterId,Guid.obj(guid));
            if(m.getInt(data,"ObjectType")==55){
                inventory=guid;
                Object attrs=m.get(data,"Li");
                for(int i=0;attrs!=null&&i<java.lang.reflect.Array.getLength(attrs);i++){
                    Object attr=java.lang.reflect.Array.get(attrs,i);
                    if(attr==null||!attr.getClass().getSimpleName().equals("cdp"))continue;
                    long container=m.getGuid(attr,"GUID");
                    long id=Guid.make(lc.node,Guid.os(container),Guid.obj(container));
                    int slot=m.getInt(attr,"dzG");
                    if(slot==0)bag=id;
                    if(slot==3)hand=id;
                }
            }
            objects.put(m.getInt(data,"aJE"),guid);
        }catch(Exception unsupported){}
    }
    static void send(Msgs m,LiveClient p,int proxy,long src,long dst,Object... fields)throws Exception{
        Object packet=m.create(proxy,src,dst);
        for(int i=0;i<fields.length;i+=2)m.set(packet,(String)fields[i],fields[i+1]);
        Record base=toRecord(m.toFrame(packet));
        byte[] b=base.payload;
        if(proxy==471){
            byte[] expanded=new byte[b.length+9];
            System.arraycopy(b,0,expanded,0,5);
            System.arraycopy(b,5,expanded,14,b.length-5);
            b=expanded;
        }else if(proxy==389){
            byte[] move=new byte[b.length+3];
            move[1]=b[0];
            System.arraycopy(b,1,move,3,10);
            move[13]=1;
            System.arraycopy(b,11,move,14,b.length-11);
            b=move;
        }else if(proxy==929){
            java.io.ByteArrayOutputStream out=new java.io.ByteArrayOutputStream();
            out.write(b,0,9);
            int cursor=9;
            for(int i=0;i<(b[7]&255);i++){
                out.write(b,cursor,5);
                out.write(new byte[2]);
                out.write(b,cursor+5,4);
                out.write(new byte[4]);
                out.write(b,cursor+9,8);
                out.write(new byte[2]);
                cursor+=17;
            }
            if(cursor!=b.length)throw new IllegalStateException("Inventory layout");
            b=out.toByteArray();
        }
        p.login.c.send(new Record(proxy,b,src,dst));
    }
    static Object position(Msgs m,Record world)throws Exception{
        byte[] b=world.payload;
        java.nio.ByteBuffer buf=java.nio.ByteBuffer.wrap(b).order(java.nio.ByteOrder.LITTLE_ENDIAN);
        for(int i=0;i<4;i++){
            if(i==2)buf.getInt();
            int len=buf.getShort()&65535;
            if(len==65281)len=buf.getInt();
            if(len!=65535)buf.position(buf.position()+len);
        }
        int split=buf.position()+2;
        if((b[split]|b[split+1]|b[split+2])!=0)throw new IllegalStateException("World entry layout");
        byte[] legacy=java.util.Arrays.copyOf(b,b.length-3);
        System.arraycopy(b,split+3,legacy,split,b.length-3-split);
        return m.get(m.decode(world.type,legacy,world.src,world.dst),"aCl");
    }
    static void grant(Msgs m,LiveClient p)throws Exception{
        long source=Guid.make(p.node,p.characterId,1000004);
        Class<?> kind=Class.forName("amg");
        Object list=java.lang.reflect.Array.newInstance(kind,20);
        for(int i=0;i<20;i++){
            Object grant=kind.newInstance();
            m.set(grant,"SkillType",i<10?schools[i]:spells[i-10]);
            m.set(grant,"SkillLevel",100f);
            java.lang.reflect.Array.set(list,i,grant);
        }
        Object create=m.create(706,source,Guid.make(p.login.resp.value34,p.characterId,0));
        m.set(create,"bt",134);
        m.set(create,"SourceObjectGUID",actor);
        m.set(create,"TargetObjectGUID",actor);
        m.set(create,"apl",list);
        m.set(create,"apm",true);
        send(m,p,1376,source,actor,"bJ",create);
        int[] items={100763,101404,100503,100676,100540,101405,101393,103738};
        Class<?> resource=Class.forName("ft");
        Object supplies=java.lang.reflect.Array.newInstance(resource,items.length);
        for(int i=0;i<items.length;i++){
            Object item=resource.newInstance();
            m.set(item,"ResourceType",items[i]);
            m.set(item,"jW",i==0||items[i]==103738?1:80);
            java.lang.reflect.Array.set(supplies,i,item);
        }
        send(m,p,929,Guid.make(p.node,14,127),actor,"ConfigType",1,"ctM",supplies,"ctN",false,"ctO",false);
    }
    static void casting(Msgs m,LiveClient p,Object pos,int step)throws Exception{

        if(step==0){
            if(actor==0)throw new IllegalStateException("No character object");
            grant(m,p);
        }else if(step==1){
            int learned=0;
            for(int spell:spells)if(objects.containsKey(spell))learned++;
            trace("Spell objects "+learned+" staff "+objects.containsKey(100763));
            if(learned!=spells.length||!objects.containsKey(100763))throw new IllegalStateException("GM grant incomplete");
            trace("Inventory "+Guid.obj(inventory)+" bag "+Guid.obj(bag)+" hands "+Guid.obj(hand));
            if(inventory==0||hand==0||bag==0)throw new IllegalStateException("Inventory unavailable");
            if(objects.containsKey(100763))send(m,p,389,Guid.make(p.node,p.characterId,10025),actor,"dZf",bag,"dZg",objects.get(100763),"dZi",hand,"dZj",hand,"dZh",inventory,"GU",0,"bu",77);
        }else if(step==36){
            if(!objects.containsKey(103738))throw new IllegalStateException("Missing figurine");
            java.lang.reflect.Constructor<?> rotation=Class.forName("jei").getDeclaredConstructor(float.class,float.class,float.class,float.class);
            rotation.setAccessible(true);
            send(m,p,471,objects.getOrDefault(174458311,Guid.make(p.node,p.characterId,1000004)),actor,
                "ConfigType",36,"hQ",15,"SkillType",174458311,"TargetObjectGUID",objects.get(103738),
                "TargetResourceType",103738,"Position",pos,"Rotation",rotation.newInstance(0f,0f,0f,1f),"hT",0.5d);
            requested=true;
            trace("Figurine used");
        }else if(step==2){
            send(m,p,471,objects.getOrDefault(655643382,Guid.make(p.node,p.characterId,1000004)),actor,"ConfigType",0,"hQ",1,"SkillType",655643382);
        }else{
            int i=step/3-1,phase=step%3;
            // Repeat the first cast once initial mana has been observed on a fresh character.
            int skill=spells[i%spells.length];
            Long src=objects.get(skill);
            if(src==null){if(phase==0)trace("Missing "+skill);return;}
            if(phase==0){
                current=skill;released=0;
                long source=Guid.make(p.node,p.characterId,1000004);
                for(int attr:new int[]{352,384,400}){
                    Object refill=m.create(995,source,actor);
                    m.set(refill,"cpc",4);
                    m.set(refill,"AttributeType",attr);
                    send(m,p,1376,source,actor,"bJ",refill);
                }
                send(m,p,471,src,actor,"ConfigType",0,"hQ",i+2,"SkillType",skill);
            }
            if(phase==1)send(m,p,474,src,actor,"hQ",i+2,"hR",4,"SkillType",skill,"hS",false);
            if(phase==2){
                java.lang.reflect.Constructor<?> rotation=Class.forName("jei").getDeclaredConstructor(float.class,float.class,float.class,float.class);
                rotation.setAccessible(true);
                send(m,p,474,src,actor,"hQ",i+2,"hR",5,"SkillType",skill,"hS",true,"Position",pos,"Rotation",rotation.newInstance(0f,0f,0f,1f),"hT",0.5d);
                released=skill;trace("Release requested "+skill);
            }
        }
    }
    static void trace(String value)throws Exception{
        java.nio.file.Files.write(java.nio.file.Paths.get("school-proof.txt"),(value+"\n").getBytes("UTF-8"),java.nio.file.StandardOpenOption.CREATE,java.nio.file.StandardOpenOption.APPEND);
    }
    static void run(Login login,String account,int id) throws Exception {
        Msgs messages=new Msgs(new ProxyCodec(ProxyTable.loadDefault()));
        LiveClient player=new LiveClient(account);
        player.login=login;
        int node=player.node=login.resp.clientNodeId;
        int offset=50+Guid.osOffset(login.resp.value34);
        player.systemOs=Guid.make(node,offset,0);
        long lobby=Guid.make(node,1,1), creator=Guid.make(node,21,3);
        login.c.send(toRecord(bsu(messages,Guid.make(node,14,102),Guid.make(node,1800,2),0,0,player.systemOs,-1L,500)));
        Object select=messages.create(Msgs.P_BNA,Guid.make(node,offset,61),lobby);
        long destination=Guid.make(101,8,8);
        long identity=Guid.make(300,id,50);
        if(id==0){
        messages.set(select,"gQ",0L);
        login.c.send(toRecord(messages.toFrame(select)));
        boolean observer=account.equals("Observer");
        Object make=messages.create(Msgs.P_EVO,creator,lobby);
        messages.set(make,"dSl",characterSheet(observer?"Copper":"Amber",observer?"Bloom":"Spark"));
        login.c.send(toRecord(messages.toFrame(make)));
        Record created=liveAwait(messages,player,Msgs.P_AKJ,35000);
        if(created==null)System.exit(11);
        destination=created.src;
        identity=messages.getGuid(dec(messages,created),"gQ");
        }
        player.characterId=Guid.os(identity);
        if(player.characterId<50000)System.exit(12);
        messages.set(select,"gQ",identity);
        login.c.send(toRecord(messages.toFrame(select)));
        if(id==0){
        Object enter=messages.create(640,creator,destination);
        messages.set(enter,"M",player.characterId);
        login.c.send(toRecord(messages.toFrame(enter)));
        }
        Record world=liveAwait(messages,player,411,30000);
        if(world==null)System.exit(13);
        login.c.send(toRecord(messages.toFrame(messages.create(414,world.dst,world.src))));
        Record spawn=liveAwait(messages,player,50,20000);
        if(spawn==null)System.exit(14);
        login.c.send(toRecord(messages.toFrame(messages.create(416,world.dst,spawn.src))));
        Object chat=messages.create(230,Guid.make(node,21,6),Guid.make(101,8,6));
        messages.set(chat,"dNi",1);
        messages.set(chat,"dNk","!gm online");
        login.c.send(toRecord(messages.toFrame(chat)));
        boolean exercise="1".equals(System.getenv("ROA_SCHOOL_TEST"));
        boolean gm=exercise&&account.equals("Sample");
        long next=System.currentTimeMillis()+4000;
        int step=0;
        if(gm)java.nio.file.Files.write(java.nio.file.Paths.get("school-proof.txt"),new byte[0]);
        Object pos=gm?position(messages,world):null;
        long end=System.currentTimeMillis()+(exercise?74000:20000);
        java.util.Set<Integer> origins=new java.util.TreeSet<Integer>();
        int undecoded=0;
        int count=0; long last=0;
        while(System.currentTimeMillis()<end){
            if(gm&&step<37&&System.currentTimeMillis()>=next){
                try{casting(messages,player,pos,step);}
                catch(Exception error){trace("Step "+step+" failed "+error.getClass().getSimpleName());throw error;}
                next=System.currentTimeMillis()+(step==0?5500:step<3?2500:step%3==0?1750:step%3==1?180:2600);
                step++;
            }
            Record update=nextApp(login.c,exercise?80:500);
            if(update!=null && update.type==1652){
                try {
                    java.nio.ByteBuffer wire=java.nio.ByteBuffer.wrap(update.payload).order(java.nio.ByteOrder.LITTLE_ENDIAN);
                    wire.get();
                    int len=wire.getShort()&65535;
                    wire.position(wire.position()+len+8);
                    if(wire.getInt()!=0 || (wire.getShort()&65535)!=240)throw new IllegalStateException("Marker GUID");
                    int legacyId=wire.getShort(wire.position()+2)&65535;
                    wire.getLong();
                    wire.getInt();
                    if(wire.getInt()!=0 || wire.getDouble()!=0 || wire.getShort()!=0 || wire.getShort()!=278)
                        throw new IllegalStateException("Marker position");
                    wire.position(wire.position()+12);
                    int resource=wire.getInt();
                    wire.getDouble();
                    if(wire.hasRemaining())throw new IllegalStateException("Marker length");
                    trace("1652 resource "+resource+" old class "+legacyId+" bytes "+update.payload.length);
                } catch(Exception failure) {
                    trace("1652 decode error "+failure.getClass().getSimpleName());
                    throw failure;
                }
            }
            if(update!=null){
                if(gm){
                    note(messages,player,update);
                    if(update.type==823){
                        // Native effect config 308 has display metadata before its type.
                        java.nio.ByteBuffer fx=java.nio.ByteBuffer.wrap(update.payload).order(java.nio.ByteOrder.LITTLE_ENDIAN);
                        if(fx.remaining()<27||fx.getShort(1)!=308)throw new IllegalStateException("Unexpected effect record");
                        int effect=fx.getInt(23);
                        trace("Effect "+effect+" during "+current);
                        for(int i=0;i<spells.length;i++){
                            if(released==spells[i]&&effect==Math.abs(impacts[i].hashCode()))confirmed.add(released);
                        }
                    }
                    if(update.type==388)trace("Staff moved "+messages.get(dec(messages,update),"eAN"));
                    if(update.type==473||update.type==472){
                        Object response=dec(messages,update);
                        int skill=messages.getInt(response,"SkillType");
                        trace("Server "+update.type+" skill "+skill+" session "+messages.getInt(response,"hQ")
                            +(update.type==473?" config "+messages.getInt(response,"ConfigType"):" stop "+messages.get(response,"aNm")+" "+messages.get(response,"aNl")));
                    }
                }
                if(update.type==265)System.exit(17);
                if(update.type==368||update.type==758){
                    try{
                    Object message=messages.decode(update.type,update.payload,update.src,update.dst);
                    long mesh=messages.getGuid(message,"bT");
                    if((update.type==758||(messages.getInt(message,"aGI")&1)!=0)
                        && PlayerPlaybackClock.remotePlayerMesh(node,player.characterId,mesh,messages.getInt(message,"ObjectType")))
                        origins.add(Guid.os(mesh));
                    }catch(Exception unsupported){
                        undecoded++;
                        java.nio.ByteBuffer bytes=java.nio.ByteBuffer.wrap(update.payload);
                        for(int i=0;i<=update.payload.length-8;i++){
                            for(java.nio.ByteOrder order:new java.nio.ByteOrder[]{java.nio.ByteOrder.LITTLE_ENDIAN,java.nio.ByteOrder.BIG_ENDIAN}){
                                long g=bytes.order(order).getLong(i);
                                if(Guid.node(g)==node&&Guid.obj(g)==10003&&Guid.os(g)!=player.characterId&&Guid.homeNode(Guid.os(g))!=-1)
                                    origins.add(Guid.os(g));
                            }
                        }
                    }
                }
                if(Guid.node(update.dst)==node&&Guid.obj(update.dst)==10003&&Guid.os(update.dst)!=player.characterId
                    && Guid.homeNode(Guid.os(update.dst))!=-1)
                    origins.add(Guid.os(update.dst));
                last=System.currentTimeMillis();
                count++;
            }
        }
        java.nio.file.Files.write(java.nio.file.Paths.get(account.equals("Sample")?"self-a.txt":"self-b.txt"),
            Long.toString(player.characterId).getBytes("US-ASCII"));
        java.nio.file.Files.write(java.nio.file.Paths.get(account.equals("Sample")?"peer-a.txt":"peer-b.txt"),
            origins.toString().getBytes("US-ASCII"));
        java.nio.file.Files.write(java.nio.file.Paths.get(account.equals("Sample")?"undecoded-a.txt":"undecoded-b.txt"),
            Integer.toString(undecoded).getBytes("US-ASCII"));
        if(gm){
            trace("Spells with mana cost "+consumed.size());
            trace("Matching impacts "+confirmed.size());
            if(step!=37||!spawned||confirmed.size()!=spells.length||consumed.size()!=spells.length)throw new IllegalStateException("Incomplete cast proof");
        }
        if(count==0||end-last>3000)System.exit(15);
    }
}
