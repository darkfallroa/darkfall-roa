// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.gamelogic.framework.clientcontrol;

import spenefett.gamelogic.framework.clientcontrol.SFGamelogicServerStatus$States;

public class SFGamelogicServerStatus {
    private static SFGamelogicServerStatus dlz;
    private SFGamelogicServerStatus$States dma = SFGamelogicServerStatus$States.INITIALIZED;

    private SFGamelogicServerStatus() {
    }

    public static SFGamelogicServerStatus atr() {
        if (dlz == null) {
            dlz = new SFGamelogicServerStatus();
        }
        return dlz;
    }

    public boolean ats() {
        return this.dma == SFGamelogicServerStatus$States.PERSISTENCE_LOADED;
    }

    public void aaa(SFGamelogicServerStatus$States sFGamelogicServerStatus$States) {
        if (sFGamelogicServerStatus$States == null) {
            String string = "State is null.";
            assert (false) : "State is null.";
            nhv.aav(5, this.getClass().getSimpleName(), "setState() : State is null.");
            return;
        }
        if (this.dma != null && sFGamelogicServerStatus$States.ordinal() < this.dma.ordinal()) {
            String string = "NewState [" + String.valueOf((Object)sFGamelogicServerStatus$States) + "] has a lower ordinal than current state [" + String.valueOf((Object)this.dma) + "]";
            assert (false) : string;
            nhv.aav(5, this.getClass().getSimpleName(), "setState() : " + string);
            return;
        }
        this.dma = sFGamelogicServerStatus$States;
    }
}

