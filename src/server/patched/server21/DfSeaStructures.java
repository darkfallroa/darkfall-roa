import java.lang.reflect.Field;
import java.util.Map;
import spenefett.util.SFVector3;


public final class DfSeaStructures {
    private static final String[] FILES={"r04_sea_structure.xml","l27_sea_structure.xml"};
    private static final au[] definitions=new au[FILES.length];
    private static final boolean[] sent=new boolean[FILES.length],ready=new boolean[FILES.length];
    private static boolean failed;
    private static double next;
    public static void tick() {
        if(failed||!"roa64".equals(System.getProperty("dfhost.clientProfile"))||jej.gcl==null)return;
        Object value=jej.gcl.br(bvd.cWP);
        if(!(value instanceof eup))return;
        eup manager=(eup)value;
        double now=manager.getMessageDelegator().yx().TotalTime;
        if(now<20||now<next)return;next=now+2;
        try {
            Field field=eup.class.getDeclaredField("fBO");field.setAccessible(true);
            Map objects=(Map)field.get(manager);
            for(int i=0;i<FILES.length;i++) {
                if(ready[i])continue;
                if(definitions[i]==null)definitions[i]=new iwu().oO(FILES[i]);
                if(definitions[i]==null)continue;
                gyu base=definitions[i].T();
                if(base==null)throw new IllegalStateException("Sea structure has no base: "+FILES[i]);
                boolean found=false;
                for(Object object:objects.values())if(object instanceof frf) {
                    frf prop=(frf)object;
                    if(prop.br()!=base.br()||prop.bu()==null)continue;
                    SFVector3 p=prop.bu().getPosition(),at=base.Hl();
                    if(p==null||Math.abs(p.x-at.x)>.01||Math.abs(p.y-at.y)>.01||Math.abs(p.z-at.z)>.01)continue;
                    found=true;sent[i]=true;
                    if(prop.bu().isReadyToRun()) {
                        ready[i]=true;
                        dfhost.HostBridge.hostLog("sea-structures: READY "+definitions[i].X()+" guid="+prop.getGUID()+" at "+p);
                    }
                    break;
                }
                if(!found&&!sent[i]) {
                    lkj request=(lkj)manager.getMessageDelegator().a(25345,manager.getGUID(),bvd.cWP);
                    request.S(base.br());request.setPosition(new SFVector3(base.Hl()));request.setRotation(new jei(base.Hm()));
                    request.ep(false);request.j(17018+i);manager.getMessageDelegator().w(request);sent[i]=true;
                    dfhost.HostBridge.hostLog("sea-structures: queued "+definitions[i].X()+" at "+base.Hl());
                }
            }
        }catch(Throwable error){failed=true;dfhost.HostBridge.hostLog("sea-structures: restoration stopped: "+error);}
    }
    private DfSeaStructures() { }
}
