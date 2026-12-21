// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gsg {
    public gsf ctl(int n) {
        gsf gsf2 = null;
        switch (n) {
            case 13057: {
                gsf2 = new gsk();
                break;
            }
            case 13058: {
                gsf2 = new gsm();
                break;
            }
            case 13059: {
                gsf2 = new gse();
                break;
            }
            case 13060: {
                gsf2 = new gsi();
                break;
            }
            case 13061: {
                gsf2 = new gsj();
                break;
            }
            case 13062: {
                gsf2 = new gsl();
                break;
            }
            case 13063: {
                gsf2 = new gsd();
                break;
            }
            case 13064: {
                gsf2 = new gsh();
                break;
            }
            default: {
                nhv.aav(5, "SFSpecialEffectMessageFactory", "createSpecialEffectMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gsf2;
    }
}

