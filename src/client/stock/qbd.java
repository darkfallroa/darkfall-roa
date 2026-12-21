// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;

class qbd {
    static final /* synthetic */ int[] ccws;

    static {
        ccws = new int[SFTaskDefinition$TaskTypes.values().length];
        try {
            qbd.ccws[SFTaskDefinition$TaskTypes.KILL_TASK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qbd.ccws[SFTaskDefinition$TaskTypes.USE_SKILL_ON_OBJECT_TASK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qbd.ccws[SFTaskDefinition$TaskTypes.GATHER_TASK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            qbd.ccws[SFTaskDefinition$TaskTypes.COMPLEX_TASK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

