// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public final class lwi {
    private boolean Active;
    private double lzM;
    private double lzN;
    private double lzO;

    public lwi(double d2) {
        this.cn(d2);
        this.Active = true;
    }

    public boolean isActive() {
        return this.Active;
    }

    public boolean cl(double d2) {
        if (!this.Active) {
            return false;
        }
        if (this.lzN == 0.0) {
            return true;
        }
        if (d2 >= this.lzM) {
            this.lzM = d2 + this.lzN + hpf.f(-this.lzO, this.lzO);
            return true;
        }
        return false;
    }

    public void crC() {
        this.lzM = 0.0;
    }

    public void setActive(boolean bl2) {
        this.Active = bl2;
    }

    public void cm(double d2) {
        this.lzO = d2 > this.lzN ? this.lzN : d2;
    }

    public void cn(double d2) {
        if (d2 > 0.0) {
            this.lzN = 1.0 / d2;
            this.lzO = this.lzN * 0.2;
            this.lzO = Double.doubleToLongBits(this.lzO) > Double.doubleToLongBits(0.05) ? this.lzO : 0.05;
        } else if (d2 == 0.0) {
            this.lzN = 0.0;
        } else assert (false) : "Invalid updates per second: " + d2;
    }

    public String toString() {
        return null;
    }
}

