// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gso {
    public gsn ctn(int n) {
        gsp gsp2 = null;
        switch (n) {
            case 21249: {
                gsp2 = new gsp();
                break;
            }
            default: {
                nhv.aav(5, "SFStateObjectMessageFactory", "createStateObjectMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gsp2;
    }
}

