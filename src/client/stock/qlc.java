// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFAbilityEntry$Kind;

class qlc
implements ndq {
    final /* synthetic */ qkv cusw;

    qlc(qkv qkv2) {
        this.cusw = qkv2;
    }

    public final void abl(SFAbilityEntry sFAbilityEntry) {
        if (sFAbilityEntry.cezs == SFAbilityEntry$Kind.CRAFTING_SKILL) {
            this.cusw.cfoj.aal(sFAbilityEntry);
            return;
        }
        this.cusw.ciui = sFAbilityEntry;
        this.cusw.cfol.aac(sFAbilityEntry);
    }

    @Override
    public /* synthetic */ void aay(Object object) {
        this.abl((SFAbilityEntry)object);
    }
}

