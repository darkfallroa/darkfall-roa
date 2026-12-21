// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants;

class hiu
implements ndk {
    final /* synthetic */ hiq alfy;

    hiu(hiq hiq2) {
        this.alfy = hiq2;
    }

    @Override
    public final void observeEvent() {
        String string = SFDarkfallConstants.aal(this.alfy.apt);
        String string2 = SFDarkfallConstants.aau(this.alfy.apu);
        this.alfy.alfk.pvj().bao(this.alfy.dcm.adb(string, string2));
    }
}

