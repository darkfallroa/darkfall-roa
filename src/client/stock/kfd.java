// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans;
import spenefett.gui.framework.components.NewWindowComponents.SFComponentBrowseClans$PageDirection;

public class kfd
implements ndk {
    final /* synthetic */ SFComponentBrowseClans axxf;

    public kfd(SFComponentBrowseClans sFComponentBrowseClans) {
        this.axxf = sFComponentBrowseClans;
    }

    @Override
    public void observeEvent() {
        this.axxf.aaa(SFComponentBrowseClans$PageDirection.backward);
    }
}

