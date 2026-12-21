// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public abstract class lfz {
    protected final nfo bbvo = new nfo();
    private final lgs[] bbvp = new lgs[2];

    public lfz(int n, lgs lgs2) {
        this.bbvp[SFDimension.HORIZONTAL.ordinal()] = n == 1 ? new lgo() : new lgm(n);
        this.bbvp[SFDimension.VERTICAL.ordinal()] = lgs2;
    }

    public final ndi pvy() {
        return this.bbvo;
    }

    public final lgs aas(SFDimension sFDimension) {
        return this.bbvp[sFDimension.ordinal()];
    }

    public abstract Object cxb(int var1);

    public abstract Object aaa(Object var1, int var2);

    public boolean aae(int n, Object object) {
        assert (nfe.ahn(object, new Integer(n)));
        return false;
    }
}

