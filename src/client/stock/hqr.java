// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.util.SFPersistence;

public class hqr
implements jmd,
ndu {
    public static final boolean anyi = true;
    public final hyl anyj;
    public final hjw anyk;
    public final SFGuiDarkfall anyl;
    public final ndk anym = new hqs(this);
    private final lmh anyn = new hqt(this);

    public hqr(SFGuiDarkfall sFGuiDarkfall) {
        this.anyk = new hjw(sFGuiDarkfall);
        this.anyj = new hyl(sFGuiDarkfall);
        this.anyl = sFGuiDarkfall;
        this.anyl.mfz().aogu.aaa(this);
        this.anyl.mfz().aogu.ofq();
        this.bat(true);
    }

    public void mgy() {
        this.anyj.mgy();
    }

    @Override
    public boolean persistentPersist(SFPersistence sFPersistence) {
        return this.anyj.persistentPersist(sFPersistence);
    }

    public boolean aar(SFPersistence sFPersistence) {
        return this.anyj.aar(sFPersistence);
    }

    @Override
    public void aaa(boolean bl, biz biz2) {
        this.anyj.aab(bl, biz2);
    }

    public boolean bii() {
        return this.anyj.bii();
    }

    public void mgs() {
        this.anyj.mgs();
    }

    void mgz() {
        this.anyj.msz();
    }

    public void dispose() {
        this.bat(false);
        this.anyl.mfz().aogu.aab(this);
        this.anyl.mfz().aogu.dsw();
        this.anyj.dispose();
    }

    private void bat(boolean bl) {
        this.anyl.mfz().bcat.aaa(bl, lll.bdcm, this.anyn);
    }
}

