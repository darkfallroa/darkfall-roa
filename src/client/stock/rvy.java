// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants;
import spenefett.gui.darkfall.IObserverForItems;
import spenefett.gui.darkfall.IObserverForItems$Type;
import spenefett.util.SFGamelogicInfo;

class rvy
implements IObserverForItems {
    final /* synthetic */ hwh csha;

    rvy(hwh hwh2) {
        this.csha = hwh2;
    }

    @Override
    public void aaa(IObserverForItems$Type iObserverForItems$Type, hrv hrv2) {
        if (iObserverForItems$Type.equals((Object)IObserverForItems$Type.Created) && SFGamelogicInfo.sby().adz(hrv2.aobs.Type, SFResourceConstants.urt)) {
            this.csha.aowb = hrv2;
        }
        this.csha.imx();
    }
}

