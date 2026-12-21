// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qjc
implements Comparator {
    public qjc(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aad(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        return Double.compare(sFAbilityEntry.cfaf, sFAbilityEntry2.cfaf);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aad((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

