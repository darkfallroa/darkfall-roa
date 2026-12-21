// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gue {
    public lvj xx(int n2) {
        lvj lvj2 = null;
        switch (n2) {
            case 3073: {
                lvj2 = new fja();
                break;
            }
            case 3074: {
                lvj2 = new hrl();
                break;
            }
            case 3075: {
                lvj2 = new mbr();
                break;
            }
            case 3076: {
                lvj2 = new mcf();
                break;
            }
            case 3077: {
                lvj2 = new mcc();
                break;
            }
            case 3078: {
                lvj2 = new mbt();
                break;
            }
            case 3079: {
                lvj2 = new mbp();
                break;
            }
            case 3080: {
                lvj2 = new mcb();
                break;
            }
            case 3081: {
                lvj2 = new afw();
                break;
            }
            default: {
                dkh.c(5, "SFBoatMessageFactory", "createBoatMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return lvj2;
    }
}

