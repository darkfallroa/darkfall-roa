// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class hqg {
    public bcy Ae(int n2) {
        bcy bcy2 = null;
        switch (n2) {
            case 20737: {
                bcy2 = new jyo();
                break;
            }
            case 20738: {
                bcy2 = new hwk();
                break;
            }
            case 20739: {
                bcy2 = new eje();
                break;
            }
            default: {
                dkh.c(5, "SFPaperdollMessageFactory", "createPaperdollMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return bcy2;
    }
}

