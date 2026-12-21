// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import spenefett.gamelogic.framework.clientcontrol.SFPlayerAccessLevelType;
import spenefett.gamelogic.framework.object.chat.SFChatCommand;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public abstract class bkl
extends cgf {
    private final SFGUID kse;
    public final SFPlayerAccessLevelType ksf;
    private HashSet ksg = (HashSet)ner.rzl();

    protected bkl(SFGUID sFGUID, SFPlayerAccessLevelType sFPlayerAccessLevelType) {
        this.kse = sFGUID;
        this.ksf = sFPlayerAccessLevelType;
    }

    protected void aaa(SFChatCommand sFChatCommand) {
        assert (!this.ksg.contains(sFChatCommand.jqj));
        if (sFChatCommand.jqi.ordinal() <= this.ksf.ordinal()) {
            eut eut2 = (eut)this.MessageDelegator.aap(2338, this.getGUID(), this.kse);
            eut2.agby = sFChatCommand;
            this.MessageDelegator.abc(eut2);
            this.ksg.add(sFChatCommand.jqj);
        }
    }

    protected void att(int n) {
        if (!this.ksg.remove(n)) {
            return;
        }
        evc evc2 = (evc)this.MessageDelegator.aap(2339, this.getGUID(), this.kse);
        evc2.agba = n;
        this.MessageDelegator.abc(evc2);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 2340: {
                this.aaa((ets)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    protected abstract void aaa(int var1, String var2, bik[] var3);

    private final void aaa(ets ets2) {
        if (!this.ksg.contains(ets2.agba)) {
            nhv.aav(5, "SFChatProxyNew", "handleChatExecuteCommandMessage(): Chat command " + ets2.agba + " isn't registered");
        }
        this.aaa(ets2.agba, ets2.jtj, ets2.agbb);
    }
}

