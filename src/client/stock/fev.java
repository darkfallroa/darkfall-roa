// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fev {
    public feu cmd(int n) {
        feu feu2 = null;
        switch (n) {
            case 20993: {
                feu2 = new fes();
                break;
            }
            case 20994: {
                feu2 = new fet();
                break;
            }
            case 20995: {
                feu2 = new few();
                break;
            }
            case 20996: {
                feu2 = new fex();
                break;
            }
            default: {
                nhv.aav(5, "SFCompositeMessageFactory", "createCompositeMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return feu2;
    }
}

