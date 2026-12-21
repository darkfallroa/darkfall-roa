// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.SFGuiDarkfall;
import spenefett.gui.darkfall.managers.SFManagerForCharacter;

class lbs
implements ndk {
    final /* synthetic */ lbl bbfx;

    lbs(lbl lbl2) {
        this.bbfx = lbl2;
    }

    @Override
    public void observeEvent() {
        SFManagerForCharacter sFManagerForCharacter = ((SFGuiDarkfall)this.bbfx.axfv).mfz().aofz;
        sFManagerForCharacter.odd();
        sFManagerForCharacter.ode();
    }
}

