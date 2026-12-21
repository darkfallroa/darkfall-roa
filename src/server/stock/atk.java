// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class atk {
    private dkh Ua = dkh.aqz();

    public cgd fP(int n2) {
        cgd cgd2 = null;
        switch (n2) {
            case 3585: {
                cgd2 = new iqj();
                break;
            }
            case 3586: {
                cgd2 = new ioa();
                break;
            }
            case 3587: {
                cgd2 = new ot();
                break;
            }
            case 3588: {
                cgd2 = new inq();
                break;
            }
            case 3589: {
                cgd2 = new li();
                break;
            }
            case 3590: {
                cgd2 = new gwb();
                break;
            }
            case 3591: {
                cgd2 = new lbw();
                break;
            }
            case 3592: {
                cgd2 = new gph();
                break;
            }
            default: {
                dkh.c(5, "SFShaderRequestFactory", "createShaderRequest() Unknown RequestType provided: " + n2);
            }
        }
        return cgd2;
    }
}

