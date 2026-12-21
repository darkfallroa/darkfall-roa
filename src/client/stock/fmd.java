// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fmd {
    public fmc cog(int n) {
        fmc fmc2 = null;
        switch (n) {
            case 12545: {
                fmc2 = new fmb();
                break;
            }
            case 12546: {
                fmc2 = new fma();
                break;
            }
            case 12547: {
                fmc2 = new fmf();
                break;
            }
            case 12548: {
                fmc2 = new fme();
                break;
            }
            case 12549: {
                fmc2 = new fly();
                break;
            }
            case 12550: {
                fmc2 = new flz();
                break;
            }
            default: {
                nhv.aav(5, "SFEventMessageFactory", "createEventMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return fmc2;
    }
}

