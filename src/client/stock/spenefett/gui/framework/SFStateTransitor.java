// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework;

import spenefett.gui.framework.SFStateTransitor$STATE;

public abstract class SFStateTransitor {
    protected static final hhq axqu = hhq.akxy;
    private final nqc axqv;
    public final ngm axqw;
    private final nfo axqx = new nfo();
    public boolean amkw;
    public SFStateTransitor$STATE axqy;
    public double axqz = 1.0;
    private final ndk axra = new kdd(this);
    private final ndk axrb = new kde(this);

    public SFStateTransitor(nde nde2, nqc nqc2) {
        this.axqv = nqc2;
        this.axqw = new ngm(nde2);
        this.amkw = true;
        this.axqy = SFStateTransitor$STATE.ALPHA;
        this.bal(true);
    }

    public final void pcf() {
        assert (this.amkw);
        if (this.axqw.sfp()) {
            this.axqw.sfs();
        }
        this.bal(false);
        this.lxh();
        assert (!this.amkw);
    }

    public final boolean pcg() {
        return this.amkw;
    }

    public final ndi pch() {
        return this.axqx;
    }

    public final SFStateTransitor$STATE pci() {
        assert (this.amkw);
        return this.axqy;
    }

    public final boolean pcj() {
        return this.axqy.isInTransition();
    }

    public final boolean pck() {
        return this.axqy.withoutTransition() == SFStateTransitor$STATE.ALPHA;
    }

    public final boolean pcl() {
        return this.axqy.withoutTransition() == SFStateTransitor$STATE.BETA;
    }

    public final void aau(boolean bl, boolean bl2) {
        float f;
        assert (this.amkw);
        SFStateTransitor$STATE sFStateTransitor$STATE = bl ? SFStateTransitor$STATE.FROM_BETA_TO_ALPHA : SFStateTransitor$STATE.FROM_ALPHA_TO_BETA;
        this.aaa(sFStateTransitor$STATE);
        float f2 = f = bl ? 1.0f : 0.0f;
        if (bl2 && this.axqv != null) {
            double d = Math.abs((double)f - this.axqz);
            assert (d >= 0.0 && d <= 1.0);
            this.axqw.aag(this.axqz, f, this.axqv.ssl() * d);
        } else {
            this.axqz = f;
            this.ahj(this.axqz);
            this.aaa(this.axqy.withoutTransition());
        }
    }

    public void lxh() {
        assert (this.amkw);
        this.amkw = false;
    }

    public String toString() {
        return super.toString();
    }

    public void ahj(double d) {
        assert (nfe.ail(d));
    }

    protected void oun() {
        assert (this.amkw);
        this.axqx.say();
    }

    public void aaa(SFStateTransitor$STATE sFStateTransitor$STATE) {
        if (this.axqy == sFStateTransitor$STATE) {
            return;
        }
        this.axqy = sFStateTransitor$STATE;
        this.oun();
    }

    private void bal(boolean bl) {
        this.axqw.sfo().aaa(bl, this.axra);
        this.axqw.nnv().aaa(bl, this.axrb);
    }
}

