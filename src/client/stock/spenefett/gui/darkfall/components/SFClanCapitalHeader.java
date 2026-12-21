// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gui.darkfall.components;

import spenefett.gui.darkfall.components.SFClanCapitalHeader$Kind;

public final class SFClanCapitalHeader {
    private SFClanCapitalHeader() {
    }

    public static SFClanCapitalHeader$Kind abp(String string, boolean bl) {
        boolean bl2;
        boolean bl3 = bl2 = string != null && !string.isEmpty();
        if (bl2) {
            return bl ? SFClanCapitalHeader$Kind.PENDING : SFClanCapitalHeader$Kind.NEAR;
        }
        return bl ? SFClanCapitalHeader$Kind.CLEARED : SFClanCapitalHeader$Kind.NONE;
    }
}

