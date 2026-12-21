// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentVaultStatisticsTab;
import spenefett.util.IObserverTableHeaderButton;
import spenefett.util.IObserverTableHeaderButton$SortOrder;

public class laa
implements IObserverTableHeaderButton {
    final /* synthetic */ SFComponentVaultStatisticsTab bbab;

    public laa(SFComponentVaultStatisticsTab sFComponentVaultStatisticsTab) {
        this.bbab = sFComponentVaultStatisticsTab;
    }

    @Override
    public void aaa(int n, IObserverTableHeaderButton$SortOrder iObserverTableHeaderButton$SortOrder) {
        this.bbab.azcg = n;
        this.bbab.azck = iObserverTableHeaderButton$SortOrder;
        this.bbab.prv();
    }
}

