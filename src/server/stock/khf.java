// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class khf
implements aps,
djv {
    private final kki fq;
    private final hcz krx = new csm(this);
    public final itp kry = new itp();

    public khf(kki kki2) {
        this.fq = kki2;
        this.fq.dIH.a(true, bou.class, this);
        this.kry.gO().a(true, this.krx);
    }

    public void dispose() {
        this.fq.dIH.a(false, bou.class, this);
        this.kry.gO().a(false, this.krx);
    }

    private void caU() {
        itp itp2 = (itp)this.kry.bLF();
        bou bou2 = (bou)this.fq.kyT.bR(2575);
        bou2.l(bvd.cXH);
        bou2.hD(bvd.cXo);
        bou2.cJj = itp2;
        bou2.cJk = itp2.hnK;
        this.fq.kyU.l(bou2);
    }

    public void b(bou bou2) {
        this.kry.gO().a(false, this.krx);
        this.kry.i(bou2.cJj);
        this.kry.gO().a(true, this.krx);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.kry.persistentPersist(sFPersistence.newScope("VideoOptions"));
    }

    static /* synthetic */ void a(khf khf2) {
        khf2.caU();
    }
}

