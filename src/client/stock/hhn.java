// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.module.SFModuleBase$ModuleStates;

public class hhn {
    public static final /* synthetic */ int[] akxm;

    static {
        akxm = new int[SFModuleBase$ModuleStates.values().length];
        try {
            hhn.akxm[SFModuleBase$ModuleStates.MODULE_STATE_PREPARING_FOR_DESTRUCTION.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            hhn.akxm[SFModuleBase$ModuleStates.MODULE_STATE_DESTRUCTION.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

