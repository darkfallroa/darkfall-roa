// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;

class sdq
implements Comparator {
    sdq(qkv qkv2) {
    }

    public final int aag(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        int n;
        int n2 = qkv.aaq(sFAbilityEntry);
        if (n2 != (n = qkv.aaq(sFAbilityEntry2))) {
            return n2 - n;
        }
        return sFAbilityEntry.cezt.compareToIgnoreCase(sFAbilityEntry2.cezt);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aag((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

