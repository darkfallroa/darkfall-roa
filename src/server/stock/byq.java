// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class byq
extends awl {
    public static final String dpz = "unspawn_all";
    private static final String dpA = "doit";
    private int dpB = 0;
    private int dpC = 0;
    private int dpD = 0;
    private int dpE = 0;
    private int dpF = 0;
    private int dpG = 0;
    private int dpH = 0;
    private int dpI = 0;
    private int dpJ = 0;
    private int dpK = 0;
    private int dpL = 0;
    private int dpM = 0;
    private int dpN = 0;

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.bmO.get("word");
        if (string == null) {
            this.cU("Required parameter word is missing");
            return;
        }
        if (!string.equals(dpA)) {
            this.cU("Wrong word");
            return;
        }
        kof kof2 = ((guv)this.MessageDelegator).bkz().br(bvd.cWf);
        if (kof2 == null || !(kof2 instanceof ewj)) {
            this.cU("Could not find SFGamelogicDistributor");
            return;
        }
        ewj ewj2 = (ewj)kof2;
        SFNodeInfo[] sFNodeInfoArray = ewj2.getNodeInfoObjects();
        if (sFNodeInfoArray == null) {
            this.cU("Could not get node info array");
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (SFNodeInfo object : sFNodeInfoArray) {
            if (object == null || object.NodeType == null || !object.NodeType.equals("GameLogic")) continue;
            arrayList.add(object.NodeID);
        }
        this.dpB = arrayList.size();
        for (Integer n2 : arrayList) {
            SFGUID sFGUID = bvd.i(bvd.cWt, n2);
            kol kol2 = (kol)this.MessageDelegator.a(11093, this.getGUID(), sFGUID);
            this.MessageDelegator.d(kol2);
            SFGUID sFGUID2 = bvd.i(bvd.cWx, n2);
            kol2 = (kol)this.MessageDelegator.a(11093, this.getGUID(), sFGUID2);
            this.MessageDelegator.d(kol2);
            SFGUID sFGUID3 = bvd.i(bvd.cWy, n2);
            kol2 = (kol)this.MessageDelegator.a(11093, this.getGUID(), sFGUID3);
            this.MessageDelegator.d(kol2);
        }
        TreeMap treeMap = kvs.cgJ();
        treeMap.put("message", "Started unspawn on " + this.dpB + " gamelogic nodes");
        this.c(treeMap);
    }

    private void a(bpm bpm2) {
        if (bpm2.cC().equals(bvd.i(bvd.cWt, bpm2.cC().getNodeID()))) {
            ++this.dpD;
            this.dpI += bpm2.cKz;
            this.dpK += bpm2.cKA;
            this.dpJ += bpm2.Uy;
        } else if (bpm2.cC().equals(bvd.i(bvd.cWx, bpm2.cC().getNodeID()))) {
            ++this.dpC;
            this.dpF += bpm2.cKz;
            this.dpH += bpm2.cKA;
            this.dpG += bpm2.Uy;
        } else if (bpm2.cC().equals(bvd.i(bvd.cWy, bpm2.cC().getNodeID()))) {
            ++this.dpE;
            this.dpL += bpm2.cKz;
            this.dpN += bpm2.cKA;
            this.dpM += bpm2.Uy;
        } else {
            dkh.c(5, "SFExternalCommandHandlerUnspawnAll", "handleSystemUnspawnAllResponseMessage(): Unrecognized sender GUID " + bpm2.cC());
        }
        if (this.dpD == this.dpB && this.dpC == this.dpB && this.dpE == this.dpB) {
            hrg hrg2 = (hrg)this.MessageDelegator.a(7175, this.getGUID(), bvd.cEh);
            hrg2.hxu = true;
            this.MessageDelegator.d(hrg2);
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("BoatsUnspawned", "" + this.dpI);
            treeMap.put("BoatsNoOwner", "" + this.dpK);
            treeMap.put("BoatsFailed", "" + this.dpJ);
            treeMap.put("TanksUnspawned", "" + this.dpF);
            treeMap.put("TanksNoOwner", "" + this.dpH);
            treeMap.put("TanksFailed", "" + this.dpG);
            treeMap.put("MountsUnspawned", "" + this.dpL);
            treeMap.put("MountsNoOwner", "" + this.dpN);
            treeMap.put("MountsFailed", "" + this.dpM);
            this.c(treeMap);
        }
    }

    private void a(bqt bqt2) {
        TreeMap treeMap = kvs.cgJ();
        if (bqt2.fm) {
            treeMap.put("Result", "Saving completed");
            this.c(treeMap);
            this.FS();
        } else if (bqt2.ml == null) {
            this.cU("Saving failed - no reason specified");
        } else if (bqt2.ml.equals("Save already in progress")) {
            treeMap.put("Result", "Saving failed - already running");
            this.c(treeMap);
            this.FS();
        } else {
            this.cU("Saving failed - " + bqt2.ml);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11094: {
                this.a((bpm)sFMessageBase);
                break;
            }
            case 7176: {
                this.a((bqt)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

