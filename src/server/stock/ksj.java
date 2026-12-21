// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class ksj
extends esw {
    private final SFGUID kJq;
    public final SFPlayerAccessLevelType jBx;
    private HashSet kJr = (HashSet)kvs.cgA();

    protected ksj(SFGUID sFGUID, SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.kJq = sFGUID;
        this.jBx = sFPlayerAccessLevelType;
    }

    protected void a(jpc jpc2) {
        assert (!this.kJr.contains(jpc2.ID));
        if (jpc2.acL.ordinal() <= this.jBx.ordinal()) {
            gvl gvl2 = (gvl)this.MessageDelegator.a(2338, this.getGUID(), this.kJq);
            gvl2.hJY = jpc2;
            this.MessageDelegator.d(gvl2);
            this.kJr.add(jpc2.ID);
        }
    }

    protected void HW(int n2) {
        if (!this.kJr.remove(n2)) {
            return;
        }
        hhg hhg2 = (hhg)this.MessageDelegator.a(2339, this.getGUID(), this.kJq);
        hhg2.fdK = n2;
        this.MessageDelegator.d(hhg2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 2340: {
                this.a((lgc)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected abstract void a(int var1, String var2, dza[] var3);

    private final void a(lgc lgc2) {
        if (!this.kJr.contains(lgc2.fdK)) {
            dkh.c(5, "SFChatProxyNew", "handleChatExecuteCommandMessage(): Chat command " + lgc2.fdK + " isn't registered");
        }
        this.a(lgc2.fdK, lgc2.bmb, lgc2.lij);
    }
}

