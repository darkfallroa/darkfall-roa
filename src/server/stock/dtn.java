// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class dtn
extends esw
implements lct {
    private boolean cKd = false;
    private boolean eDY = false;
    private fig eDZ = null;
    private final List eEa = kvs.cgy();
    private final List eEb = kvs.cgy();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2305: {
                this.a((heu)sFMessageBase);
                break;
            }
            case 11111: {
                this.a((fig)sFMessageBase);
                break;
            }
            case 2579: {
                this.a((hwe)sFMessageBase);
                break;
            }
            case 11112: {
                this.a((jsh)sFMessageBase);
            }
        }
    }

    private void a(heu heu2) {
        if (!this.eDY) {
            dkh.c(5, "SFPlayerAdvisorClientManager", "handleChatLogStandardNotificationMessage() Advisor window is not open. Skip the message.");
            return;
        }
        if (!hip.icS) {
            dkh.c(5, "SFPlayerAdvisorClientManager", "handleChatLogStandardNotificationMessage() GUI is not ready. Store the chat message.");
            this.eEa.add(heu2);
            return;
        }
        heu2.hD(bvd.cXO);
        this.MessageDelegator.w(heu2);
    }

    private void a(jsh jsh2) {
        if (!this.eDY) {
            dkh.c(5, "SFPlayerAdvisorClientManager", "handleSystemClientAdvisorShowHintMessage() Advisor window is not open. Skip the message.");
            return;
        }
        if (!hip.icS) {
            this.eEb.add(jsh2);
            return;
        }
    }

    private void a(fig fig2) {
        int n2 = fig2.gdp;
        switch (n2) {
            case 1: {
                if (this.eDY) {
                    dkh.c(5, "SFPlayerAdvisorClientManager", "handleSystemClientAdvisorMessage() Advisor window is already opened.");
                    return;
                }
                if (!hip.icS) {
                    this.eDZ = fig2;
                }
                this.oN(fig2.gdp);
                break;
            }
            case 0: {
                if (!this.eDY) {
                    dkh.c(5, "SFPlayerAdvisorClientManager", "handleSystemClientAdvisorMessage() Advisor window is already closed.");
                    return;
                }
                if (!hip.icS) {
                    this.eDZ = fig2;
                }
                this.oN(fig2.gdp);
            }
        }
    }

    private void a(hwe hwe2) {
        assert (false) : "FixMe : Get PSO GUID";
        int n2 = hwe2.gdp;
        switch (n2) {
            case 1: {
                if (this.eDY) {
                    dkh.c(5, "SFPlayerAdvisorClientManager", "handleGuiAdvisorSetStateMessage() Advisor window is already opened.");
                    assert (false);
                    return;
                }
                SFGUID sFGUID = null;
                fig fig2 = (fig)this.MessageDelegator.a(11111, this.getGUID(), sFGUID);
                fig2.gdp = n2;
                this.MessageDelegator.d(fig2);
                this.eDY = true;
                break;
            }
            case 0: {
                if (!this.eDY) {
                    dkh.c(5, "SFPlayerAdvisorClientManager", "handleGuiAdvisorSetStateMessage() Advisor window is already closed.");
                    assert (false);
                    return;
                }
                SFGUID sFGUID = null;
                fig fig3 = (fig)this.MessageDelegator.a(11111, this.getGUID(), sFGUID);
                fig3.gdp = n2;
                this.MessageDelegator.d(fig3);
                this.eDY = false;
                break;
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!hip.icS) {
            this.cKd = false;
            return;
        }
        if (!this.cKd) {
            this.cKd = true;
            if (this.eDZ != null) {
                this.oN(this.eDZ.gdp);
            }
            if (!this.eEa.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.eEa) {
                    sFMessageBase.hD(bvd.cXO);
                    this.MessageDelegator.w(sFMessageBase);
                }
            }
            if (!this.eEb.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.eEb) {
                    sFMessageBase.hD(bvd.cXH);
                    this.MessageDelegator.w(sFMessageBase);
                }
            }
            this.eEa.clear();
            this.eEb.clear();
        }
    }

    private void oN(int n2) {
        this.eDY = n2 == 1;
    }
}

