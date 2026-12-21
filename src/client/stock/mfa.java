// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class mfa
extends niz {
    public mez dnd(int n) {
        SFGUID sFGUID;
        mez mez2 = null;
        switch (n) {
            case 1: {
                mez2 = new mex();
                break;
            }
            case 2: {
                mez2 = new mfd();
                break;
            }
            case 3: {
                mez2 = new mer();
                break;
            }
            case 4: {
                mez2 = new mev();
                break;
            }
            case 5: {
                mez2 = new mfg();
                break;
            }
            case 6: {
                mez2 = new meu();
                break;
            }
            case 7: {
                mez2 = new mes();
                break;
            }
            case 8: {
                mez2 = new mfh();
                break;
            }
            case 9: {
                mez2 = new mfe();
                break;
            }
            case 10: {
                mez2 = new mey();
                break;
            }
            case 11: {
                mez2 = new mff();
                break;
            }
            case 12: {
                mez2 = new mep();
                break;
            }
            case 13: {
                mez2 = new mfc();
                break;
            }
            case 14: {
                mez2 = new met();
                break;
            }
            case 15: {
                mez2 = new mew();
                break;
            }
            case 16: {
                mez2 = new meo();
                break;
            }
            case 17: {
                mez2 = new meq();
                break;
            }
            default: {
                nhv.aav(5, this.getClass().getName(), "createRenderRequest() : Unknown RenderRequestType [" + n + "] !");
                assert (false);
                return null;
            }
        }
        mez2.agm = sFGUID = this.sjb();
        return mez2;
    }
}

