// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class nri
extends now {
    public nri(nrj nrj2) {
        super(nrj2);
    }

    public final long stt() {
        return this.stv();
    }

    public final boolean ace(long l) {
        assert (this.stu().aci(l));
        if (!this.acg(l)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final nrj stu() {
        return (nrj)this.sqv();
    }

    public final boolean aaa(nri nri2) {
        if (!this.aac(nri2)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final boolean aab(nri nri2) {
        assert (nri2.aah(this));
        return this.stt() == nri2.stt();
    }

    @Override
    protected boolean aae(now now2) {
        return this.aac((nri)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof nri) {
            return this.aab((nri)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        long l = sFPersistence.persist("Value", this.stt());
        l = this.stu().ach(l);
        return this.acg(l);
    }

    @Override
    protected String qha() {
        return Long.toString(this.stt());
    }

    protected abstract long stv();

    protected abstract void acf(long var1);

    private boolean aac(nri nri2) {
        long l = nri2.stt();
        l = this.stu().ach(l);
        return this.acg(l);
    }

    private boolean acg(long l) {
        assert (l >= this.stu().bvjf);
        assert (l <= this.stu().bvjg);
        if (l == this.stt()) {
            return false;
        }
        this.acf(l);
        return true;
    }
}

