// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.object.resource.SFResourceConstants$SpawnClass;

class rgc {
    static final /* synthetic */ int[] cmoh;

    static {
        cmoh = new int[SFResourceConstants$SpawnClass.values().length];
        try {
            rgc.cmoh[SFResourceConstants$SpawnClass.VERY_HARD.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rgc.cmoh[SFResourceConstants$SpawnClass.HARD.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            rgc.cmoh[SFResourceConstants$SpawnClass.MEDIUM.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

