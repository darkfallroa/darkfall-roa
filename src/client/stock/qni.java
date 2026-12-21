// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.util.SFGUID;

public class qni
implements ndk {
    final /* synthetic */ SFGUID clhr;
    final /* synthetic */ SFComponentClanRoster cgfx;

    public qni(SFComponentClanRoster sFComponentClanRoster, SFGUID sFGUID) {
        this.cgfx = sFComponentClanRoster;
        this.clhr = sFGUID;
    }

    @Override
    public void observeEvent() {
        if (this.cgfx.cgds != null) {
            this.cgfx.cgds.bqi(this.clhr);
        }
    }
}

