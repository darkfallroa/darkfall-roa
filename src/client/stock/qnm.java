// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qnm
implements ndk {
    final /* synthetic */ jjm cggg;
    final /* synthetic */ SFComponentClanRoster cggh;

    public qnm(SFComponentClanRoster sFComponentClanRoster, jjm jjm2) {
        this.cggh = sFComponentClanRoster;
        this.cggg = jjm2;
    }

    @Override
    public void observeEvent() {
        this.cggh.aac(this.cggg);
    }
}

