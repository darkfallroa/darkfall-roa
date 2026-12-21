// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.SFGuiManagerDarkfall;

public class hqf
implements ndk {
    final /* synthetic */ SFGuiDarkfall anxp;

    public hqf(SFGuiDarkfall sFGuiDarkfall) {
        this.anxp = sFGuiDarkfall;
    }

    @Override
    public final void observeEvent() {
        if (this.anxp.anwi == null) {
            return;
        }
        hxi hxi2 = this.anxp.anwi;
        this.anxp.anwi = null;
        if (hxi2.mqy()) {
            this.anxp.anvb.ayy(hxi2.mqz());
            if (SFGuiManagerDarkfall.aoff != null) {
                SFGuiManagerDarkfall.aoff.vkd();
            }
        }
        hxi2.ous();
    }
}

