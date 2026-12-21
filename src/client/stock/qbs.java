// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGameTime;

public class qbs
extends cgf
implements cgj {
    private static final String cdhn = "SFAINodeLocator";
    private static final double cdho = 30.0;
    private static final double cdhp = 300.0;
    private double cdhq = 0.0;
    private boolean cdhr = false;

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime < this.cdhq) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().qro() != SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            return;
        }
        this.cdhq = sFGameTime.TotalTime + (this.cdhr ? 300.0 : 30.0);
        this.gkq();
    }

    private void gkq() {
        if (SFDarkfallConfig.sah()) {
            this.cdhr = true;
            return;
        }
        gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
        this.MessageDelegator.abd(gyb2);
    }

    private void aaa(gyc gyc2) {
        if (gyc2.akco == null) {
            return;
        }
        int n = this.GUID.getNodeID();
        Set set2 = ner.rzn();
        for (SFNodeInfo sFNodeInfo : gyc2.akco) {
            if (sFNodeInfo == null || !"GameLogic".equals(sFNodeInfo.getNodeType()) || sFNodeInfo.getNodeID() == n) continue;
            set2.add(net.acu(net.dlr, sFNodeInfo.getNodeID()));
        }
        this.cdhr = !set2.isEmpty();
        qbu.abm(set2);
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

