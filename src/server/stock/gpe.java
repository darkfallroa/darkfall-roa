// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class gpe {
    public kmw wV(int n2) {
        kmw kmw2 = null;
        switch (n2) {
            case 14593: {
                kmw2 = new ink();
                break;
            }
            case 14594: {
                kmw2 = new lfx();
                break;
            }
            default: {
                dkh.c(5, "SFMountMessageFactory", "createMountMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return kmw2;
    }
}

