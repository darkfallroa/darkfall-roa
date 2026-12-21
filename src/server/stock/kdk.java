// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public class kdk {
    public static final xr bK = xr.Xf;
    private final hcz kkL = new djk(this);
    private final bcs Ud;
    private boolean Initialized;
    private bie kkM;
    private aur bwQ;

    public kdk(bcs bcs2) {
        this.Ud = bcs2;
        this.Initialized = true;
        this.d(true);
    }

    public final void dispose() {
        assert (this.Initialized);
        this.d(false);
        this.Initialized = false;
    }

    public final void e(bie bie2) {
        assert (this.Initialized);
        assert (this.Ud.bzO.aGQ());
        assert (bie2 != null);
        assert (this.Ud.cN().aHN.d(bie2) != null);
        this.kkM = bie2;
        this.Ud.bzO.aGT();
        this.Ud.bzM.aGS();
    }

    public final bie bXl() {
        assert (this.Initialized);
        return this.kkM;
    }

    public final aur Iu() {
        assert (this.Initialized);
        return this.bwQ;
    }

    public final void bXm() {
        if (this.Ud.cN().aHJ.Is()) {
            if (this.Ud.bzM.aGQ()) {
                this.Ud.bzM.aGT();
            }
            if (this.Ud.bzO.aGQ()) {
                this.Ud.bzO.aGT();
            }
            bie[] bieArray = this.Ud.cN().aHJ.It();
            this.bwQ = this.Ud.cN().aHJ.Iu();
            if (bieArray.length == 1 && this.Ud.cN().aHN.f(bieArray[0])) {
                this.kkM = bieArray[0];
                this.Ud.bzM.aGS();
            } else {
                this.Ud.bzO.aGS();
            }
        } else {
            this.Ud.bzM.hA(false);
            this.Ud.bzO.hA(false);
        }
    }

    private void d(boolean bl2) {
        this.Ud.cN().aHJ.Iw().a(bl2, this.kkL);
    }

    static /* synthetic */ boolean a(kdk kdk2) {
        return kdk2.Initialized;
    }
}

