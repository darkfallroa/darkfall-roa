// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fys {
    public flj uT(int n2) {
        flj flj2 = null;
        switch (n2) {
            case 20993: {
                flj2 = new ayb();
                break;
            }
            case 20994: {
                flj2 = new jme();
                break;
            }
            case 20995: {
                flj2 = new jiv();
                break;
            }
            case 20996: {
                flj2 = new jtt();
                break;
            }
            default: {
                dkh.c(5, "SFCompositeMessageFactory", "createCompositeMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return flj2;
    }
}

