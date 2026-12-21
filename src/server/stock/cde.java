// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class cde
extends cb {
    private dev dzg = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        drc drc2 = (drc)this.MessageDelegator.a(7986, this.GUID, this.df.efv);
        drc2.eAN = bl2;
        drc2.Mb = this.dzg.epJ.GUID;
        if (!bl2) {
            if (this.bG == null) {
                drc2.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                drc2.b(this.bG);
            }
        }
        return drc2;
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
        dkh.c(5, "SFChangeSlotInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        if (lpv2.lqO == 7949) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.de.b(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    @Override
    protected void f() {
        this.dzg = (dev)this.df.efw;
        this.a(this.dzg.aNO, this.dzg.epJ.GUID);
    }

    private void a(dxj dxj2) {
        if (dxj2.ie == null || dxj2.ie.length == 0) {
            dkh.c(5, "SFChangeSlotInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!dxj2.ie[0].equals(this.dzg.epJ.GUID)) {
            dkh.c(5, "SFChangeSlotInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + this.dzg.epJ.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
            return;
        }
        assert (dxj2.ie.length == 1);
        if (dxj2.eJx == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED;
            this.de.b(this);
            return;
        }
        assert (dxj2.eJx.length == 1);
        assert (dxj2.eJx[0] != null);
        this.dzg.epJ.rZ = dxj2.eJx[0];
        this.de.a(this);
    }
}

