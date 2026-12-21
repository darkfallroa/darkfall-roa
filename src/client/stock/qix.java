// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qix
implements ndk {
    final /* synthetic */ SFComponentAbilitiesListPanel cjzx;

    public qix(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel) {
        this.cjzx = sFComponentAbilitiesListPanel;
    }

    @Override
    public void observeEvent() {
        int n = this.cjzx.vwz();
        if (n == 0) {
            return;
        }
        if (this.cjzx.lyt().ceyz.ejb(n)) {
            this.cjzx.lyt().ceyz.ejd(n);
        } else {
            this.cjzx.lyt().ceyz.ejc(n);
        }
        this.cjzx.vxa();
    }
}

