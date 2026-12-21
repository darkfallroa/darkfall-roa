// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.darkfall.globalmarket.SFComponentMarketOtherFilterSection;
import spenefett.gui.darkfall.globalmarket.SFComponentMarketOtherFilterSection$TileOption;

public class jgf
implements ndk {
    public final SFComponentMarketOtherFilterSection$TileOption atsj;
    final /* synthetic */ SFComponentMarketOtherFilterSection atsk;

    public jgf(SFComponentMarketOtherFilterSection sFComponentMarketOtherFilterSection, SFComponentMarketOtherFilterSection$TileOption tileOption) {
        this.atsk = sFComponentMarketOtherFilterSection;
        this.atsj = tileOption;
    }

    @Override
    public void observeEvent() {
        ldc ldc2 = (ldc)this.atsk.atrx.get((Object)this.atsj);
        if (ldc2 == null) {
            return;
        }
        int n = ldc2.bbks.pca();
        SFComponentMarketOtherFilterSection$TileOption sFComponentMarketOtherFilterSection$TileOption = SFComponentMarketOtherFilterSection$TileOption.VALUES[n];
        this.atsk.eyr = sFComponentMarketOtherFilterSection$TileOption.getTileID();
    }
}

