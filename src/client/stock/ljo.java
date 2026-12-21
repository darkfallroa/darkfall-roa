// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
public abstract class ljo
extends ljg {
    public final ljq bcid;
    private boolean bcie = false;
    private ljh bcif = null;

    protected ljo() {
        this.bcid = this.bcgr.bcfw;
    }

    public final boolean qco() {
        return this.bcie;
    }

    public final ljh qcp() {
        return this.bcif;
    }

    void aaf(ljh ljh2) {
        assert (this.bcif == null);
        this.bcif = ljh2;
        this.bcie = true;
        this.bmb();
    }

    void aag(ljh ljh2) {
        assert (this.bcif == ljh2);
        this.stop();
        this.bcif = null;
        this.bcie = false;
    }

    protected abstract void bmb();

    protected abstract void stop();

    public abstract boolean qcq();

    public abstract boolean qcr();
}

