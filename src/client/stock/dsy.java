// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dsy
extends dsw {
    private dsc zct = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fvx fvx2 = (fvx)this.MessageDelegator.aap(7961, this.GUID, this.zco.yzh);
        fvx2.nhn = this.zco.nhn;
        fvx2.aigw = bl;
        fvx2.zbe = this.zct.zbe;
        fvx2.ahxo = this.zct.zag.GUID;
        fvx2.zbf = this.zct.zbf;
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
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.zcp) {
            if (this.zct.zag.odl != null) {
                this.aaa(this.zct.odg, this.zct.zag);
            }
            if (this.zct.zax != null && this.zct.zax.odl != null) {
                this.aaa(this.zct.odg, this.zct.zax);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFTransferInternallyInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        if (gxy2.akci == 7949) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.zcn.aab(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(gxy2);
        }
    }

    @Override
    protected void jnh() {
        this.zct = (dsc)this.zco.yzi;
        this.ach(this.zct.odg, this.zct.zag.GUID);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zct.zag.GUID)) {
            nhv.aav(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zct.zag.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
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
        this.zct.zag.odl = fvv2.osj[0];
        if (this.zct.zbd) {
            cdi cdi2;
            cdb cdb2 = this.zcn.jmw().fgb();
            if (cdb2 == null) {
                nhv.aav(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.zcn.aab(this);
                return;
            }
            cdi cdi3 = (cdi)cdb2.ary(this.zct.zag.GUID);
            boolean bl = false;
            if (cdi3 != null) {
                bl = cdi3.wvv();
            }
            if ((cdi2 = cdb2.fmk().aaa(this.zct.zbf, this.zct.zag.gdu, this.zct.zag.orh, bl)) == null) {
                this.zct.zbd = false;
            } else {
                ngg ngg2 = cdb2.fmj().ass(cdi2.getGUID());
                if (ngg2 == null) {
                    nhv.aav(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() Could not lock matching item.");
                    this.zct.zbd = false;
                } else {
                    this.zct.zax = new dsd();
                    this.zct.zax.GUID = cdi2.getGUID();
                    this.zct.zax.odl = ngg2;
                }
            }
        }
        this.zcn.aaa(this);
    }
}

