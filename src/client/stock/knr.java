// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentClanNewsTab;
import spenefett.gui.framework.components.SFComponentClanNewsTab$PageDirection;

public class knr
implements ndk {
    final /* synthetic */ SFComponentClanNewsTab azil;

    public knr(SFComponentClanNewsTab sFComponentClanNewsTab) {
        this.azil = sFComponentClanNewsTab;
    }

    @Override
    public void observeEvent() {
        this.azil.aaa(SFComponentClanNewsTab$PageDirection.backward);
    }
}

