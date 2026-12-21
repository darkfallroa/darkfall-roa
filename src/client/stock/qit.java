// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFAbilityEntry;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qit
implements ndk {
    final /* synthetic */ SFAbilityEntry cjzk;
    final /* synthetic */ qjl cjzl;
    final /* synthetic */ kvo cjzm;
    final /* synthetic */ int cjzn;
    final /* synthetic */ int cjzo;
    final /* synthetic */ SFComponentAbilitiesListPanel cjzp;

    public qit(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel, SFAbilityEntry sFAbilityEntry, qjl qjl2, kvo kvo2, int n, int n2) {
        this.cjzp = sFComponentAbilitiesListPanel;
        this.cjzk = sFAbilityEntry;
        this.cjzl = qjl2;
        this.cjzm = kvo2;
        this.cjzn = n;
        this.cjzo = n2;
    }

    @Override
    public final void observeEvent() {
        boolean bl;
        boolean bl2 = bl = this.cjzp.cfeq != null && this.cjzk.cezr.aac(this.cjzp.cfeq);
        if (this.cjzl.own() && !bl) {
            this.cjzp.aab(this.cjzm, SFComponentAbilitiesListPanel.cfdq);
        } else {
            this.cjzp.ala(this.cjzn, this.cjzo);
        }
    }
}

