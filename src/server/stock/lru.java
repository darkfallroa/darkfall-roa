// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class lru
extends cb {
    private bos ava = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        hqm hqm2 = (hqm)this.MessageDelegator.a(7961, this.GUID, this.df.efv);
        hqm2.bu = this.df.bu;
        hqm2.eAN = bl2;
        hqm2.dZf = this.ava.Mc;
        hqm2.dZg = this.ava.cJf.GUID;
        if (!bl2) {
            if (this.bG == null) {
                hqm2.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                hqm2.b(this.bG);
            }
        }
        return hqm2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7951: {
                this.a((dxj)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFRemoveInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        if (lpv2.lqO == 7949) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.de.b(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    @Override
    protected void f() {
        this.ava = (bos)this.df.efw;
        this.a(this.ava.aNO, this.ava.cJf.GUID);
    }

    private void a(dxj dxj2) {
        if (dxj2.ie == null || dxj2.ie.length == 0) {
            dkh.c(5, "SFRemoveInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!dxj2.ie[0].equals(this.ava.cJf.GUID)) {
            dkh.c(5, "SFRemoveInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + this.ava.cJf.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
            return;
        }
        assert (dxj2.ie.length == 1);
        if (dxj2.eJx == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_REMOVE_COULD_NOT_BE_LOCKED;
            this.de.b(this);
            return;
        }
        assert (dxj2.eJx.length == 1);
        assert (dxj2.eJx[0] != null);
        this.ava.cJf.rZ = dxj2.eJx[0];
        this.de.a(this);
    }
}

