// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class beg
extends cb {
    private dby cmg = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        jvs jvs2 = (jvs)this.MessageDelegator.a(7970, this.GUID, this.df.efv);
        jvs2.bu = this.df.bu;
        jvs2.FO = 1;
        jvs2.eAN = bl2;
        jvs2.dZf = this.cmg.cRJ;
        jvs2.dZg = this.cmg.emV.GUID;
        jvs2.dZi = this.cmg.cRM;
        jvs2.jjm = this.cmg.cRN.GUID;
        if (!bl2) {
            if (this.bG == null) {
                jvs2.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                jvs2.b(this.bG);
            }
        }
        return jvs2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7951: {
                this.a((dxj)sFMessageBase);
                break;
            }
            case 7972: {
                this.a((gou)sFMessageBase);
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
        if (this.dg) {
            if (this.cmg.emV.rZ != null) {
                this.a(this.cmg.cRI, this.cmg.emV);
            }
            if (this.cmg.cRN.rZ != null) {
                this.a(this.cmg.cRL, this.cmg.cRN);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFMergeInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        switch (lpv2.lqO) {
            case 7949: 
            case 7971: {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
                this.de.b(this);
                break;
            }
            default: {
                super.handleSystemMessageSendingErrorMessage(lpv2);
            }
        }
    }

    @Override
    protected void f() {
        this.cmg = (dby)this.df.efw;
        this.f(this.cmg.cRL);
    }

    private void a(gou gou2) {
        if (gou2.hxc == null) {
            dkh.c(5, "SFMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (gou2.eIf <= 0) {
            dkh.c(5, "SFMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.cmg.hqy = gou2.eIf;
        this.a(this.cmg.cRI, this.cmg.emV.GUID);
    }

    private void a(dxj dxj2) {
        if (dxj2.ie == null || dxj2.ie.length == 0) {
            dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        assert (dxj2.ie.length == 1);
        if (dxj2.cC().equals(this.cmg.cRI) && this.cmg.emV.rZ == null) {
            if (!dxj2.ie[0].equals(this.cmg.emV.GUID)) {
                dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectAItemGUID=" + this.cmg.emV.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
                return;
            }
            if (dxj2.eJx == null) {
                this.de.b(this);
                return;
            }
            assert (dxj2.eJx.length == 1);
            assert (dxj2.eJx[0] != null);
            this.cmg.emV.rZ = dxj2.eJx[0];
            kna kna2 = this.de.bHW().rK();
            if (kna2 == null) {
                dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.de.b(this);
                return;
            }
            buk buk2 = (buk)kna2.fo(this.cmg.emV.GUID);
            if (buk2 == null) {
                dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() Item " + this.cmg.emV.GUID + " was not found.");
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_MERGE_COULD_NOT_BE_LOCKED;
                this.de.b(this);
                return;
            }
            this.a(this.cmg.cRL, this.cmg.cRN.GUID);
        } else if (dxj2.cC().equals(this.cmg.cRL) && this.cmg.cRN.rZ == null) {
            if (!dxj2.ie[0].equals(this.cmg.cRN.GUID)) {
                dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectBItemGUID=" + this.cmg.cRN.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
                return;
            }
            if (dxj2.eJx == null) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_BE_MERGED_COULD_NOT_BE_LOCKED;
                this.de.b(this);
                return;
            }
            assert (dxj2.eJx.length == 1);
            assert (dxj2.eJx[0] != null);
            this.cmg.cRN.rZ = dxj2.eJx[0];
            this.de.a(this);
        } else {
            dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + dxj2.cC());
            dkh.c(5, "SFMergeInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + this.cmg.cRI + " ObjectBInventoryGUID=" + this.cmg.cRL);
            this.de.b(this);
        }
    }
}

