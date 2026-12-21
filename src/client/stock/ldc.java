// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class ldc
extends lcy {
    public final lgi bbll;

    public static SFSize aaa(kbr kbr2, lda lda2, krj krj2, String[] stringArray) {
        kbp kbp2 = krj2.aztz.bapz;
        int n = 0;
        for (int i = 0; i < stringArray.length; ++i) {
            int n2 = kbr2.aaa((kbp)kbp2, (String)stringArray[i]).W;
            n = Math.max(n, n2);
        }
        return new SFSize(lda2.bblf.btyc.W + (n += lda2.bblf.btyc.W), lda2.bblf.btyc.H);
    }

    public ldc(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj krj2, int n, ndk ndk2) {
        this(kbr2, string, sFPoint, sFSize, lda2, krj2, n, new lgi(), ndk2);
    }

    private ldc(kbr kbr2, String string, SFPoint sFPoint, SFSize sFSize, lda lda2, krj krj2, int n, lgi lgi2, ndk ndk2) {
        super(kbr2, string, sFPoint, sFSize, lda2, new krj[]{krj2}, new int[]{n}, (lfz)lgi2, ndk2);
        this.bbll = lgi2;
    }
}

