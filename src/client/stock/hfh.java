// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hfh {
    public hfg cvc(int n) {
        hfg hfg2 = null;
        switch (n) {
            case 33793: {
                hfg2 = new hff();
                break;
            }
            case 33794: {
                hfg2 = new hfe();
                break;
            }
            case 33795: {
                hfg2 = new hfi();
                break;
            }
            default: {
                nhv.aav(5, "SFVoiceMessageFactory", "createVoiceMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return hfg2;
    }
}

