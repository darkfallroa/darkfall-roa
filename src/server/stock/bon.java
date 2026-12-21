// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.ArrayList;
import java.util.Map;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.module.SFModuleBase$ModuleStates;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class bon
extends esw
implements lct {
    private static final int cIK = 500;
    private double cIL = 0.0;
    private final izz cIM;
    private Map cIN = kvs.cgz();
    private Map cIO = kvs.cgz();
    private boolean cIP = false;
    private boolean cIQ = false;

    public bon(izz izz2) {
        this.cIM = izz2;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!this.cIQ && this.MessageDelegator.aKm().bkz().cjP() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING) {
            this.cIQ = true;
            if (!hip.bqA()) {
                hnq hnq2 = (hnq)this.MessageDelegator.a(11100, this.getGUID(), bvd.cWf);
                this.MessageDelegator.w(hnq2);
            } else {
                SFNodeInfo sFNodeInfo = new SFNodeInfo();
                sFNodeInfo.setNodeType("GameLogic");
                sFNodeInfo.setNodeID(300);
                SFNodeInfo[] sFNodeInfoArray = new SFNodeInfo[]{sFNodeInfo};
                gzc gzc2 = (gzc)this.MessageDelegator.a(11101, this.getGUID(), this.getGUID());
                gzc2.hOP = sFNodeInfoArray;
                this.receiveMessage(gzc2);
            }
        }
        if (this.cIP) {
            return;
        }
        if (this.MessageDelegator.aKm().bkz().cjP() == SFModuleBase$ModuleStates.MODULE_STATE_RUNNING && !this.cIM.bMT().isEmpty()) {
            this.TZ();
            this.cIP = true;
        }
    }

    public boolean dB(SFGUID sFGUID) {
        hbc hbc2 = (hbc)this.cIO.get(sFGUID);
        if (hbc2 == null) {
            return false;
        }
        return hbc2.bnI();
    }

    @Override
    public void initialize() {
        super.initialize();
    }

    protected void a(SFGUID sFGUID, hbc hbc2) {
        this.cIO.put(sFGUID, hbc2);
    }

    protected void b(SFGUID sFGUID, hbc hbc2) {
        assert (this.cIO.containsKey(sFGUID));
        this.cIO.remove(sFGUID);
    }

    private void TZ() {
        for (int i2 = 0; i2 < 500; ++i2) {
            hbc hbc2 = new hbc(this);
            hbc2.setGUID(this.MessageDelegator.DT());
            this.MessageDelegator.a(hbc2);
            this.cIN.put(hbc2.getGUID(), hbc2);
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11101: {
                this.a((gzc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void a(gzc gzc2) {
        assert (gzc2.hOP != null);
        assert (gzc2.hOP.length > 0);
        ArrayList arrayList = kvs.cgy();
        for (SFNodeInfo sFNodeInfo : gzc2.hOP) {
            if (!sFNodeInfo.getNodeType().equals("GameLogic")) continue;
            arrayList.add(sFNodeInfo);
        }
        this.cIM.aZ(arrayList);
    }

    protected int Ua() {
        return this.cIM.Ua();
    }
}

