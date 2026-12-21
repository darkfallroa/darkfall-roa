// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class lyc
extends cb {
    private but jUg = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        jvs jvs2 = (jvs)this.MessageDelegator.a(7970, this.GUID, this.df.efv);
        jvs2.bu = this.df.bu;
        jvs2.FO = 8;
        jvs2.eAN = bl2;
        jvs2.dZf = this.jUg.cRJ;
        jvs2.dZg = this.jUg.cRK.GUID;
        jvs2.dZi = this.jUg.cRM;
        jvs2.jjm = this.jUg.cRN.GUID;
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
            if (this.jUg.cRK.rZ != null) {
                this.a(this.jUg.cRI, this.jUg.cRK);
            }
            if (this.jUg.cRN.rZ != null) {
                this.a(this.jUg.cRL, this.jUg.cRN);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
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
        this.jUg = (but)this.df.efw;
        this.f(this.jUg.cRL);
    }

    private void a(gou gou2) {
        if (gou2.hxc == null) {
            dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerGUID is null.");
            return;
        }
        if (gou2.eIf <= 0) {
            dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleInventoryOwnerInfoResponse() InventoryOwnerResourceType is invalid.");
            return;
        }
        this.jUg.hqy = gou2.eIf;
        this.a(this.jUg.cRI, this.jUg.cRK.GUID);
    }

    private void a(dxj dxj2) {
        if (dxj2.ie == null || dxj2.ie.length == 0) {
            dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        assert (dxj2.ie.length == 1);
        if (dxj2.cC().equals(this.jUg.cRI) && this.jUg.cRK.rZ == null) {
            if (!dxj2.ie[0].equals(this.jUg.cRK.GUID)) {
                dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectAItemGUID=" + this.jUg.cRK.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
                return;
            }
            if (dxj2.eJx == null) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_SPLIT_COULD_NOT_BE_LOCKED;
                this.de.b(this);
                return;
            }
            assert (dxj2.eJx.length == 1);
            assert (dxj2.eJx[0] != null);
            this.jUg.cRK.rZ = dxj2.eJx[0];
            kna kna2 = this.de.bHW().rK();
            if (kna2 == null) {
                dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.de.b(this);
                return;
            }
            buk buk2 = (buk)kna2.fo(this.jUg.cRK.GUID);
            if (buk2 == null) {
                dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() Item " + this.jUg.cRK.GUID + " was not found.");
                this.de.b(this);
                return;
            }
            float f2 = lft.yb(buk2.br());
            if (f2 < 0.0f) {
                dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + buk2.getResourceName() + "'");
                this.de.b(this);
                return;
            }
            float f3 = f2 * (float)this.jUg.cRK.eKO;
            this.jUg.cRK.cuJ = f2;
            this.a(this.jUg.cRL, this.jUg.cRN.GUID);
        } else if (dxj2.cC().equals(this.jUg.cRL) && this.jUg.cRN.rZ == null) {
            if (!dxj2.ie[0].equals(this.jUg.cRN.GUID)) {
                dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ObjectBItemGUID=" + this.jUg.cRN.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
                return;
            }
            if (dxj2.eJx == null) {
                this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_BE_MERGED_COULD_NOT_BE_LOCKED;
                this.de.b(this);
                return;
            }
            assert (dxj2.eJx.length == 1);
            assert (dxj2.eJx[0] != null);
            this.jUg.cRN.rZ = dxj2.eJx[0];
            this.de.a(this);
        } else {
            dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() Received message from unknown inventory: " + dxj2.cC());
            dkh.c(5, "SFSplitAndMergeInfoAssembler", "handleItemLockResponse() ObjectAInventoryGUID=" + this.jUg.cRI + " ObjectBInventoryGUID=" + this.jUg.cRL);
            this.de.b(this);
        }
    }
}

