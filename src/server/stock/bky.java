// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.TreeMap;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bky
extends awl {
    public static final String cBq = "posdelta_enable";
    public static final String cBr = "posdelta_disable";
    public static final String cBs = "posdelta_threshold";
    public static krk boi;
    private int cBt = 0;
    private int LL = 0;
    private int cBu = 0;
    private int cBv = 0;

    @Override
    public void initialize() {
        super.initialize();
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
        for (SFNodeInfo sFNodeInfo : sFNodeInfoArray) {
            if (sFNodeInfo == null || sFNodeInfo.NodeType == null || !sFNodeInfo.NodeType.equals("GameLogic")) continue;
            ++this.cBt;
        }
        sy sy2 = (sy)this.MessageDelegator.a(11108, this.getGUID(), new SFGUID(65534, bvd.cXC.getObjectSpaceGUID(), bvd.cXC.getObjectGUID()));
        if (this.bmM.equalsIgnoreCase(cBq)) {
            sy2.OG = 0;
            sy2.OI = true;
        } else if (this.bmM.equalsIgnoreCase(cBr)) {
            sy2.OG = 0;
            sy2.OI = false;
        } else if (this.bmM.equalsIgnoreCase(cBs)) {
            String string = (String)this.bmO.get("distance");
            if (string == null) {
                this.cU("Required parameter distance is missing");
                return;
            }
            int n2 = 0;
            try {
                n2 = Integer.parseInt(string);
            }
            catch (NumberFormatException numberFormatException) {
                this.cU("Distance '" + string + "' is not an integer");
                return;
            }
            if (n2 < 10) {
                this.cU("Distance " + n2 + " too low");
                return;
            }
            sy2.OG = 1;
            sy2.OJ = n2;
        } else {
            this.cU("Unknown command '" + this.bmM + "'");
            return;
        }
        this.MessageDelegator.d(sy2);
        this.LL = this.cBt;
    }

    private void a(sy sy2) {
        if (!sy2.OH) {
            dkh.c(5, "SFExternalCommandHandlerPosDelta", "handleSystemConfigureGlobalSettingMessage(): Message.IsResponse is false, Message=" + sy2);
            return;
        }
        if (sy2.fm) {
            ++this.cBu;
        } else {
            ++this.cBv;
        }
        if (this.cBu + this.cBv == this.LL) {
            TreeMap treeMap = kvs.cgJ();
            treeMap.put("SuccessCount", "" + this.cBu);
            treeMap.put("FailureCount", "" + this.cBv);
            this.c(treeMap);
            this.FS();
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11108: {
                this.a((sy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

