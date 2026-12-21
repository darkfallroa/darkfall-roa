// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class rme
implements rgk {
    final /* synthetic */ cyr cocn;

    rme(cyr cyr2) {
        this.cocn = cyr2;
    }

    @Override
    public SFGUID wqc() {
        return this.cocn.gdz() != null ? this.cocn.gdz().getGUID() : null;
    }

    @Override
    public SFVector3 wqd() {
        return this.cocn.gdz() != null ? this.cocn.gdz().gav() : null;
    }

    @Override
    public nir wqe() {
        return this.cocn.gdz() != null ? this.cocn.gdz().gax() : null;
    }

    @Override
    public void aar(nip nip2) {
        if (this.cocn.gdz() != null) {
            this.cocn.gdz().aak(nip2.shh(), nip2.shj());
        }
    }
}

