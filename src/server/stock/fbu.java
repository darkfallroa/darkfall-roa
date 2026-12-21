// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fbu {
    public crl sr(int n2) {
        crl crl2 = null;
        switch (n2) {
            case 13569: {
                crl2 = new eyv();
                break;
            }
            case 13570: {
                crl2 = new cel();
                break;
            }
            default: {
                dkh.c(5, "SFPermissionMessageFactory", "createPermissionMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return crl2;
    }
}

