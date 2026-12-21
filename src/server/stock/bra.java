// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bra {
    public inu iW(int n2) {
        inu inu2 = null;
        switch (n2) {
            case 9985: {
                inu2 = new fwo();
                break;
            }
            case 9986: {
                inu2 = new hoj();
                break;
            }
            case 9987: {
                inu2 = new egp();
                break;
            }
            case 9988: {
                inu2 = new hxd();
                break;
            }
            case 9989: {
                inu2 = new akt();
                break;
            }
            case 9990: {
                inu2 = new aij();
                break;
            }
            default: {
                dkh.c(5, "SFStorageMessageFactory", "createStorageMessage() Invalid messagetype provided: " + n2);
                return null;
            }
        }
        return inu2;
    }
}

