// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.HashSet;
import java.util.Set;

public class kce {
    public static final hhq axnm = hhq.akxy;
    private final nkr axnn;
    final kab axno;
    final nkq axnp;
    private final ndk axnq = new kcf(this);
    boolean amkw;
    final Set axnr = new HashSet();
    boolean axns;

    public kce(nkr nkr2, kab kab2) {
        assert (nkr2 != null);
        this.axnn = nkr2;
        this.axno = kab2;
        this.axnp = new nkq(this.axnn, true);
        this.amkw = true;
        this.bal(true);
    }

    public final void pbh() {
        assert (this.amkw);
        this.lxh();
        assert (!this.amkw);
    }

    public final boolean pbi() {
        return this.amkw;
    }

    public final void aab(boolean bl, ndk ndk2) {
        assert (this.amkw);
        assert (ndk2 != null);
        if (bl) {
            if (this.axnr.isEmpty()) {
                this.axns = false;
                this.axnp.aiw(this.axno.oty());
            }
            this.axnr.add(ndk2);
        } else {
            this.axnr.remove(ndk2);
            if (this.axnr.isEmpty()) {
                this.axnp.slc();
            }
        }
    }

    public final boolean aaf(ndk ndk2) {
        assert (this.amkw);
        assert (ndk2 != null);
        return this.axnr.contains(ndk2);
    }

    protected void lxh() {
        assert (this.amkw);
        this.bal(false);
        this.amkw = false;
    }

    private void bal(boolean bl) {
        this.axnp.slb().aaa(bl, this.axnq);
    }
}

