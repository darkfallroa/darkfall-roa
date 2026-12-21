// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;

public class knd {
    public static final xr bK = xr.Xf;
    private final bkv cvq;
    private final emf cvz;
    private final hdz kBk;
    private final hcz kBl = new kiu(this);
    private boolean bO;
    private final Set kBm = new HashSet();
    private boolean kBn;

    public knd(bkv bkv2, emf emf2) {
        assert (bkv2 != null);
        this.cvq = bkv2;
        this.cvz = emf2;
        this.kBk = new hdz(this.cvq, true);
        this.bO = true;
        this.d(true);
    }

    public final void dispose() {
        assert (this.bO);
        this.ah();
        assert (!this.bO);
    }

    public final boolean isConstructed() {
        return this.bO;
    }

    public final void a(boolean bl2, hcz hcz2) {
        assert (this.bO);
        assert (hcz2 != null);
        if (bl2) {
            if (this.kBm.isEmpty()) {
                this.kBn = false;
                this.kBk.aM(this.cvz.aEu());
            }
            this.kBm.add(hcz2);
        } else {
            this.kBm.remove(hcz2);
            if (this.kBm.isEmpty()) {
                this.kBk.stop();
            }
        }
    }

    public final boolean b(hcz hcz2) {
        assert (this.bO);
        assert (hcz2 != null);
        return this.kBm.contains(hcz2);
    }

    protected void ah() {
        assert (this.bO);
        this.d(false);
        this.bO = false;
    }

    private void d(boolean bl2) {
        this.kBk.bpa().a(bl2, this.kBl);
    }

    static /* synthetic */ boolean a(knd knd2) {
        return knd2.bO;
    }

    static /* synthetic */ Set b(knd knd2) {
        return knd2.kBm;
    }

    static /* synthetic */ boolean c(knd knd2) {
        return knd2.kBn;
    }

    static /* synthetic */ emf d(knd knd2) {
        return knd2.cvz;
    }

    static /* synthetic */ hdz e(knd knd2) {
        return knd2.kBk;
    }

    static /* synthetic */ boolean a(knd knd2, boolean bl2) {
        knd2.kBn = bl2;
        return knd2.kBn;
    }
}

