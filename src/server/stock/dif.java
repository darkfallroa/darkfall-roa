// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dif
extends cb {
    private lbz esj = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        hqm hqm2 = (hqm)this.MessageDelegator.a(7961, this.GUID, this.df.efv);
        hqm2.bu = this.df.bu;
        hqm2.eAN = bl2;
        hqm2.dZf = this.esj.dZf;
        hqm2.dZg = this.esj.epJ.GUID;
        hqm2.dZi = this.esj.dZi;
        if (!bl2) {
            if (this.bG == null) {
                hqm2.b(SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OPERATION_FAILED);
            } else {
                hqm2.b(this.bG);
            }
        }
        return hqm2;
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 7951: {
                this.a((dxj)sFMessageBase);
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
            if (this.esj.epJ.rZ != null) {
                this.a(this.esj.aNO, this.esj.epJ);
            }
            if (this.esj.ewP != null && this.esj.ewP.rZ != null) {
                this.a(this.esj.aNO, this.esj.ewP);
            }
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFTransferInternallyInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        if (lpv2.lqO == 7949) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.de.b(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    @Override
    protected void f() {
        this.esj = (lbz)this.df.efw;
        this.a(this.esj.aNO, this.esj.epJ.GUID);
    }

    private void a(dxj dxj2) {
        if (dxj2.ie == null || dxj2.ie.length == 0) {
            dkh.c(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!dxj2.ie[0].equals(this.esj.epJ.GUID)) {
            dkh.c(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + this.esj.epJ.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
            return;
        }
        assert (dxj2.ie.length == 1);
        if (dxj2.eJx == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_TRANSFER_COULD_NOT_BE_LOCKED;
            this.de.b(this);
            return;
        }
        assert (dxj2.eJx.length == 1);
        assert (dxj2.eJx[0] != null);
        this.esj.epJ.rZ = dxj2.eJx[0];
        if (this.esj.jNm) {
            kna kna2 = this.de.bHW().rK();
            if (kna2 == null) {
                dkh.c(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
                this.de.b(this);
                return;
            }
            buk buk2 = kna2.ccY().v(this.esj.dZi, this.esj.epJ.ahJ);
            if (buk2 == null) {
                this.esj.jNm = false;
            } else {
                ajo ajo2 = kna2.ccX().iA(buk2.getGUID());
                if (ajo2 == null) {
                    dkh.c(5, "SFTransferInternallyInfoAssembler", "handleItemLockResponse() Could not lock matching item.");
                    this.esj.jNm = false;
                } else {
                    this.esj.ewP = new lm();
                    this.esj.ewP.GUID = buk2.getGUID();
                    this.esj.ewP.rZ = ajo2;
                }
            }
        }
        this.de.a(this);
    }
}

