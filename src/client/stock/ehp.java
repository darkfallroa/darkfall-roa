// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gamelogic.framework.webgate.SFWebGateMessages$MessageTypes;
import spenefett.gamelogic.message.SFMessageBase;
import spenefett.util.SFGamelogicInfo;

public class ehp
extends ehi {
    public ehp(ehn ehn2) {
        super(ehn2);
    }

    @Override
    public void eck() {
        Object object;
        int n = this.knv().koa();
        if (n != -1) {
            object = SFGamelogicInfo.sby().dww(n);
            boolean bl = SFGamelogicInfo.sby().adz(n, SFResourceConstants.uca);
            if (object == null || !bl) {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_MISSING_INVALID_ATTRIBUTES, new String[0]));
                this.kjz();
                assert (false);
                return;
            }
        }
        object = (glq)this.MessageDelegator.aap(10267, this.getGUID(), this.knu().abob.kle());
        ((glq)object).clt(1);
        ((glq)object).crs(n);
        ((glq)object).ayb(true);
        this.MessageDelegator.abd((SFMessageBase)object);
    }

    private void aaa(glr glr2) {
        int n = glr2.aftk;
        switch (n) {
            case 1: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_MISSING_REQUIREMENTS, new String[0]));
                break;
            }
            case 2: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_NOT_IN_LIST, new String[0]));
                break;
            }
            case 3: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_WAIT_MORE, new String[0]));
                break;
            }
            case 4: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_ACTIVATION_ACHIEVEMENT_FAILED_OTHER_REASON, new String[0]));
                break;
            }
            case 0: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SUCCESSFULLY_CHANGED_YOUR_ACHIEVEMENT, new String[0]));
                break;
            }
            case 6: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED, new String[0]));
                break;
            }
            case 7: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_DEACTIVATION_ACHIEVEMENT_FAILED, new String[0]));
                break;
            }
            case 5: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_SUCCESSFULLY_DISABLED_YOUR_ACHIEVEMENT, new String[0]));
                break;
            }
            default: {
                this.kka().aab(this.kkb(), Boolean.FALSE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_COULD_NOT_CHANGE_YOUR_ACHIEVEMENT, new String[0]));
            }
        }
        this.kjz();
    }

    @Override
    public void receiveMessage(SFMessageBase sFMessageBase) {
        switch (sFMessageBase.kor()) {
            case 11034: {
                this.kka().aab(this.kkb(), Boolean.TRUE, SFWebGateMessages$MessageTypes.getMessage(SFWebGateMessages$MessageTypes.MESSAGE_OPERATION_UNSUCCESSFULL, new String[0]));
                this.kjz();
                return;
            }
            case 10268: {
                this.aaa((glr)sFMessageBase);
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

