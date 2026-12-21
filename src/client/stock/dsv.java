// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dsv
extends dsw {
    private drw zcl = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 2;
        fwc2.aigw = bl;
        fwc2.zbe = this.zcl.zak;
        fwc2.ahxo = this.zcl.zat.GUID;
        fwc2.zbf = this.zcl.zan;
        fwc2.aiip = this.zcl.zau;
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
            if (this.zcl.zat.odl != null) {
                this.aaa(this.zcl.zaj, this.zcl.zat);
            }
            if (this.zcl.zax != null && this.zcl.zax.odl != null) {
                this.aaa(this.zcl.zam, this.zcl.zax);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFSplitInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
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
        this.zcl = (drw)this.zco.yzi;
        this.bcu(this.zcl.zam);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zcl.yzt = fwn2.ahvi;
        this.ach(this.zcl.zaj, this.zcl.zat.GUID);
    }

    private void aab(fvv fvv2) {
        Object object;
        boolean bl;
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zcl.zat.GUID)) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zcl.zat.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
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
        this.zcl.zat.odl = fvv2.osj[0];
        cdb cdb2 = this.zcn.jmw().fgb();
        if (cdb2 == null) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
            this.zcn.aab(this);
            return;
        }
        cdi cdi2 = (cdi)cdb2.ary(this.zcl.zat.GUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zcl.zat.GUID) + " was not found.");
            this.zcn.aab(this);
            return;
        }
        this.zcl.zaw = bl = cdi2.wvv();
        float f = SFResourceConstants.bcp(cdi2.getResourceType());
        if (f < 0.0f) {
            nhv.aav(5, "SFSplitInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + cdi2.getResourceName() + "'");
            this.zcn.aab(this);
            return;
        }
        float f2 = f * (float)this.zcl.zat.zbi;
        this.zcl.zat.zbg = f;
        if (this.zcl.jmy() == 11 && this.zcl.zav) {
            object = null;
            object = cdb2.fmk().aaa(this.zcl.zan, cdi2.getResourceType(), cdi2.fnm(), this.zcl.zaw);
            if (object == null) {
                this.zcl.zav = false;
            } else {
                boolean bl2 = ((cdi)object).wvv();
                if (bl != bl2) {
                    this.zcl.zav = false;
                } else {
                    ngg ngg2 = cdb2.fmj().ass(((ceh)object).getGUID());
                    if (ngg2 == null) {
                        nhv.aav(5, "SFSplitInfoAssembler", "handleItemLockResponse() Could not lock matching item.");
                        this.zcl.zav = false;
                    } else {
                        this.zcl.zax = new dsd();
                        this.zcl.zax.GUID = ((ceh)object).getGUID();
                        this.zcl.zax.odl = ngg2;
                    }
                }
            }
        }
        object = this.zcl.zat;
        this.aaa(this.zcl.zam, this.zcl.zan, ((dsh)object).zbj, ((dsh)object).zbk, ((dsh)object).gdu);
    }

    private void aaa(fwe fwe2) {
        if (fwe2.aiiy) {
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFSplitInfoAssembler", "handleItemTransferCheckResponse() TransferCheck was not completed.");
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_TRANSFER_CHECKS_NOT_COMPLETED;
            this.zcn.aab(this);
        }
    }
}

