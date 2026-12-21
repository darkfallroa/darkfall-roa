// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.darkfall.SFDarkfallConstants$PvpFlag;

class hwi
implements ndk {
    final /* synthetic */ hwh aoxd;

    hwi(hwh hwh2) {
        this.aoxd = hwh2;
    }

    @Override
    public void observeEvent() {
        int n = this.aoxd.mqf().mfz().aofz.obz();
        int n2 = n == SFDarkfallConstants$PvpFlag.blue.ordinal() ? SFDarkfallConstants$PvpFlag.red.ordinal() : SFDarkfallConstants$PvpFlag.blue.ordinal();
        this.aoxd.cxy(n2);
    }
}

