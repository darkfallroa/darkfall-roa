// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.components.SFComponentViewslit;

public class las
implements ndk {
    static final /* synthetic */ boolean bbcd;
    final /* synthetic */ SFComponentViewslit bbce;

    public las(SFComponentViewslit sFComponentViewslit) {
        this.bbce = sFComponentViewslit;
    }

    @Override
    public final void observeEvent() {
        if (!bbcd && !this.bbce.Initialized) {
            throw new AssertionError();
        }
        this.bbce.psb();
    }

    static {
        bbcd = !SFComponentViewslit.class.desiredAssertionStatus();
    }
}

