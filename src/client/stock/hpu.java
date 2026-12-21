// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

public class hpu
implements ndk {
    final /* synthetic */ SFGuiDarkfall anwv;

    public hpu(SFGuiDarkfall sFGuiDarkfall) {
        this.anwv = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (!this.anwv.amkw) {
            this.anwv.anwb = true;
            return;
        }
        this.anwv.aaa(SFGuiDarkfall.anuk);
    }
}

