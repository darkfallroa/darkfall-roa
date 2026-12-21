// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qjd
implements Comparator {
    public qjd(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aae(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        return SFComponentAbilitiesListPanel.aaj(sFAbilityEntry).compareToIgnoreCase(SFComponentAbilitiesListPanel.aaj(sFAbilityEntry2));
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aae((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

