// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class bkg
extends epq {
    dkh Ua = dkh.aqz();

    @Override
    public jad aQ(int n2) {
        cld cld2 = null;
        switch (n2) {
            case 257: {
                cld2 = new eep();
                break;
            }
            case 259: {
                cld2 = new gsw();
                break;
            }
            case 260: {
                cld2 = new aba();
                break;
            }
            case 261: {
                cld2 = new ieg();
                break;
            }
            case 262: {
                cld2 = new hrt();
                break;
            }
            case 263: {
                cld2 = new jk();
                break;
            }
            case 258: {
                cld2 = new hgg();
                break;
            }
            case 264: {
                cld2 = new dmu();
                break;
            }
            case 265: {
                cld2 = new jog();
                break;
            }
            default: {
                dkh.c(4, "spenefett.gamelogic.request.request2d.SF2DRequestFactory", "create2DRequest() : Cannot create unknown Unknown Request type [" + n2 + "]");
            }
        }
        return cld2;
    }
}

