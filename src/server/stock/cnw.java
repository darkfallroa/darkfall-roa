// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class cnw {
    public static final int dQA = 0;
    public static final int dQB = -1;
    public static final int dQC = -2;
    public static final int dQD = -3;
    public static final int dQE = -4;
    public static final int dQF = -5;
    public static final int dQG = -6;
    public static final int dQH = 1;
    public static final int dQI = 3;
    public static final int dQJ = -100;
    public static final int dQK = -101;
    public static final int dQL = -102;
    public static final int dQM = -103;
    public static final int dQN = -104;
    public static final int dQO = -105;
    public static final int dQP = -106;
    public static final int dQQ = -107;
    public static final int dQR = -108;

    private cnw() {
    }

    public static String getName(int n2) {
        switch (n2) {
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
        return "unknown(" + n2 + ")";
    }
}

