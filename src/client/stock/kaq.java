// Decompiled from the shipped class; may need hand fixes to recompile
/*
 * Decompiled with CFR 0.152.
 */
import spenefett.gui.framework.SFStateTransitor$STATE;

public class kaq {
    public static final /* synthetic */ int[] axff;

    static {
        axff = new int[SFStateTransitor$STATE.values().length];
        try {
            kaq.axff[SFStateTransitor$STATE.FROM_ALPHA_TO_BETA.ordinal()] = 1;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
        try {
            kaq.axff[SFStateTransitor$STATE.FROM_BETA_TO_ALPHA.ordinal()] = 2;
        }
        catch (NoSuchFieldError noSuchFieldError) {
            // empty catch block
        }
    }
}

