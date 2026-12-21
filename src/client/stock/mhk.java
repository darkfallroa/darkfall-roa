// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mhk {
    public mfr dpm(int n) {
        mhj mhj2 = null;
        switch (n) {
            case 2818: {
                mhj2 = new mhp();
                break;
            }
            case 2819: {
                mhj2 = new mhu();
                break;
            }
            case 2820: {
                mhj2 = new mht();
                break;
            }
            case 2821: {
                mhj2 = new mhl();
                break;
            }
            case 2822: {
                mhj2 = new mhn();
                break;
            }
            case 2823: {
                mhj2 = new mhq();
                break;
            }
            case 2824: {
                mhj2 = new mhr();
                break;
            }
            case 2825: {
                mhj2 = new mhm();
                break;
            }
            case 2826: {
                mhj2 = new mhv();
                break;
            }
            case 2827: {
                mhj2 = new mho();
                break;
            }
            default: {
                nhv.aav(5, "SFContainmentRequestFactory", "createContainmentRequest() Invalid requesttype provided: " + n);
                return null;
            }
        }
        return mhj2;
    }
}

