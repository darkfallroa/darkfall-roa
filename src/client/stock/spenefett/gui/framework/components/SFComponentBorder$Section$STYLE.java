// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.framework.components;

import spenefett.gui.framework.components.SFComponentBorder;
import spenefett.gui.framework.components.SFComponentBorder$Section$STYLE$BehaviorEnum;
import spenefett.gui.framework.components.SFComponentBorder$SelectorOfSection;

public final class SFComponentBorder$Section$STYLE {
    public final SFComponentBorder$SelectorOfSection ayyj;
    public final nkh ayyk;
    public final ndd ayyl;
    public final SFComponentBorder$Section$STYLE$BehaviorEnum ayym;
    static final /* synthetic */ boolean ayyn;

    public SFComponentBorder$Section$STYLE(SFComponentBorder$SelectorOfSection sFComponentBorder$SelectorOfSection, nkh nkh2, ndd ndd2, SFComponentBorder$Section$STYLE$BehaviorEnum sFComponentBorder$Section$STYLE$BehaviorEnum) {
        if (!ayyn && sFComponentBorder$SelectorOfSection == null) {
            throw new AssertionError();
        }
        if (!ayyn && nkh2 == null) {
            throw new AssertionError();
        }
        if (!ayyn && sFComponentBorder$Section$STYLE$BehaviorEnum == null) {
            throw new AssertionError();
        }
        this.ayyj = sFComponentBorder$SelectorOfSection;
        this.ayyk = nkh2;
        this.ayyl = ndd2;
        this.ayym = sFComponentBorder$Section$STYLE$BehaviorEnum;
    }

    static {
        ayyn = !SFComponentBorder.class.desiredAssertionStatus();
    }
}

