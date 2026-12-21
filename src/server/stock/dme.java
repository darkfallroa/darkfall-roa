// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class dme {
    public lgt om(int n2) {
        lgt lgt2 = null;
        switch (n2) {
            case 5121: {
                lgt2 = new fpr();
                break;
            }
            case 5122: {
                lgt2 = new bte();
                break;
            }
            case 5123: {
                lgt2 = new bpz();
                break;
            }
            default: {
                dkh.c(5, "SFControllerMessageFactory", "createControllerMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return lgt2;
    }
}

