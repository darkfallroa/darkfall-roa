// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class daj
extends awl {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        if (lfr.kXM == null) {
            object = new lfr();
            ((kof)object).setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a((kof)object);
        }
        if (this.bmM.equalsIgnoreCase("submonitor_start")) {
            lfr.kXM.ff(this.getGUID());
            object = kvs.cgJ();
            object.put("guid", this.getGUID().toOutString());
            this.c((Map)object);
        } else if (this.bmM.equalsIgnoreCase("submonitor_stop")) {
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
            if (!(kof2 instanceof daj)) {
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
        if (this.bmM.equalsIgnoreCase("submonitor_start")) {
            lfr.kXM.en(this.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 21773: {
                this.a((ltv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(ltv ltv2) {
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("Node", "" + ltv2.ab.getNodeID());
        treeMap.put("ClientAOIAverage", "" + ltv2.luz);
        treeMap.put("ClientAOIMax", "" + ltv2.luA);
        treeMap.put("ClientAOIMin", "" + ltv2.luy);
        treeMap.put("ClientObjectCountAverage", "" + ltv2.kUM);
        treeMap.put("ClientObjectCountMax", "" + ltv2.kUN);
        treeMap.put("ClientObjectCountMin", "" + ltv2.kUL);
        treeMap.put("LocalSubscriberCount", "" + ltv2.kUO);
        treeMap.put("NodeAOILimit", "" + ltv2.lux);
        treeMap.put("RemoteSubscriberCount", "" + ltv2.kUP);
        treeMap.put("SubscriberCount", "" + ltv2.dyW);
        treeMap.put("AOIGraphLimit", "" + ltv2.luu);
        treeMap.put("ObjectCountGraphLimit", "" + ltv2.luv);
        treeMap.put("SampleTS", "" + ltv2.luw);
        this.c(treeMap);
    }

    @Override
    protected void FR() {
        lfr.kXM.en(this.getGUID());
        this.cU("");
    }
}

