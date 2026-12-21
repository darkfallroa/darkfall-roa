// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class nqs
extends now {
    public nqs(nqt nqt2) {
        super(nqt2);
    }

    public final float sta() {
        return this.stc();
    }

    public final boolean ayr(float f) {
        assert (this.stb().ayu(f));
        if (!this.ayt(f)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final nqt stb() {
        return (nqt)this.sqv();
    }

    public final boolean aaa(nqs nqs2) {
        if (!this.aac(nqs2)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final boolean aab(nqs nqs2) {
        assert (nqs2.aah(this));
        return this.sta() == nqs2.sta();
    }

    @Override
    protected boolean aae(now now2) {
        return this.aac((nqs)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof nqs) {
            return this.aab((nqs)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        float f = sFPersistence.persist("Value", this.sta());
        f = this.stb().ayv(f);
        return this.ayt(f);
    }

    @Override
    protected String qha() {
        return Float.toString(this.sta());
    }

    protected abstract float stc();

    protected abstract void ays(float var1);

    private boolean aac(nqs nqs2) {
        float f = nqs2.sta();
        f = this.stb().ayv(f);
        return this.ayt(f);
    }

    private boolean ayt(float f) {
        assert (f >= this.stb().bvhy);
        assert (f <= this.stb().bvhz);
        if (nfu.abs(f, this.sta())) {
            return false;
        }
        this.ays(f);
        return true;
    }
}

