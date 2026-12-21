// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class nqk
extends now {
    public nqk(nql nql2) {
        super(nql2);
    }

    public final ndw sss() {
        return this.ssu();
    }

    public final boolean aaa(ndw ndw2) {
        boolean bl = this.aac(ndw2);
        if (bl) {
            this.srb();
        }
        return bl;
    }

    public final nql sst() {
        return (nql)this.sqv();
    }

    public final boolean aaa(nqk nqk2) {
        if (!this.aac(nqk2)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final boolean aab(nqk nqk2) {
        if (nqk2.aah(this)) {
            return this.sss() == nqk2.sss();
        }
        return false;
    }

    @Override
    protected boolean aae(now now2) {
        return this.aac((nqk)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof nqk) {
            return this.aab((nqk)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        ndw ndw2 = sFPersistence.persist("Value", this.sss());
        return this.aac(ndw2);
    }

    @Override
    protected String qha() {
        ndw ndw2 = this.sss();
        if (ndw2 == null) {
            return "null";
        }
        return ndw2.toString();
    }

    protected abstract ndw ssu();

    protected abstract void aab(ndw var1);

    private boolean aac(nqk nqk2) {
        assert (this.sqv().aab(nqk2.sqv()));
        return this.aac(nqk2.sss());
    }

    protected final boolean aac(ndw ndw2) {
        assert (this.sst().bvhi.isInstance(ndw2));
        if (ndw2 == this.sss()) {
            return false;
        }
        this.aab(ndw2);
        return true;
    }
}

