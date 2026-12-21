// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;

class iev
implements ndk {
    final /* synthetic */ iem apyj;

    iev(iem iem2) {
        this.apyj = iem2;
    }

    @Override
    public final void observeEvent() {
        if (((SFGuiDarkfall)this.apyj.axfv).ansa.mfm() && !this.apyj.myb().aofs.ohu().isEmpty()) {
            if (((SFGuiDarkfall)this.apyj.axfv).ansa.mfm()) {
                this.apyj.apvw = this.apyj.axfv.aaa("Are you sure?", "Closing the crafting window will end your craft and clear your queue.", new kuw[]{iem.apvx, iem.apvy}, null, iem.apvx, iem.apvy, this.apyj.apvz);
            }
        } else {
            this.apyj.mxx();
        }
    }
}

