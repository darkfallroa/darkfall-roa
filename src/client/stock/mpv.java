// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mpv {
    public mpu duh(int n) {
        mpu mpu2 = null;
        switch (n) {
            case 1: {
                mpu2 = new mpd();
                break;
            }
            case 3: {
                mpu2 = new mpj();
                break;
            }
            case 4: {
                mpu2 = new mpl();
                break;
            }
            case 5: {
                mpu2 = new mpm();
                break;
            }
            case 6: {
                mpu2 = new mpk();
                break;
            }
            case 7: {
                mpu2 = new mpz();
                break;
            }
            case 8: {
                mpu2 = new mpt();
                break;
            }
            case 10: {
                mpu2 = new mpe();
                break;
            }
            case 11: {
                mpu2 = new mpy();
                break;
            }
            case 12: {
                mpu2 = new mps();
                break;
            }
            case 13: {
                mpu2 = new mpq();
                break;
            }
            case 14: {
                mpu2 = new mpf();
                break;
            }
            case 15: {
                mpu2 = new mpi();
                break;
            }
            case 16: {
                mpu2 = new mph();
                break;
            }
            case 17: {
                mpu2 = new mpp();
                break;
            }
            case 20: {
                mpu2 = new mqc();
                break;
            }
            case 21: {
                mpu2 = new mpr();
                break;
            }
            case 22: {
                mpu2 = new mpg();
                break;
            }
            case 23: {
                mpu2 = new mpn();
                break;
            }
            case 24: {
                mpu2 = new mpx();
                break;
            }
            case 25: {
                mpu2 = new mqa();
                break;
            }
            case 26: {
                mpu2 = new mqb();
                break;
            }
            case 27: {
                mpu2 = new mpo();
                break;
            }
            default: {
                nhv.aav(5, "SFResourceRequestFactory", "createResourceRequest() Unknown ResourceRequest type provided: " + n);
            }
        }
        return mpu2;
    }
}

