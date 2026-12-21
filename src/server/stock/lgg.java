// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFVector3;

public final class lgg {
    public static tj a(SFVector3 sFVector3, elt elt2, exv exv2, gcu gcu2) {
        ahv ahv2 = null;
        switch (elt2.aEr()) {
            case CLAN: {
                ahv2 = new eip(sFVector3, elt2, gcu2);
                break;
            }
            case CITY: {
                ahv2 = new hej(sFVector3, elt2, gcu2);
                break;
            }
            default: {
                assert (false);
                return null;
            }
        }
        ahv2.setMessageDelegator(exv2);
        ahv2.setGUID(exv2.DT());
        exv2.a(ahv2);
        return ahv2;
    }

    private lgg() {
    }
}

