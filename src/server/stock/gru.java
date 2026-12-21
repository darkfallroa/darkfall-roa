// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPoint;
import spenefett.util.SFSize;

public class gru
extends gwf {
    private boolean Initialized;
    private aiw hCm;

    public gru(hnf hnf2, String string, SFPoint sFPoint, SFSize sFSize, dle dle2, boolean bl2, boolean bl3, boolean bl4, boolean bl5, hcz hcz2, String string2) {
        super(hnf2, string, sFPoint, sFSize, dle2, bl2, bl3, bl4, bl5, hcz2, string2);
    }

    public final void a(aiw aiw2) {
        assert (aiw2 != null);
        assert (!this.Initialized);
        assert (this.hCm == null);
        this.hCm = aiw2;
    }

    @Override
    protected void A() {
        assert (!this.Initialized);
        assert (this.hCm != null);
        this.Initialized = true;
        super.A();
        this.d(true);
    }

    @Override
    protected void B() {
        assert (this.Initialized);
        this.d(false);
        super.B();
        this.Initialized = false;
    }

    @Override
    protected boolean biZ() {
        return this.hCm.wT();
    }

    @Override
    protected boolean aHV() {
        if (this.hCm == null) {
            return false;
        }
        return this.hCm.isValid();
    }

    @Override
    protected boolean aHU() {
        return this.hCm.wU();
    }

    @Override
    protected void aHS() {
        this.hCm.wV();
    }

    @Override
    protected void bja() {
        this.hCm.wW();
    }

    @Override
    protected void aHT() {
        this.hCm.wX();
    }

    private void d(boolean bl2) {
        assert (kax.nt(bl2));
    }
}

