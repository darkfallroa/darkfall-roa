// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class nqc
extends now {
    public nqc(nqd nqd2) {
        super(nqd2);
    }

    public final double ssl() {
        return this.ssn();
    }

    public final boolean ajk(double d) {
        assert (this.ssm().ajn(d));
        if (!this.ajm(d)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final nqd ssm() {
        return (nqd)this.sqv();
    }

    public final boolean aaa(nqc nqc2) {
        if (nqc2.aah(this)) {
            return nfi.aak(this.ssl(), nqc2.ssl());
        }
        return false;
    }

    @Override
    protected boolean aae(now now2) {
        return this.aab((nqc)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof nqc) {
            return this.aaa((nqc)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        double d = sFPersistence.persist("Value", this.ssn());
        d = this.ssm().ajo(d);
        return this.ajm(d);
    }

    @Override
    protected String qha() {
        return Double.toString(this.ssl());
    }

    protected abstract double ssn();

    protected abstract void ajl(double var1);

    private boolean aab(nqc nqc2) {
        double d = nqc2.ssl();
        d = this.ssm().ajo(d);
        return this.ajm(d);
    }

    private boolean ajm(double d) {
        assert (d >= this.ssm().bvgt);
        assert (d <= this.ssm().bvgu);
        if (nfi.aak(d, this.ssn())) {
            return false;
        }
        this.ajl(d);
        return true;
    }
}

