// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.managers.SFManagerForTerritoryControl$LAWLESS_SETTINGS;

class iyw
implements ndk {
    final /* synthetic */ iys asub;

    iyw(iys iys2) {
        this.asub = iys2;
    }

    @Override
    public void observeEvent() {
        if (this.asub.astw != this.asub.npu().aogn.ood()) {
            boolean bl = this.asub.astw == SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWLESS || this.asub.astw == SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWFUL_LAWLESS;
            boolean bl2 = this.asub.astw == SFManagerForTerritoryControl$LAWLESS_SETTINGS.LAWLESS;
            this.asub.npu().aogn.aab(bl, bl2, this.asub.agkw);
            this.asub.npu().aogn.ogb();
        }
    }
}

