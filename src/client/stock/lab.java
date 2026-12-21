// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab;
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab$PageDirection;

public class lab
implements ndk {
    final /* synthetic */ SFComponentVaultStatisticsTab bbac;

    public lab(SFComponentVaultStatisticsTab sFComponentVaultStatisticsTab) {
        this.bbac = sFComponentVaultStatisticsTab;
    }

    @Override
    public void observeEvent() {
        this.bbac.aaa(SFComponentVaultStatisticsTab$PageDirection.forward);
    }
}

