// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qip
implements ndk {
    final /* synthetic */ SFComponentAbilitiesListPanel cits;

    public qip(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
        this.cits = sFComponentAbilitiesListPanel;
    }

    @Override
    public final void observeEvent() {
        this.cits.cstf = false;
        if (this.cits.ouu()) {
            this.cits.yal();
        }
    }
}

