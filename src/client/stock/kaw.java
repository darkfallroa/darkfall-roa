// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFComponent;

public class kaw
implements ndk {
    final /* synthetic */ SFComponent axgy;

    public kaw(SFComponent sFComponent) {
        this.axgy = sFComponent;
    }

    @Override
    public final void observeEvent() {
        if (!this.axgy.Initialized) {
            return;
        }
        this.axgy.oxn();
    }
}

