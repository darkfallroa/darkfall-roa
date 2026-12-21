// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bzv
extends bzl {
    private SFGUID nvq = null;
    private fun nvr = null;

    public bzv() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7978: {
                this.aaa((fvk)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void aaa(fun fun2) {
        if (this.nvr != null) {
            return;
        }
        this.nvr = fun2;
        fvj fvj2 = (fvj)this.MessageDelegator.aap(7977, this.GUID, fun2.nvw);
        fvj2.nwj = ((cad)this.nuz).fgp();
        this.MessageDelegator.abd(fvj2);
    }

    @Override
    protected void aaa(fuo fuo2) {
        if (fuo2.aigr) {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_ITEMS_WERE_SOLD);
        } else {
            this.aag(fuo2.cen());
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.nvq = null;
        this.nvr = null;
    }

    private void aaa(fvk fvk2) {
        if (fvk2.oba == null) {
            return;
        }
        if (this.nvr == null) {
            return;
        }
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        this.nvr.aal(this.GUID);
        this.nvr.bfa(this.nvq);
        this.nvr.aigo = fvk2.oba;
        this.MessageDelegator.abc(this.nvr);
        this.nvr = null;
    }
}

