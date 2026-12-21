// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fhv {
    public fhu cng(int n) {
        fhu fhu2 = null;
        switch (n) {
            case 5121: {
                fhu2 = new fhs();
                break;
            }
            case 5122: {
                fhu2 = new fht();
                break;
            }
            case 5123: {
                fhu2 = new fhr();
                break;
            }
            default: {
                nhv.aav(5, "SFControllerMessageFactory", "createControllerMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fhu2;
    }
}

