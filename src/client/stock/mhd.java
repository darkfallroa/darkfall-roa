// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class mhd {
    public mhc dpj(int n) {
        mhc mhc2 = null;
        switch (n) {
            case 2049: {
                mhc2 = new mhb();
                break;
            }
            case 2050: {
                mhc2 = new mgz();
                break;
            }
            case 2051: {
                mhc2 = new mgy();
                break;
            }
            case 2052: {
                mhc2 = new mhi();
                break;
            }
            case 2056: {
                mhc2 = new mhe();
                break;
            }
            case 2053: {
                mhc2 = new mgw();
                break;
            }
            case 2054: {
                mhc2 = new mha();
                break;
            }
            case 2055: {
                mhc2 = new mhf();
                break;
            }
            case 2057: {
                mhc2 = new mgx();
                break;
            }
            case 2058: {
                mhc2 = new mhg();
                break;
            }
            case 2059: {
                mhc2 = new mhh();
                break;
            }
            default: {
                nhv.aav(5, "SFCameraRequestFactory", "createCameraRequest() Unknown CameraRequestType: " + n);
                assert (false);
                break;
            }
        }
        return mhc2;
    }
}

