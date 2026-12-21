// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class mbu
extends jsc {
    public mbu(iwb iwb2) {
        super(iwb2);
    }

    @Override
    public void b() {
        int n2 = this.bIe().VA();
        switch (n2) {
            case 1: {
                crt crt2 = (crt)this.MessageDelegator.a(27395, this.getGUID(), this.bId().eNN.EC());
                crt2.jse = true;
                crt2.ia = n2;
                this.MessageDelegator.w(crt2);
                break;
            }
            case 3: {
                crt crt3 = (crt)this.MessageDelegator.a(27395, this.getGUID(), this.bId().eNN.EC());
                crt3.jse = true;
                crt3.ia = n2;
                crt3.dYh = this.bIe().bxH();
                this.MessageDelegator.w(crt3);
                break;
            }
            case 2: {
                crt crt4 = (crt)this.MessageDelegator.a(27395, this.getGUID(), this.bId().eNN.EC());
                crt4.jse = true;
                crt4.ia = n2;
                crt4.dYf = this.bIe().bxE();
                crt4.dYe = this.bIe().bxF();
                crt4.tF = this.bIe().bxG();
                this.MessageDelegator.w(crt4);
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.Dt();
            }
        }
    }

    private void a(igc igc2) {
        int n2 = igc2.cW;
        switch (n2) {
            case 0: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SYSTEM_DISABLED, new String[0]));
                this.Dt();
                break;
            }
            case 1: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY, new String[0]));
                this.Dt();
                break;
            }
            case 2: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_IS_NOT_VALID, new String[0]));
                this.Dt();
                break;
            }
            case 3: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL, new String[0]));
                this.Dt();
                break;
            }
            case 4: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL, new String[0]));
                this.Dt();
                break;
            }
            case 5: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL, new String[0]));
                this.Dt();
                break;
            }
            case 6: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS, new String[0]));
                this.Dt();
                break;
            }
            case 7: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET, new String[0]));
                this.Dt();
                break;
            }
            case 8: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET, new String[0]));
                this.Dt();
                break;
            }
            case 9: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID, new String[0]));
                this.Dt();
                break;
            }
            case 10: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_ENOUGH_GOLD, new String[0]));
                this.Dt();
                break;
            }
            case 11: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE, new String[0]));
                this.Dt();
                break;
            }
            case 12: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS, new String[0]));
                this.Dt();
                break;
            }
            case 16: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_ALREADY_SET, new String[0]));
                this.Dt();
                break;
            }
            case 17: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE, new String[0]));
                this.Dt();
                break;
            }
            case 15: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL, new String[0]));
                this.Dt();
                break;
            }
            case 13: {
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            default: {
                this.Dv().a(this.Dw(), Boolean.FALSE, "Default");
                this.Dt();
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.caC()) {
            case 11034: {
                dkh.c(5, this.getClass().getName(), "receiveMessage() Message sending error.");
                this.Dv().a(this.Dw(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.Dt();
                break;
            }
            case 27396: {
                this.a((igc)sFMessageBase);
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

