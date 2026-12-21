// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;

public class ejo
extends ehi {
    public ejo(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        int n = this.knv().kkn();
        switch (n) {
            case 1: {
                gjx gjx2 = (gjx)this.MessageDelegator.aap(27395, this.getGUID(), this.knu().abob.kle());
                gjx2.acom = true;
                gjx2.aft = n;
                this.MessageDelegator.abd(gjx2);
                break;
            }
            case 3: {
                gjx gjx3 = (gjx)this.MessageDelegator.aap(27395, this.getGUID(), this.knu().abob.kle());
                gjx3.acom = true;
                gjx3.aft = n;
                gjx3.MeditationPoints = this.knv().fje();
                this.MessageDelegator.abd(gjx3);
                break;
            }
            case 2: {
                gjx gjx4 = (gjx)this.MessageDelegator.aap(27395, this.getGUID(), this.knu().abob.kle());
                gjx4.acom = true;
                gjx4.aft = n;
                gjx4.eaz = this.knv().kkg();
                gjx4.ajgb = this.knv().kkh();
                gjx4.nxt = this.knv().kki();
                this.MessageDelegator.abd(gjx4);
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
            }
        }
    }

    private void aac(gjy gjy2) {
        int n = gjy2.agn;
        switch (n) {
            case 0: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SYSTEM_DISABLED, new String[0]));
                this.kjz();
                break;
            }
            case 1: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SYSTEM_IS_NOT_READY, new String[0]));
                this.kjz();
                break;
            }
            case 2: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_IS_NOT_VALID, new String[0]));
                this.kjz();
                break;
            }
            case 3: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_IS_NOT_A_MEDITATION_SKILL, new String[0]));
                this.kjz();
                break;
            }
            case 4: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_PLAYER_DOES_NOT_HAVE_THE_SKILL, new String[0]));
                this.kjz();
                break;
            }
            case 5: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_HAS_MAXIMUM_LEVEL, new String[0]));
                this.kjz();
                break;
            }
            case 6: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_ENOUGH_MEDITATION_POINTS, new String[0]));
                this.kjz();
                break;
            }
            case 7: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_OFFLINE_STATE_ALREADY_SET, new String[0]));
                this.kjz();
                break;
            }
            case 8: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_CONTINUE_SKILLING_STATE_ALREADY_SET, new String[0]));
                this.kjz();
                break;
            }
            case 9: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_MEDITATION_POINTS_INVALID, new String[0]));
                this.kjz();
                break;
            }
            case 10: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_ENOUGH_GOLD, new String[0]));
                this.kjz();
                break;
            }
            case 11: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE, new String[0]));
                this.kjz();
                break;
            }
            case 12: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_TRIAL_ACOUNT_DOES_NOT_HAVE_ACCESS, new String[0]));
                this.kjz();
                break;
            }
            case 16: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SKILL_ALREADY_SET, new String[0]));
                this.kjz();
                break;
            }
            case 17: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_NOT_CORRECT_PLAYER_GAME_STATE, new String[0]));
                this.kjz();
                break;
            }
            case 15: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_IS_NOT_AN_ACTIVE_SKILL, new String[0]));
                this.kjz();
                break;
            }
            case 13: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_SUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 18: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MEDITATION_POINTS_CAPPED_FOR_TRIAL, new String[0]));
                this.kjz();
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, "Default");
                this.kjz();
            }
        }
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                nhv.aav(5, this.getClass().getName(), "receiveMessage() Message sending error.");
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                break;
            }
            case 27396: {
                this.aac((gjy)sFMessageBase);
                break;
            }
            default: {
                super.receiveMessage(sFMessageBase);
            }
        }
    }

    @Override
    protected void kiy() {
        this.MessageDelegator.aoi(this.getGUID());
    }
}

