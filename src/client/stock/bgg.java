// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.ai.util.SFAIConstants;

public final class bgg {
    private boolean Active;
    private double jfq;
    private double jfr;
    private double jfs;

    public bgg(double d) {
        this.acp(d);
        this.Active = true;
    }

    public boolean isActive() {
        return this.Active;
    }

    public boolean acn(double d) {
        if (!this.Active) {
            return false;
        }
        if (this.jfr == 0.0) {
            return true;
        }
        if (d >= this.jfq) {
            this.jfq = d + this.jfr + SFAIConstants.aaf(-this.jfs, this.jfs);
            return true;
        }
        return false;
    }

    public void dnw() {
        this.jfq = 0.0;
    }

    public void setActive(boolean bl) {
        this.Active = bl;
    }

    public void aco(double d) {
        this.jfs = d > this.jfr ? this.jfr : d;
    }

    public void acp(double d) {
        if (d > 0.0) {
            this.jfr = 1.0 / d;
            this.jfs = this.jfr * 0.2;
            this.jfs = Double.doubleToLongBits(this.jfs) > Double.doubleToLongBits(0.05) ? this.jfs : 0.05;
        } else if (d == 0.0) {
            this.jfr = 0.0;
        } else assert (false) : "Invalid updates per second: " + d;
    }

    public String toString() {
        return null;
    }
}

