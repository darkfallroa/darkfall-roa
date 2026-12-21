// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanNewsTab;
import spenefett.util.IObserverTableHeaderButton;

public class knx
implements IObserverTableHeaderButton {
    final /* synthetic */ SFComponentClanNewsTab azir;

    public knx(SFComponentClanNewsTab sFComponentClanNewsTab) {
        this.azir = sFComponentClanNewsTab;
    }

    @Override
    public void aaa(int n, IObserverTableHeaderButton.SortOrder sortOrder) {
        this.azir.azcg = n;
        this.azir.azck = sortOrder;
        this.azir.pjo();
    }
}

