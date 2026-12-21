// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mjr {
    public mfr dqy(int n) {
        mjq mjq2 = null;
        switch (n) {
            case 2561: {
                mjq2 = new mjt();
                break;
            }
            case 2562: {
                mjq2 = new mju();
                break;
            }
            case 2563: {
                mjq2 = new mjs();
                break;
            }
            case 2564: {
                mjq2 = new mjp();
                break;
            }
            default: {
                nhv.aav(5, "SFParticleRequestFactory", "createParticleRequest() Invalid requesttype provided: " + n);
                assert (false);
                break;
            }
        }
        return mjq2;
    }
}

