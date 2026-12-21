// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dsp
extends dsw {
    private dru zby = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, this.zco.yzh);
        fvx2.nhn = this.zco.nhn;
        fvx2.aigw = bl;
        fvx2.zbe = this.zby.gpb;
        fvx2.ahxo = this.zby.zap.GUID;
        if (!bl) {
            if (this.hcf == null) {
                fvx2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fvx2.aak(this.hcf);
            }
        }
        return fvx2;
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
        nhv.aav(5, "SFRemoveInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        if (gxy2.akci == 7949) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.zcn.aab(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    @Override
    protected void jnh() {
        this.zby = (dru)this.zco.yzi;
        this.ach(this.zby.odg, this.zby.zap.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFRemoveInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zby.zap.GUID)) {
            nhv.aav(5, "SFRemoveInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zby.zap.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.osj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_REMOVE_COULD_NOT_BE_LOCKED;
            this.zcn.aab(this);
            return;
        }
        assert (fvv2.osj.length == 1);
        assert (fvv2.osj[0] != null);
        this.zby.zap.odl = fvv2.osj[0];
        this.zcn.aaa(this);
    }
}

