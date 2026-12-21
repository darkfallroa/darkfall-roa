// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hfl {
    public hfk cve(int n) {
        hfk hfk2 = null;
        switch (n) {
            case 10497: {
                hfk2 = new hfj();
                break;
            }
            case 10498: {
                hfk2 = new hfm();
                break;
            }
            case 10499: {
                hfk2 = new hfn();
                break;
            }
            default: {
                nhv.aav(5, "SFWebMessageFactory", "createUpdateMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return hfk2;
    }
}

