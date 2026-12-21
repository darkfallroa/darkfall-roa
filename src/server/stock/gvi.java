// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class gvi
extends cos {
    public fue xG(int n2) {
        SFGUID sFGUID;
        fue fue2 = null;
        switch (n2) {
            case 1: {
                fue2 = new hwl();
                break;
            }
            case 2: {
                fue2 = new kh();
                break;
            }
            case 9: {
                fue2 = new ewp();
                break;
            }
            case 3: {
                fue2 = new hel();
                break;
            }
            case 4: {
                fue2 = new bqq();
                break;
            }
            case 5: {
                fue2 = new gdi();
                break;
            }
            case 6: {
                fue2 = new dki();
                break;
            }
            case 7: {
                fue2 = new hbt();
                break;
            }
            case 8: {
                fue2 = new gqj();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (fue2 == null) {
            assert (false);
            return null;
        }
        fue2.GUID = sFGUID = this.ais();
        return fue2;
    }
}

