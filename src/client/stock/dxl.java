// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.module.SFModuleBase$ModuleStates;

public class dxl {
    public static final /* synthetic */ int[] aail;

    static {
        aail = new int[SFModuleBase$ModuleStates.values().length];
        try {
            dxl.aail[SFModuleBase$ModuleStates.MODULE_STATE_CONSTRUCTION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxl.aail[SFModuleBase$ModuleStates.MODULE_STATE_READY.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxl.aail[SFModuleBase$ModuleStates.MODULE_STATE_RUNNING.ordinal()] = 3;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxl.aail[SFModuleBase$ModuleStates.MODULE_STATE_PREPARING_FOR_DESTRUCTION.ordinal()] = 4;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            dxl.aail[SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION.ordinal()] = 5;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

