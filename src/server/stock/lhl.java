// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lhl {
    public fpu KG(int n2) {
        fpu fpu2 = null;
        switch (n2) {
            case 16897: {
                fpu2 = new aiu();
                break;
            }
            case 16898: {
                fpu2 = new lj();
                break;
            }
            case 16899: {
                fpu2 = new jvz();
                break;
            }
            case 16900: {
                fpu2 = new zm();
                break;
            }
            default: {
                dkh.c(5, "SFExternalObjectMessageFactory", "createExternalObjectMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return fpu2;
    }
}

