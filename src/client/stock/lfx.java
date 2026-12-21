// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDimension;

public class lfx
implements lgq {
    protected final nfo bbvj = new nfo();
    public final lfz bbvk;
    private final ndk bbvl = new lfy(this);
    public boolean amkw;

    public lfx(lfz lfz2) {
        this.bbvk = lfz2;
        this.amkw = true;
        this.bat(true);
    }

    public final void pvx() {
        assert (this.amkw);
        this.bat(false);
        this.amkw = false;
    }

    @Override
    public final ndi mih() {
        return this.bbvj;
    }

    @Override
    public lgs aar(SFDimension sFDimension) {
        assert (this.amkw);
        return this.bbvk.aas(sFDimension);
    }

    @Override
    public Object air(int n, int n2) {
        assert (this.amkw);
        Object object = this.bbvk.cxb(n);
        return this.bbvk.aaa(object, n2);
    }

    private void bat(boolean bl) {
        assert (nfe.bpc(bl));
        this.bbvk.pvy().aaa(bl, this.bbvl);
    }
}

