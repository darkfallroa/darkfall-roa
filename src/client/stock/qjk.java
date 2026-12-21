// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;

class qjk
implements ndk {
    final /* synthetic */ qjl cfhl;
    final /* synthetic */ qjl cfhm;
    final /* synthetic */ SFAbilityEntry cfhn;
    final /* synthetic */ kvo cfho;
    final /* synthetic */ int cfhp;
    final /* synthetic */ qjg cfhq;

    qjk(qjg qjg2, qjl qjl2, qjl qjl3, SFAbilityEntry sFAbilityEntry, kvo kvo2, int n) {
        this.cfhq = qjg2;
        this.cfhl = qjl2;
        this.cfhm = qjl3;
        this.cfhn = sFAbilityEntry;
        this.cfho = kvo2;
        this.cfhp = n;
    }

    @Override
    public final void observeEvent() {
        boolean bl;
        boolean bl2 = this.cfhl != null && this.cfhl.own() || this.cfhm.own();
        boolean bl3 = bl = this.cfhq.cfhb != null && this.cfhq.cfhb.intValue() == this.cfhn.uxv();
        if (bl2 && !bl) {
            this.cfhq.aab(this.cfho, qjg.cfgp);
        } else {
            this.cfhq.ejf(this.cfhp);
        }
    }
}

