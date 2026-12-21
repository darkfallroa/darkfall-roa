// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Map;
import java.util.TreeMap;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bur
extends bte {
    @Override
    public void initialize() {
        Object object;
        super.initialize();
        if (bva.ndq == null) {
            object = new bva();
            ((SFObject)object).setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa((SFObject)object);
        }
        if (this.jqk.equalsIgnoreCase("submonitor_start")) {
            bva.ndq.api(this.getGUID());
            object = ner.rzt();
            object.put("guid", this.getGUID().toOutString());
            this.aal((Map)object);
        } else if (this.jqk.equalsIgnoreCase("submonitor_stop")) {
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
            if (!(sFObject instanceof bur)) {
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
        if (this.jqk.equalsIgnoreCase("submonitor_start")) {
            bva.ndq.afd(this.getGUID());
        }
        super.cleanUp();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 21773: {
                this.aaa((gvf)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gvf gvf2) {
        TreeMap treeMap = ner.rzt();
        treeMap.put("guid", this.getGUID().toOutString());
        treeMap.put("Node", "" + gvf2.dhk.getNodeID());
        treeMap.put("ClientAOIAverage", "" + gvf2.ajyb);
        treeMap.put("ClientAOIMax", "" + gvf2.ajyc);
        treeMap.put("ClientAOIMin", "" + gvf2.ajya);
        treeMap.put("ClientObjectCountAverage", "" + gvf2.emo);
        treeMap.put("ClientObjectCountMax", "" + gvf2.emp);
        treeMap.put("ClientObjectCountMin", "" + gvf2.emn);
        treeMap.put("LocalSubscriberCount", "" + gvf2.emr);
        treeMap.put("NodeAOILimit", "" + gvf2.ajxz);
        treeMap.put("RemoteSubscriberCount", "" + gvf2.ems);
        treeMap.put("SubscriberCount", "" + gvf2.eiu);
        treeMap.put("AOIGraphLimit", "" + gvf2.ajxw);
        treeMap.put("ObjectCountGraphLimit", "" + gvf2.ajxx);
        treeMap.put("SampleTS", "" + gvf2.ajxy);
        this.aal(treeMap);
    }

    @Override
    protected void ezj() {
        bva.ndq.afd(this.getGUID());
        this.akq("");
    }
}

