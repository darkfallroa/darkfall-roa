// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.hid.gui.modifier.SFGUIModifierType;
import spenefett.util.SFGameTime;

public class ljp
extends ljo {
    private float bcih;
    private float bcii;
    private double dbh;
    private boolean bcij;
    private lke bced;
    private double StartTime = 0.0;
    private boolean fft = false;

    public ljp(float f, float f2, double d, boolean bl) {
        this.bcih = f;
        this.bcii = f2;
        this.dbh = d;
        this.bcij = bl;
    }

    @Override
    public boolean qcr() {
        return this.fft;
    }

    @Override
    public boolean qcq() {
        return true;
    }

    @Override
    protected void bmb() {
        this.StartTime = 0.0;
        this.bced = new lke(SFGUIModifierType.OPACITY_CASCADING, this.bcih);
        this.qcp().aaa(this.bced);
    }

    @Override
    protected void stop() {
        if (this.bced != null) {
            this.qcp().aab(this.bced);
            this.bced = null;
        }
    }

    @Override
    public void tick(SFGameTime sFGameTime) {
        double d;
        float f;
        if (this.fft) {
            return;
        }
        if (this.StartTime < 1.0) {
            this.StartTime = sFGameTime.TotalTime;
        }
        if ((f = (float)((d = sFGameTime.TotalTime - this.StartTime) / this.dbh)) >= 1.0f) {
            this.fft = true;
            this.qcp().bhq(this.bcij);
            this.qcp().aab(this.bced);
            this.bced = null;
        } else {
            this.bced.adq(this.bcih + (this.bcii - this.bcih) * f);
        }
    }

    public float bcw() {
        if (this.fft) {
            return this.bcii;
        }
        if (this.bced == null) {
            return this.bcih;
        }
        return this.bced.cod();
    }
}

