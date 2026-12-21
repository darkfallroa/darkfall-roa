// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public abstract class gyr {
    protected final eys pw = new eys();
    private final fxg[] hNU = new fxg[2];

    public gyr(int n2, fxg fxg2) {
        this.hNU[SFDimension.HORIZONTAL.ordinal()] = n2 == 1 ? new iok() : new ghx(n2);
        this.hNU[SFDimension.VERTICAL.ordinal()] = fxg2;
    }

    public final gve gO() {
        return this.pw;
    }

    public final fxg a(SFDimension sFDimension) {
        return this.hNU[sFDimension.ordinal()];
    }

    public abstract Object cb(int var1);

    public abstract Object b(Object var1, int var2);

    public boolean c(int n2, Object object) {
        assert (kax.bz(object, new Integer(n2)));
        return false;
    }
}

