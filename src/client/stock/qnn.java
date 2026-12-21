// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.util.SFGUID;

public class qnn
implements ndk {
    final /* synthetic */ kdw[] clhv;
    final /* synthetic */ SFGUID clhw;
    final /* synthetic */ int clhx;
    final /* synthetic */ int clhy;
    final /* synthetic */ SFComponentClanRoster cggj;

    public qnn(SFComponentClanRoster sFComponentClanRoster, kdw[] kdwArray, SFGUID sFGUID, int n, int n2) {
        this.cggj = sFComponentClanRoster;
        this.clhv = kdwArray;
        this.clhw = sFGUID;
        this.clhx = n;
        this.clhy = n2;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.clhv[0].pcu();
        if (kup2.poq() != SFComponentClanRoster.cger) {
            return;
        }
        this.cggj.cgdr.aaa(new SFGUID[]{this.clhw}, new int[]{this.clhx}, new int[]{this.clhy});
    }
}

