// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class buw
extends bte {
    public static final String ncr = "unspawn_all";
    private static final String ncs = "doit";
    private int nct = 0;
    private int ncu = 0;
    private int ncv = 0;
    private int ncw = 0;
    private int ncx = 0;
    private int ncy = 0;
    private int ncz = 0;
    private int nda = 0;
    private int ndb = 0;
    private int ndc = 0;
    private int ndd = 0;
    private int nde = 0;
    private int ndf = 0;

    @Override
    public void initialize() {
        super.initialize();
        String string = (String)this.naq.get("word");
        if (string == null) {
            this.akq("Required parameter word is missing");
            return;
        }
        if (!string.equals(ncs)) {
            this.akq("Wrong word");
            return;
        }
        SFObject sFObject = ((dxg)this.MessageDelegator).kbs().aad(net.aagg);
        if (sFObject == null || !(sFObject instanceof ahn)) {
            this.akq("Could not find SFGamelogicDistributor");
            return;
        }
        ahn ahn2 = (ahn)sFObject;
        SFNodeInfo[] sFNodeInfoArray = ahn2.getNodeInfoObjects();
        if (sFNodeInfoArray == null) {
            this.akq("Could not get node info array");
            return;
        }
        ArrayList<Integer> arrayList = new ArrayList<Integer>();
        for (SFNodeInfo object : sFNodeInfoArray) {
            if (object == null || object.NodeType == null || !object.NodeType.equals("GameLogic")) continue;
            arrayList.add(object.NodeID);
        }
        this.nct = arrayList.size();
        for (Integer n : arrayList) {
            SFGUID sFGUID = net.acu(net.bozu, n);
            gzk gzk2 = (gzk)this.MessageDelegator.aap(11093, this.getGUID(), sFGUID);
            this.MessageDelegator.abc(gzk2);
            SFGUID sFGUID2 = net.acu(net.bozy, n);
            gzk2 = (gzk)this.MessageDelegator.aap(11093, this.getGUID(), sFGUID2);
            this.MessageDelegator.abc(gzk2);
            SFGUID sFGUID3 = net.acu(net.bozz, n);
            gzk2 = (gzk)this.MessageDelegator.aap(11093, this.getGUID(), sFGUID3);
            this.MessageDelegator.abc(gzk2);
        }
        TreeMap treeMap = ner.rzt();
        treeMap.put("message", "Started unspawn on " + this.nct + " gamelogic nodes");
        this.aal(treeMap);
    }

    private void aaa(gzl gzl2) {
        if (gzl2.aej().equals(net.acu(net.bozu, gzl2.aej().getNodeID()))) {
            ++this.ncv;
            this.nda += gzl2.akeg;
            this.ndc += gzl2.akeh;
            this.ndb += gzl2.jqa;
        } else if (gzl2.aej().equals(net.acu(net.bozy, gzl2.aej().getNodeID()))) {
            ++this.ncu;
            this.ncx += gzl2.akeg;
            this.ncz += gzl2.akeh;
            this.ncy += gzl2.jqa;
        } else if (gzl2.aej().equals(net.acu(net.bozz, gzl2.aej().getNodeID()))) {
            ++this.ncw;
            this.ndd += gzl2.akeg;
            this.ndf += gzl2.akeh;
            this.nde += gzl2.jqa;
        } else {
            nhv.aav(5, "SFExternalCommandHandlerUnspawnAll", "handleSystemUnspawnAllResponseMessage(): Unrecognized sender GUID " + String.valueOf(gzl2.aej()));
        }
        if (this.ncv == this.nct && this.ncu == this.nct && this.ncw == this.nct) {
            gis gis2 = (gis)this.MessageDelegator.aap(7175, this.getGUID(), net.tzr);
            gis2.ajep = true;
            this.MessageDelegator.abc(gis2);
            TreeMap treeMap = ner.rzt();
            treeMap.put("BoatsUnspawned", "" + this.nda);
            treeMap.put("BoatsNoOwner", "" + this.ndc);
            treeMap.put("BoatsFailed", "" + this.ndb);
            treeMap.put("TanksUnspawned", "" + this.ncx);
            treeMap.put("TanksNoOwner", "" + this.ncz);
            treeMap.put("TanksFailed", "" + this.ncy);
            treeMap.put("MountsUnspawned", "" + this.ndd);
            treeMap.put("MountsNoOwner", "" + this.ndf);
            treeMap.put("MountsFailed", "" + this.nde);
            this.aal(treeMap);
        }
    }

    private void aaa(git git2) {
        TreeMap treeMap = ner.rzt();
        if (git2.agf) {
            treeMap.put("Result", "Saving completed");
            this.aal(treeMap);
            this.ezk();
        } else if (git2.fte == null) {
            this.akq("Saving failed - no reason specified");
        } else if (git2.fte.equals("Save already in progress")) {
            treeMap.put("Result", "Saving failed - already running");
            this.aal(treeMap);
            this.ezk();
        } else {
            this.akq("Saving failed - " + git2.fte);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11094: {
                this.aaa((gzl)sFMessageBase);
                break;
            }
            case 7176: {
                this.aaa((git)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

