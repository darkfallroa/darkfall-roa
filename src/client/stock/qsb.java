// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class qsb
implements ndk {
    final /* synthetic */ SFGuiManagerDarkfall clqh;

    public qsb(SFGuiManagerDarkfall sFGuiManagerDarkfall) {
        this.clqh = sFGuiManagerDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (this.clqh.aois != null) {
            return;
        }
        nsf.sum().shutdown();
    }
}

