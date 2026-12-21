// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class nfn {
    public static final int bsyv = 0;
    public static final int bsyw = -1;
    public static final int bsyx = -2;
    public static final int bsyy = -3;
    public static final int bsyz = -4;
    public static final int bsza = -5;
    public static final int bszb = -6;
    public static final int bszc = 1;
    public static final int bszd = 3;
    public static final int bsze = -100;
    public static final int bszf = -101;
    public static final int bszg = -102;
    public static final int bszh = -103;
    public static final int bszi = -104;
    public static final int bszj = -105;
    public static final int bszk = -106;
    public static final int bszl = -107;
    public static final int bszm = -108;

    private nfn() {
    }

    public static String dww(int n) {
        switch (n) {
            case 0: {
                return "SF_OK";
            }
            case -1: {
                return "SF_ERROR";
            }
            case -2: {
                return "SF_BAD_INPUT_VALUES";
            }
            case -3: {
                return "SF_NOT_SUPPORTED";
            }
            case -4: {
                return "SF_NOT_ENOUGH_INFORMATION";
            }
            case -5: {
                return "SF_NOT_FOUND";
            }
            case -6: {
                return "SF_WRONG_OBJECT_TYPE";
            }
            case 1: {
                return "SF_NOTHING_TO_DO";
            }
            case 3: {
                return "SF_NODE_NOT_RESPONSIBLE";
            }
            case -100: {
                return "SF_DX_DEVICE_LOST";
            }
            case -101: {
                return "SF_DX_DEVICE_NOT_RESET";
            }
            case -102: {
                return "SF_DX_INTERNAL_DRIVER_ERROR";
            }
            case -103: {
                return "SF_DX_OUT_OF_VIDEO_MEMORY";
            }
            case -104: {
                return "SF_DX_DEVICE_REMOVED";
            }
            case -105: {
                return "SF_DX_GENERIC_ERROR";
            }
            case -106: {
                return "SF_DX_DRIVER_INVALID_CALL";
            }
            case -107: {
                return "SF_DX_DEVICE_HUNG";
            }
            case -108: {
                return "SF_DX_INVALID_DEVICE";
            }
        }
        return "unknown(" + n + ")";
    }
}

