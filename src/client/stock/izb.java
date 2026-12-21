// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.components.SFComponentTextScroller;

public class izb
implements ndk {
    final /* synthetic */ SFComponentTextScroller asuz;

    public izb(SFComponentTextScroller sFComponentTextScroller) {
        this.asuz = sFComponentTextScroller;
    }

    @Override
    public void observeEvent() {
        this.asuz.tick();
    }
}

