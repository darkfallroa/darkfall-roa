// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.abilities.SFComponentAbilitiesListPanel;

public class qya
implements ndk {
    final /* synthetic */ qjr cjzq;
    final /* synthetic */ SFComponentAbilitiesListPanel cjzv;

    public qya(SFComponentAbilitiesListPanel sFComponentAbilitiesListPanel, qjr qjr2) {
        this.cjzv = sFComponentAbilitiesListPanel;
        this.cjzq = qjr2;
    }

    @Override
    public final void observeEvent() {
        this.cjzv.aac(this.cjzq);
    }
}

