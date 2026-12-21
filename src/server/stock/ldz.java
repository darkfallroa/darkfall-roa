// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ldz {
    public hnb IV(int n2) {
        hnb hnb2 = null;
        switch (n2) {
            case 3841: {
                hnb2 = new lxd();
                break;
            }
            case 3842: {
                hnb2 = new hao();
                break;
            }
            case 3843: {
                hnb2 = new lgw();
                break;
            }
            case 3844: {
                hnb2 = new ilf();
                break;
            }
            case 3845: {
                hnb2 = new due();
                break;
            }
            default: {
                dkh.c(5, "SFLevelMessageFactory", "createLevelMessage() Invalid messagetype provided " + n2);
                return null;
            }
        }
        return hnb2;
    }
}

