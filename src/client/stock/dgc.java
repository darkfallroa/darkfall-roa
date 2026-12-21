// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.session.SFSessionHandler$States;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dgc
extends dgb
implements cgj {
    private double vrf = 0.0;

    public dgc(int n) {
        super(n, false);
        this.Active = false;
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (sFGameTime.TotalTime - this.vrf < 0.25) {
            return;
        }
        this.ijm();
        this.Active = false;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 4881: {
                this.aaa((gkd)sFMessageBase);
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

    private void aaa(gkd gkd2) {
        if (gkd2.vre == null) {
            nhv.aav(5, "SFMarketSessionHandlerClient", "handleSessionBeginMarketMessage() Market position is null");
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STARTED;
        this.vre = gkd2.vre;
        this.vrf = this.MessageDelegator.fcs().TotalTime;
        this.Active = true;
    }

    private void aab(gko gko2) {
        SFGUID sFGUID = this.iko();
        if (!gko2.aej().equalsObjectSpace(sFGUID)) {
            nhv.aav(5, "SFMarketSessionHandlerClient", "handleSessionEndMessage() Message received from unknown object.");
            return;
        }
        this.vsf = SFSessionHandler$States.SESSION_STOPPED;
        this.vre = null;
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
        this.vsf = SFSessionHandler$States.AWAITING_END_RESPONSE;
        gkp2.aal(this.GUID);
        gkp2.bfa(this.iko());
        this.MessageDelegator.abd(gkp2);
    }

    private void ijm() {
        gkd gkd2 = (gkd)this.MessageDelegator.aap(4881, this.GUID, net.bpct);
        gkd2.vre = this.vre;
        this.MessageDelegator.abd(gkd2);
    }
}

