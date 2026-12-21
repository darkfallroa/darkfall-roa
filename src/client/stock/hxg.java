// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFWindowTutorial;

public class hxg
implements ndk {
    final /* synthetic */ SFWindowTutorial aozn;

    public hxg(SFWindowTutorial sFWindowTutorial) {
        this.aozn = sFWindowTutorial;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.aozn.aoys.pcu();
        this.aozn.aoys = null;
        kuw kuw2 = kup2.poq();
        if (kuw2 == SFWindowTutorial.aoyp) {
            this.aozn.mqu();
        }
    }
}

