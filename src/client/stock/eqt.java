// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class eqt {
    public eqs cjf(int n) {
        eqs eqs2 = null;
        switch (n) {
            case 2049: {
                eqs2 = new equ();
                break;
            }
            case 2050: {
                eqs2 = new eqv();
                break;
            }
            case 2051: {
                eqs2 = new eqq();
                break;
            }
            case 2052: {
                eqs2 = new eqr();
                break;
            }
            default: {
                nhv.aav(5, "SFCameraMessageFactory", "createCameraMessage() Invalid messagetype provided: " + n);
                return null;
            }
        }
        return eqs2;
    }
}

