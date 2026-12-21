// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dsm
extends dsw {
    private drr zbs = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fvc fvc2 = (fvc)this.MessageDelegator.aap(7986, this.GUID, this.zco.yzh);
        fvc2.aigw = bl;
        fvc2.ili = this.zbs.zag.GUID;
        if (!bl) {
            if (this.hcf == null) {
                fvc2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fvc2.aak(this.hcf);
            }
        }
        return fvc2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7951: {
                this.aab((fvv)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFChangeSlotInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        if (gxy2.akci == 7949) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.zcn.aab(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    @Override
    protected void jnh() {
        this.zbs = (drr)this.zco.yzi;
        this.ach(this.zbs.odg, this.zbs.zag.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFChangeSlotInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zbs.zag.GUID)) {
            nhv.aav(5, "SFChangeSlotInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zbs.zag.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.osj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_COULD_NOT_BE_LOCKED;
            this.zcn.aab(this);
            return;
        }
        assert (fvv2.osj.length == 1);
        assert (fvv2.osj[0] != null);
        this.zbs.zag.odl = fvv2.osj[0];
        this.zcn.aaa(this);
    }
}

