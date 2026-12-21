// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ui {
    public jad ce(int n2) {
        lfg lfg2 = null;
        switch (n2) {
            case 2561: {
                lfg2 = new ces();
                break;
            }
            case 2562: {
                lfg2 = new nf();
                break;
            }
            case 2563: {
                lfg2 = new euu();
                break;
            }
            case 2564: {
                lfg2 = new izd();
                break;
            }
            default: {
                dkh.c(5, "SFParticleRequestFactory", "createParticleRequest() Invalid requesttype provided: " + n2);
                assert (false);
                break;
            }
        }
        return lfg2;
    }
}

