// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ggy {
    public ggx crf(int n) {
        ggx ggx2 = null;
        switch (n) {
            case 13569: {
                ggx2 = new ggz();
                break;
            }
            case 13570: {
                ggx2 = new gha();
                break;
            }
            default: {
                nhv.aav(5, "SFPermissionMessageFactory", "createPermissionMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return ggx2;
    }
}

