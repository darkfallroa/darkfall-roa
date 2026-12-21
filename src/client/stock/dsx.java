// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dsx
extends dsw {
    private dsb zcr = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, this.zco.yzh);
        fvx2.nhn = this.zco.nhn;
        fvx2.aigw = bl;
        fvx2.zbe = this.zcr.zak;
        fvx2.ahxo = this.zcr.zbc.GUID;
        fvx2.zbf = this.zcr.zan;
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
            case 7972: {
                this.aaa((fwn)sFMessageBase);
                break;
            }
            case 7989: {
                this.aaa((fwe)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.zcp && this.zcr.zbc.odl != null) {
            this.aaa(this.zcr.zaj, this.zcr.zbc);
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFTransferInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        switch (gxy2.akci) {
            case 7949: 
            case 7971: 
            case 7988: {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
                this.zcn.aab(this);
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(gxy2);
            }
        }
    }

    @Override
    protected void jnh() {
        this.zcr = (dsb)this.zco.yzi;
        this.bcu(this.zcr.zam);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFTransferInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFTransferInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zcr.yzt = fwn2.ahvi;
        this.ach(this.zcr.zaj, this.zcr.zbc.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFTransferInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zcr.zbc.GUID)) {
            nhv.aav(5, "SFTransferInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zcr.zbc.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.osj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_TRANSFER_COULD_NOT_BE_LOCKED;
            this.zcn.aab(this);
            return;
        }
        assert (fvv2.osj.length == 1);
        assert (fvv2.osj[0] != null);
        this.zcr.zbc.odl = fvv2.osj[0];
        cdb cdb2 = this.zcn.jmw().fgb();
        if (cdb2 == null) {
            nhv.aav(5, "SFTransferInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
            this.zcn.aab(this);
            return;
        }
        cdi cdi2 = (cdi)cdb2.ary(this.zcr.zbc.GUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFTransferInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zcr.zbc.GUID) + " was not found.");
            this.zcn.aab(this);
            return;
        }
        dsi dsi2 = this.zcr.zbc;
        this.aaa(this.zcr.zam, this.zcr.zan, dsi2.zbj, dsi2.zbk, dsi2.gdu);
    }

    private void aaa(fwe fwe2) {
        if (fwe2.aiiy) {
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFTransferInfoAssembler", "handleItemTransferCheckResponse() TransferCheck was not completed.");
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_TRANSFER_CHECKS_NOT_COMPLETED;
            this.zcn.aab(this);
        }
    }
}

