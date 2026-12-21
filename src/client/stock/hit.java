// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;

class hit
implements ndk {
    final /* synthetic */ hiq alfx;

    hit(hiq hiq2) {
        this.alfx = hiq2;
    }

    @Override
    public final void observeEvent() {
        String string = SFDarkfallConstants.aal(this.alfx.apt);
        this.alfx.alfl.pvj().bao(this.alfx.dcm.adb(string, "Surname"));
    }
}

