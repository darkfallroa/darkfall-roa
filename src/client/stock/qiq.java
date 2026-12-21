// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qiq
implements Comparator {
    public qiq(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aac(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        return sFAbilityEntry.cezt.compareToIgnoreCase(sFAbilityEntry2.cezt);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aac((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

