// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class ewm {
    public static final xr bK = xr.Xf;
    private final hcz fFU = new eho(this);
    private final bcs Ud;
    private boolean Initialized;
    private bie fFV;

    public ewm(bcs bcs2) {
        this.Ud = bcs2;
        this.Initialized = true;
        this.d(true);
    }

    public final void dispose() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
    }

    public final bie aJO() {
        assert (this.Initialized);
        return this.fFV;
    }

    public final void aJP() {
        if (this.Ud.cN().aHK.SQ()) {
            if (this.Ud.bzN.aGQ()) {
                this.Ud.bzN.aGT();
            }
            bie bie2 = this.Ud.cN().aHK.SR();
            assert (bie2 != null);
            this.fFV = bie2;
            this.Ud.bzN.aGS();
        } else {
            this.Ud.bzN.hA(false);
        }
    }

    private void d(boolean bl2) {
        this.Ud.cN().aHK.ST().a(bl2, this.fFU);
    }

    static /* synthetic */ boolean a(ewm ewm2) {
        return ewm2.Initialized;
    }
}

