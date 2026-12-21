// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class fce
extends jsc {
    public fce(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        Object object;
        int n2 = this.bIe().boQ();
        if (n2 != -1) {
            object = hsj.bvJ().getName(n2);
            boolean bl2 = hsj.bvJ().isDescendant(n2, lft.kXQ);
            if (object == null || !bl2) {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
                assert (false);
                return;
            }
        }
        object = (jvf)this.MessageDelegator.a(10267, this.getGUID(), this.bId().eNN.EC());
        ((jvf)object).cd(1);
        ((jvf)object).FT(n2);
        ((jvf)object).np(true);
        this.MessageDelegator.w((SFMessageBase)object);
    }

    private void a(ivb ivb2) {
        int n2 = ivb2.gcv;
        switch (n2) {
            case 1: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS, new String[0]));
                break;
            }
            case 2: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST, new String[0]));
                break;
            }
            case 3: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE, new String[0]));
                break;
            }
            case 4: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON, new String[0]));
                break;
            }
            case 0: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT, new String[0]));
                break;
            }
            case 6: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED, new String[0]));
                break;
            }
            case 7: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED, new String[0]));
                break;
            }
            case 5: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT, new String[0]));
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT, new String[0]));
            }
        }
        this.Dt();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                this.Dv().a(this.Dw(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                return;
            }
            case 10268: {
                this.a((ivb)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void e() {
        this.MessageDelegator.bv(this.getGUID());
    }
}

