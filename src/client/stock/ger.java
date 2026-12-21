// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ger {
    public geq cqu(int n) {
        geq geq2 = null;
        switch (n) {
            case 12289: {
                geq2 = new geo();
                break;
            }
            case 12290: {
                geq2 = new geu();
                break;
            }
            case 12291: {
                geq2 = new ges();
                break;
            }
            case 12292: {
                geq2 = new gep();
                break;
            }
            case 12293: {
                geq2 = new gev();
                break;
            }
            case 12294: {
                geq2 = new get();
                break;
            }
            default: {
                nhv.aav(5, "SFObserverMessageFactory", "createObserverMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return geq2;
    }
}

