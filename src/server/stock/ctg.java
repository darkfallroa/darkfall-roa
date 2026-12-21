// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class ctg
implements aps,
djv {
    private kki fq;
    private final hcz dZK = new lvc(this);
    public final ghc dZL = new ghc();

    public ctg() {
    }

    public ctg(kki kki2) {
        this.fq = kki2;
        this.fq.dIH.a(true, ljs.class, this);
        this.dZL.gO().a(true, this.dZK);
    }

    public void dispose() {
        this.fq.dIH.a(false, ljs.class, this);
        this.dZL.gO().a(false, this.dZK);
    }

    private void ajA() {
        ghc ghc2 = (ghc)this.dZL.bLF();
        ljs ljs2 = (ljs)this.fq.kyT.bR(2576);
        ljs2.l(bvd.cXH);
        ljs2.hD(bvd.cXp);
        ljs2.llS = ghc2;
        ljs2.cJk = ghc2.hnK;
        this.fq.kyU.l(ljs2);
    }

    public void a(ljs ljs2) {
        this.dZL.gO().a(false, this.dZK);
        this.dZL.i(ljs2.llS);
        this.dZL.gO().a(true, this.dZK);
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.dZL.persistentPersist(sFPersistence.newScope("AudioOptions"));
    }

    static /* synthetic */ void a(ctg ctg2) {
        ctg2.ajA();
    }
}

