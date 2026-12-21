// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.city.SFCityBuildingOperationType;

class ido
implements ndk {
    final /* synthetic */ idl aptc;

    ido(idl idl2) {
        this.aptc = idl2;
    }

    @Override
    public final void observeEvent() {
        this.aptc.aaa(SFCityBuildingOperationType.Build);
    }
}

