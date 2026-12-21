// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mls
extends mfs {
    nhv ajf = nhv.sgx();

    @Override
    public mfr doa(int n) {
        mlr mlr2 = null;
        switch (n) {
            case 257: {
                mlr2 = new mlw();
                break;
            }
            case 259: {
                mlr2 = new mlv();
                break;
            }
            case 260: {
                mlr2 = new mlp();
                break;
            }
            case 261: {
                mlr2 = new mlo();
                break;
            }
            case 262: {
                mlr2 = new mlu();
                break;
            }
            case 263: {
                mlr2 = new mln();
                break;
            }
            case 258: {
                mlr2 = new mlt();
                break;
            }
            case 264: {
                mlr2 = new mlq();
                break;
            }
            case 265: {
                mlr2 = new mlx();
                break;
            }
            default: {
                nhv.aav(4, "spenefett.gamelogic.request.request2d.SF2DRequestFactory", "create2DRequest() : Cannot create unknown Unknown Request type [" + n + "]");
            }
        }
        return mlr2;
    }
}

