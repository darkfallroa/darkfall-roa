// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class gnj
extends esw {
    private List fuw = kvs.cgy();

    public void a(ewj ewj2) {
        if (ewj2 == null) {
            dkh.c(5, "SFGamelogicClanCleanUpManager", "startCleanUpProcess(): GLDistributor is null.");
            assert (false);
            return;
        }
        if (ewj2.aJN() == null || ewj2.aJN().length == 0) {
            dkh.c(5, "SFGamelogicClanCleanUpManager", "startCleanUpProcess(): There is no gl nodes");
            assert (false);
            return;
        }
        for (SFNodeInfo sFNodeInfo : ewj2.aJN()) {
            SFGUID sFGUID = bvd.i(bvd.cZd, sFNodeInfo.NodeID);
            jqa jqa2 = (jqa)this.MessageDelegator.a(13933, this.getGUID(), sFGUID);
            jqa2.jse = true;
            this.MessageDelegator.d(jqa2);
            this.fuw.add(sFGUID);
        }
    }

    private void a(ckh ckh2) {
        SFGUID sFGUID = ckh2.cC();
        if (!this.fuw.remove(sFGUID)) {
            dkh.c(5, "SFGamelogicClanCleanUpManager", "handleClanCleanUpResponseMessage(): There is no entry for clan manager guid " + sFGUID);
            assert (false);
            return;
        }
        if (this.fuw.isEmpty()) {
            this.bgO();
        }
    }

    private void bgO() {
        this.fuw = null;
        this.MessageDelegator.bv(this.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n2 = sFMessageBase.caC();
        switch (n2) {
            case 13934: {
                this.a((ckh)sFMessageBase);
                break;
            }
            case 11034: {
                lpv lpv2 = (lpv)sFMessageBase;
                SFGUID sFGUID = lpv2.lqR;
                if (!this.fuw.remove(sFGUID)) {
                    dkh.c(5, "SFGamelogicClanCleanUpManager", "receiveMessage(): Could not deliver request message to " + sFGUID);
                    assert (false);
                    return;
                }
                if (!this.fuw.isEmpty()) break;
                this.bgO();
                break;
            }
            default: {
                assert (false) : "unhandled message type :" + n2;
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

