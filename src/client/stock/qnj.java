// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.util.SFGUID;

public class qnj
implements ndk {
    final /* synthetic */ SFGUID clhs;
    final /* synthetic */ String clht;
    final /* synthetic */ SFComponentClanRoster cgfz;

    public qnj(SFComponentClanRoster sFComponentClanRoster, SFGUID sFGUID, String string) {
        this.cgfz = sFComponentClanRoster;
        this.clhs = sFGUID;
        this.clht = string;
    }

    @Override
    public void observeEvent() {
        this.cgfz.aae(this.clhs, this.clht, false);
    }
}

