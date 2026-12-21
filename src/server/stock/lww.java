// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class lww
extends bji {
    public final how aHz;
    public final fna lzW;
    private final hcz aIx = new iik(this);
    private final aps lzX = new iin(this);

    public lww(SFGUID sFGUID, aup aup2, dsu dsu2, jav jav2, blq blq2, esj esj2, kki kki2, kki kki3, how how2, hcz hcz2) {
        super(sFGUID, aup2, dsu2, jav2, blq2, esj2, kki2, kki3);
        this.aHz = how2;
        this.d(true);
        this.lzW = new fna(this, how2, hcz2, this.cvs.Se().getSize());
    }

    public final void zG() {
        assert (this.isConstructed());
        this.fq.kyU.l(jep.q(this.fq.kyT, bvd.cUM));
    }

    @Override
    protected void ah() {
        this.d(false);
        this.lzW.dispose();
        super.ah();
    }

    private void d(boolean bl2) {
        this.fq.dIH.b(bl2, fuh.class, this.lzX);
        this.fq.dIH.b(bl2, cvs.class, this.lzX);
        this.fq.dIH.b(bl2, aif.class, this.lzX);
        this.fq.dIH.b(bl2, czx.class, this.lzX);
        this.cvs.Sj().a(bl2, this.aIx);
    }
}

