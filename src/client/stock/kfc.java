// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans$PageDirection;

public class kfc
implements ndk {
    final /* synthetic */ SFComponentBrowseClans axxe;

    public kfc(SFComponentBrowseClans sFComponentBrowseClans) {
        this.axxe = sFComponentBrowseClans;
    }

    @Override
    public void observeEvent() {
        this.axxe.aaa(SFComponentBrowseClans$PageDirection.forward);
    }
}

