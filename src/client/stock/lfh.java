// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class lfh {
    public final int[] bbta;
    static final /* synthetic */ boolean bbtb;

    public lfh(int[] nArray) {
        if (!bbtb && nArray == null) {
            throw new AssertionError();
        }
        if (!bbtb && nArray.length <= 0) {
            throw new AssertionError();
        }
        if (!bbtb && nArray.length == 1) {
            throw new AssertionError();
        }
        for (int i = 0; i < nArray.length; ++i) {
            if (!bbtb && nArray[i] < 0) {
                throw new AssertionError();
            }
        }
        this.bbta = nArray;
    }

    public lfh(int n) {
        if (!bbtb && n <= 0) {
            throw new AssertionError();
        }
        this.bbta = new int[]{n};
    }

    public final int pvp() {
        int n = 0;
        for (int i = 0; i < this.bbta.length; ++i) {
            int n2 = this.bbta[i];
            if (!bbtb && n2 <= 0) {
                throw new AssertionError();
            }
            n += n2;
        }
        return n;
    }

    static {
        bbtb = !lff.class.desiredAssertionStatus();
    }
}

