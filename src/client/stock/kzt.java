// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kzt {
    public final int bayi;
    public final kwy bayj;
    static final /* synthetic */ boolean bayk;

    public kzt(int n, kwy kwy2) {
        if (!bayk && n < 0) {
            throw new AssertionError();
        }
        if (!bayk && kwy2 == null) {
            throw new AssertionError();
        }
        this.bayi = n;
        this.bayj = kwy2;
    }

    static {
        bayk = !kzs.class.desiredAssertionStatus();
    }
}

