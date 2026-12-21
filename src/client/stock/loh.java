// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFGUID;

public class loh {
    protected static final llk beby = llk.bdbh;
    final SFGUID bebz;
    final njj beca;
    final lmo becb = new lmo();
    public final lmc becc = new loi(this);
    private final ndf becd = new loj(this);

    public loh(SFGUID sFGUID, njj njj2) {
        this.beca = njj2;
        this.bebz = sFGUID;
        this.ahp(true);
    }

    public final void qjs() {
        this.ahp(false);
    }

    private void ahp(boolean bl) {
        this.beca.btpz.aab(bl, fss.class, this.becd);
    }
}

