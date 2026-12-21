// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.chat.SFChatConstants$ChatNotificationType;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGUID;

public class bzu
extends bzk {
    private SFGUID nvq = null;

    public bzu() {
        super(false);
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11781: {
                this.aaa((fun)sFMessageBase);
                break;
            }
            case 11782: {
                this.aaa((fuo)sFMessageBase);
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
        this.nvq = null;
    }

    private void aaa(fun fun2) {
        if (fun2.afvg == null) {
            nhv.aav(5, "SFInteractionLogicBarberClient", "handleTransactionRequest() LayerTypeOrdinals array is null.");
            return;
        }
        if (fun2.afvh == null) {
            nhv.aav(5, "SFInteractionLogicBarberClient", "handleTransactionRequest() ExtraTypes array is null.");
            return;
        }
        if (fun2.afvg.length != fun2.afvh.length) {
            nhv.aav(5, "SFInteractionLogicBarberClient", "handleTransactionRequest() LayerTypeOrdinals array have different length than ExtraTypes array.");
            return;
        }
        if (this.nvq == null) {
            this.nvq = ((cad)this.nuz).aql(this.GUID);
        }
        fun2.aal(this.GUID);
        fun2.bfa(this.nvq);
        this.MessageDelegator.abc(fun2);
    }

    private void aaa(fuo fuo2) {
        if (fuo2.aigr) {
            this.aag(SFChatConstants$ChatNotificationType.NOTIFICATION_VENDOR_SKILL_VISUAL_FEATURES_CHANGED);
        } else {
            this.aag(fuo2.cen());
        }
        gpt gpt2 = (gpt)this.MessageDelegator.aap(7688, this.GUID, net.bpct);
        gpt2.ago = 2;
        gpt2.qmt = null;
        this.MessageDelegator.abd(gpt2);
    }
}

