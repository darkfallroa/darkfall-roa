// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class abs
extends niz {
    public abr aad(int n) {
        SFGUID sFGUID;
        abr abr2 = null;
        switch (n) {
            case 1: {
                abr2 = new abp();
                break;
            }
            case 2: {
                abr2 = new abk();
                break;
            }
            case 9: {
                abr2 = new abj();
                break;
            }
            case 3: {
                abr2 = new abl();
                break;
            }
            case 4: {
                abr2 = new abm();
                break;
            }
            case 5: {
                abr2 = new abn();
                break;
            }
            case 6: {
                abr2 = new abo();
                break;
            }
            case 7: {
                abr2 = new abq();
                break;
            }
            case 8: {
                abr2 = new abu();
                break;
            }
            default: {
                assert (false);
                break;
            }
        }
        if (abr2 == null) {
            assert (false);
            return null;
        }
        abr2.GUID = sFGUID = this.sjb();
        return abr2;
    }
}

