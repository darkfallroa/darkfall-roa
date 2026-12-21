// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.clan.SFClanTag;
import spenefett.gui.framework.components.charactereffects.SFComponentClanOverview;

public class smd
implements ndk {
    final /* synthetic */ SFClanTag cxbs;
    final /* synthetic */ SFComponentClanOverview cxbt;

    public smd(SFComponentClanOverview sFComponentClanOverview, SFClanTag sFClanTag) {
        this.cxbt = sFComponentClanOverview;
        this.cxbs = sFClanTag;
    }

    @Override
    public void observeEvent() {
        this.cxbt.aaa(this.cxbs);
    }
}

