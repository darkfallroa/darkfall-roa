// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cwi {
    public jad mF(int n2) {
        kgr kgr2 = null;
        switch (n2) {
            case 2305: {
                kgr2 = new hqv();
                break;
            }
            case 2306: {
                kgr2 = new gix();
                break;
            }
            case 2307: {
                kgr2 = new fpt();
                break;
            }
            case 2308: {
                kgr2 = new jdj();
                break;
            }
            case 2309: {
                kgr2 = new dc();
                break;
            }
            case 2310: {
                kgr2 = new gxa();
                break;
            }
            case 2311: {
                kgr2 = new dzt();
                break;
            }
            default: {
                dkh.c(5, "SFTimerRequestFactory", "createTimerRequest() Invalid requesttype provided: " + n2);
            }
        }
        return kgr2;
    }
}

