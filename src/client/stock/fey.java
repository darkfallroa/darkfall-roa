// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class fey {
    public SFMessageBase chs(int n) {
        SFMessageBase sFMessageBase;
        switch (n) {
            case 18177: {
                sFMessageBase = new ffa();
                break;
            }
            case 18178: {
                sFMessageBase = new fez();
                break;
            }
            case 18179: {
                sFMessageBase = new ffc();
                break;
            }
            case 18180: {
                sFMessageBase = new ffd();
                break;
            }
            case 18181: {
                sFMessageBase = new ffe();
                break;
            }
            case 18182: {
                sFMessageBase = new ffb();
                break;
            }
            default: {
                nhv.aav(5, "SFConfirmationMessageFactory", "createMessage() Invalid confirmationmessage requested: " + n);
                return null;
            }
        }
        assert (sFMessageBase.kov() == 18176);
        assert (sFMessageBase.kor() == n);
        return sFMessageBase;
    }
}

