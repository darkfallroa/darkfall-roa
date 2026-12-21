// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gua {
    public gtz cty(int n) {
        gtz gtz2 = null;
        switch (n) {
            case 9985: {
                gtz2 = new gug();
                break;
            }
            case 9986: {
                gtz2 = new gue();
                break;
            }
            case 9987: {
                gtz2 = new guf();
                break;
            }
            case 9988: {
                gtz2 = new guc();
                break;
            }
            case 9989: {
                gtz2 = new gud();
                break;
            }
            case 9990: {
                gtz2 = new gub();
                break;
            }
            default: {
                nhv.aav(5, "SFStorageMessageFactory", "createStorageMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gtz2;
    }
}

