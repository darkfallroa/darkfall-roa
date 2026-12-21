// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
package spenefett.module;

public final class SFModuleBase$ModuleStates
extends Enum {
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_UNITIALIZED = new SFModuleBase$ModuleStates("MODULE_STATE_UNITIALIZED", 0);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_CONSTRUCTION = new SFModuleBase$ModuleStates("MODULE_STATE_CONSTRUCTION", 1);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_SETUP = new SFModuleBase$ModuleStates("MODULE_STATE_SETUP", 2);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_READY = new SFModuleBase$ModuleStates("MODULE_STATE_READY", 3);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_RUNNING = new SFModuleBase$ModuleStates("MODULE_STATE_RUNNING", 4);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_RESTARTING = new SFModuleBase$ModuleStates("MODULE_STATE_RESTARTING", 5);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_CHANGINGLEVEL = new SFModuleBase$ModuleStates("MODULE_STATE_CHANGINGLEVEL", 6);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_DESTRUCTION = new SFModuleBase$ModuleStates("MODULE_STATE_DESTRUCTION", 7);
    public static final /* enum */ SFModuleBase$ModuleStates MODULE_STATE_PREPARING_FOR_DESTRUCTION = new SFModuleBase$ModuleStates("MODULE_STATE_PREPARING_FOR_DESTRUCTION", 8);
    private static final /* synthetic */ SFModuleBase$ModuleStates[] biyi;

    public static SFModuleBase$ModuleStates[] values() {
        return (SFModuleBase$ModuleStates[])biyi.clone();
    }

    public static SFModuleBase$ModuleStates valueOf(String string) {
        return Enum.valueOf(SFModuleBase$ModuleStates.class, string);
    }

    /*
     * WARNING - Possible parameter corruption
     * WARNING - void declaration
     */
    private SFModuleBase$ModuleStates() {
        void var2_-1;
        void var1_-1;
    }

    private static /* synthetic */ SFModuleBase$ModuleStates[] qri() {
        return new SFModuleBase$ModuleStates[]{MODULE_STATE_UNITIALIZED, MODULE_STATE_CONSTRUCTION, MODULE_STATE_SETUP, MODULE_STATE_READY, MODULE_STATE_RUNNING, MODULE_STATE_RESTARTING, MODULE_STATE_CHANGINGLEVEL, MODULE_STATE_DESTRUCTION, MODULE_STATE_PREPARING_FOR_DESTRUCTION};
    }

    static {
        biyi = SFModuleBase$ModuleStates.qri();
    }
}

