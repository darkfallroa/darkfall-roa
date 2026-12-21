// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class jns
implements ndf,
ndu {
    private final njj avbv;
    private final ndk avbw = new jnt(this);
    public final dbk avbx = new dbk();
    private boolean ckks = false;

    public jns(njj njj2) {
        this.avbv = njj2;
        this.avbv.btpz.aab(true, fpy.class, this);
        this.avbx.sqw().aaa(true, this.avbw);
    }

    public void dispose() {
        this.avbv.btpz.aab(false, fpy.class, this);
        this.avbx.sqw().aaa(false, this.avbw);
    }

    void ojk() {
        dbk dbk2 = (dbk)this.avbx.sqx();
        fpy fpy2 = (fpy)this.avbv.btqa.atl(2575);
        fpy2.aal(net.bpct);
        fpy2.bfa(net.bpbx);
        fpy2.ahxz = dbk2;
        fpy2.ahxl = dbk2.jkl;
        this.avbv.btqb.aah(fpy2);
    }

    public void aab(fpy fpy2) {
        this.avbx.sqw().aaa(false, this.avbw);
        this.avbx.aai(fpy2.ahxz);
        this.avbx.sqw().aaa(true, this.avbw);
        if (!this.ckks) {
            this.ckks = true;
            int n = qzo.ckkp.vzl();
            if (n != this.avbx.ibk().sti()) {
                this.avbx.ibk().eag(n);
            }
        }
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.avbx.persistentPersist(sFPersistence.newScope("VideoOptions"));
    }

    @Override
    public /* synthetic */ void aah(Object object) {
        this.aab((fpy)object);
    }
}

