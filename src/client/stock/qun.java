// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGameTime;

public class qun
extends cgf
implements cgj {
    private static final String ciyu = "SFInstanceTopologyResolver";
    private static final long ciyv = 10000L;
    private static final int ciyw = 30;
    private static boolean dbk = false;
    private long ciyx = 0L;
    private int ciyy = 0;

    public static void aae(ekm ekm2) {
        if (!nju.cjmg || dbk || ekm2 == null) {
            return;
        }
        dbk = true;
        qun qun2 = new qun();
        qun2.setGUID(ekm2.kbu());
        ekm2.aaa(qun2);
        nhv.aav(3, ciyu, "spawnIfNeeded() instance node - will resolve the gamelogic node count from the distributor (configured value " + nju.cjmi + " used until then).");
    }

    public static void aco(int n, String string) {
        if (n <= 0) {
            nhv.aav(5, ciyu, "applyResolvedCount() " + string + " reported " + n + " gamelogic nodes - ignoring and keeping " + nju.cjmi + ".");
            return;
        }
        if (n == nju.cjmi) {
            nhv.aav(3, ciyu, "applyResolvedCount() " + string + " confirms InstanceGamelogicNodeCount = " + n + ".");
            return;
        }
        nhv.aav(5, ciyu, "applyResolvedCount() configured InstanceGamelogicNodeCount = " + nju.cjmi + " but " + string + " reports " + n + " gamelogic nodes - using " + n + ". Fix the configuration_server_instance*.xml files to match ServerLayout.xml.");
        nju.cjmi = n;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        long l = System.currentTimeMillis();
        if (l < this.ciyx) {
            return;
        }
        if (this.ciyy >= 30) {
            nhv.aav(5, ciyu, "doTick() the distributor never answered SFSYSTEM_NODE_INFO_LIST_REQUEST after " + this.ciyy + " attempts - staying on the configured InstanceGamelogicNodeCount = " + nju.cjmi + ".");
            this.bkz();
            return;
        }
        ++this.ciyy;
        this.ciyx = l + 10000L;
        gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
        this.MessageDelegator.abd(gyb2);
    }

    private void aaa(gyc gyc2) {
        int n = 0;
        if (gyc2.akco != null) {
            for (int i = 0; i < gyc2.akco.length; ++i) {
                if (!"GameLogic".equals(gyc2.akco[i].getNodeType())) continue;
                ++n;
            }
        }
        if (n <= 0) {
            nhv.aav(4, ciyu, "handleSystemNodeInfoListResponseMessage() the distributor reported no gamelogic nodes yet - retrying (attempt " + this.ciyy + " of 30).");
            return;
        }
        qun.aco(n, "the gamelogic distributor's node list");
        this.bkz();
    }

    private void bkz() {
        this.MessageDelegator.aoi(this.GUID);
        this.MessageDelegator.bel(this.GUID);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11101: {
                this.aaa((gyc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

