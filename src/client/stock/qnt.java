// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qnt
implements ndk {
    final /* synthetic */ SFComponentClanRoster cggx;

    public qnt(SFComponentClanRoster sFComponentClanRoster) {
        this.cggx = sFComponentClanRoster;
    }

    @Override
    public void observeEvent() {
        if (this.cggx.axwy > 1) {
            --this.cggx.axwy;
            this.cggx.vdd();
            this.cggx.pjf();
        }
    }
}

