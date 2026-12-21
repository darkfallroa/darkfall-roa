// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.util.SFDarkfallConfig;

class red
implements ndk {
    final /* synthetic */ qto cmcd;

    red(qto qto2) {
        this.cmcd = qto2;
    }

    @Override
    public void observeEvent() {
        SFDarkfallConfig.cipu = !SFDarkfallConfig.cipu;
        this.cmcd.vli();
        this.cmcd.vlm();
    }
}

