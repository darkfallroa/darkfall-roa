// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab;
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab$PageDirection;

public class lac
implements ndk {
    final /* synthetic */ SFComponentVaultStatisticsTab bbad;

    public lac(SFComponentVaultStatisticsTab sFComponentVaultStatisticsTab) {
        this.bbad = sFComponentVaultStatisticsTab;
    }

    @Override
    public void observeEvent() {
        this.bbad.aaa(SFComponentVaultStatisticsTab$PageDirection.backward);
    }
}

