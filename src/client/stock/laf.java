// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab;

public class laf
implements lfk {
    final /* synthetic */ SFComponentVaultStatisticsTab bbag;

    public laf(SFComponentVaultStatisticsTab sFComponentVaultStatisticsTab) {
        this.bbag = sFComponentVaultStatisticsTab;
    }

    @Override
    public void cys(int n) {
        this.dfu(n);
    }

    private void dfu(int n) {
        this.bbag.azcn = n;
        this.bbag.prv();
    }
}

