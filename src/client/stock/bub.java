// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.framework.object.SFObject;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bub
extends bte {
    public static final String nbx = "posdelta_enable";
    public static final String nby = "posdelta_disable";
    public static final String nbz = "posdelta_threshold";
    public static bsz dgg;
    private int nca = 0;
    private int fwo = 0;
    private int ncb = 0;
    private int ncc = 0;

    @Override
    public void initialize() {
        super.initialize();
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
        for (SFNodeInfo sFNodeInfo : sFNodeInfoArray) {
            if (sFNodeInfo == null || sFNodeInfo.NodeType == null || !sFNodeInfo.NodeType.equals("GameLogic")) continue;
            ++this.nca;
        }
        gwu gwu2 = (gwu)this.MessageDelegator.aap(11108, this.getGUID(), new SFGUID(65534, net.bpco.getObjectSpaceGUID(), net.bpco.getObjectGUID()));
        if (this.jqk.equalsIgnoreCase(nbx)) {
            gwu2.akac = 0;
            gwu2.akad = true;
        } else if (this.jqk.equalsIgnoreCase(nby)) {
            gwu2.akac = 0;
            gwu2.akad = false;
        } else if (this.jqk.equalsIgnoreCase(nbz)) {
            String string = (String)this.naq.get("distance");
            if (string == null) {
                this.akq("Required parameter distance is missing");
                return;
            }
            int n = 0;
            try {
                n = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                this.akq("Distance '" + string + "' is not an integer");
                return;
            }
            if (n < 10) {
                this.akq("Distance " + n + " too low");
                return;
            }
            gwu2.akac = 1;
            gwu2.akae = n;
        } else {
            this.akq("Unknown command '" + this.jqk + "'");
            return;
        }
        this.MessageDelegator.abc(gwu2);
        this.fwo = this.nca;
    }

    private void aaa(gwu gwu2) {
        if (!gwu2.ahae) {
            nhv.aav(5, "SFExternalCommandHandlerPosDelta", "handleSystemConfigureGlobalSettingMessage(): Message.IsResponse is false, Message=" + String.valueOf(gwu2));
            return;
        }
        if (gwu2.agf) {
            ++this.ncb;
        } else {
            ++this.ncc;
        }
        if (this.ncb + this.ncc == this.fwo) {
            TreeMap treeMap = ner.rzt();
            treeMap.put("SuccessCount", "" + this.ncb);
            treeMap.put("FailureCount", "" + this.ncc);
            this.aal(treeMap);
            this.ezk();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11108: {
                this.aaa((gwu)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

