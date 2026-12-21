// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanRoster;
import spenefett.util.SFGUID;

public class qnq
implements ndk {
    final /* synthetic */ kdw[] cggq;
    final /* synthetic */ SFGUID clhz;
    final /* synthetic */ boolean clia;
    final /* synthetic */ SFComponentClanRoster cggr;

    public qnq(SFComponentClanRoster sFComponentClanRoster, kdw[] kdwArray, SFGUID sFGUID, boolean bl) {
        this.cggr = sFComponentClanRoster;
        this.cggq = kdwArray;
        this.clhz = sFGUID;
        this.clia = bl;
    }

    @Override
    public void observeEvent() {
        kup kup2 = (kup)this.cggq[0].pcu();
        if (kup2.poq() != SFComponentClanRoster.cger) {
            return;
        }
        this.cggr.abv(this.clhz, this.clia);
    }
}

