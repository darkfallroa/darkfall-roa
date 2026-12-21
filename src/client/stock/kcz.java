// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class kcz {
    public static final hhq axqk = hhq.akxy;
    final ngp axql;
    final SFComponent axqm;
    private final ndk axqn = new kda(this);
    private final ndk axqo = new kdb(this);
    private final ndk axqp = new kdc(this);

    public kcz(nde nde2, SFComponent sFComponent) {
        this.axql = new ngp(nde2);
        this.axqm = sFComponent;
    }

    public final void aab(SFSize sFSize, float f) {
        SFPoint sFPoint = new SFPoint(this.axqm.ovt(), this.axqm.ovu());
        SFPoint sFPoint2 = new SFPoint(sFSize.W, sFSize.H);
        int n = sFPoint2.distanceLength(sFPoint);
        float f2 = (float)n * (1.0f / f);
        if (!this.axql.sga()) {
            this.bal(true);
        }
        this.axql.aaa(sFPoint, sFPoint2, f2);
    }

    public final void pcb() {
        this.axql.sfw();
        this.bal(false);
        this.axqm.oxi();
    }

    public final SFSize pcc() {
        SFPoint sFPoint = this.axql.sfx();
        return new SFSize(sFPoint.X, sFPoint.Y);
    }

    public final boolean pcd() {
        return this.axql.sga();
    }

    public final void pce() {
        assert (this.axql.sga());
        this.axql.sfy();
        assert (!this.axql.sga());
    }

    void bal(boolean bl) {
        this.axql.sfu().aaa(bl, this.axqn);
        this.axql.sfv().aaa(bl, this.axqo);
        this.axqm.oux().aaa(bl, this.axqp);
    }
}

