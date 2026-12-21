package dfhost;

import dfhost.cluster.NodeLink;
import java.util.concurrent.ArrayBlockingQueue;


public final class Roa64PetWorldRelay {
    private static final ArrayBlockingQueue<NodeLink.Frame> queue = new ArrayBlockingQueue<NodeLink.Frame>(128);
    private static java.lang.reflect.Method handle, game, ai;
    public static void offer(NodeLink.Frame frame) {
        if (!queue.offer(frame)) HostBridge.hostLog("pets: world-control queue full");
    }
    public static void tick(int mode) throws Exception {
        if (!"roa64".equals(System.getProperty("dfhost.clientProfile"))) return;
        if (handle == null) {
            Class<?> type=Class.forName("DfPetWorld");
            handle=type.getMethod("handle",long.class,long.class,byte[].class);
            game=type.getMethod("tickGame"); ai=type.getMethod("tickAi");
        }
        for(int i=0;i<16;i++) {
            NodeLink.Frame frame=queue.poll();if(frame==null)break;
            try{handle.invoke(null,frame.src,frame.dst,frame.payload);}
            catch(Exception error){HostBridge.hostLog("pets: world control rejected: "+error);}
        }
        (mode==9?game:ai).invoke(null);
    }
    private Roa64PetWorldRelay(){}
}
