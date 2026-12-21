// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qje
implements Comparator {
    public qje(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
    }

    public final int aab(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        double d = sFAbilityEntry.cfag == null ? -1.0 : sFAbilityEntry.cfag;
        double d2 = sFAbilityEntry2.cfag == null ? -1.0 : sFAbilityEntry2.cfag;
        return Double.compare(d, d2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aab((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

