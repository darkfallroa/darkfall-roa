// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class cac
extends bzq {
    private SFGUID nvq = null;

    public cac() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 11782: {
                this.aaa((fuo)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.nvq = null;
    }

    private void aaa(fun fun2) {
        if (fun2.dqd == null) {
            return;
        }
        if (fun2.ili == null) {
            return;
        }
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        fun2.aal(this.GUID);
        fun2.bfa(this.nvq);
        this.MessageDelegator.abc(fun2);
    }

    private void aaa(fuo fuo2) {
        if (fuo2.aigr) {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_WAS_LEARNED);
        } else {
            this.aag(fuo2.cen());
        }
    }
}

