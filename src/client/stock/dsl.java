// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dsl
extends dsw {
    private drm zbr;

    @Override
    public SFMessageBase aso(boolean bl) {
        fuw fuw2 = (fuw)this.MessageDelegator.aap(8013, this.GUID, this.zco.yzh);
        fuw2.nhn = this.zco.nhn;
        fuw2.aigw = bl;
        fuw2.zbe = this.zbr.gpb;
        fuw2.aigu = this.zbr.yzo.fux;
        if (!bl) {
            if (this.hcf == null) {
                fuw2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fuw2.aak(this.hcf);
            }
        }
        return fuw2;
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
        if (gxy2.akci == 7949) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.zcn.aab(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    @Override
    protected void jnh() {
        this.zbr = (drm)this.zco.yzi;
        this.aab(this.zbr.odg, this.zbr.yzo.fux);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFBatchRemoveInfoAssembler", "handleItemLockResponse() itemGUIDs array is null or empty");
            return;
        }
        if (fvv2.osj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_REMOVE_COULD_NOT_BE_LOCKED;
            this.zcn.aab(this);
            return;
        }
        this.zbr.yzo.yzn = fvv2.osj;
        this.zcn.aaa(this);
    }
}

