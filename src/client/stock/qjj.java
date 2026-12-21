// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;

class qjj
implements ndk {
    final /* synthetic */ SFAbilityEntry cfhj;
    final /* synthetic */ qjg cfhk;

    qjj(qjg qjg2, SFAbilityEntry sFAbilityEntry) {
        this.cfhk = qjg2;
        this.cfhj = sFAbilityEntry;
    }

    @Override
    public final void observeEvent() {
        long l = System.currentTimeMillis();
        int n = this.cfhj.uxv();
        boolean bl = this.cfhk.cfhf != null && this.cfhk.cfhf == n && l - this.cfhk.cfhe <= 400L;
        this.cfhk.cfhe = l;
        this.cfhk.cfhf = n;
        this.cfhk.aak(this.cfhj);
        if (bl && qjg.aam(this.cfhj)) {
            this.cfhk.aan(this.cfhj);
        }
    }
}

