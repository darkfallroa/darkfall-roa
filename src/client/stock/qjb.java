// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel$ListMode;
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel$SortColumn;

public class qjb
implements ndk {
    final /* synthetic */ SFComponentAbilitiesListPanel$SortColumn cjzy;
    final /* synthetic */ SFComponentAbilitiesListPanel cjzz;

    public qjb(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel, SFComponentAbilitiesListPanel$SortColumn sortColumn) {
        this.cjzz = sFComponentAbilitiesListPanel;
        this.cjzy = sortColumn;
    }

    @Override
    public final void observeEvent() {
        if (this.cjzy == SFComponentAbilitiesListPanel$SortColumn.EFFECT && this.cjzz.cfem == SFComponentAbilitiesListPanel$ListMode.ABILITIES) {
            this.cjzz.uyi();
        } else if (this.cjzy == SFComponentAbilitiesListPanel$SortColumn.LEVEL && this.cjzz.cfem == SFComponentAbilitiesListPanel$ListMode.RECIPES && !this.cjzz.yai().csub) {
            this.cjzz.aaa(SFComponentAbilitiesListPanel$SortColumn.REQUIREMENT);
        } else if (this.cjzy == SFComponentAbilitiesListPanel$SortColumn.LEVEL && this.cjzz.cfem == SFComponentAbilitiesListPanel$ListMode.RECIPES) {
            this.cjzz.uyl();
        } else {
            this.cjzz.aaa(this.cjzy);
        }
    }
}

