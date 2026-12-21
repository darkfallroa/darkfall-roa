package dfhost;
import dfhost.cluster.NodeLink;
import java.util.concurrent.ArrayBlockingQueue;


public final class Roa64HarvestRelay {
    private static final ArrayBlockingQueue<NodeLink.Frame> queue=new ArrayBlockingQueue<NodeLink.Frame>(256);
    private static java.lang.reflect.Method handle;
    public static void offer(NodeLink.Frame frame){if(frame.payload.length==16)queue.offer(frame);}
    public static void tick()throws Exception{
        if(!"roa64".equals(System.getProperty("dfhost.clientProfile")))return;
        for(int i=0;i<32;i++){
            NodeLink.Frame frame=queue.poll();if(frame==null)return;
            if(handle==null)handle=Class.forName("DfHarvestNodes").getMethod("handle",long.class,long.class,byte[].class);
            try{handle.invoke(null,frame.src,frame.dst,frame.payload);}
            catch(Exception error){HostBridge.hostLog("harvesting: subscription refused: "+error);}
        }
    }
    private Roa64HarvestRelay(){}
}
