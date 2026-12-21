// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class dfl
extends cos {
    public gsv nF(int n2) {
        gsv gsv2 = null;
        switch (n2) {
            case 2: {
                gsv2 = new crr();
                break;
            }
            case 1: {
                gsv2 = new gns();
                break;
            }
            case 4: {
                gsv2 = new aya();
                break;
            }
            case 3: {
                gsv2 = new ldj();
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        SFGUID sFGUID = this.ais();
        gsv2.cv(sFGUID);
        return gsv2;
    }
}

