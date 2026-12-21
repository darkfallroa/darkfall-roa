// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.List;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFDarkfallConfig;
import spenefett.util.SFGUID;
import spenefett.util.SFGameTime;

public class ciq
extends cgf
implements cgj {
    private boolean pei = false;
    private boolean pjq = false;
    private gwa pjr = null;
    private final List pjs = ner.rzj();
    private final List pjt = ner.rzj();

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2305: {
                this.aaa((euj)sFMessageBase);
                break;
            }
            case 11111: {
                this.aaa((gwa)sFMessageBase);
                break;
            }
            case 2579: {
                this.aaa((fpl)sFMessageBase);
                break;
            }
            case 11112: {
                this.aaa((gwb)sFMessageBase);
            }
        }
    }

    private void aaa(euj euj2) {
        if (!this.pjq) {
            nhv.aav(5, "SFPlayerAdvisorClientManager", "handleChatLogStandardNotificationMessage() Advisor window is not open. Skip the message.");
            return;
        }
        if (!SFDarkfallConfig.bpii) {
            nhv.aav(5, "SFPlayerAdvisorClientManager", "handleChatLogStandardNotificationMessage() GUI is not ready. Store the chat message.");
            this.pjs.add(euj2);
            return;
        }
        euj2.bfa(net.bpdb);
        this.MessageDelegator.abd(euj2);
    }

    private void aaa(gwb gwb2) {
        if (!this.pjq) {
            nhv.aav(5, "SFPlayerAdvisorClientManager", "handleSystemClientAdvisorShowHintMessage() Advisor window is not open. Skip the message.");
            return;
        }
        if (!SFDarkfallConfig.bpii) {
            this.pjt.add(gwb2);
            return;
        }
    }

    private void aaa(gwa gwa2) {
        int n = gwa2.zie;
        switch (n) {
            case 1: {
                if (this.pjq) {
                    nhv.aav(5, "SFPlayerAdvisorClientManager", "handleSystemClientAdvisorMessage() Advisor window is already opened.");
                    return;
                }
                if (!SFDarkfallConfig.bpii) {
                    this.pjr = gwa2;
                }
                this.akg(gwa2.zie);
                break;
            }
            case 0: {
                if (!this.pjq) {
                    nhv.aav(5, "SFPlayerAdvisorClientManager", "handleSystemClientAdvisorMessage() Advisor window is already closed.");
                    return;
                }
                if (!SFDarkfallConfig.bpii) {
                    this.pjr = gwa2;
                }
                this.akg(gwa2.zie);
            }
        }
    }

    private void aaa(fpl fpl2) {
        assert (false) : "FixMe : Get PSO GUID";
        int n = fpl2.zie;
        switch (n) {
            case 1: {
                if (this.pjq) {
                    nhv.aav(5, "SFPlayerAdvisorClientManager", "handleGuiAdvisorSetStateMessage() Advisor window is already opened.");
                    assert (false);
                    return;
                }
                SFGUID sFGUID = null;
                gwa gwa2 = (gwa)this.MessageDelegator.aap(11111, this.getGUID(), sFGUID);
                gwa2.zie = n;
                this.MessageDelegator.abc(gwa2);
                this.pjq = true;
                break;
            }
            case 0: {
                if (!this.pjq) {
                    nhv.aav(5, "SFPlayerAdvisorClientManager", "handleGuiAdvisorSetStateMessage() Advisor window is already closed.");
                    assert (false);
                    return;
                }
                SFGUID sFGUID = null;
                gwa gwa3 = (gwa)this.MessageDelegator.aap(11111, this.getGUID(), sFGUID);
                gwa3.zie = n;
                this.MessageDelegator.abc(gwa3);
                this.pjq = false;
                break;
            }
        }
    }

    @Override
    public void doTick(SFGameTime sFGameTime) {
        if (!SFDarkfallConfig.bpii) {
            this.pei = false;
            return;
        }
        if (!this.pei) {
            this.pei = true;
            if (this.pjr != null) {
                this.akg(this.pjr.zie);
            }
            if (!this.pjs.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.pjs) {
                    sFMessageBase.bfa(net.bpdb);
                    this.MessageDelegator.abd(sFMessageBase);
                }
            }
            if (!this.pjt.isEmpty()) {
                for (SFMessageBase sFMessageBase : this.pjt) {
                    sFMessageBase.bfa(net.bpct);
                    this.MessageDelegator.abd(sFMessageBase);
                }
            }
            this.pjs.clear();
            this.pjt.clear();
        }
    }

    private void akg(int n) {
        this.pjq = n == 1;
    }
}

