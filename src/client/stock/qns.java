// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qns
implements ndk {
    final /* synthetic */ SFComponentClanRoster cggw;

    public qns(SFComponentClanRoster sFComponentClanRoster) {
        this.cggw = sFComponentClanRoster;
    }

    @Override
    public void observeEvent() {
        this.cggw.cgdt.bgn(!this.cggw.cgdt.ptk());
        this.cggw.cgeq = this.cggw.cgdt.ptk();
        this.cggw.mxp();
    }
}

