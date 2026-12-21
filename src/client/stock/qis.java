// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qis
implements ndk {
    final /* synthetic */ SFAbilityEntry citt;
    final /* synthetic */ SFComponentAbilitiesListPanel city;

    public qis(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel, SFAbilityEntry sFAbilityEntry) {
        this.city = sFComponentAbilitiesListPanel;
        this.citt = sFAbilityEntry;
    }

    @Override
    public final void observeEvent() {
        this.city.aak(this.citt);
    }
}

