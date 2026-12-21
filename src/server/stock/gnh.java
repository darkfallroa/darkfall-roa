// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gnh {
    public ckl wJ(int n2) {
        ckl ckl2 = null;
        switch (n2) {
            case 8449: {
                ckl2 = new khv();
                break;
            }
            case 8450: {
                ckl2 = new gco();
                break;
            }
            case 8451: {
                ckl2 = new jnx();
                break;
            }
            case 8452: {
                ckl2 = new jqs();
                break;
            }
            default: {
                dkh.c(5, "SFGunMessageFactory", "createGunMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return ckl2;
    }
}

