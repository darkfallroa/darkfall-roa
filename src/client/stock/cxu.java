// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.physicalobject.teleporters.strategy.SFDynamicPortalType;

class cxu {
    static final /* synthetic */ int[] skc;

    static {
        skc = new int[SFDynamicPortalType.values().length];
        try {
            cxu.skc[SFDynamicPortalType.TUTORIAL_ISLAND_EXIT.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            cxu.skc[SFDynamicPortalType.TIMED_TELEPORT.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

