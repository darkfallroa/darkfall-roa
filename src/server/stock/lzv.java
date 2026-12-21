// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class lzv
extends awl {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        if (czv.eiO == null) {
            object = new czv();
            ((kof)object).setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)object);
        }
        if (this.bmM.equalsIgnoreCase("trafficmonitor_start")) {
            czv.eiO.ff(this.getGUID());
            object = kvs.cgJ();
            object.put("guid", this.getGUID().toOutString());
            this.c((Map)object);
        } else if (this.bmM.equalsIgnoreCase("trafficmonitor_stop")) {
            object = (String)this.bmO.get("guid");
            if (object == null) {
                this.cU("Required parameter guid is missing");
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + ((String)object).replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                this.cU("Could not parse guid " + (String)object);
                return;
            }
            kof kof2 = this.MessageDelegator.br(sFGUID);
            if (kof2 == null) {
                this.cU("Could not find object with guid " + sFGUID);
                return;
            }
            if (!(kof2 instanceof lzv)) {
                this.cU("Could not find traffic monitor with guid " + sFGUID);
                return;
            }
            this.MessageDelegator.bv(sFGUID);
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("guid", sFGUID.toOutString());
            this.c(treeMap);
            this.FS();
        }
    }

    @Override
    public void cleanUp() {
        if (this.bmM.equalsIgnoreCase("trafficmonitor_start")) {
            czv.eiO.en(this.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.getMessageType()) {
            case 277: {
                this.a((jiu)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void a(jiu jiu2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("Node", "" + jiu2.ab.getNodeID());
        treeMap.put("ClientSendBPS", "" + jiu2.jCw);
        treeMap.put("ClientReceiveBPS", "" + jiu2.jCx);
        treeMap.put("ClientRawSendBPS", "" + jiu2.jCy);
        treeMap.put("ClientRawReceiveBPS", "" + jiu2.jCz);
        treeMap.put("ClientSendQueueSize", "" + jiu2.jCA);
        treeMap.put("ClientReceiveQueueSize", "" + jiu2.jCB);
        treeMap.put("ServerSendBPS", "" + jiu2.jCC);
        treeMap.put("ServerReceiveBPS", "" + jiu2.jCD);
        treeMap.put("ServerSendQueueSize", "" + jiu2.jCE);
        treeMap.put("ServerReceiveQueueSize", "" + jiu2.jCF);
        treeMap.put("NodeFPS", "" + jiu2.axc);
        treeMap.put("NodeMaxFPS", "" + jiu2.axf);
        treeMap.put("SampleTS", "" + jiu2.jCv);
        treeMap.put("CPUUsage", "" + jiu2.axd);
        treeMap.put("MemUsage", "" + jiu2.axe);
        this.c(treeMap);
    }

    @Override
    protected void FR() {
        czv.eiO.en(this.getGUID());
        this.cU("");
    }
}

