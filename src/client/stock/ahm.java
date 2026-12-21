// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.framework.clientcontrol.SFNodeInfo;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class ahm
extends cgf {
    private List dic = ner.rzj();

    public void aaa(ahn ahn2) {
        if (ahn2 == null) {
            nhv.aav(5, "SFGamelogicClanCleanUpManager", "startCleanUpProcess(): GLDistributor is null.");
            assert (false);
            return;
        }
        if (ahn2.atq() == null || ahn2.atq().length == 0) {
            nhv.aav(5, "SFGamelogicClanCleanUpManager", "startCleanUpProcess(): There is no gl nodes");
            assert (false);
            return;
        }
        for (SFNodeInfo sFNodeInfo : ahn2.atq()) {
            SFGUID sFGUID = net.acu(net.bpfz, sFNodeInfo.NodeID);
            ezi ezi2 = (ezi)this.MessageDelegator.aap(13933, this.getGUID(), sFGUID);
            ezi2.acom = true;
            this.MessageDelegator.abc(ezi2);
            this.dic.add(sFGUID);
        }
    }

    private void aaa(ezj ezj2) {
        SFGUID sFGUID = ezj2.aej();
        if (!this.dic.remove(sFGUID)) {
            nhv.aav(5, "SFGamelogicClanCleanUpManager", "handleClanCleanUpResponseMessage(): There is no entry for clan manager guid " + String.valueOf(sFGUID));
            assert (false);
            return;
        }
        if (this.dic.isEmpty()) {
            this.asv();
        }
    }

    private void asv() {
        this.dic = null;
        this.MessageDelegator.aoi(this.getGUID());
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        int n = sFMessageBase.kor();
        switch (n) {
            case 13934: {
                this.aaa((ezj)sFMessageBase);
                break;
            }
            case 11034: {
                gxy gxy2 = (gxy)sFMessageBase;
                SFGUID sFGUID = gxy2.akcl;
                if (!this.dic.remove(sFGUID)) {
                    nhv.aav(5, "SFGamelogicClanCleanUpManager", "receiveMessage(): Could not deliver request message to " + String.valueOf(sFGUID));
                    assert (false);
                    return;
                }
                if (!this.dic.isEmpty()) break;
                this.asv();
                break;
            }
            default: {
                assert (false) : "unhandled message type :" + n;
                super.receiveMessage(sFMessageBase);
            }
        }
    }
}

