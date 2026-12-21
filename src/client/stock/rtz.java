// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.message.gui.SFMessageGuiPersist$DIRECTION;

public class rtz {
    static final /* synthetic */ int[] crla;

    static {
        crla = new int[SFMessageGuiPersist$DIRECTION.values().length];
        try {
            rtz.crla[SFMessageGuiPersist$DIRECTION.LOAD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rtz.crla[SFMessageGuiPersist$DIRECTION.SAVE.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

