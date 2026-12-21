// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mpc {
    public mfr dty(int n) {
        mpb mpb2 = null;
        switch (n) {
            case 2305: {
                mpb2 = new moy();
                break;
            }
            case 2306: {
                mpb2 = new moz();
                break;
            }
            case 2307: {
                mpb2 = new mpa();
                break;
            }
            case 2308: {
                mpb2 = new mov();
                break;
            }
            case 2309: {
                mpb2 = new mou();
                break;
            }
            case 2310: {
                mpb2 = new mow();
                break;
            }
            case 2311: {
                mpb2 = new mox();
                break;
            }
            default: {
                nhv.aav(5, "SFTimerRequestFactory", "createTimerRequest() Invalid requesttype provided: " + n);
            }
        }
        return mpb2;
    }
}

