// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashMap;
import java.util.Map;
import spenefett.util.SFGUID;

final class qby {
    final int[] cdle;
    final int[] cdlf;
    final byte[] cdqd;
    final int[] cdlg;
    final SFGUID[] cdlh;
    final int[] cdli;
    final Map cdlj;
    final Map cjpc;
    final int[] cjpd;
    final int[][] cjpe;
    final float[][] cjpf;
    final Map cpkn;

    qby(int[] nArray, int[] nArray2, byte[] byArray, int[] nArray3, SFGUID[] sFGUIDArray, int[] nArray4, Map map2, Map map3, int[] nArray5, int[][] nArray6, float[][] fArray, Map map4) {
        this.cpkn = map4;
        this.cdle = nArray;
        this.cdlf = nArray2;
        this.cdqd = byArray;
        this.cdlg = nArray3;
        this.cdlh = sFGUIDArray;
        this.cdli = nArray4;
        this.cdlj = map2;
        this.cjpc = map3;
        this.cjpd = nArray5;
        this.cjpe = nArray6;
        this.cjpf = fArray;
    }

    static qby upg() {
        return new qby(new int[0], new int[0], null, new int[0], new SFGUID[0], new int[0], new HashMap(), new HashMap(), new int[0], new int[0][], new float[0][], new HashMap());
    }
}

