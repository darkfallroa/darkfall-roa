// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dfw
extends dfv
implements cgj {
    private double vqu = 0.0;

    public dfw(int n) {
        super(n, false);
        this.Active = false;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.vqu < 0.25) {
            return;
        }
        this.ije();
        this.Active = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4867: {
                this.aaa((gkb)sFMessageBase);
                break;
            }
            case 4878: {
                this.aab((gko)sFMessageBase);
                break;
            }
            case 4879: {
                this.aaa((gkp)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    private void aaa(gkb gkb2) {
        assert (this.vsf == SFSessionHandler$States.NO_SESSION);
        if (gkb2.vqq == null) {
            nhv.aav(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() CraftingSkillTypes array is null.");
            return;
        }
        if (gkb2.vkw <= 0) {
            nhv.aav(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() WorkStationResourceType is invalid.");
            return;
        }
        if (gkb2.vqp) {
            if (gkb2.vqs == null) {
                nhv.aav(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() WorkStationMeshObjectGUID is null.");
                return;
            }
            if (gkb2.hdd == null) {
                nhv.aav(5, "SFCraftingSessionHandlerClient", "handleSessionBeginCraftingMessage() WorkStationPosition is null.");
                return;
            }
        } else if (gkb2.nwj == null) {
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vqp = gkb2.vqp;
        this.vqq = gkb2.vqq;
        this.vqr = gkb2.vqr;
        this.vkw = gkb2.vkw;
        if (gkb2.nwj != null) {
            this.nwj = net.acu(gkb2.nwj, this.GUID.getNodeID());
        }
        if (this.vqp) {
            this.vqs = gkb2.vqs;
            this.hdd = gkb2.hdd;
        }
        this.vqu = this.MessageDelegator.fcs().TotalTime;
        this.Active = true;
    }

    private void aab(gko gko2) {
        assert (this.vsf != SFSessionHandler$States.NO_SESSION);
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            nhv.aav(5, "SFCraftingSessionHandlerClient", "handleSessionEndMessage() Message received from unknown object.");
            nhv.aav(5, "SFCraftingSessionHandlerClient", "handleSessionEndMessage() FromGUID=" + String.valueOf(gko2.aej()) + " ServerSessionHandlerGUID=" + String.valueOf(sFGUID));
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        this.vqp = false;
        this.vqq = null;
        this.vqr = null;
        this.vkw = 0;
        this.vqs = null;
        this.hdd = null;
        this.nwj = null;
        gko2.aal(this.GUID);
        gko2.bfa(net.bpct);
        this.MessageDelegator.abd(gko2);
        this.ikp();
    }

    private void aaa(gkp gkp2) {
        if (!gkp2.aej().equals(net.bpct)) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.SESSION_STOPPED) {
            return;
        }
        if (this.vsf == SFSessionHandler$States.AWAITING_END_RESPONSE) {
            return;
        }
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
    }

    private void ije() {
        assert (this.vsf == SFSessionHandler$States.SESSION_STARTED);
        assert (this.vqq != null);
        assert (this.vkw > 0);
        gkb gkb2 = (gkb)this.MessageDelegator.aap(4867, this.GUID, net.bpct);
        gkb2.vqq = this.vqq;
        gkb2.vqr = this.vqr;
        gkb2.vkw = this.vkw;
        gkb2.nwj = this.nwj;
        this.MessageDelegator.abd(gkb2);
    }
}

