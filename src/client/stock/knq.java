// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanNewsTab;
import spenefett.gui.framework.components.SFComponentClanNewsTab$PageDirection;

public class knq
implements ndk {
    final /* synthetic */ SFComponentClanNewsTab azik;

    public knq(SFComponentClanNewsTab sFComponentClanNewsTab) {
        this.azik = sFComponentClanNewsTab;
    }

    @Override
    public void observeEvent() {
        this.azik.aaa(SFComponentClanNewsTab$PageDirection.forward);
    }
}

