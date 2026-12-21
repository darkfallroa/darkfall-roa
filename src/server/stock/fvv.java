// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class fvv {
    public final int[] cRz;
    static final /* synthetic */ boolean s;

    public fvv(int[] nArray) {
        if (!s && nArray == null) {
            throw new AssertionError();
        }
        if (!s && nArray.length <= 0) {
            throw new AssertionError();
        }
        if (!s && nArray.length == 1) {
            throw new AssertionError();
        }
        for (int i2 = 0; i2 < nArray.length; ++i2) {
            if (!s && nArray[i2] < 0) {
                throw new AssertionError();
            }
        }
        this.cRz = nArray;
    }

    public fvv(int n2) {
        if (!s && n2 <= 0) {
            throw new AssertionError();
        }
        this.cRz = new int[]{n2};
    }

    public final int aWM() {
        int n2 = 0;
        for (int i2 = 0; i2 < this.cRz.length; ++i2) {
            int n3 = this.cRz[i2];
            if (!s && n3 <= 0) {
                throw new AssertionError();
            }
            n2 += n3;
        }
        return n2;
    }

    static {
        s = !gtt.class.desiredAssertionStatus();
    }
}

