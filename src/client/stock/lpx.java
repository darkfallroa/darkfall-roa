// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lpx
extends niz {
    public lpw dky(int n) {
        lpw lpw2 = null;
        switch (n) {
            case 5: {
                lpw2 = new lpr();
                break;
            }
            case 4: {
                lpw2 = new lps();
                break;
            }
            case 6: {
                lpw2 = new lpt();
                break;
            }
            case 3: {
                lpw2 = new lpv();
                break;
            }
            case 2: {
                lpw2 = new lpz();
                break;
            }
            case 1: {
                lpw2 = new lqa();
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "createInputRequest() : Unknown InputRequestType [" + n + "] !");
                assert (false);
                return null;
            }
        }
        SFGUID sFGUID = this.sjb();
        lpw2.bjv(sFGUID);
        return lpw2;
    }
}

