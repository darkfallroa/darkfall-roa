// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gamelogic.framework.task.SFTaskDefinition$TaskTypes;

class ccd {
    static final /* synthetic */ int[] ofj;

    static {
        ofj = new int[SFTaskDefinition$TaskTypes.values().length];
        try {
            ccd.ofj[SFTaskDefinition$TaskTypes.KILL_TASK.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ccd.ofj[SFTaskDefinition$TaskTypes.GATHER_TASK.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ccd.ofj[SFTaskDefinition$TaskTypes.USE_SKILL_ON_OBJECT_TASK.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            ccd.ofj[SFTaskDefinition$TaskTypes.COMPLEX_TASK.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

