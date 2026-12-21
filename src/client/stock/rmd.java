// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;
import spenefett.util.SFVector3;

class rmd
implements rgk {
    final /* synthetic */ cyn cocj;

    rmd(cyn cyn2) {
        this.cocj = cyn2;
    }

    @Override
    public SFGUID wqc() {
        return this.cocj.gdz() != null ? this.cocj.gdz().getGUID() : null;
    }

    @Override
    public SFVector3 wqd() {
        return this.cocj.gdz() != null ? this.cocj.gdz().gav() : null;
    }

    @Override
    public nir wqe() {
        return this.cocj.gdz() != null ? this.cocj.gdz().gax() : null;
    }

    @Override
    public void aar(nip nip2) {
        if (this.cocj.gdz() != null) {
            this.cocj.gdz().aak(nip2.shh(), nip2.shj());
        }
        this.cocj.aaj(nip2);
    }
}

