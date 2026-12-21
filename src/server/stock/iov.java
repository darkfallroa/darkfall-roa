// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class iov {
    public iwc DF(int n2) {
        iwc iwc2 = null;
        switch (n2) {
            case 8193: {
                iwc2 = new ebv();
                break;
            }
            case 8194: {
                iwc2 = new cik();
                break;
            }
            case 8195: {
                iwc2 = new cqa();
                break;
            }
            case 8196: {
                iwc2 = new bii();
                break;
            }
            case 8197: {
                iwc2 = new jbs();
                break;
            }
            case 8198: {
                iwc2 = new jvc();
                break;
            }
            default: {
                dkh.c(5, "SFWiretapMessageFactory", "createWiretapMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return iwc2;
    }
}

