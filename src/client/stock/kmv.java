// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gui.framework.components.SFComponentClanManagement;
import spenefett.util.SFGUID;

public class kmv
implements ndk {
    final /* synthetic */ SFGUID cgbt;
    final /* synthetic */ SFComponentClanManagement azfr;

    public kmv(SFComponentClanManagement sFComponentClanManagement, SFGUID sFGUID) {
        this.azfr = sFComponentClanManagement;
        this.cgbt = sFGUID;
    }

    @Override
    public void observeEvent() {
        this.azfr.aaa(this.cgbt, SFClanMemberOperations.ApplicationRejected);
    }
}

