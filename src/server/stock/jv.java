// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public class jv
implements cna {
    protected final eys pw = new eys();
    public final gyr px;
    private final hcz py = new hno(this);
    public boolean bO;

    public jv(gyr gyr2) {
        this.px = gyr2;
        this.bO = true;
        this.k(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.k(false);
        this.bO = false;
    }

    @Override
    public final gve gO() {
        return this.pw;
    }

    @Override
    public fxg a(SFDimension sFDimension) {
        assert (this.bO);
        return this.px.a(sFDimension);
    }

    @Override
    public Object g(int n2, int n3) {
        assert (this.bO);
        Object object = this.px.cb(n2);
        return this.px.b(object, n3);
    }

    private void k(boolean bl2) {
        assert (kax.nt(bl2));
        this.px.gO().a(bl2, this.py);
    }
}

