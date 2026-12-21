// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class bgi
extends cos {
    public erq hA(int n2) {
        erq erq2 = null;
        switch (n2) {
            case 5: {
                erq2 = new eev();
                break;
            }
            case 4: {
                erq2 = new jtw();
                break;
            }
            case 6: {
                erq2 = new fyk();
                break;
            }
            case 3: {
                erq2 = new gge();
                break;
            }
            case 2: {
                erq2 = new kbl();
                break;
            }
            case 1: {
                erq2 = new gqf();
                break;
            }
            default: {
                dkh.c(5, this.getClass().getName(), "createInputRequest() : Unknown InputRequestType [" + n2 + "] !");
                assert (false);
                return null;
            }
        }
        SFGUID sFGUID = this.ais();
        erq2.cv(sFGUID);
        return erq2;
    }
}

