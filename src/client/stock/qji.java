// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;

class qji
implements ndk {
    final /* synthetic */ SFAbilityEntry cfhh;
    final /* synthetic */ qjg cfhi;

    qji(qjg qjg2, SFAbilityEntry sFAbilityEntry) {
        this.cfhi = qjg2;
        this.cfhh = sFAbilityEntry;
    }

    @Override
    public final void observeEvent() {
        this.cfhi.aan(this.cfhh);
    }
}

