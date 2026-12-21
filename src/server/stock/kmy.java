// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class kmy {
    protected static final hlf gJ = hlf.ioy;
    private final SFGUID kAQ;
    private final kki bao;
    private final ed fDQ = new ed();
    public final esj gN = new abd(this);
    private final aps kBd = new abc(this);

    public kmy(SFGUID sFGUID, kki kki2) {
        this.bao = kki2;
        this.kAQ = sFGUID;
        this.aD(true);
    }

    public final void dispose() {
        this.aD(false);
    }

    private void aD(boolean bl2) {
        this.bao.dIH.a(bl2, jrz.class, this.kBd);
    }

    static /* synthetic */ ed a(kmy kmy2) {
        return kmy2.fDQ;
    }

    static /* synthetic */ kki b(kmy kmy2) {
        return kmy2.bao;
    }

    static /* synthetic */ SFGUID c(kmy kmy2) {
        return kmy2.kAQ;
    }
}

