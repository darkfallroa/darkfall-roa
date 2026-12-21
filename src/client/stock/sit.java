// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentEmotePanel$Tab;

class sit
implements ndk {
    final /* synthetic */ SFComponentEmotePanel$Tab cvzb;
    final /* synthetic */ jub cvzc;

    sit(jub jub2, SFComponentEmotePanel$Tab sFComponentEmotePanel$Tab) {
        this.cvzc = jub2;
        this.cvzb = sFComponentEmotePanel$Tab;
    }

    @Override
    public final void observeEvent() {
        this.cvzc.aaa(this.cvzb, true);
    }
}

