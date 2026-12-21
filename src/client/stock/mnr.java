// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mnr {
    private nhv ajf = nhv.sgx();

    public mnq dtr(int n) {
        mnq mnq2 = null;
        switch (n) {
            case 3585: {
                mnq2 = new mnk();
                break;
            }
            case 3586: {
                mnq2 = new mno();
                break;
            }
            case 3587: {
                mnq2 = new mnm();
                break;
            }
            case 3588: {
                mnq2 = new mnl();
                break;
            }
            case 3589: {
                mnq2 = new mnj();
                break;
            }
            case 3590: {
                mnq2 = new mni();
                break;
            }
            case 3591: {
                mnq2 = new mnn();
                break;
            }
            case 3592: {
                mnq2 = new mnp();
                break;
            }
            default: {
                nhv.aav(5, "SFShaderRequestFactory", "createShaderRequest() Unknown RequestType provided: " + n);
            }
        }
        return mnq2;
    }
}

