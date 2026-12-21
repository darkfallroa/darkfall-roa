// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hbq {
    public hbp cut(int n) {
        hbp hbp2 = null;
        switch (n) {
            case 4353: {
                hbp2 = new hbm();
                break;
            }
            case 4354: {
                hbp2 = new hbn();
                break;
            }
            case 4355: {
                hbp2 = new hbr();
                break;
            }
            case 4356: {
                hbp2 = new hbs();
                break;
            }
            case 4357: {
                hbp2 = new hbt();
                break;
            }
            case 4358: {
                hbp2 = new hbo();
                break;
            }
            default: {
                nhv.aav(5, "SFTimerMessageFactory", "createTimerMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return hbp2;
    }
}

