// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fzc {
    public fzb cpv(int n) {
        fzb fzb2 = null;
        switch (n) {
            case 16385: {
                fzb2 = new fza();
                break;
            }
            case 16386: {
                fzb2 = new fzd();
                break;
            }
            default: {
                nhv.aav(5, "SFListenerMessageFactory", "createListenerMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fzb2;
    }
}

