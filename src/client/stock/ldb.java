// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ldb
extends lcy {
    public final lgh bblk;

    public static SFSize aaa(kbr kbr2, lda lda2, krj[] krjArray, String[][] stringArray) {
        int n = 0;
        for (int i = 0; i < krjArray.length; ++i) {
            kbp kbp2 = krjArray[i].aztz.bapz;
            int n2 = 0;
            for (int j = 0; j < stringArray.length; ++j) {
                int n3 = kbr2.aaa((kbp)kbp2, (String)stringArray[j][i]).W;
                n2 = Math.max(n2, n3);
            }
            n += (n2 += kbr2.aaa((kbp)kbp2, (String)"W").W);
        }
        return new SFSize(lda2.bblf.btyc.W + n, lda2.bblf.btyc.H);
    }

    public ldb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj[] krjArray, int[] nArray, ndk ndk2) {
        this(kbr2, string, sFPoint, sFSize, lda2, krjArray, nArray, new lgh(krjArray.length), ndk2);
    }

    private ldb(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj[] krjArray, int[] nArray, lgh lgh2, ndk ndk2) {
        super(kbr2, string, sFPoint, sFSize, lda2, krjArray, nArray, (lfz)lgh2, ndk2);
        this.bblk = lgh2;
    }
}

