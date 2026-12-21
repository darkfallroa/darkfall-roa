// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanMemberOperations;
import spenefett.gui.framework.components.SFComponentClanManagement;
import spenefett.util.SFGUID;

public class kmu
implements ndk {
    final /* synthetic */ SFGUID cgbs;
    final /* synthetic */ SFComponentClanManagement azfq;

    public kmu(SFComponentClanManagement sFComponentClanManagement, SFGUID sFGUID) {
        this.azfq = sFComponentClanManagement;
        this.cgbs = sFGUID;
    }

    @Override
    public void observeEvent() {
        this.azfq.aaa(this.cgbs, SFClanMemberOperations.MemberJoin);
    }
}

