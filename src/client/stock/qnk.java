// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.util.SFGUID;

public class qnk
implements ndk {
    final /* synthetic */ SFGUID cgga;
    final /* synthetic */ String cggb;
    final /* synthetic */ SFComponentClanRoster cggc;

    public qnk(SFComponentClanRoster sFComponentClanRoster, SFGUID sFGUID, String string) {
        this.cggc = sFComponentClanRoster;
        this.cgga = sFGUID;
        this.cggb = string;
    }

    @Override
    public void observeEvent() {
        this.cggc.aae(this.cgga, this.cggb, true);
    }
}

