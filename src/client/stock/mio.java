// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mio
extends mfs {
    nhv ajf = nhv.sgx();

    @Override
    public mfr doa(int n) {
        min min2 = null;
        switch (n) {
            case 1537: {
                min2 = new mij();
                break;
            }
            case 1538: {
                min2 = new mim();
                break;
            }
            case 1540: {
                min2 = new mik();
                break;
            }
            case 1539: {
                min2 = new mip();
                break;
            }
            case 1541: {
                min2 = new miq();
                break;
            }
            default: {
                nhv.aav(4, "SFLightRequestFactory", "createObject() : Cannot create unknown LightRequest: [" + n + "]");
                assert (false) : "Unknown lightrequest. Update factory.";
                break;
            }
        }
        return min2;
    }
}

