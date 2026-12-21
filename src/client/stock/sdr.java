// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import java.util.Comparator;
import java.util.List;
import spenefett.gui.darkfall.abilities.SFAbilityEntry;

class sdr
implements Comparator {
    final /* synthetic */ List cuta;

    sdr(qkv qkv2, List list) {
        this.cuta = list;
    }

    public final int aah(SFAbilityEntry sFAbilityEntry, SFAbilityEntry sFAbilityEntry2) {
        return qkv.aaa(this.cuta, sFAbilityEntry.cezr) - qkv.aaa(this.cuta, sFAbilityEntry2.cezr);
    }

    public /* synthetic */ int compare(Object object, Object object2) {
        return this.aah((SFAbilityEntry)object, (SFAbilityEntry)object2);
    }
}

