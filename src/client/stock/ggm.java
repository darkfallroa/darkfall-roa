// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ggm {
    public ggl crd(int n) {
        ggl ggl2 = null;
        switch (n) {
            case 19731: {
                ggl2 = new gfk();
                break;
            }
            case 19732: {
                ggl2 = new gfl();
                break;
            }
            case 19733: {
                ggl2 = new gge();
                break;
            }
            case 19734: {
                ggl2 = new ggf();
                break;
            }
            case 19735: {
                ggl2 = new ggc();
                break;
            }
            case 19736: {
                ggl2 = new ggd();
                break;
            }
            default: {
                assert (false) : "Unknown Party Class Type Message [" + n + "]";
                break;
            }
        }
        return ggl2;
    }
}

