// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gey {
    public gex cqv(int n) {
        gex gex2 = null;
        switch (n) {
            case 20737: {
                gex2 = new gew();
                break;
            }
            case 20738: {
                gex2 = new gez();
                break;
            }
            case 20739: {
                gex2 = new gfa();
                break;
            }
            default: {
                nhv.aav(5, "SFPaperdollMessageFactory", "createPaperdollMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return gex2;
    }
}

