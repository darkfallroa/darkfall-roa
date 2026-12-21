// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qnl
implements ndk {
    final /* synthetic */ jjm clhu;
    final /* synthetic */ SFComponentClanRoster cggf;

    public qnl(SFComponentClanRoster sFComponentClanRoster, jjm jjm2) {
        this.cggf = sFComponentClanRoster;
        this.clhu = jjm2;
    }

    @Override
    public void observeEvent() {
        this.cggf.aab(this.clhu);
    }
}

