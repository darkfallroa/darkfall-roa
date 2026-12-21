// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dst
extends dsw {
    private drz zch = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fwc fwc2 = (fwc)this.MessageDelegator.aap(7970, this.GUID, this.zco.yzh);
        fwc2.nhn = this.zco.nhn;
        fwc2.rjq = 16;
        fwc2.aigw = bl;
        fwc2.zbe = this.zch.zak;
        fwc2.ahxo = this.zch.zat.GUID;
        fwc2.zbf = this.zch.zan;
        fwc2.aiip = this.zch.zau;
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
            if (this.zch.zat.odl != null) {
                this.aaa(this.zch.zaj, this.zch.zat);
            }
            if (this.zch.zax != null && this.zch.zax.odl != null) {
                this.aaa(this.zch.zam, this.zch.zax);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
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
        this.zch = (drz)this.zco.yzi;
        this.bcu(this.zch.zam);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zch.yzt = fwn2.ahvi;
        this.ach(this.zch.zaj, this.zch.zat.GUID);
    }

    private void aab(fvv fvv2) {
        Object object;
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!fvv2.aihv[0].equals(this.zch.zat.GUID)) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + String.valueOf(this.zch.zat.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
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
        this.zch.zat.odl = fvv2.osj[0];
        cdb cdb2 = this.zcn.jmw().fgb();
        if (cdb2 == null) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
            this.zcn.aab(this);
            return;
        }
        cdi cdi2 = (cdi)cdb2.ary(this.zch.zat.GUID);
        if (cdi2 == null) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zch.zat.GUID) + " was not found.");
            this.zcn.aab(this);
            return;
        }
        float f = SFResourceConstants.bcp(cdi2.getResourceType());
        if (f < 0.0f) {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + cdi2.getResourceName() + "'");
            this.zcn.aab(this);
            return;
        }
        float f2 = f * (float)this.zch.zat.zbi;
        this.zch.zat.zbg = f;
        if (this.zch.jmy() == 11 && this.zch.zav) {
            object = cdb2.fmk().aaa(this.zch.zan, cdi2.getResourceType(), cdi2.fnm(), true);
            if (object == null) {
                this.zch.zav = false;
            } else {
                ngg ngg2 = cdb2.fmj().ass(((ceh)object).getGUID());
                if (ngg2 == null) {
                    nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemLockResponse() Could not lock matching item.");
                    this.zch.zav = false;
                } else {
                    this.zch.zax = new dsd();
                    this.zch.zax.GUID = ((ceh)object).getGUID();
                    this.zch.zax.odl = ngg2;
                }
            }
        }
        object = this.zch.zat;
        this.aaa(this.zch.zam, this.zch.zan, ((dsh)object).zbj, ((dsh)object).zbk, ((dsh)object).gdu);
    }

    private void aaa(fwe fwe2) {
        if (fwe2.aiiy) {
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFSplitAndEquipInfoAssembler", "handleItemTransferCheckResponse() TransferCheck was not completed.");
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_TRANSFER_CHECKS_NOT_COMPLETED;
            this.zcn.aab(this);
        }
    }
}

