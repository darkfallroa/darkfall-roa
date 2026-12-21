// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dsr
extends dsw {
    private drx zcc = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 4;
        fwc2.aigw = bl;
        fwc2.zbe = this.zcc.gpb;
        fwc2.ahxo = this.zcc.zay.GUID;
        fwc2.zbf = null;
        fwc2.aiip = null;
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.zcp && this.zcc.zay.odl != null) {
            this.aaa(this.zcc.odg, this.zcc.zay);
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFSplitAndDropInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        if (gxy2.akci == 7949) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.zcn.aab(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    @Override
    protected void jnh() {
        this.zcc = (drx)this.zco.yzi;
        this.ach(this.zcc.odg, this.zcc.zay.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zcc.zay.GUID)) {
            nhv.aav(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zcc.zay.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.osj == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_SPLIT_COULD_NOT_BE_LOCKED;
            this.zcn.aab(this);
            return;
        }
        assert (fvv2.osj.length == 1);
        assert (fvv2.osj[0] != null);
        this.zcc.zay.odl = fvv2.osj[0];
        cdb cdb2 = this.zcn.jmw().fgb();
        if (cdb2 == null) {
            nhv.aav(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
            this.zcn.aab(this);
            return;
        }
        cdi cdi2 = (cdi)cdb2.ary(this.zcc.zay.GUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zcc.zay.GUID) + " was not found.");
            this.zcn.aab(this);
            return;
        }
        float f = SFResourceConstants.bcp(cdi2.getResourceType());
        if (f < 0.0f) {
            nhv.aav(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + cdi2.getResourceName() + "'");
            this.zcn.aab(this);
            return;
        }
        float f2 = f * (float)this.zcc.zay.zbi;
        this.zcc.zay.zbg = f;
        this.zcn.aaa(this);
    }
}

