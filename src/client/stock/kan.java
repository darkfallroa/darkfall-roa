// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
class kan
implements kac {
    final /* synthetic */ kam axew;

    kan(kam kam2) {
        this.axew = kam2;
    }

    @Override
    public final ndi oua() {
        return this.axew.axen.barz.mvk();
    }

    @Override
    public final double oub() {
        return this.axew.axes;
    }

    @Override
    public final double ouc() {
        return this.axew.axet;
    }

    @Override
    public final double oud() {
        return this.axew.axeu;
    }

    @Override
    public final boolean ahg(double d) {
        if (d < this.axew.axet) {
            d = this.axew.axet;
        }
        if (d > this.axew.axeu) {
            d = this.axew.axeu;
        }
        if (d == this.axew.axes) {
            return false;
        }
        this.axew.axes = d;
        this.axew.oul();
        return true;
    }

    @Override
    public boolean ahh(double d) {
        if (d == this.axew.axet) {
            return false;
        }
        if (d > this.axew.axeu) {
            return false;
        }
        this.axew.axet = d;
        if (this.axew.axes < this.axew.axet) {
            this.axew.axes = this.axew.axet;
        }
        this.axew.oul();
        return true;
    }

    @Override
    public boolean ahi(double d) {
        if (d == this.axew.axeu) {
            return false;
        }
        if (d < this.axew.axet) {
            return false;
        }
        this.axew.axeu = d;
        if (this.axew.axes > this.axew.axeu) {
            this.axew.axes = this.axew.axeu;
        }
        this.axew.oul();
        return true;
    }

    @Override
    public boolean mvr() {
        return this.axew.axen.barz.mvr();
    }
}

