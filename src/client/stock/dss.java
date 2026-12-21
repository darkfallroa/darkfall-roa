// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dss
extends dsw {
    private static final String zce = "SFSplitAndDropOnGroundInfoAssembler";
    private dry zcf = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 16;
        fwc2.aigw = bl;
        fwc2.zbe = this.zcf.zak;
        fwc2.ahxo = this.zcf.zat.GUID;
        fwc2.zbf = this.zcf.zan;
        fwc2.aiip = this.zcf.zau;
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
        if (this.zcp) {
            if (this.zcf.zat.odl != null) {
                this.aaa(this.zcf.zaj, this.zcf.zat);
            }
            if (this.zcf.zax != null && this.zcf.zax.odl != null) {
                this.aaa(this.zcf.zam, this.zcf.zax);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, zce, "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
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
        this.zcf = (dry)this.zco.yzi;
        this.ach(this.zcf.zaj, this.zcf.zat.GUID);
    }

    private void aab(fvv fvv2) {
        if (!this.aac(fvv2)) {
            return;
        }
        assert (fvv2.osj.length == 1);
        assert (fvv2.osj[0] != null);
        this.zcf.zat.odl = fvv2.osj[0];
        Float f = this.jni();
        if (f == null) {
            return;
        }
        this.zcf.zat.zbg = f.floatValue();
        dsh dsh2 = this.zcf.zat;
        this.aaa(this.zcf.zam, this.zcf.zan, dsh2.zbj, dsh2.zbk, dsh2.gdu);
    }

    private Float jni() {
        cdb cdb2 = this.zcn.jmw().fgb();
        if (cdb2 == null) {
            nhv.acz(zce, "handleItemLockResponse() TransactionRequestor inventory is null.");
            this.zcn.aab(this);
            return null;
        }
        cdi cdi2 = (cdi)cdb2.ary(this.zcf.zat.GUID);
        if (cdi2 == null) {
            nhv.acz(zce, "handleItemLockResponse() Item " + String.valueOf(this.zcf.zat.GUID) + " was not found.");
            this.zcn.aab(this);
            return null;
        }
        float f = SFResourceConstants.bcp(cdi2.getResourceType());
        if (f < 0.0f) {
            nhv.acz(zce, "handleItemLockResponse() UnitWeight was not found for resource '" + cdi2.getResourceName() + "'");
            this.zcn.aab(this);
            return null;
        }
        return Float.valueOf(f);
    }

    private boolean aac(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.acz(zce, "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return false;
        }
        if (!fvv2.aihv[0].equals(this.zcf.zat.GUID)) {
            nhv.acz(zce, "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zcf.zat.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
            return false;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.osj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_SPLIT_COULD_NOT_BE_LOCKED;
            this.zcn.aab(this);
            return false;
        }
        return true;
    }

    private void aaa(fwe fwe2) {
        if (fwe2.aiiy) {
            this.zcn.aaa(this);
        } else {
            nhv.acz(zce, "handleItemTransferCheckResponse() TransferCheck was not completed.");
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_TRANSFER_CHECKS_NOT_COMPLETED;
            this.zcn.aab(this);
        }
    }
}

