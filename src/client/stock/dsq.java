// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.message.SFMessageBase;

public class dsq
extends dsw {
    private drv zca = null;

    @Override
    public SFMessageBase aso(boolean bl) {
        assert (this.zco != null);
        assert (this.zco.yzh != null);
        fuo fuo2 = (fuo)this.MessageDelegator.aap(11782, this.GUID, this.zco.yzh);
        fuo2.blt(this.zco.nhn);
        fuo2.aigr = bl;
        if (!bl) {
            if (this.hcf == null) {
                fuo2.aak(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                fuo2.aak(this.hcf);
            }
        }
        return fuo2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 7951: {
                this.aab((fvv)sFMessageBase);
                break;
            }
            case 7965: {
                this.aac((fwr)sFMessageBase);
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
            if (this.zca.zaq.odl != null) {
                this.aaa(this.zca.zaj, this.zca.zaq);
            }
            if (this.zca.zar.odl != null) {
                this.aaa(this.zca.zaj, this.zca.zar);
            }
            if (this.zca.zas != null) {
                int n = this.zca.zas.length;
                for (int i = 0; i < n; ++i) {
                    this.aaa(this.zca.zam, this.zca.zas[i]);
                }
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(gxy gxy2) {
        nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleSystemMessageSendingErrorMessage() " + String.valueOf(gxy2));
        switch (gxy2.akci) {
            case 7949: 
            case 7964: 
            case 7971: 
            case 7989: {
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
        this.zca = (drv)this.zco.yzi;
        this.bcu(this.zca.zam);
    }

    private void aaa(fwn fwn2) {
        if (fwn2.aijt == null) {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (fwn2.ahvi <= 0) {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.zca.yzt = fwn2.ahvi;
        this.aaa(this.zca.zam, new int[]{SFResourceConstants.ukv}, new int[]{(int)this.zca.zaq.gpi}, true);
    }

    private void aab(fvv fvv2) {
        if (fvv2.aihv == null || fvv2.aihv.length == 0) {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        assert (fvv2.aihv.length == 1);
        if (fvv2.aej().equals(this.zca.zaj) && this.zca.zaq.odl == null) {
            if (!fvv2.aihv[0].equals(this.zca.zaq.GUID)) {
                nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectAItemGUID=" + String.valueOf(this.zca.zaq.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_SELL_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zca.zaq.odl = fvv2.osj[0];
            this.ach(this.zca.zaj, this.zca.zar.GUID);
        } else if (fvv2.aej().equals(this.zca.zaj) && this.zca.zar.odl == null) {
            if (!fvv2.aihv[0].equals(this.zca.zar.GUID)) {
                nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectACurrencyItemGUID=" + String.valueOf(this.zca.zar.GUID) + " Array.ItemGUID=" + String.valueOf(fvv2.aihv[0]));
                return;
            }
            if (fvv2.osj == null) {
                this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_CURRENCY_ITEM_COULD_NOT_BE_LOCKED;
                this.zcn.aab(this);
                return;
            }
            assert (fvv2.osj.length == 1);
            assert (fvv2.osj[0] != null);
            this.zca.zar.odl = fvv2.osj[0];
            cdb cdb2 = this.zcn.jmw().fgb();
            if (cdb2 == null) {
                nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.zcn.aab(this);
                return;
            }
            cen cen2 = (cen)cdb2.ary(this.zca.zaq.GUID);
            if (cen2 == null) {
                nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() Item " + String.valueOf(this.zca.zaq.GUID) + " was not found.");
                this.zcn.aab(this);
                return;
            }
            float f = SFResourceConstants.bcp(cen2.getResourceType());
            if (f < 0.0f) {
                nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + cen2.getResourceName() + "'");
                this.zcn.aab(this);
                return;
            }
            this.zca.zaq.zbg = f;
            if (this.zca.zaq.gjm > 1) {
                dsf dsf2 = this.zca.zaq;
                int n = dsf2.gjm;
                if (SFResourceConstants.buv(dsf2.ResourceType)) {
                    n = 1;
                }
                this.aaa(this.zca.zam, this.zca.zan, 1, n, dsf2.ResourceType);
            } else {
                this.zcn.aaa(this);
            }
        } else {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + String.valueOf(fvv2.aej()));
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + String.valueOf(this.zca.zaj) + " ObjectBInventoryGUID=" + String.valueOf(this.zca.zam));
            this.zcn.aab(this);
        }
    }

    private void aaa(fwe fwe2) {
        if (fwe2.aiiy) {
            this.zcn.aaa(this);
        } else {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleItemTransferCheckResponse() TransferCheck was not completed.");
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_TRANSFER_CHECKS_NOT_COMPLETED;
            this.zcn.aab(this);
        }
    }

    private void aac(fwr fwr2) {
        if (fwr2.ResourceTypes == null) {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleQueryInfoResponse() ResourceTypes array is null.");
            return;
        }
        if (fwr2.ahtg == null) {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleQueryInfoResponse() Quantities array is null.");
            return;
        }
        if (fwr2.aike) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.zcn.aab(this);
            return;
        }
        if (fwr2.aikf == null) {
            nhv.aav(5, "SFSellToPlayerInfoAssembler", "handleQueryInfoResponse() ResourceQueryInfos array is null.");
            return;
        }
        assert (fwr2.aikf.length == 1);
        cey cey2 = fwr2.aikf[0];
        if (cey2 == null) {
            this.hcf = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_NOT_ENOUGH_GOLD;
            this.zcn.aab(this);
            return;
        }
        assert (cey2.fqw() != null);
        assert (cey2.fqw().length > 0);
        assert (cey2.ftl() != null);
        assert (cey2.fqw().length == cey2.ftl().length);
        int n = cey2.byd();
        cej[] cejArray = cey2.fqw();
        ngg[] nggArray = cey2.ftl();
        dse[] dseArray = new dse[cey2.fqw().length];
        int n2 = cey2.fqw().length;
        for (int i = 0; i < n2; ++i) {
            dseArray[i] = new dse();
            dseArray[i].GUID = cejArray[i].GUID;
            dseArray[i].odl = nggArray[i];
            dseArray[i].gjm = n >= cejArray[i].gjm ? cejArray[i].gjm : n;
            n -= dseArray[i].gjm;
        }
        assert (n == 0);
        this.zca.zas = dseArray;
        this.ach(this.zca.zaj, this.zca.zaq.GUID);
    }
}

