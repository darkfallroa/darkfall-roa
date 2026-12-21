// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;
import spenefett.util.SFGUID;

public class jnk {
    private final SFGuiManagerDarkfall avan;
    private final njj avao;
    final nfo avap = new nfo();
    hba avaq;
    private final ndf avar = new jnl(this);

    public jnk(SFGuiManagerDarkfall sFGuiManagerDarkfall, njj njj2) {
        this.avan = sFGuiManagerDarkfall;
        this.avao = njj2;
        this.bal(true);
    }

    public void dispose() {
        this.bal(false);
    }

    public final ndi oiv() {
        return this.avap;
    }

    public final hba oiw() {
        return this.avaq;
    }

    public final void oix() {
        SFGUID sFGUID = this.avan.aofz.eyp();
        if (sFGUID == null) {
            return;
        }
        feg feg2 = (feg)this.avao.btqa.atl(16645);
        feg2.rjq = 69;
        feg2.bfa(sFGUID);
        this.avao.btqb.aah(feg2);
    }

    private void bal(boolean bl) {
        this.avao.btpz.aab(bl, hba.class, this.avar);
    }
}

