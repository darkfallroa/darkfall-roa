// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;

class idp
implements ndk {
    final /* synthetic */ idl aptd;

    idp(idl idl2) {
        this.aptd = idl2;
    }

    @Override
    public final void observeEvent() {
        this.aptd.aaa(SFCityBuildingOperationType.Upgrade);
    }
}

