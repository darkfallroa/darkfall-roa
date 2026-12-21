// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public abstract class ads
extends alc {
    private boolean Initialized;
    private int alU;

    public final void layout() {
        assert (this.Initialized);
        if (this.alU > 0) {
            return;
        }
        ++this.alU;
        this.ui();
        --this.alU;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        super.A();
        this.Initialized = true;
        this.layout();
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected void cL() {
        assert (this.Initialized);
        super.cL();
        this.layout();
    }

    protected abstract void ui();

    protected ads(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize) {
        super(hnf2, string, sFPoint, sFSize);
    }
}

