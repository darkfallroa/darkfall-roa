// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eob {
    public eoa cip(int n) {
        eoa eoa2 = null;
        switch (n) {
            case 10754: {
                eoa2 = new enz();
                break;
            }
            case 10753: {
                eoa2 = new eny();
                break;
            }
            case 10755: {
                eoa2 = new eoc();
                break;
            }
            case 10756: {
                eoa2 = new eod();
                break;
            }
            case 10757: {
                eoa2 = new eof();
                break;
            }
            case 10758: {
                eoa2 = new eoe();
                break;
            }
            case 10759: {
                eoa2 = new eog();
                break;
            }
            case 10760: {
                eoa2 = new eoh();
                break;
            }
            default: {
                nhv.aav(5, "SFAttributeMessageFactory", "createAttributeMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return eoa2;
    }
}

