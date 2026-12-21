// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.message.gui;

import spenefett.gamelogic.message.gui.SFMessageGuiPersist$DIRECTION;
import spenefett.util.SFGUID;

public class SFMessageGuiPersist
extends fpu {
    public SFMessageGuiPersist$DIRECTION ahyi;

    public static SFMessageGuiPersist aaa(ndj ndj2, SFGUID sFGUID, SFGUID sFGUID2, SFMessageGuiPersist$DIRECTION sFMessageGuiPersist$DIRECTION) {
        SFMessageGuiPersist sFMessageGuiPersist = (SFMessageGuiPersist)ndj2.atl(2573);
        sFMessageGuiPersist.aok = sFGUID;
        sFMessageGuiPersist.ssa = sFGUID2;
        sFMessageGuiPersist.ahyi = sFMessageGuiPersist$DIRECTION;
        return sFMessageGuiPersist;
    }

    public SFMessageGuiPersist() {
        super(2573);
    }
}

