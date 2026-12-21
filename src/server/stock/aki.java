// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFPersistence;

public class aki
implements aqp,
djv {
    public static final boolean aED = true;
    public final em aEE;
    public final af aoQ;
    public final bcs aK;
    public final hcz aEF = new lwk(this);
    private final fak aEG = new lxn(this);

    public aki(bcs bcs2) {
        this.aoQ = new af(bcs2);
        this.aEE = new em(bcs2);
        this.aK = bcs2;
        this.aK.cN().aHV.a(this);
        this.aK.cN().aHV.Ek();
        this.k(true);
    }

    public void cT() {
        this.aEE.cT();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.aEE.persistentPersist(sFPersistence);
    }

    @Override
    public void b(boolean bl2, avz avz2) {
        this.aEE.a(bl2, avz2);
    }

    public void cX() {
        this.aEE.cX();
    }

    private void yb() {
        this.aEE.cW();
    }

    public void dispose() {
        this.k(false);
        this.aK.cN().aHV.b(this);
        this.aK.cN().aHV.El();
        this.aEE.dispose();
    }

    private void k(boolean bl2) {
        this.aK.cN().gN.a(bl2, fti.gSz, this.aEG);
    }

    static /* synthetic */ void a(aki aki2) {
        aki2.yb();
    }
}

