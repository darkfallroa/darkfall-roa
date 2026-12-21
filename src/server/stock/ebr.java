// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ebr {
    public cwg pP(int n2) {
        cwg cwg2 = null;
        switch (n2) {
            case 12289: {
                cwg2 = new baj();
                break;
            }
            case 12290: {
                cwg2 = new csd();
                break;
            }
            case 12291: {
                cwg2 = new ghz();
                break;
            }
            case 12292: {
                cwg2 = new kz();
                break;
            }
            case 12293: {
                cwg2 = new hki();
                break;
            }
            case 12294: {
                cwg2 = new kae();
                break;
            }
            default: {
                dkh.c(5, "SFObserverMessageFactory", "createObserverMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return cwg2;
    }
}

