// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bsj
extends lgl {
    private SFGUID cOB = null;

    public bsj() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11781: {
                this.a((ggz)sFMessageBase);
                break;
            }
            case 11782: {
                this.a((ard)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void setDefaultState() {
        super.setDefaultState();
        this.cOB = null;
    }

    private void a(ggz ggz2) {
        if (ggz2.hnH == null) {
            dkh.c(5, "SFInteractionLogicBarberClient", "handleTransactionRequest() LayerTypeOrdinals array is null.");
            return;
        }
        if (ggz2.hnI == null) {
            dkh.c(5, "SFInteractionLogicBarberClient", "handleTransactionRequest() ExtraTypes array is null.");
            return;
        }
        if (ggz2.hnH.length != ggz2.hnI.length) {
            dkh.c(5, "SFInteractionLogicBarberClient", "handleTransactionRequest() LayerTypeOrdinals array have different length than ExtraTypes array.");
            return;
        }
        if (this.cOB == null) {
            this.cOB = ((lht)this.fZT).mI(this.GUID);
        }
        ggz2.l(this.GUID);
        ggz2.hD(this.cOB);
        this.MessageDelegator.d(ggz2);
    }

    private void a(ard ard2) {
        if (ard2.aXH) {
            this.d(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_VISUAL_FEATURES_CHANGED);
        } else {
            this.d(ard2.Ch());
        }
        gfw gfw2 = (gfw)this.MessageDelegator.a(7688, this.GUID, bvd.cXH);
        gfw2.TQ = 2;
        gfw2.ei = null;
        this.MessageDelegator.w(gfw2);
    }
}

