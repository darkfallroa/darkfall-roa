// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;

public class dgi
extends cb {
    private ddp eqv = null;

    @Override
    public SFMessageBase a(boolean bl2) {
        assert (this.df != null);
        assert (this.df.efv != null);
        jvs jvs2 = (jvs)this.MessageDelegator.a(7970, this.GUID, this.df.efv);
        jvs2.bu = this.df.bu;
        jvs2.FO = 4;
        jvs2.eAN = bl2;
        jvs2.dZf = this.eqv.Mc;
        jvs2.dZg = this.eqv.eoN.GUID;
        jvs2.dZi = null;
        jvs2.jjm = null;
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
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    public void setScheduledForRemoval() {
        super.setScheduledForRemoval();
        if (this.dg && this.eqv.eoN.rZ != null) {
            this.a(this.eqv.aNO, this.eqv.eoN);
        }
    }

    @Override
    protected void handleSystemMessageSendingErrorMessage(lpv lpv2) {
        dkh.c(5, "SFSplitAndDropInfoAssembler", "handleSystemMessageSendingErrorMessage() " + lpv2);
        if (lpv2.lqO == 7949) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_OWNER_NOT_FOUND;
            this.de.b(this);
        } else {
            super.handleSystemMessageSendingErrorMessage(lpv2);
        }
    }

    @Override
    protected void f() {
        this.eqv = (ddp)this.df.efw;
        this.a(this.eqv.aNO, this.eqv.eoN.GUID);
    }

    private void a(dxj dxj2) {
        if (dxj2.ie == null || dxj2.ie.length == 0) {
            dkh.c(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() ItemGUIDs array is null or empty.");
            return;
        }
        if (!dxj2.ie[0].equals(this.eqv.eoN.GUID)) {
            dkh.c(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() ItemGUID mismatch. Info.ItemGUID=" + this.eqv.eoN.GUID + " Array.ItemGUID=" + dxj2.ie[0]);
            return;
        }
        assert (dxj2.ie.length == 1);
        if (dxj2.eJx == null) {
            this.bG = SFChatConstants$ChatNotificationType.NOTIFICATION_INVENTORY_ITEM_TO_SPLIT_COULD_NOT_BE_LOCKED;
            this.de.b(this);
            return;
        }
        assert (dxj2.eJx.length == 1);
        assert (dxj2.eJx[0] != null);
        this.eqv.eoN.rZ = dxj2.eJx[0];
        kna kna2 = this.de.bHW().rK();
        if (kna2 == null) {
            dkh.c(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() TransactionRequestor inventory is null.");
            this.de.b(this);
            return;
        }
        buk buk2 = (buk)kna2.fo(this.eqv.eoN.GUID);
        if (buk2 == null) {
            dkh.c(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() Item " + this.eqv.eoN.GUID + " was not found.");
            this.de.b(this);
            return;
        }
        float f2 = lft.yb(buk2.br());
        if (f2 < 0.0f) {
            dkh.c(5, "SFSplitAndDropInfoAssembler", "handleItemLockResponse() UnitWeight was not found for resource '" + buk2.getResourceName() + "'");
            this.de.b(this);
            return;
        }
        float f3 = f2 * (float)this.eqv.eoN.eKO;
        this.eqv.eoN.cuJ = f2;
        this.de.a(this);
    }
}

