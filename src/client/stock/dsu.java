// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dsu
extends dsw {
    private dsa zcj = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 8;
        fwc2.aigw = bl;
        fwc2.zbe = this.zcj.zak;
        fwc2.ahxo = this.zcj.zbb.GUID;
        fwc2.zbf = this.zcj.zan;
        fwc2.aiip = this.zcj.zao.GUID;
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
            if (this.zcj.zbb.odl != null) {
                this.aaa(this.zcj.zaj, this.zcj.zbb);
            }
            if (this.zcj.zao.odl != null) {
                this.aaa(this.zcj.zam, this.zcj.zao);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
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
        this.zcj = (dsa)this.zco.yzi;
        this.bcu(this.zcj.zam);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zcj.yzt = fwn2.ahvi;
        this.ach(this.zcj.zaj, this.zcj.zbb.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.aej().equals(this.zcj.zaj) && this.zcj.zbb.odl == null) {
            if (!fvv2.aihv[0].equals(this.zcj.zbb.GUID)) {
                nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectAItemGUID=" + String.valueOf(this.zcj.zbb.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_SPLIT_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zcj.zbb.odl = fvv2.osj[0];
            cdb cdb2 = this.zcn.jmw().fgb();
            if (cdb2 == null) {
                nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.zcn.aab(this);
                return;
            }
            cdi cdi2 = (cdi)cdb2.ary(this.zcj.zbb.GUID);
            if (cdi2 == null) {
                nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zcj.zbb.GUID) + " was not found.");
                this.zcn.aab(this);
                return;
            }
            float f = SFResourceConstants.bcp(cdi2.getResourceType());
            if (f < 0.0f) {
                nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + cdi2.getResourceName() + "'");
                this.zcn.aab(this);
                return;
            }
            float f2 = f * (float)this.zcj.zbb.zbi;
            this.zcj.zbb.zbg = f;
            this.ach(this.zcj.zam, this.zcj.zao.GUID);
        } else if (fvv2.aej().equals(this.zcj.zam) && this.zcj.zao.odl == null) {
            if (!fvv2.aihv[0].equals(this.zcj.zao.GUID)) {
                nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectBItemGUID=" + String.valueOf(this.zcj.zao.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_BE_MERGED_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zcj.zao.odl = fvv2.osj[0];
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + String.valueOf(fvv2.aej()));
            nhv.aav(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + String.valueOf(this.zcj.zaj) + " ObjectBInventoryGUID=" + String.valueOf(this.zcj.zam));
            this.zcn.aab(this);
        }
    }
}

