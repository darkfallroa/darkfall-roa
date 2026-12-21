// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Set;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dbj
extends cgf
implements cgj {
    private static final String tec = dbj.class.getSimpleName();
    private final dbi ted;
    private boolean tee = false;

    public dbj(dbi dbi2) {
        this.ted = dbi2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.tee && this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.gkq();
            this.tee = true;
        }
    }

    private void gkq() {
        if (!SFDarkfallConfig.sah()) {
            gyb gyb2 = (gyb)this.MessageDelegator.aap(11100, this.getGUID(), net.aagg);
            this.MessageDelegator.abd(gyb2);
        } else {
            SFNodeInfo sFNodeInfo = new SFNodeInfo();
            sFNodeInfo.setNodeType("GameLogic");
            sFNodeInfo.setNodeID(300);
            SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[]{sFNodeInfo};
            gyc gyc2 = (gyc)this.MessageDelegator.aap(11101, this.getGUID(), this.getGUID());
            gyc2.akco = sFNodeInfoArray;
            this.receiveMessage(gyc2);
        }
    }

    private void aaa(gyc gyc2) {
        Set set2 = ner.rzl();
        for (SFNodeInfo sFNodeInfo : gyc2.akco) {
            if (!sFNodeInfo.getNodeType().equals("GameLogic")) continue;
            set2.add(new SFGUID(sFNodeInfo.getNodeID(), net.boyn.getObjectSpaceGUID(), 0));
        }
        nhv.acv(tec, "handleSystemNodeInfoListResponseMessage() Got " + set2.size() + " GameLogic nodes.");
        this.ted.aap(set2);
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

