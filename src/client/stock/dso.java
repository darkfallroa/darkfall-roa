// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dso
extends dsw {
    private drt zbw = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 1;
        fwc2.aigw = bl;
        fwc2.zbe = this.zbw.zak;
        fwc2.ahxo = this.zbw.zal.GUID;
        fwc2.zbf = this.zbw.zan;
        fwc2.aiip = this.zbw.zao.GUID;
        if (!bl) {
            if (this.hcf == null) {
                fwc2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fwc2.aak(this.hcf);
            }
        }
        return fwc2;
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.zcp) {
            if (this.zbw.zal.odl != null) {
                this.aaa(this.zbw.zaj, this.zbw.zal);
            }
            if (this.zbw.zao.odl != null) {
                this.aaa(this.zbw.zam, this.zbw.zao);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFMergeInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        switch (gxy2.akci) {
            case 7949: 
            case 7971: {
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
        this.zbw = (drt)this.zco.yzi;
        this.bcu(this.zbw.zam);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zbw.yzt = fwn2.ahvi;
        this.ach(this.zbw.zaj, this.zbw.zal.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.aej().equals(this.zbw.zaj) && this.zbw.zal.odl == null) {
            if (!fvv2.aihv[0].equals(this.zbw.zal.GUID)) {
                nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectAItemGUID=" + String.valueOf(this.zbw.zal.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zbw.zal.odl = fvv2.osj[0];
            cdb cdb2 = this.zcn.jmw().fgb();
            if (cdb2 == null) {
                nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.zcn.aab(this);
                return;
            }
            cdi cdi2 = (cdi)cdb2.ary(this.zbw.zal.GUID);
            if (cdi2 == null) {
                nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zbw.zal.GUID) + " was not found.");
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_MERGE_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            this.ach(this.zbw.zam, this.zbw.zao.GUID);
        } else if (fvv2.aej().equals(this.zbw.zam) && this.zbw.zao.odl == null) {
            if (!fvv2.aihv[0].equals(this.zbw.zao.GUID)) {
                nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectBItemGUID=" + String.valueOf(this.zbw.zao.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_BE_MERGED_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zbw.zao.odl = fvv2.osj[0];
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + String.valueOf(fvv2.aej()));
            nhv.aav(5, "SFMergeInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + String.valueOf(this.zbw.zaj) + " ObjectBInventoryGUID=" + String.valueOf(this.zbw.zam));
            this.zcn.aab(this);
        }
    }
}

