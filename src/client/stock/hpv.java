// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpv
implements ndk {
    final /* synthetic */ SFGuiDarkfall anww;

    public hpv(SFGuiDarkfall sFGuiDarkfall) {
        this.anww = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!this.anww.amkw) {
            this.anww.anwc = true;
            return;
        }
        this.anww.aaa(this.anww.anuj);
    }
}

