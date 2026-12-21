// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFColorRGBA;

public final class smv {
    public static final int cykp = 0;
    public static final int cykq = 6;
    public static final int cykr = 5;
    public static final int cyks = 5;
    private static final int cykt = 10;
    private static final int[][] cyku = new int[16][];

    private smv() {
    }

    public static int fsl(int n) {
        return n >= 1 && n <= 5 ? n : 0;
    }

    public static int fsm(int n) {
        return n >= 1 && n <= 5 ? 10 + n : 0;
    }

    public static boolean ehp(int n) {
        return n > 0 && n < cyku.length && cyku[n] != null;
    }

    public static boolean fsn(int n) {
        return n > 10 && smv.ehp(n);
    }

    public static boolean fso(int n) {
        return n >= 1 && n <= 5;
    }

    public static SFColorRGBA ase(int n, int n2) {
        if (!smv.ehp(n)) {
            return new SFColorRGBA(255, 255, 255, n2);
        }
        int[] nArray = cyku[n];
        return new SFColorRGBA(nArray[0], nArray[1], nArray[2], n2);
    }

    static {
        smv.cyku[1] = new int[]{230, 60, 60};
        smv.cyku[2] = new int[]{60, 120, 255};
        smv.cyku[3] = new int[]{0, 220, 230};
        smv.cyku[4] = new int[]{255, 60, 200};
        smv.cyku[5] = new int[]{150, 80, 255};
        smv.cyku[6] = new int[]{255, 184, 28};
        smv.cyku[11] = new int[]{255, 140, 64};
        smv.cyku[12] = new int[]{77, 148, 255};
        smv.cyku[13] = new int[]{64, 220, 64};
        smv.cyku[14] = new int[]{255, 235, 90};
        smv.cyku[15] = new int[]{206, 122, 255};
    }
}

