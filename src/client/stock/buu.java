// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.middlewaremessage.SFMiddlewareMessage;
import spenefett.util.SFGUID;

public class buu
extends bte {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        if (bvi.neq == null) {
            object = new bvi();
            ((SFObject)object).setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)object);
        }
        if (this.jqk.equalsIgnoreCase("trafficmonitor_start")) {
            bvi.neq.api(this.getGUID());
            object = ner.rzt();
            object.put("guid", this.getGUID().toOutString());
            this.aal((Map)object);
        } else if (this.jqk.equalsIgnoreCase("trafficmonitor_stop")) {
            object = (String)this.naq.get("guid");
            if (object == null) {
                this.akq("Required parameter guid is missing");
                return;
            }
            SFGUID sFGUID = SFGUID.fromString("[" + ((String)object).replaceAll("[.]", ",") + "]");
            if (sFGUID == null) {
                this.akq("Could not parse guid " + (String)object);
                return;
            }
            SFObject sFObject = this.MessageDelegator.aad(sFGUID);
            if (sFObject == null) {
                this.akq("Could not find object with guid " + String.valueOf(sFGUID));
                return;
            }
            if (!(sFObject instanceof buu)) {
                this.akq("Could not find traffic monitor with guid " + String.valueOf(sFGUID));
                return;
            }
            this.MessageDelegator.aoi(sFGUID);
            TreeMap treeMap = ner.rzt();
            treeMap.put("guid", sFGUID.toOutString());
            this.aal(treeMap);
            this.ezk();
        }
    }

    @Override
    public void cleanUp() {
        if (this.jqk.equalsIgnoreCase("trafficmonitor_start")) {
            bvi.neq.afd(this.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMiddlewareMessage(SFMiddlewareMessage sFMiddlewareMessage) {
        switch (sFMiddlewareMessage.log()) {
            case 277: {
                this.aab((maq)sFMiddlewareMessage);
                break;
            }
            default: {
                super.receiveMiddlewareMessage(sFMiddlewareMessage);
            }
        }
    }

    private void aab(maq maq2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("Node", "" + maq2.dhk.getNodeID());
        treeMap.put("ClientSendBPS", "" + maq2.biwt);
        treeMap.put("ClientReceiveBPS", "" + maq2.biwu);
        treeMap.put("ClientRawSendBPS", "" + maq2.biwv);
        treeMap.put("ClientRawReceiveBPS", "" + maq2.biww);
        treeMap.put("ClientSendQueueSize", "" + maq2.biwx);
        treeMap.put("ClientReceiveQueueSize", "" + maq2.biwy);
        treeMap.put("ServerSendBPS", "" + maq2.biwz);
        treeMap.put("ServerReceiveBPS", "" + maq2.bixa);
        treeMap.put("ServerSendQueueSize", "" + maq2.bixb);
        treeMap.put("ServerReceiveQueueSize", "" + maq2.bixc);
        treeMap.put("NodeFPS", "" + maq2.bixd);
        treeMap.put("NodeMaxFPS", "" + maq2.bixe);
        treeMap.put("SampleTS", "" + maq2.biws);
        treeMap.put("CPUUsage", "" + maq2.bixf);
        treeMap.put("MemUsage", "" + maq2.bixg);
        this.aal(treeMap);
    }

    @Override
    protected void ezj() {
        bvi.neq.afd(this.getGUID());
        this.akq("");
    }
}

