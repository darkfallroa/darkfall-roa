// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;

class qxy
implements Comparator {
    qxy(qii qii2) {
    }

    public final int aaa(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        double d = sFAbilityEntry.cfag == null ? -1.0 : sFAbilityEntry.cfag;
        double d2 = sFAbilityEntry2.cfag == null ? -1.0 : sFAbilityEntry2.cfag;
        return Double.compare(d, d2);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aaa((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

