// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qir
implements ndk {
    final /* synthetic */ SFComponentAbilitiesListPanel cffg;

    public qir(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
        this.cffg = sFComponentAbilitiesListPanel;
    }

    @Override
    public final void observeEvent() {
        if (this.cffg.cfew != null) {
            this.cffg.cfew.observeEvent();
        }
    }
}

