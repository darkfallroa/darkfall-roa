// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qng
implements ndk {
    final /* synthetic */ String clhq;
    final /* synthetic */ SFComponentClanRoster cgfu;

    public qng(SFComponentClanRoster sFComponentClanRoster, String string) {
        this.cgfu = sFComponentClanRoster;
        this.clhq = string;
    }

    @Override
    public void observeEvent() {
        this.cgfu.cgdq.anur.anyj.baa(this.clhq);
    }
}

