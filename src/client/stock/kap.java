// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;
import spenefett.gui.framework.SFStateTransitor;

public abstract class kap
extends SFStateTransitor {
    protected final lay axey;

    public kap(nde nde2, nqc nqc2, lay lay2) {
        super(nde2, nqc2);
        this.axey = lay2;
    }

    public final boolean oum() {
        return this.pck();
    }

    public final void aaa(boolean bl, SFComponent sFComponent) {
        this.aab(bl, sFComponent);
    }

    @Override
    public void ahj(double d) {
        assert (this.pcg());
        this.aaa(d, this.axey);
    }

    protected void aaa(double d, lay lay2) {
        assert (this.pcg());
        assert (nfe.ail(d));
        assert (nfe.ahn(lay2));
    }

    protected void aab(boolean bl, SFComponent sFComponent) {
        assert (this.pcg());
        assert (nfe.bpc(bl));
        assert (nfe.ahn(sFComponent));
    }
}

