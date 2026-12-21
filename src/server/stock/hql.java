// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.SFMessageBase;

public class hql {
    public SFMessageBase bV(int n2) {
        SFMessageBase sFMessageBase;
        switch (n2) {
            case 18177: {
                sFMessageBase = new bic();
                break;
            }
            case 18178: {
                sFMessageBase = new ech();
                break;
            }
            case 18179: {
                sFMessageBase = new giv();
                break;
            }
            case 18180: {
                sFMessageBase = new hzt();
                break;
            }
            case 18181: {
                sFMessageBase = new cee();
                break;
            }
            case 18182: {
                sFMessageBase = new dvw();
                break;
            }
            default: {
                dkh.c(5, "SFConfirmationMessageFactory", "createMessage() Invalid confirmationmessage requested: " + n2);
                return null;
            }
        }
        assert (sFMessageBase.caF() == 18176);
        assert (sFMessageBase.caC() == n2);
        return sFMessageBase;
    }
}

