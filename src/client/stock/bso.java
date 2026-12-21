// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.event.SFGlobalEvent;
import spenefett.gamelogic.framework.object.event.SFGlobalEventSFX;
import spenefett.gamelogic.framework.object.event.SFGlobalEventType;

public class bso {
    public static SFGlobalEvent aaa(SFGlobalEventType sFGlobalEventType) {
        switch (sFGlobalEventType) {
            case SFX_FIREWORKS: {
                return new SFGlobalEventSFX(sFGlobalEventType);
            }
        }
        return null;
    }

    private bso() {
    }
}

