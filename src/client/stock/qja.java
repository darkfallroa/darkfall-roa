// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qja
implements ndk {
    final /* synthetic */ SFComponentAbilitiesListPanel ciug;

    public qja(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
        this.ciug = sFComponentAbilitiesListPanel;
    }

    @Override
    public final void observeEvent() {
        if (this.ciug.cfew != null) {
            this.ciug.cfew.observeEvent();
        }
    }
}

