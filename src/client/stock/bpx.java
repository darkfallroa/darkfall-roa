// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public abstract class bpx {
    public static final int mev = 1;
    public final SFGUID mew;
    public final double mex;
    public int aft = 0;

    public bpx(SFGUID sFGUID, double d) {
        assert (sFGUID != null);
        this.mew = sFGUID;
        this.mex = d;
    }

    public bpx() {
        this.mew = null;
        this.mex = 0.0;
        this.aft = 0;
    }
}

