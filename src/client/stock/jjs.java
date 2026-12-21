// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class jjs
implements ndf,
ndu {
    private njj eol;
    private final ndk aujk = new jjt(this);
    public final bhb aujl = new bhb();

    public jjs() {
    }

    public jjs(njj njj2) {
        this.eol = njj2;
        this.eol.btpz.aab(true, fpm.class, this);
        this.aujl.sqw().aaa(true, this.aujk);
    }

    public void dispose() {
        this.eol.btpz.aab(false, fpm.class, this);
        this.aujl.sqw().aaa(false, this.aujk);
    }

    void nzy() {
        bhb bhb2 = (bhb)this.aujl.sqx();
        fpm fpm2 = (fpm)this.eol.btqa.atl(2576);
        fpm2.aal(net.bpct);
        fpm2.bfa(net.bpby);
        fpm2.ahxk = bhb2;
        fpm2.ahxl = bhb2.jkl;
        this.eol.btqb.aah(fpm2);
    }

    public void aab(fpm fpm2) {
        this.aujl.sqw().aaa(false, this.aujk);
        this.aujl.aai(fpm2.ahxk);
        this.aujl.sqw().aaa(true, this.aujk);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aujl.persistentPersist(sFPersistence.newScope("AudioOptions"));
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fpm)object);
    }
}

