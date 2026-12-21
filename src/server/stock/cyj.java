// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cyj {
    public cut mT(int n2) {
        cut cut2 = null;
        switch (n2) {
            case 10754: {
                cut2 = new dlo();
                break;
            }
            case 10753: {
                cut2 = new hmp();
                break;
            }
            case 10755: {
                cut2 = new cds();
                break;
            }
            case 10756: {
                cut2 = new low();
                break;
            }
            case 10757: {
                cut2 = new cn();
                break;
            }
            case 10758: {
                cut2 = new xl();
                break;
            }
            case 10759: {
                cut2 = new bqi();
                break;
            }
            case 10760: {
                cut2 = new nv();
                break;
            }
            default: {
                dkh.c(5, "SFAttributeMessageFactory", "createAttributeMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return cut2;
    }
}

