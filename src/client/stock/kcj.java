// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;

public class kcj {
    public static final hhq axoj = hhq.akxy;
    final ngp axok;
    final SFComponent axol;
    private final ndk axom = new kck(this);
    private final ndk axon = new kcl(this);
    private final ndk axoo = new kcm(this);

    public kcj(nde nde2, SFComponent sFComponent) {
        this.axok = new ngp(nde2);
        this.axol = sFComponent;
    }

    public final void aab(SFPoint sFPoint, float f) {
        SFPoint sFPoint2 = this.axol.ovm();
        int n = sFPoint.distanceLength(sFPoint2);
        float f2 = (float)n * (1.0f / f);
        if (!this.axok.sga()) {
            this.bal(true);
        }
        this.axok.aaa(sFPoint2, sFPoint, f2);
    }

    public final void pbk() {
        this.axok.sfw();
        this.bal(false);
        this.axol.oxi();
    }

    public final SFPoint pbl() {
        return this.axok.sfx();
    }

    public final boolean pbm() {
        return this.axok.sga();
    }

    public final void pbn() {
        assert (this.axok.sga());
        this.axok.sfy();
        assert (!this.axok.sga());
    }

    void bal(boolean bl) {
        this.axok.sfu().aaa(bl, this.axom);
        this.axok.sfv().aaa(bl, this.axon);
        this.axol.oux().aaa(bl, this.axoo);
    }
}

