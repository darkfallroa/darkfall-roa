// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFHudBarLayout$Slot;

class rup
implements ndk {
    final /* synthetic */ SFHudBarLayout$Slot crol;
    final /* synthetic */ qpr crom;

    rup(qpr qpr2, SFHudBarLayout$Slot sFHudBarLayout$Slot) {
        this.crom = qpr2;
        this.crol = sFHudBarLayout$Slot;
    }

    @Override
    public void observeEvent() {
        this.crom.aaa(this.crol);
    }
}

