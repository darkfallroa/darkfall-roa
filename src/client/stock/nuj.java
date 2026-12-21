// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class nuj
extends niz {
    public nui ebm(int n) {
        nui nui2 = null;
        switch (n) {
            case 2: {
                nui2 = new nug();
                break;
            }
            case 1: {
                nui2 = new nuh();
                break;
            }
            case 4: {
                nui2 = new num();
                break;
            }
            case 3: {
                nui2 = new nun();
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        SFGUID sFGUID = this.sjb();
        nui2.bjv(sFGUID);
        return nui2;
    }
}

