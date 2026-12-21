// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;

public class qno
implements ndk {
    final /* synthetic */ kdw[] cggk;
    final /* synthetic */ SFComponentClanRoster cggo;

    public qno(SFComponentClanRoster sFComponentClanRoster, kdw[] kdwArray) {
        this.cggo = sFComponentClanRoster;
        this.cggk = kdwArray;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.cggk[0].pcu();
        if (kup2.poq() != SFComponentClanRoster.cger) {
            return;
        }
        this.cggo.cgdr.odb();
    }
}

