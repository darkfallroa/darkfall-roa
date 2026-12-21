// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fmk {
    public fmj coh(int n) {
        fmj fmj2 = null;
        switch (n) {
            case 16897: {
                fmj2 = new fmg();
                break;
            }
            case 16898: {
                fmj2 = new fmh();
                break;
            }
            case 16899: {
                fmj2 = new fmi();
                break;
            }
            case 16900: {
                fmj2 = new fmn();
                break;
            }
            case 16901: {
                fmj2 = new fml();
                break;
            }
            case 16902: {
                fmj2 = new fmm();
                break;
            }
            default: {
                nhv.aav(5, "SFExternalObjectMessageFactory", "createExternalObjectMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fmj2;
    }
}

