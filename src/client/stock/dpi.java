// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGameTime;

public abstract class dpi {
    private float Duration = 1.0f;
    private boolean ynb = false;
    private boolean ync = true;
    private boolean ynd = false;
    private boolean yne = false;
    private boolean ynf = false;
    private boolean yng = false;
    private boolean ynh = false;
    private boolean yni = false;
    private float ynj = 0.0f;

    public float getDuration() {
        return this.Duration;
    }

    public void setDuration(float f) {
        this.Duration = f;
    }

    public boolean jeo() {
        return this.ynb;
    }

    public void ary(boolean bl) {
        this.ynb = bl;
    }

    public boolean jep() {
        return this.ync;
    }

    public void arz(boolean bl) {
        this.ync = bl;
    }

    public boolean jeq() {
        return this.ynd;
    }

    public void asa(boolean bl) {
        this.ynd = bl;
    }

    public boolean jer() {
        return this.yne;
    }

    public void asb(boolean bl) {
        this.yne = bl;
    }

    public boolean jes() {
        return this.ynf;
    }

    public void asc(boolean bl) {
        this.ynf = bl;
    }

    public boolean jet() {
        return this.yng;
    }

    public void asd(boolean bl) {
        this.yng = bl;
    }

    public boolean jeu() {
        return this.ynh;
    }

    public void ase(boolean bl) {
        this.ynh = bl;
    }

    public boolean jev() {
        return this.yni;
    }

    public void asf(boolean bl) {
        this.yni = bl;
    }

    public float jew() {
        return this.ynj;
    }

    public void ank(float f) {
        this.ynj = f;
    }

    public final void abv(SFGameTime sFGameTime) {
        this.doEffect();
    }

    private void doEffect() {
    }

    public abstract void jex();

    public abstract dpi jey();

    public abstract int jez();

    protected void aaa(dpi dpi2) {
        dpi2.setDuration(this.Duration);
        dpi2.ary(this.ynb);
        dpi2.arz(this.ync);
        dpi2.asa(this.ynd);
        dpi2.asb(this.yne);
        dpi2.asc(this.ynf);
        dpi2.asd(this.yng);
        dpi2.ase(this.ynh);
        dpi2.asf(this.yni);
        dpi2.ank(this.ynj);
    }

    protected float jfa() {
        return this.Duration / (float)(this.jez() - 1);
    }

    protected final int anl(float f) {
        assert (f >= 0.0f && f <= this.Duration);
        int n = this.jez();
        return (int)Math.floor((float)(n - 1) * f / this.Duration);
    }

    protected final float abe(int n, float f) {
        assert (n >= 0 && n < this.jez());
        assert (f >= 0.0f && f <= this.Duration);
        float f2 = this.jfa();
        float f3 = (float)n * f2;
        float f4 = (float)(n + 1) * f2;
        return (f - f3) / (f4 - f3);
    }

    protected final float aaa(int n, float f, float f2, float f3) {
        float f4 = this.abe(n, f3);
        return this.aak(f4, f, f2);
    }

    private float aak(float f, float f2, float f3) {
        float f4 = f2 + f3;
        if ((double)f4 == 0.0) {
            return f;
        }
        if ((double)f4 > 1.0) {
            f2 /= f4;
            f3 /= f4;
        }
        float f5 = (float)(1.0 / (2.0 - (double)f2 - (double)f3));
        if (f < f2) {
            return f5 / f2 * f * f;
        }
        if ((double)f > 1.0 - (double)f3) {
            return (float)((2.0 - (double)(f5 / f3 * f)) * (double)f);
        }
        return (float)((double)f5 * (2.0 * (double)f - (double)f2));
    }
}

