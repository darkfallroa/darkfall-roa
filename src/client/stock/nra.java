// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public abstract class nra
extends now {
    public nra(nrb nrb2) {
        super(nrb2);
    }

    public final int sti() {
        return this.stm();
    }

    public final boolean eag(int n) {
        assert (this.stj().eak(n));
        if (!this.eaj(n)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final nrb stj() {
        return (nrb)this.sqv();
    }

    public final boolean aaa(nra nra2) {
        if (!this.aac(nra2)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final boolean aab(nra nra2) {
        assert (nra2.aah(this));
        return this.sti() == nra2.sti();
    }

    public final boolean eah(int n) {
        int n2 = this.sti() + n;
        n2 = this.stj().eal(n2);
        if (!this.eaj(n2)) {
            return false;
        }
        this.srb();
        return true;
    }

    public final boolean stk() {
        return this.sti() >= this.stj().bvip;
    }

    public final boolean stl() {
        return this.sti() <= this.stj().bvio;
    }

    @Override
    protected boolean aae(now now2) {
        return this.aac((nra)now2);
    }

    @Override
    protected boolean aaf(now now2) {
        if (now2 instanceof nra) {
            return this.aab((nra)now2);
        }
        return false;
    }

    @Override
    protected boolean aac(SFPersistence sFPersistence) {
        int n = sFPersistence.persist("Value", this.sti());
        n = this.stj().eal(n);
        return this.eaj(n);
    }

    @Override
    protected String qha() {
        return Integer.toString(this.sti());
    }

    protected abstract int stm();

    protected abstract void eai(int var1);

    private boolean aac(nra nra2) {
        int n = nra2.sti();
        n = this.stj().eal(n);
        return this.eaj(n);
    }

    private boolean eaj(int n) {
        assert (n >= this.stj().bvio);
        assert (n <= this.stj().bvip);
        if (n == this.sti()) {
            return false;
        }
        this.eai(n);
        return true;
    }
}

