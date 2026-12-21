package dfhost;
import dfhost.cluster.NodeLink;
import java.util.concurrent.ArrayBlockingQueue;


public final class Roa64StoreRelay {
    private static final ArrayBlockingQueue<NodeLink.Frame> queue=new ArrayBlockingQueue<NodeLink.Frame>(64);
    private static java.lang.reflect.Method handle,tick;
    public static void offer(NodeLink.Frame frame){
        if(frame.payload.length<=264&&!queue.offer(frame))HostBridge.hostLog("store: queue full; no token consumed");
    }
    public static void tick()throws Exception{
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        if(handle==null){Class<?> type=Class.forName("DfStoreCharacters");handle=type.getMethod("handle",long.class,long.class,byte[].class);tick=type.getMethod("tick");}
        for(int i=0;i<8;i++){NodeLink.Frame frame=queue.poll();if(frame==null)break;
            try{handle.invoke(null,frame.src,frame.dst,frame.payload);}catch(Exception error){HostBridge.hostLog("store: request failed without acknowledgement: "+error);}}
        tick.invoke(null);
    }
    private Roa64StoreRelay(){}
}
