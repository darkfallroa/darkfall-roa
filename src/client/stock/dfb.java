// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dfb
extends cgf
implements cgj {
    private static final int vll = 60;
    private double vlm = 0.0;
    private final ddl vln;
    private Map vlo = ner.rzk();
    private Map vlp = ner.rzk();
    private boolean vlq = false;
    private boolean muc = false;

    public dfb(ddl ddl2) {
        this.vln = ddl2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.muc && this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.muc = true;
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
        if (this.vlq) {
            return;
        }
        if (this.MessageDelegator.kbw().kbs().qro() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING && !this.vln.ifd().isEmpty()) {
            this.ihf();
            this.vlq = true;
        }
    }

    public boolean azz(SFGUID sFGUID) {
        dfa dfa2 = (dfa)this.vlp.get(sFGUID);
        if (dfa2 == null) {
            return false;
        }
        return dfa2.ihd();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    protected void aaa(SFGUID sFGUID, dfa dfa2) {
        this.vlp.put(sFGUID, dfa2);
    }

    protected void aab(SFGUID sFGUID, dfa dfa2) {
        assert (this.vlp.containsKey(sFGUID));
        this.vlp.remove(sFGUID);
    }

    private void ihf() {
        for (int i = 0; i < 60; ++i) {
            dfa dfa2 = new dfa(this);
            dfa2.setGUID(this.MessageDelegator.kbu());
            this.MessageDelegator.aaa(dfa2);
            this.vlo.put(dfa2.getGUID(), dfa2);
        }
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

    private void aaa(gyc gyc2) {
        assert (gyc2.akco != null);
        assert (gyc2.akco.length > 0);
        ArrayList arrayList = ner.rzj();
        for (SFNodeInfo sFNodeInfo : gyc2.akco) {
            if (!sFNodeInfo.getNodeType().equals("GameLogic")) continue;
            arrayList.add(sFNodeInfo);
        }
        this.vln.acw(arrayList);
    }

    protected int bsb() {
        return this.vln.bsb();
    }
}

