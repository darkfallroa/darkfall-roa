// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.charactereffects.SFComponentClanOverview;

public class lby
implements ndk {
    final /* synthetic */ SFComponentClanOverview bbgv;

    public lby(SFComponentClanOverview sFComponentClanOverview) {
        this.bbgv = sFComponentClanOverview;
    }

    @Override
    public void observeEvent() {
        if (this.bbgv.clic != null) {
            this.bbgv.wfo();
        }
    }
}

